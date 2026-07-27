package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.cy5;
import defpackage.fi0;
import defpackage.sg4;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f10447a = d.f10449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f10448b = new b();

    b() {
    }

    @NonNull
    public static b f() {
        return f10448b;
    }

    public int a(@NonNull Context context) {
        return d.a(context);
    }

    @Nullable
    public Intent b(@Nullable Context context, int i, @Nullable String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && fi0.c(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f10447a);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (context != null) {
            try {
                sb.append(sg4.a(context).c(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    @Nullable
    public PendingIntent c(@NonNull Context context, int i, int i2) {
        return d(context, i, i2, null);
    }

    @Nullable
    public PendingIntent d(@NonNull Context context, int i, int i2, @Nullable String str) {
        Intent intentB = b(context, i, str);
        if (intentB == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, intentB, cy5.f19976a | 134217728);
    }

    @NonNull
    public String e(int i) {
        return d.b(i);
    }

    @ResultIgnorabilityUnspecified
    public int g(@NonNull Context context) {
        return h(context, f10447a);
    }

    public int h(@NonNull Context context, int i) {
        int iE = d.e(context, i);
        if (d.f(context, iE)) {
            return 18;
        }
        return iE;
    }

    public boolean i(@NonNull Context context, @NonNull String str) {
        return d.i(context, str);
    }

    public boolean j(int i) {
        return d.h(i);
    }
}
