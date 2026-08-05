# Android Pagination App

This is a simple Android app I created for my internship task to demonstrate infinite scrolling and API pagination using Retrofit and RecyclerView.

### 📥 Download the App (APK)
You can test the app directly by downloading and installing the APK from here:
**[Download PaginationApp.apk](https://drive.google.com/file/d/1OIq06ryBPItsTGvyFUEL-UBhUNiPxuwp/view?usp=sharing)**

## Features I implemented:
- **Infinite Scrolling:** The app uses `RecyclerView.OnScrollListener` to check when we hit the bottom of the list, and then it automatically asks for the next page of users.
- **Fake API with Retrofit:** Since there was no real API link, I made a `FakeApiInterceptor` which creates the dummy data locally (20 users at a time) and even adds a small delay so we can see the loading bar, just like a real server.
- **MVVM Architecture:** I separated the code into `MainActivity`, `UserViewModel`, and `UserRepository`. This keeps the UI clean and handles screen rotations smoothly without losing data.
- **Pull to Refresh (Bonus):** Added `SwipeRefreshLayout` so if you pull down from the top, it resets the page back to 1 and refreshes the list.
- **Error Handling (Bonus):** If the API fails (which I simulated), it passes an error message through LiveData and shows a Toast to the user instead of crashing.

## How to run
Just open this project in Android Studio, let Gradle build, and run it on your emulator or phone!
