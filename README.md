# Echo Circle - Music Recommendation System

Echo Circle is a full-stack music recommendation platform that leverages custom Data Structures and Algorithms (DSA) to provide personalized song suggestions. It features a premium, modern Android interface built with Jetpack Compose.

## Project Overview

The system is designed to provide high-performance search and recommendation capabilities without relying on external machine learning libraries. It focuses on the efficient implementation of core computer science concepts to deliver a seamless user experience.

## Key Features

- **Personalized Recommendations**: Uses Graph traversal (BFS) and MaxHeap ranking to suggest songs based on user likes and "Taste DNA".
- **Instant Search**: Implements a Trie-based search for O(L) prefix-based song and artist lookup (where L is the length of the query).
- **Taste DNA Profile**: Analyzes user interactions to build a persistent profile of genre and mood preferences.
- **Premium User Interface**: A clean, high-contrast Amber and Black theme implemented with Material 3 and Jetpack Compose.
- **Micro-Animations**: Real-time music visualizers and smooth transitions for enhanced interactivity.

## Technical Architecture

### Backend (Node.js & Express)
- **Data Structures**:
    - **HashMap**: Used for O(1) retrieval of song data.
    - **Trie**: Powers the fast search functionality.
    - **Music Graph**: Models connections between songs, genres, and moods for BFS-based exploration.
    - **MaxHeap**: Ranks the top K recommendation candidates for the user.
- **Authentication**: Secure login and signup flow using JWT and bcrypt.

### Frontend (Android - Jetpack Compose)
- **Architecture**: MVVM (Model-View-ViewModel) pattern with StateFlow for reactive UI updates.
- **Networking**: Retrofit for robust communication with the Node.js API.
- **Design System**: Customized Material 3 tokens for a unique, premium aesthetic.

## Tech Stack

- **Backend**: Node.js, Express, JavaScript (ES6+), JWT, Bcrypt
- **Frontend**: Kotlin, Jetpack Compose, Material 3, Navigation Compose
- **Tools**: Android Studio, Retrofit, Coroutines, ViewModel

## Quick Start

### 1. Start the Backend
Navigate to the `backend` directory and install dependencies:
```bash
cd backend
npm install
npm start
```
The server will run on port 5000.

### 2. Run the Android App
1. Open the project folder in Android Studio.
2. Wait for the Gradle sync to complete.
3. Select an emulator or a physical device.
4. Click the Run button.

## License
MIT License
