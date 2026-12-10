# ==============================================================================
# Galaxy Shutter Mute R8 最適化ルール
# ==============================================================================

# 積極的なインライン化・アクセス最適化・内部パッケージ集約を有効化
-optimizationpasses 5
-allowaccessmodification
-repackageclasses 'o'

# Shizuku の Binder・AIDL・Provider を保持
-keep class rikka.shizuku.** { *; }
-keep class moe.shizuku.** { *; }

# Compose のリフレクション参照を保持
-keepclassmembers class * {
    @androidx.compose.runtime.Composable <methods>;
}

# Shizuku プロセスからリフレクション生成される UserService および AIDL 境界を保持
-keep class net.ryuya.dev.galaxyshutter.mute.settings.ShutterUserService {
    public <init>(android.content.Context);
    *;
}
-keep interface net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService { *; }
-keep class net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService$Stub { *; }
-keep class net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService$Stub$Proxy { *; }
