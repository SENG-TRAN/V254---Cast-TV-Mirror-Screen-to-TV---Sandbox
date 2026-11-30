# Add project specific ProGuard rules here.
-keepclassmembers class * implements android.os.Parcelable {
  public static final android.os.Parcelable$Creator *CREATOR;
}
-keep class * implements android.os.Parcelable

-keepattributes EnclosingClass,InnerClasses
-keep,allowshrinking,allowobfuscation class * implements android.os.Parcelable {}
-keep,allowshrinking,allowobfuscation class * implements android.os.Parcelable$Creator {}
