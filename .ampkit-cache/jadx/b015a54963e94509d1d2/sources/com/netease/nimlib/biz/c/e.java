package com.netease.nimlib.biz.c;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.netease.nimlib.biz.c.f;
import com.netease.nimlib.biz.c.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<Class<? extends com.netease.nimlib.biz.e.a>> f14406a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SparseIntArray f14407b = new SparseIntArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseArray<a> f14408c = new SparseArray<>();

    protected e() {
        a();
    }

    protected static int a(byte b2, byte b3) {
        return (b2 << 16) | b3;
    }

    public static e a(boolean z) {
        return z ? f.a.f14410a : g.a.f14412a;
    }

    protected static int e(com.netease.nimlib.push.packet.a aVar) {
        return a(aVar.j(), aVar.k());
    }

    private Class<? extends com.netease.nimlib.biz.e.a> f(com.netease.nimlib.push.packet.a aVar) {
        SparseArray<Class<? extends com.netease.nimlib.biz.e.a>> sparseArray;
        if (aVar == null || (sparseArray = this.f14406a) == null) {
            return null;
        }
        return sparseArray.get(e(aVar));
    }

    protected abstract void a();

    Integer b(com.netease.nimlib.push.packet.a aVar) {
        SparseIntArray sparseIntArray;
        if (aVar == null || (sparseIntArray = this.f14407b) == null) {
            return null;
        }
        return Integer.valueOf(sparseIntArray.get(e(aVar)));
    }

    public a c(com.netease.nimlib.push.packet.a aVar) {
        SparseArray<a> sparseArray;
        if (aVar == null || (sparseArray = this.f14408c) == null) {
            return null;
        }
        return sparseArray.get(e(aVar));
    }

    com.netease.nimlib.biz.e.a d(com.netease.nimlib.push.packet.a aVar) {
        Class<? extends com.netease.nimlib.biz.e.a> clsF = f(aVar);
        if (clsF == null) {
            return null;
        }
        try {
            return clsF.newInstance();
        } catch (IllegalAccessException e) {
            com.netease.nimlib.log.c.b.a.d("ResponseFactory", "newResponse is error", e);
            return null;
        } catch (InstantiationException e2) {
            com.netease.nimlib.log.c.b.a.d("ResponseFactory", "newResponse is error", e2);
            return null;
        }
    }

    protected void a(Class<? extends com.netease.nimlib.biz.e.a> cls, a aVar) {
        com.netease.nimlib.biz.e.b bVar = (com.netease.nimlib.biz.e.b) cls.getAnnotation(com.netease.nimlib.biz.e.b.class);
        if (bVar == null) {
            return;
        }
        for (byte b2 : bVar.a()) {
            String[] strArrB = bVar.b();
            if (strArrB.length != 0) {
                for (String str : strArrB) {
                    String[] strArrSplit = str.split("#");
                    if (strArrSplit.length != 0) {
                        int iA = a(b2, Byte.parseByte(strArrSplit[0]));
                        if (strArrSplit.length >= 2) {
                            this.f14407b.append(iA, Integer.parseInt(strArrSplit[1]));
                        }
                        this.f14406a.append(iA, cls);
                        if (aVar != null) {
                            this.f14408c.append(iA, aVar);
                        }
                    }
                }
            }
        }
    }

    public boolean a(com.netease.nimlib.push.packet.a aVar) {
        return aVar != null && this.f14406a.indexOfKey(e(aVar)) >= 0;
    }
}
