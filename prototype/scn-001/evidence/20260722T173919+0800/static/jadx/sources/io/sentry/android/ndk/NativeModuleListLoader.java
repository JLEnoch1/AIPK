package io.sentry.android.ndk;

import io.sentry.protocol.DebugImage;

/* JADX INFO: loaded from: classes5.dex */
final class NativeModuleListLoader {
    NativeModuleListLoader() {
    }

    public static native void nativeClearModuleList();

    public static native DebugImage[] nativeLoadModuleList();

    public DebugImage[] a() {
        return nativeLoadModuleList();
    }
}
