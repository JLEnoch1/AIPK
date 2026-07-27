package com.bykv.vk.component.ttvideo.player;

/* JADX INFO: loaded from: classes2.dex */
@JNINamespace("UTILS")
class AVClassLoad {
    AVClassLoad() {
    }

    @CalledByNative
    static Object getClassLoader() {
        return AVClassLoad.class.getClassLoader();
    }
}
