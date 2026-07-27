package com.netease.yunxin.artemis.a;

import com.netease.yunxin.artemis.Artemis.YXArtemisLogCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static YXArtemisLogCallback f17597a;

    public static void a(String str) {
        YXArtemisLogCallback yXArtemisLogCallback = f17597a;
        if (yXArtemisLogCallback != null) {
            yXArtemisLogCallback.onLog(str);
        }
    }
}
