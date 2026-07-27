package com.alibaba.sdk.android.push.d.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.sdk.android.ams.common.util.StringUtil;
import com.alibaba.sdk.android.man.util.MANConfig;
import com.alibaba.sdk.android.push.common.util.AppInfoUtil;
import com.alibaba.sdk.android.push.common.util.a.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.alibaba.sdk.android.ams.common.b.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3523b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3524c = null;
    private String d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f3522a = com.alibaba.sdk.android.ams.common.a.a.h();

    private static int a(Context context, String str) {
        return context.getResources().getIdentifier(str, ResIdentify.RES_TYPE_STRING, context.getPackageName());
    }

    private static String b(Context context, String str) {
        try {
            return context.getResources().getString(a(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    private String f() {
        return "mps_deviceId_" + a();
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String a() {
        if (!StringUtil.isEmpty(this.f3523b)) {
            return this.f3523b;
        }
        String strA = com.alibaba.sdk.android.ams.common.a.a.a(MANConfig.MAN_APPKEY_META_DATA_KEY);
        this.f3523b = strA;
        if (!StringUtil.isEmpty(strA)) {
            return this.f3523b;
        }
        String strB = b(com.alibaba.sdk.android.ams.common.a.a.a(), "ams_appKey");
        this.f3523b = strB;
        return strB;
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList(map.keySet());
        arrayList.add("appSecret");
        Collections.sort(arrayList);
        for (String str2 : arrayList) {
            if (!str2.equals("VipRequestType")) {
                boolean zEquals = "appSecret".equals(str2);
                sb.append(str2);
                sb.append(zEquals ? d() : map.get(str2));
            }
        }
        if (map.containsKey("VipRequestType")) {
            int i = Integer.parseInt(map.get("VipRequestType"));
            map.remove("VipRequestType");
            if (i > d.b()) {
                return com.alibaba.sdk.android.ams.common.util.b.a().a(sb.toString());
            }
        }
        return com.alibaba.sdk.android.ams.common.util.b.a().b(sb.toString());
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public void a(String str) {
        this.d = str;
        this.f3522a.edit().putString(f(), str).putLong("mps_device_store_time", System.currentTimeMillis()).commit();
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public void a(String str, String str2) {
        this.f3522a.edit().putString(str, str2).commit();
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String b() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String string = this.f3522a.getString(f(), "");
        if (System.currentTimeMillis() - this.f3522a.getLong("mps_device_store_time", 0L) > 604800000) {
            return "";
        }
        this.d = string;
        return string;
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public void b(String str) {
        this.f3522a.edit().putString("mps_utdid", str).commit();
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String c() {
        return this.f3522a.getString("mps_utdid", "");
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String c(String str) {
        return this.f3522a.getString(str, "");
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String d() {
        if (!StringUtil.isEmpty(this.f3524c)) {
            return this.f3524c;
        }
        String strA = com.alibaba.sdk.android.ams.common.a.a.a(MANConfig.MAN_APPSECRET_META_DATA_KEY);
        this.f3524c = strA;
        if (!StringUtil.isEmpty(strA)) {
            return this.f3524c;
        }
        String strB = b(com.alibaba.sdk.android.ams.common.a.a.a(), "ams_appSecret");
        this.f3524c = strB;
        return strB;
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public void d(String str) {
        this.f3523b = str;
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public String e() {
        return AppInfoUtil.getAppVersionName(com.alibaba.sdk.android.ams.common.a.a.a());
    }

    @Override // com.alibaba.sdk.android.ams.common.b.b
    public void e(String str) {
        this.f3524c = str;
    }
}
