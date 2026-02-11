// Simple Cloudinary upload test (no Express, no multer)
require('dotenv').config();
const cloudinary = require('./config/cloudinaryConfig');
const fs = require('fs');
const path = require('path');

(async () => {
  try {
    // pick any small local image to test
    const localPath = path.join(__dirname, 'images (5).jpeg'); 
    if (!fs.existsSync(localPath)) {
      console.log('❌  images (5).jpeg not found. Place an image in src/ first.');
      process.exit(1);
    }

    console.log('⏳ Uploading to Cloudinary...');
    const result = await cloudinary.uploader.upload(localPath, {
      folder: 'citytales/manual_test',
      resource_type: 'auto'
    });

    console.log('✅ Upload successful!');
    console.log('URL:', result.secure_url);
    console.log('Public ID:', result.public_id);
    console.log('Resource type:', result.resource_type);
  } catch (err) {
    console.error('❌ Upload failed:', err.message);
  }
})();
