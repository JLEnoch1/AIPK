package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResourceLoaderUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f12576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f12577b;

    public static int getAnimId(String str) {
        return f12576a.getResources().getIdentifier(str, "anim", f12577b);
    }

    public static int getColorId(String str) {
        return f12576a.getResources().getIdentifier(str, RemoteMessageConst.Notification.COLOR, f12577b);
    }

    public static Drawable getDrawable(String str) {
        return f12576a.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        return f12576a.getResources().getIdentifier(str, "drawable", f12577b);
    }

    public static int getIdId(String str) {
        return f12576a.getResources().getIdentifier(str, "id", f12577b);
    }

    public static int getLayoutId(String str) {
        return f12576a.getResources().getIdentifier(str, ResIdentify.RES_TYPE_LAYOUT, f12577b);
    }

    public static String getString(String str) {
        return f12576a.getResources().getString(getStringId(str));
    }

    public static int getStringId(String str) {
        return f12576a.getResources().getIdentifier(str, ResIdentify.RES_TYPE_STRING, f12577b);
    }

    public static int getStyleId(String str) {
        return f12576a.getResources().getIdentifier(str, "style", f12577b);
    }

    public static Context getmContext() {
        return f12576a;
    }

    public static void setmContext(Context context) {
        f12576a = context;
        f12577b = context.getPackageName();
    }

    public static String getString(String str, Object... objArr) {
        return f12576a.getResources().getString(getStringId(str), objArr);
    }
}
