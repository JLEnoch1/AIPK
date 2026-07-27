package com.bytedance.sdk.gromore.init;

import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.la;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static String cw() {
        return h.cw;
    }

    public static int j() {
        return h.xt;
    }

    public static String r() {
        return "7.0.1.2";
    }

    public static boolean up() {
        return DispatchAdSdkInitializerHolder.isInitSuccess();
    }

    public static la xt() {
        return DispatchAdSdkInitializerHolder.getCsjManger();
    }

    public static void j(int i) {
        la laVarXt = xt();
        if (laVarXt != null) {
            laVarXt.j(i);
        }
    }

    public static void j(boolean z) {
        la laVarXt = xt();
        if (laVarXt == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (bundle.keySet().isEmpty()) {
            return;
        }
        laVarXt.j(SparseArray.class, bundle);
    }
}
