// src/controllers/storyController.js
const Story = require('../models/Story');
const cloudinary = require('../config/cloudinaryConfig');
const streamifier = require('streamifier');

/**
 * Upload buffer or file path to Cloudinary
 */
const uploadToCloudinary = async (file, folder = 'citytales/stories') => {
  return new Promise((resolve, reject) => {
    // file can be a buffer or a path
    if (Buffer.isBuffer(file)) {
      const uploadStream = cloudinary.uploader.upload_stream(
        { folder, resource_type: 'auto' },
        (error, result) => {
          if (error) reject(error);
          else resolve(result);
        }
      );
      streamifier.createReadStream(file).pipe(uploadStream);
    } else {
      // if it's a file path
      cloudinary.uploader
        .upload(file, { folder, resource_type: 'auto' })
        .then(resolve)
        .catch(reject);
    }
  });
};

/**
 * Create a new story with optional media upload
 */
exports.createStory = async (req, res) => {
  try {
    console.log('req.file info:', req.file && {
      fieldname: req.file.fieldname,
      originalname: req.file.originalname,
      bufferSize: req.file.buffer ? req.file.buffer.length : 'N/A',
      path: req.file.path,
    });

    const { title, description, lat, lng, emotionTag, isPublic } = req.body;
    if (!title || !description || !lat || !lng) {
      return res.status(400).json({
        message: 'title, description, and location (lat,lng) are required',
      });
    }

    const storyData = {
      title,
      description,
      author: req.user.id,
      location: { lat: parseFloat(lat), lng: parseFloat(lng) },
      emotionTag,
      isPublic: isPublic === 'false' ? false : true,
    };

    if (req.file) {
      console.log('Uploading file to Cloudinary...');
      let uploadResult;
      if (req.file.buffer) {
        uploadResult = await uploadToCloudinary(req.file.buffer);
      } else if (req.file.path) {
        uploadResult = await uploadToCloudinary(req.file.path);
      }

      if (uploadResult) {
        storyData.media = {
          url: uploadResult.secure_url,
          public_id: uploadResult.public_id,
          mediaType: uploadResult.resource_type || 'image',
        };
        console.log('Upload success:', storyData.media);
      }
    }

    const story = await Story.create(storyData);
    res.status(201).json({ message: 'Story created', data: story });
  } catch (err) {
    console.error('Cloudinary upload error:', err);
    res.status(500).json({
      message: 'Server error',
      error: err.message,
    });
  }
};

/**
 * Get all public stories or by location/author filter
 */
exports.getAllStories = async (req, res) => {
  try {
    const { author, lat, lng, radius } = req.query;
    let filter = { isPublic: true };
    if (author) filter.author = author;

    if (lat && lng && radius) {
      const r = parseFloat(radius) / 111; // degrees per km
      const latNum = parseFloat(lat);
      const lngNum = parseFloat(lng);
      filter['location.lat'] = { $gte: latNum - r, $lte: latNum + r };
      filter['location.lng'] = { $gte: lngNum - r, $lte: lngNum + r };
    }

    const stories = await Story.find(filter).populate('author', 'name email');
    res.json({ data: stories });
  } catch (err) {
    console.error(err);
    res.status(500).json({ message: 'Server error' });
  }
};

/**
 * Get single story by ID
 */
exports.getStoryById = async (req, res) => {
  try {
    const story = await Story.findById(req.params.id).populate('author', 'name email');
    if (!story) return res.status(404).json({ message: 'Story not found' });
    res.json({ data: story });
  } catch (err) {
    console.error(err);
    res.status(500).json({ message: 'Server error' });
  }
};

/**
 * Delete story (only author/admin)
 */

exports.deleteStory = async (req, res) => {
  try {
    const story = await Story.findById(req.params.id);
    if (!story) {
      return res.status(404).json({ message: 'Story not found' });
    }

    // ✅ Check if the logged-in user is the author or admin
    if (story.author.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ message: 'Not authorized to delete this story' });
    }

    // ✅ Delete the media from Cloudinary (if present)
    if (story.media && story.media.public_id) {
      try {
        await cloudinary.uploader.destroy(story.media.public_id);
        console.log('Deleted Cloudinary asset:', story.media.public_id);
      } catch (e) {
        console.warn('Cloudinary destroy failed:', e.message);
      }
    }

    // ✅ Use deleteOne() — .remove() no longer exists in Mongoose 6+
    await story.deleteOne();

    res.json({ message: 'Story deleted' });
  } catch (err) {
    console.error('Error deleting story:', err);
    res.status(500).json({ message: 'Server error', error: err.message });
  }
};


exports.getMyStories = async (req, res) => {
  try {
    const userId = req.user.id;

      const stories = await Story.find({ author: userId })
      .populate("author", "name email") // 🔥 ADD THIS
      .sort({ createdAt: -1 });

    return res.status(200).json({
      message: "My Stories fetched",
      data: stories
    });
  } catch (err) {
    console.error("Error fetching user stories:", err);
    return res.status(500).json({
      message: "Server error",
      error: err.message
    });
  }
};


// exports.createStoryDirect = async (req, res) => {
//   console.log("REQ BODY DIRECT:", req.body);

//   try {
//     const {
//       title,
//       description,
//       lat,
//       lng,
//       emotion,       // Android sends: emotion
//       imageUrl,
//       publicId
//     } = req.body;

//     // Validate
//     if (!title || !description || !lat || !lng) {
//       return res.status(400).json({
//         message: "title, description, lat, lng are required"
//       });
//     }

//     const story = await Story.create({
//       title,
//       description,
//       author: req.user.id,
//       emotionTag: emotion || "none",
//       location: {
//         lat: parseFloat(lat),
//         lng: parseFloat(lng)
//       },
//       media: {
//         url: imageUrl,
//         public_id: publicId,
//         mediaType: "image"
//       }
//     });

//     return res.status(201).json({
//       message: "Story saved",
//       data: story
//     });

//   } catch (err) {
//     console.log("DIRECT UPLOAD ERROR:", err);
//     return res.status(500).json({
//       message: "Server error",
//       error: err.message
//     });
//   }
// };

