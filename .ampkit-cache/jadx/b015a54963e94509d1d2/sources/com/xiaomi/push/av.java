package com.xiaomi.push;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class av implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19286a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Class<?> f277a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f278a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f279a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Method f19287b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Method f19288c = null;
    private Method d = null;

    public av(Context context) {
        this.f19286a = context;
        a(context);
    }

    private String a(Context context, Method method) {
        Object obj = this.f278a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui invoke error", e);
            return null;
        }
    }

    private void a(Context context) {
        try {
            Class<?> clsA = t.a(context, "com.android.id.impl.IdProviderImpl");
            this.f277a = clsA;
            this.f278a = clsA.newInstance();
            this.f279a = this.f277a.getMethod("getUDID", Context.class);
            this.f19287b = this.f277a.getMethod("getOAID", Context.class);
            this.f19288c = this.f277a.getMethod("getVAID", Context.class);
            this.d = this.f277a.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui load class error", e);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m231a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public String mo227a() {
        return null;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: a */
    public boolean mo228a() {
        return (this.f277a == null || this.f278a == null) ? false : true;
    }

    @Override // com.xiaomi.push.ar
    /* JADX INFO: renamed from: b */
    public String mo229b() {
        return a(this.f19286a, this.f19287b);
    }

    @Override // com.xiaomi.push.ar
    public String c() {
        return a(this.f19286a, this.f19288c);
    }

    @Override // com.xiaomi.push.ar
    public String d() {
        return a(this.f19286a, this.d);
    }
}
