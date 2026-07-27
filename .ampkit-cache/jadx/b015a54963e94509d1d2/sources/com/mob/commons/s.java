package com.mob.commons;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f13500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Object> f13501b;

    private s() {
        HashMap<String, Object> mapC = c();
        this.f13501b = mapC;
        if (mapC == null) {
            this.f13501b = new HashMap<>();
        }
        ArrayList<MobProduct> arrayListB = aa.b();
        if (arrayListB == null || arrayListB.isEmpty()) {
            return;
        }
        for (MobProduct mobProduct : arrayListB) {
            if (!this.f13501b.containsKey(mobProduct.getProductTag())) {
                this.f13501b.put(mobProduct.getProductTag(), 0);
            }
        }
    }

    public static s a() {
        if (f13500a == null) {
            synchronized (s.class) {
                if (f13500a == null) {
                    f13500a = new s();
                }
            }
        }
        return f13500a;
    }

    private HashMap<String, Object> c() {
        try {
            return ab.a().g();
        } catch (Throwable unused) {
            return null;
        }
    }

    public HashMap<String, Object> b() {
        return this.f13501b;
    }

    public void a(MobProduct mobProduct, int i) {
        if (mobProduct != null) {
            this.f13501b.put(mobProduct.getProductTag(), Integer.valueOf(i));
            a(this.f13501b);
        }
    }

    private void a(HashMap<String, Object> map) {
        try {
            ab.a().b(map);
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        return v.a(str, 99);
    }
}
