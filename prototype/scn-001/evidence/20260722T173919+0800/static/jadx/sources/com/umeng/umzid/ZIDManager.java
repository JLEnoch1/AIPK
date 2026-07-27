package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.bt;
import defpackage.d34;
import java.lang.reflect.Method;
import java.util.UUID;
import org.json.JSONObject;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;

/* JADX INFO: loaded from: classes5.dex */
public class ZIDManager {
    public static ZIDManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18945a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18946b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18947c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ IZIDCompletionCallback f18949b;

        public a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f18948a = context;
            this.f18949b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strA = ZIDManager.a(ZIDManager.this, this.f18948a);
            if (TextUtils.isEmpty(strA)) {
                IZIDCompletionCallback iZIDCompletionCallback = this.f18949b;
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                    return;
                }
                return;
            }
            IZIDCompletionCallback iZIDCompletionCallback2 = this.f18949b;
            if (iZIDCompletionCallback2 != null) {
                iZIDCompletionCallback2.onSuccess(strA);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18951a;

        public b(Context context) {
            this.f18951a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.this.b(this.f18951a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18953a;

        public c(Context context) {
            this.f18953a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.a(ZIDManager.this, this.f18953a);
        }
    }

    public static /* synthetic */ String a(ZIDManager zIDManager, Context context) {
        Throwable th;
        JSONObject jSONObject;
        String strOptString = null;
        if (!zIDManager.f18945a) {
            zIDManager.f18945a = true;
            JSONObject jSONObject2 = new JSONObject();
            try {
                String id = Spy.getID();
                if (!TextUtils.isEmpty(id)) {
                    jSONObject2.put("z", id);
                    String strE = d.e(context);
                    jSONObject2.put(bt.A, strE);
                    String strF = d.f(context);
                    jSONObject2.put("o", strF);
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("vpn_pxy", d.i(context));
                            jSONObject.put("wifi_pxy", d.j(context));
                            jSONObject.put("double", d.g(context));
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        jSONObject2.put("anti", jSONObject);
                    }
                    zIDManager.a(context, jSONObject2);
                    String strB = d.b(context);
                    if (strB.length() <= 0) {
                        strB = "https://utoken.umeng.com";
                    }
                    String strA = com.umeng.umzid.a.a(strB + "/anti/postZdata", jSONObject2.toString());
                    if (!TextUtils.isEmpty(strA)) {
                        JSONObject jSONObject3 = new JSONObject(strA);
                        if (Boolean.valueOf(jSONObject3.optBoolean("suc")).booleanValue()) {
                            d.f(context, id);
                            d.a(context, strE);
                            d.b(context, strF);
                            strOptString = jSONObject3.optString("aaid");
                            if (!TextUtils.isEmpty(strOptString)) {
                                d.e(context, strOptString);
                            }
                            String strOptString2 = jSONObject3.optString("uabc");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                d.d(context, strOptString2);
                            }
                            String strOptString3 = jSONObject3.optString("resetToken");
                            if (!TextUtils.isEmpty(strOptString3)) {
                                d.c(context, strOptString3);
                            }
                        }
                    }
                    zIDManager.a(context);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return strOptString;
    }

    public static void configureDomain(Context context, String str) {
        SharedPreferences sharedPreferencesA;
        SharedPreferences.Editor editorEdit;
        String strB = d.b(str);
        if (context == null || strB == null || TextUtils.isEmpty(strB) || (sharedPreferencesA = com.umeng.umzid.a.a(context)) == null || (editorEdit = sharedPreferencesA.edit()) == null) {
            return;
        }
        editorEdit.putString("inputDomain", strB).commit();
    }

    public static synchronized ZIDManager getInstance() {
        if (d == null) {
            d = new ZIDManager();
        }
        return d;
    }

    public static String getSDKVersion() {
        return "1.8.7.2";
    }

    public final void a(Context context) {
        Object objInvoke;
        Method declaredMethod;
        try {
            Method declaredMethod2 = d34.class.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(d34.class, new Object[0])) == null || (declaredMethod = d34.class.getDeclaredMethod("init", Context.class)) == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(objInvoke, context);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(android.content.Context r14) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.b(android.content.Context):java.lang.String");
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String strD = d.d(applicationContext);
        if (!TextUtils.isEmpty(strD)) {
            return strD;
        }
        com.umeng.umzid.c.a(new c(applicationContext));
        return "";
    }

    public synchronized void init(Context context, String str, IZIDCompletionCallback iZIDCompletionCallback) {
        SharedPreferences sharedPreferencesA;
        SharedPreferences.Editor editorEdit;
        boolean zH = d.h(context);
        this.f18947c = zH;
        if (zH) {
            if (context == null) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure(ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN, "传入参数Context为null");
                }
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1003", "传入参数appkey为空");
                }
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && str != null && !TextUtils.isEmpty(str) && (sharedPreferencesA = com.umeng.umzid.a.a(applicationContext)) != null && (editorEdit = sharedPreferencesA.edit()) != null) {
                editorEdit.putString("appkey", str).commit();
            }
            String strD = d.d(applicationContext);
            if (strD == null || TextUtils.isEmpty(strD)) {
                com.umeng.umzid.c.a(new a(applicationContext, iZIDCompletionCallback));
            } else {
                com.umeng.umzid.c.a(new b(applicationContext));
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onSuccess(strD);
                }
            }
            SharedPreferences sharedPreferencesA2 = com.umeng.umzid.a.a(context);
            if (TextUtils.isEmpty(sharedPreferencesA2 != null ? sharedPreferencesA2.getString("uuid", "") : "")) {
                String string = "";
                SharedPreferences sharedPreferencesA3 = com.umeng.umzid.a.a(context);
                try {
                    string = UUID.randomUUID().toString();
                } catch (Throwable unused) {
                }
                if (sharedPreferencesA3 != null) {
                    sharedPreferencesA3.edit().putString("uuid", string).commit();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject a(android.content.Context r11, org.json.JSONObject r12) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.a(android.content.Context, org.json.JSONObject):org.json.JSONObject");
    }
}
