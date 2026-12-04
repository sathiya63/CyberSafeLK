CYBERSAFE LK - Android APK project

මෙය සිංහල Cyber Safety අධ්‍යාපනික Android App එකකි.
- මුරපද ශක්තිය පිළිබඳ මූලික පරීක්ෂාව (දුරකථනය තුළ පමණි)
- Phishing වංචා හඳුනාගැනීම
- දුරකථන ආරක්ෂක උපදෙස්
- කෙටි Quiz එකක්

APK එක GitHub Actions මගින් සාදාගැනීම:
1. Repository එකේ Actions tab එක විවෘත කරන්න.
2. Build Android APK workflow එක run කරන්න (push එකෙන්ද ස්වයංක්‍රීයව build ආරම්භ වේ).
3. Build සාර්ථක වූ පසු workflow run එකේ Artifacts යටතේ CyberSafeLK-APK බාගන්න.
4. ZIP එක extract කර app-debug.apk Android දුරකථනයට install කරන්න.

සටහන:
- මෙය debug APK එකකි; Android දුරකථනවල පරීක්ෂා කිරීමට සකස් කර ඇත.
- Play Store publish කිරීම සඳහා වෙනම signed release build එකක් අවශ්‍යයි.
- App එක server එකකට සම්බන්ධ නොවේ; password එකක් ඇතුළත් කළහොත් එය App එක තුළ පමණක් පරීක්ෂා වේ.
