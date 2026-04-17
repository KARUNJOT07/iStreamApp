# iStream - Personal Video Playlist App

SIT708 Task 5.1 - Subtask 2: An Android app that allows users to sign up, log in, play YouTube videos, and save personal playlists using Room database.

## Features
- User authentication (Sign Up and Login) with local Room database
- YouTube video playback using WebView and iFrame embed
- Personal playlist - saved separately per logged-in user
- Add videos to playlist and replay them anytime
- Logout functionality
- Invalid URL handling with error messages
- Single Activity Architecture using Fragments

## Tech Stack
- Language: Java
- Min SDK: 24
- UI: Fragments, RecyclerView, CardView, WebView
- Storage: Room Database (for users and playlists), SharedPreferences (for session)

## How to Run
1. Clone this repository
2. Open in Android Studio
3. Let Gradle sync
4. Run on emulator or device (API 24+) with internet connection
5. Sign up with a new account, then log in and start playing YouTube videos

## Test URLs
- https://www.youtube.com/watch?v=dQw4w9WgXcQ
- https://www.youtube.com/watch?v=jNQXAC9IVRw

## Author
Karun - SIT708 Student
