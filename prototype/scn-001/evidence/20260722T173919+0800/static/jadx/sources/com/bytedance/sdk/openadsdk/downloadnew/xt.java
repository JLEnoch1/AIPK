package com.bytedance.sdk.openadsdk.downloadnew;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.m;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    public static int cw(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "id", context.getPackageName());
        } catch (Exception e) {
            m.j(e);
            return 0;
        }
    }

    public static int j(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception e) {
            m.j(e);
            return 0;
        }
    }

    public static int xt(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "style", context.getPackageName());
        } catch (Exception e) {
            m.j(e);
            return 0;
        }
    }

    public static int j(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, "drawable", str2);
        } catch (Exception e) {
            m.j(e);
            return 0;
        }
    }

    public static int xt(Context context, String str, String str2) {
        try {
            return context.getResources().getIdentifier(str, "attr", str2);
        } catch (Exception e) {
            m.j(e);
            return 0;
        }
    }
}
