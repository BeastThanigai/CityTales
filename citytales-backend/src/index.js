// src/index.js (entry point)
const express = require('express');
const cors = require('cors');
const dotenv = require('dotenv');
const connectDB = require('./config/db');


dotenv.config();
const app = express();


// middleware
app.use(cors());
app.use(express.json());
app.use(express.urlencoded({ extended: true }));



// connect DB
connectDB();


// routes
app.use('/api/auth', require('./routes/auth'));
app.use('/api/stories', require('./routes/stories'));

app.use('/api/test', require('./routes/test'));

app.get('/', (req, res) => res.send('CityTales API — Phase 1+2'));


const PORT = process.env.PORT || 5000;
// app.listen(PORT, () => console.log(`Server running on port ${PORT}`));
app.listen(PORT, "0.0.0.0", () => {
  console.log("Server running on 0.0.0.0:5000");
});
