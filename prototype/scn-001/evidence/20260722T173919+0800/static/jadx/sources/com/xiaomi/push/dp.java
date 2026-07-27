package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class dp extends dq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19387a;

    public dp(Context context, int i, String str) {
        super(context, i);
        this.f19387a = str;
    }

    private String[] a() {
        if (TextUtils.isEmpty(this.f19387a)) {
            return null;
        }
        String strB = bj.b(this.f19387a);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB.contains(Constants.ACCEPT_TIME_SEPARATOR_SP) ? strB.split(Constants.ACCEPT_TIME_SEPARATOR_SP) : new String[]{strB};
    }

    @Override // com.xiaomi.push.dq
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hh mo328a() {
        return hh.AppIsInstalled;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return AgooConstants.REPORT_NOT_ENCRYPT;
    }

    @Override // com.xiaomi.push.dq
    public String b() {
        String installerPackageName;
        String[] strArrA = a();
        if (strArrA == null || strArrA.length <= 0) {
            return null;
        }
        PackageManager packageManager = ((dq) this).f384a.getPackageManager();
        StringBuilder sb = new StringBuilder();
        for (String str : strArrA) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 16384);
                if (packageInfo != null) {
                    if (sb.length() > 0) {
                        sb.append(";");
                    }
                    try {
                        installerPackageName = packageManager.getInstallerPackageName(str);
                    } catch (IllegalArgumentException unused) {
                        installerPackageName = null;
                    }
                    if (TextUtils.isEmpty(installerPackageName)) {
                        installerPackageName = "null";
                    }
                    sb.append(packageInfo.applicationInfo.loadLabel(packageManager).toString());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(packageInfo.packageName);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(packageInfo.versionName);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(packageInfo.versionCode);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(packageInfo.firstInstallTime);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(packageInfo.lastUpdateTime);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(installerPackageName);
                }
            } catch (Exception unused2) {
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }
}
