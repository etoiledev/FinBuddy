# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the Android SDK tools proguard directory.

# Keep Room entity classes
-keep class com.example.finbuddy.Expense { *; }

# Keep Room DAO interfaces
-keep interface com.example.finbuddy.ExpenseDao { *; }

# Keep Room Database
-keep class com.example.finbuddy.ExpenseDatabase { *; }

# Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}
