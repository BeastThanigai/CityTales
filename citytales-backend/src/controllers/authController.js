// src/controllers/authController.js

const User = require('../models/User');
const jwt = require('jsonwebtoken');


const signToken = (user) => {
return jwt.sign(
{ id: user._id, role: user.role },
process.env.JWT_SECRET,
{ expiresIn: process.env.JWT_EXPIRES_IN || '7d' }
);
};

exports.register = async (req, res) => {
try {
const { name, email, password, role } = req.body;
if (!name || !email || !password) {
return res.status(400).json({ message: 'Please provide name, email, and password' });
}


const existing = await User.findOne({ email });
if (existing) return res.status(400).json({ message: 'Email already registered' });


const user = await User.create({ name, email, password, role });
const token = signToken(user);


res.status(201).json({
message: 'User registered',
data: {
id: user._id,
name: user.name,
email: user.email,
role: user.role,
token
}
});
} catch (err) {
console.error(err);
res.status(500).json({ message: 'Server error' });
}
};


exports.login = async (req, res) => {
try {
const { email, password } = req.body;
if (!email || !password) return res.status(400).json({ message: 'Please provide email and password' });


const user = await User.findOne({ email });
if (!user) return res.status(401).json({ message: 'Invalid credentials' });


const isMatch = await user.matchPassword(password);
if (!isMatch) return res.status(401).json({ message: 'Invalid credentials' });


const token = signToken(user);
res.json({
message: 'Login successful',
data: {
id: user._id,
name: user.name,
email: user.email,
role: user.role,
token
}
});
} catch (err) {
console.error(err);
res.status(500).json({ message: 'Server error' });
}
};


exports.getMe = async (req, res) => {
try {
const user = await User.findById(req.user.id).select('-password');
if (!user) return res.status(404).json({ message: 'User not found' });
res.json({ data: user });
} catch (err) {
console.error(err);
res.status(500).json({ message: 'Server error' });
}
};