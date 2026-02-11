// src/models/User.js
const mongoose = require('mongoose');
const bcrypt = require('bcrypt');


const userSchema = new mongoose.Schema({
name: {
type: String,
required: true,
trim: true
},
email: {
type: String,
required: true,
unique: true,
lowercase: true,
trim: true
},
password: {
type: String,
required: true
},
role: {
type: String,
enum: ['tourist', 'storyteller', 'admin'],
default: 'tourist'
}
}, { timestamps: true });


// Hash password before save
userSchema.pre('save', async function (next) {
if (!this.isModified('password')) return next();
const saltRounds = parseInt(process.env.BCRYPT_SALT_ROUNDS || '10', 10);
const salt = await bcrypt.genSalt(saltRounds);
this.password = await bcrypt.hash(this.password, salt);
next();
});


// Method to compare passwords
userSchema.methods.matchPassword = async function (enteredPassword) {
return await bcrypt.compare(enteredPassword, this.password);
};


const User = mongoose.model('User', userSchema);
module.exports = User;