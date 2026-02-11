// const express = require("express");
// const router = express.Router();
// const cloudinary = require("../config/cloudinaryConfig");

// router.get("/signature", (req, res) => {
//     const timestamp = Math.round(new Date().getTime() / 1000);

//     const paramsToSign = {
//         timestamp,
//         folder: "citytales/stories",
//     };

//     const signature = cloudinary.utils.api_sign_request(
//         paramsToSign,
//         process.env.CLOUDINARY_API_SECRET
//     );

//     res.json({
//         timestamp,
//         signature,
//         apiKey: process.env.CLOUDINARY_API_KEY,
//         cloudName: process.env.CLOUDINARY_CLOUD_NAME,
//         folder: "citytales/stories",
//     });
// });

// module.exports = router;
