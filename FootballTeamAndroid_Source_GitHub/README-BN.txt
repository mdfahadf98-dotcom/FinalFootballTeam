FOOTBALL TEAM ANDROID APK SOURCE

এই প্রজেক্টটি একটি Android launcher app তৈরি করে, যেটি Chrome Custom Tab-এ আপনার Google Apps Script Web App খুলবে।
এটি embedded WebView ব্যবহার করে না, তাই Google Account sign-in-এর জন্য Chrome session ব্যবহার করা যায়।

APK তৈরির নিয়ম:
1. GitHub-এ নতুন repository তৈরি করুন, নাম দিন FootballTeamAndroid।
2. এই ZIP-এর ভেতরের সব ফাইল repository-তে upload করুন (ফোল্ডার কাঠামো ঠিক রাখুন)।
3. GitHub repository-এর Actions tab খুলুন।
4. "Build Football Team APK" workflow চালান (অথবা main branch-এ push হলেই build হবে)।
5. Workflow সফল হলে Artifacts থেকে Football-Team-APK download করুন।
6. ZIP extract করে app-debug.apk Android ফোনে নিন এবং install করুন।

নোট:
- প্রথমবার ইনস্টল করার সময় Android "Install unknown apps" অনুমতি চাইতে পারে।
- Web App-এর access "Only myself" থাকলে একই Google Account দিয়ে Chrome-এ sign in থাকতে হবে।
- APK নিজে থেকে Google access permission bypass করে না।
- এই APK app icon থেকে Chrome Custom Tab খুলবে; এটি সম্পূর্ণ offline/native spreadsheet app নয়।
