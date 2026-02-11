// src/routes/stories.js
const express = require('express');
const router = express.Router();
const storyController = require('../controllers/storyController');
const authMiddleware = require('../middleware/authMiddleware');
const multer = require('multer');


// multer memory storage for uploading buffer to Cloudinary
const storage = multer.memoryStorage();
const upload = multer({ storage, limits: { fileSize: 5 * 1024 * 1024 } }); // 5MB limit


// Public read routes
router.get('/', storyController.getAllStories);
router.get('/:id', storyController.getStoryById);


// Protected routes (create, delete)
router.post('/', authMiddleware, upload.single('media'), storyController.createStory);
router.delete('/:id', authMiddleware, storyController.deleteStory);
router.get('/user/me', authMiddleware, storyController.getMyStories);

//router.post("/direct", authMiddleware, storyController.createStoryDirect);



module.exports = router;