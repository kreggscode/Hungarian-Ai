# Add project specific ProGuard rules here.
-keep class com.kreggscode.hungarianalphabets.** { *; }
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
