package com.baidu.vi;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class VIContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Context f6169a;

    public static Context getContext() {
        return f6169a;
    }

    public static void init(Context context) {
        f6169a = context;
    }
}
