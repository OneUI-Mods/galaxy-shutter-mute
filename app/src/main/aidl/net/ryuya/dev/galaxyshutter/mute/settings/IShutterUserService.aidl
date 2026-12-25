package net.ryuya.dev.galaxyshutter.mute.settings;

interface IShutterUserService {
    boolean setEnabled(boolean enabled) = 0;
    // 読み取り失敗は null、未定義は settings コマンドの出力文字列「null」で返す。
    @nullable String readShutterSoundValue() = 1;
    void destroy() = 16777114;
}
