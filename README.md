# 🌍 CityTales  
### The Living Map of Stories & Digital Tourist Guide

CityTales is a full-stack Android application that allows users to share location-based emotional stories, visualize them on an interactive map with emotion-based color-coded pins, and explore stories through a social-style feed.

This project combines **Android (Java + XML)** with a **Node.js + MongoDB backend**, creating a real-world full-stack mobile application.

---

## 🚀 Project Vision

CityTales aims to create a digital platform where:

- Users can attach stories to real-world locations
- Stories are categorized by emotions
- Tourists and locals can explore places through lived experiences
- Locations become memory-driven digital spaces

It blends **social storytelling + location intelligence + emotional mapping**.

---

## 🏗️ Architecture Overview

### 📱 Frontend (Android)
- Java + XML
- Google Maps SDK
- REST API integration
- JWT-based authentication
- Emotion-based UI visualization

### 🌐 Backend
- Node.js (Express.js)
- MongoDB (Database)
- JWT Authentication
- RESTful APIs
- Secure user management

---

## ✅ Features Implemented (Current Version)

### 🔐 Authentication
- User Registration
- User Login
- JWT-based authentication
- Secure session handling

### 📝 Story Upload
- Create new story
- Add text content
- Upload image
- Select emotion tag
- Store story with location coordinates

### 🗺️ Interactive Map
- Google Maps integration
- Stories displayed as map pins
- Emotion-based color coding for pins
- Dynamic loading from backend

### 🔍 Explore Page (Feed)
- Instagram-style story feed
- Displays uploaded stories
- Fetches from backend API

### 👤 Profile Page
- Displays only logged-in user’s stories
- Personal story management view

---

## ⚙️ Technologies Used

| Layer | Technology |
|-------|------------|
| Mobile App | Android (Java, XML) |
| Maps | Google Maps SDK |
| Backend | Node.js + Express |
| Database | MongoDB |
| Authentication | JWT |
| API Communication | REST |

---


---

## 🔄 Application Flow

1. User registers or logs in
2. JWT token is generated
3. User uploads story with:
   - Text
   - Image
   - Emotion
   - Location
4. Story is stored in MongoDB
5. Stories are:
   - Displayed on map as emotion-colored pins
   - Shown in Explore feed
   - Visible in user profile

---

## 🧠 Design Philosophy

- Emotion-driven storytelling
- Map-based memory visualization
- Clean separation of frontend and backend
- Modular REST API structure
- Scalable backend architecture

---

## 📌 Current Development Status

⚠️ This project is **currently under active development**.

### Completed:
- Authentication system
- Story creation & storage
- Map-based visualization
- Explore feed
- Profile page

### Planned Enhancements:
- Voice-guided navigation
- AI-based emotion tagging
- Story trails
- Admin dashboard
- Advanced search & filters
- Analytics integration

This repository reflects the implementation progress up to the features listed under *Completed*.

---



