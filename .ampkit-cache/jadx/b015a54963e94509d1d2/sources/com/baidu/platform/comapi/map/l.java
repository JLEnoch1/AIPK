package com.baidu.platform.comapi.map;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f5981a = false;

    static void a(String str, String str2) {
        if (f5981a) {
            Log.d("MapTrace-" + str, "thread:" + Thread.currentThread().getName() + Constants.COLON_SEPARATOR + Thread.currentThread().getId() + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
        }
    }
}
