# Keep Buddy/keyboard runtime essentials
-keep class app.buddy.** { *; }
-keep class com.example.** { *; }
-keep class org.scilab.forge.jlatexmath.** { *; }

# OkHttp / Okio
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-keep class okhttp3.** { *; }
-keep class okio.** { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * {
    @androidx.room.* <methods>;
}

# Coil
-dontwarn coil.**

# PDFBox
-dontwarn com.tom_roush.**
-keep class com.tom_roush.** { *; }

# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}
