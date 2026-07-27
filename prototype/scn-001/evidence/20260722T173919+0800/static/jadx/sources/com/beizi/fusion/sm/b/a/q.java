package com.beizi.fusion.sm.b.a;

import android.annotation.SuppressLint;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
class q implements com.beizi.fusion.sm.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f7331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f7332c;

    @SuppressLint({"PrivateApi"})
    public q(Context context) {
        this.f7330a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f7331b = cls;
            this.f7332c = cls.newInstance();
        } catch (Exception e) {
            com.beizi.fusion.sm.b.e.a(e);
        }
    }

    private String b() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return (String) this.f7331b.getMethod("getOAID", Context.class).invoke(this.f7332c, this.f7330a);
    }

    @Override // com.beizi.fusion.sm.b.c
    public boolean a() {
        return this.f7332c != null;
    }

    @Override // com.beizi.fusion.sm.b.c
    public void a(com.beizi.fusion.sm.b.b bVar) {
        if (this.f7330a == null || bVar == null) {
            return;
        }
        if (this.f7331b == null || this.f7332c == null) {
            bVar.a(new com.beizi.fusion.sm.b.d("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strB = b();
            if (strB == null || strB.length() == 0) {
                throw new com.beizi.fusion.sm.b.d("OAID query failed");
            }
            com.beizi.fusion.sm.b.e.a("OAID query success: " + strB);
            bVar.a(strB);
        } catch (Exception e) {
            com.beizi.fusion.sm.b.e.a(e);
            bVar.a(e);
        }
    }
}
