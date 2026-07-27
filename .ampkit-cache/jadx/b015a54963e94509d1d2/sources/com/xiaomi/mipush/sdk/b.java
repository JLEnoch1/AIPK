package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f19233a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f222a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f223a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f224a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, a> f225a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f226a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f19236c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f228a = true;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f229b = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19234a = 1;

        public a(Context context) {
            this.f226a = context;
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f227a = jSONObject.getString(com.aliyun.ams.emas.push.notification.b.APP_ID);
                aVar.f19235b = jSONObject.getString("appToken");
                aVar.f19236c = jSONObject.getString("regId");
                aVar.d = jSONObject.getString("regSec");
                aVar.f = jSONObject.getString("devId");
                aVar.e = jSONObject.getString("vName");
                aVar.f228a = jSONObject.getBoolean("valid");
                aVar.f229b = jSONObject.getBoolean("paused");
                aVar.f19234a = jSONObject.getInt("envType");
                aVar.g = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        private String a() {
            Context context = this.f226a;
            return com.xiaomi.push.g.m475a(context, context.getPackageName());
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.aliyun.ams.emas.push.notification.b.APP_ID, aVar.f227a);
                jSONObject.put("appToken", aVar.f19235b);
                jSONObject.put("regId", aVar.f19236c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("devId", aVar.f);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f228a);
                jSONObject.put("paused", aVar.f229b);
                jSONObject.put("envType", aVar.f19234a);
                jSONObject.put("regResource", aVar.g);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m202a() {
            b.a(this.f226a).edit().clear().commit();
            this.f227a = null;
            this.f19235b = null;
            this.f19236c = null;
            this.d = null;
            this.f = null;
            this.e = null;
            this.f228a = false;
            this.f229b = false;
            this.h = null;
            this.f19234a = 1;
        }

        public void a(int i) {
            this.f19234a = i;
        }

        public void a(String str, String str2) {
            this.f19236c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.l(this.f226a);
            this.e = a();
            this.f228a = true;
        }

        public void a(String str, String str2, String str3) {
            this.f227a = str;
            this.f19235b = str2;
            this.g = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f226a).edit();
            editorEdit.putString(com.aliyun.ams.emas.push.notification.b.APP_ID, this.f227a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        public void a(boolean z) {
            this.f229b = z;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m203a() {
            return m204a(this.f227a, this.f19235b);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m204a(String str, String str2) {
            boolean zEquals = TextUtils.equals(this.f227a, str);
            boolean zEquals2 = TextUtils.equals(this.f19235b, str2);
            boolean z = !TextUtils.isEmpty(this.f19236c);
            boolean z2 = !TextUtils.isEmpty(this.d);
            boolean z3 = TextUtils.equals(this.f, com.xiaomi.push.i.l(this.f226a)) || TextUtils.equals(this.f, com.xiaomi.push.i.k(this.f226a));
            boolean z4 = zEquals && zEquals2 && z && z2 && z3;
            if (!z4) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        public void b() {
            this.f228a = false;
            b.a(this.f226a).edit().putBoolean("valid", this.f228a).commit();
        }

        public void b(String str, String str2, String str3) {
            this.f19236c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.l(this.f226a);
            this.e = a();
            this.f228a = true;
            this.h = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f226a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f);
            editorEdit.putString("vName", a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        public void c(String str, String str2, String str3) {
            this.f227a = str;
            this.f19235b = str2;
            this.g = str3;
        }
    }

    private b(Context context) {
        this.f222a = context;
        c();
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static b m189a(Context context) {
        if (f19233a == null) {
            synchronized (b.class) {
                if (f19233a == null) {
                    f19233a = new b(context);
                }
            }
        }
        return f19233a;
    }

    private void c() {
        this.f223a = new a(this.f222a);
        this.f225a = new HashMap();
        SharedPreferences sharedPreferencesA = a(this.f222a);
        this.f223a.f227a = sharedPreferencesA.getString(com.aliyun.ams.emas.push.notification.b.APP_ID, null);
        this.f223a.f19235b = sharedPreferencesA.getString("appToken", null);
        this.f223a.f19236c = sharedPreferencesA.getString("regId", null);
        this.f223a.d = sharedPreferencesA.getString("regSec", null);
        this.f223a.f = sharedPreferencesA.getString("devId", null);
        if (!TextUtils.isEmpty(this.f223a.f) && com.xiaomi.push.i.m576a(this.f223a.f)) {
            this.f223a.f = com.xiaomi.push.i.l(this.f222a);
            sharedPreferencesA.edit().putString("devId", this.f223a.f).commit();
        }
        this.f223a.e = sharedPreferencesA.getString("vName", null);
        this.f223a.f228a = sharedPreferencesA.getBoolean("valid", true);
        this.f223a.f229b = sharedPreferencesA.getBoolean("paused", false);
        this.f223a.f19234a = sharedPreferencesA.getInt("envType", 1);
        this.f223a.g = sharedPreferencesA.getString("regResource", null);
        this.f223a.h = sharedPreferencesA.getString("appRegion", null);
    }

    public int a() {
        return this.f223a.f19234a;
    }

    public a a(String str) {
        if (this.f225a.containsKey(str)) {
            return this.f225a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences sharedPreferencesA = a(this.f222a);
        if (!sharedPreferencesA.contains(str2)) {
            return null;
        }
        a aVarA = a.a(this.f222a, sharedPreferencesA.getString(str2, ""));
        this.f225a.put(str2, aVarA);
        return aVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m190a() {
        return this.f223a.f227a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m191a() {
        this.f223a.m202a();
    }

    public void a(int i) {
        this.f223a.a(i);
        a(this.f222a).edit().putInt("envType", i).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m192a(String str) {
        SharedPreferences.Editor editorEdit = a(this.f222a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f223a.e = str;
    }

    public void a(String str, a aVar) {
        this.f225a.put(str, aVar);
        a(this.f222a).edit().putString("hybrid_app_info_" + str, a.a(aVar)).commit();
    }

    public void a(String str, String str2, String str3) {
        this.f223a.a(str, str2, str3);
    }

    public void a(boolean z) {
        this.f223a.a(z);
        a(this.f222a).edit().putBoolean("paused", z).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m193a() {
        Context context = this.f222a;
        return !TextUtils.equals(com.xiaomi.push.g.m475a(context, context.getPackageName()), this.f223a.e);
    }

    public boolean a(String str, String str2) {
        return this.f223a.m204a(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m194a(String str, String str2, String str3) {
        a aVarA = a(str3);
        return aVarA != null && TextUtils.equals(str, aVarA.f227a) && TextUtils.equals(str2, aVarA.f19235b);
    }

    public String b() {
        return this.f223a.f19235b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m195b() {
        this.f223a.b();
    }

    public void b(String str) {
        this.f225a.remove(str);
        a(this.f222a).edit().remove("hybrid_app_info_" + str).commit();
    }

    public void b(String str, String str2, String str3) {
        this.f223a.b(str, str2, str3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m196b() {
        if (this.f223a.m203a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("Don't send message before initialization succeeded!");
        return false;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m197c() {
        return this.f223a.f19236c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m198c() {
        return this.f223a.m203a();
    }

    public String d() {
        return this.f223a.d;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m199d() {
        return (TextUtils.isEmpty(this.f223a.f227a) || TextUtils.isEmpty(this.f223a.f19235b) || TextUtils.isEmpty(this.f223a.f19236c) || TextUtils.isEmpty(this.f223a.d)) ? false : true;
    }

    public String e() {
        return this.f223a.g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m200e() {
        return this.f223a.f229b;
    }

    public String f() {
        return this.f223a.h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m201f() {
        return !this.f223a.f228a;
    }
}
