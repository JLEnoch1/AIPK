package com.bytedance.embedapplog;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class ol extends l {
    private final rn m;
    private final Context up;

    ol(Context context, rn rnVar) {
        super(false, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        int i;
        ApplicationInfo applicationInfo;
        int i2;
        String packageName = this.up.getPackageName();
        PackageInfo packageInfo = null;
        if (TextUtils.isEmpty(this.m.z())) {
            jSONObject.put("package", packageName);
        } else {
            if (uc.xt) {
                uc.j("has zijie pkg", null);
            }
            jSONObject.put("package", this.m.z());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            packageInfo = this.up.getPackageManager().getPackageInfo(packageName, 0);
        } catch (Throwable unused) {
        }
        if (packageInfo != null) {
            try {
                i = packageInfo.versionCode;
            } catch (Throwable th) {
                uc.xt(th);
                return false;
            }
        } else {
            i = 0;
        }
        if (TextUtils.isEmpty(this.m.gq())) {
            jSONObject.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        } else {
            jSONObject.put("app_version", this.m.gq());
        }
        if (TextUtils.isEmpty(this.m.c())) {
            jSONObject.put("app_version_minor", "");
        } else {
            jSONObject.put("app_version_minor", this.m.c());
        }
        if (this.m.p() != 0) {
            jSONObject.put("version_code", this.m.p());
        } else {
            jSONObject.put("version_code", i);
        }
        if (this.m.h() != 0) {
            jSONObject.put("update_version_code", this.m.h());
        } else {
            jSONObject.put("update_version_code", i);
        }
        if (this.m.la() != 0) {
            jSONObject.put("manifest_version_code", this.m.la());
        } else {
            jSONObject.put("manifest_version_code", i);
        }
        if (!TextUtils.isEmpty(this.m.l())) {
            jSONObject.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, this.m.l());
        }
        if (!TextUtils.isEmpty(this.m.rn())) {
            jSONObject.put("tweaked_channel", this.m.rn());
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (i2 = applicationInfo.labelRes) <= 0) {
            return true;
        }
        jSONObject.put(bt.s, this.up.getString(i2));
        return true;
    }
}
