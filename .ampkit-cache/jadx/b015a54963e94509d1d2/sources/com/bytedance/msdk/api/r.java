package com.bytedance.msdk.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public final class r {
    private static Toast j;

    public static void j(Context context, String str) {
        j(context, str, 0);
    }

    public static void j(Context context, String str, int i) {
        Toast toastJ = j(context);
        if (toastJ == null) {
            com.bytedance.msdk.j.up.cw.xt("TToast", "toast msg: ".concat(String.valueOf(str)));
            return;
        }
        toastJ.setDuration(i);
        toastJ.setText(String.valueOf(str));
        toastJ.show();
    }

    @SuppressLint({"ShowToast"})
    private static Toast j(Context context) {
        if (context == null) {
            return j;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), "", 0);
        j = toastMakeText;
        return toastMakeText;
    }
}
