// src/models/Story.js
const mongoose = require('mongoose');


const storySchema = new mongoose.Schema({
title: { type: String, required: true, trim: true },
description: { type: String, required: true },
author: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
location: {
lat: { type: Number, required: true },
lng: { type: Number, required: true }
},
media: {
url: { type: String },
public_id: { type: String },
mediaType: { type: String, enum: ['image', 'audio', 'other'], default: 'image' }
},
emotionTag: { type: String, trim: true },
isPublic: { type: Boolean, default: true }
}, { timestamps: true });


const Story = mongoose.model('Story', storySchema);
module.exports = Story;