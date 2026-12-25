# ==============================================================================
# Galaxy Shutter Mute R8 最適化ルール
# ==============================================================================

# 積極的なインライン化・アクセス最適化・内部パッケージ集約を有効化
-allowaccessmodification
-repackageclasses 'o'

# プロバイダの生成に必要な入口を保持する。BinderContainer は配布元のルールに従う。
-keep class rikka.shizuku.ShizukuProvider { public <init>(); }

# Shizuku プロセスからリフレクション生成される UserService および AIDL 境界を保持
-keep class net.ryuya.dev.galaxyshutter.mute.settings.ShutterUserService {
    public <init>(android.content.Context);
    public boolean setEnabled(boolean);
    public java.lang.String readShutterSoundValue();
    public void destroy();
}
-keep interface net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService { *; }
-keep class net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService$Stub { *; }
-keep class net.ryuya.dev.galaxyshutter.mute.settings.IShutterUserService$Stub$Proxy { *; }
