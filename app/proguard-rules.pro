# Add project specific ProGuard rules here.
# By default, the flags in this file are applied to debug builds too.

# Keep Activity classes (so they are not removed by ProGuard)
-keep public class com.example.moodlift.** { *; }

# Keep Parcelable implementations
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Keep R class entries
-keepclassmembers class **.R$* {
    public static <fields>;
}

# Keep Material Components
-keep class com.google.android.material.** { *; }

# Keep AndroidX classes
-keep class androidx.** { *; }
