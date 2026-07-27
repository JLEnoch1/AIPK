package com.netease.yunxin.kit.alog;

/* JADX INFO: loaded from: classes4.dex */
public final class ALogInner {
    static native void debug(String str, int i, String str2, int i2, String str3);

    static native void error(String str, int i, String str2, int i2, String str3);

    static native void flush(boolean z);

    static native void info(String str, int i, String str2, int i2, String str3);

    static native void init(int i, String str, String str2);

    static native void release();

    static native void test(String str, int i, String str2, int i2, String str3);

    static native void verbose(String str, int i, String str2, int i2, String str3);

    static native void warn(String str, int i, String str2, int i2, String str3);
}
