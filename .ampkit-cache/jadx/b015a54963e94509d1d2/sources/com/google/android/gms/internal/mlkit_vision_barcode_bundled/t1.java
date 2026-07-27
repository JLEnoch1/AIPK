package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class t1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t1 f10854c = new t1();
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f10856b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b2 f10855a = new j1();

    private t1() {
    }

    public static t1 a() {
        return f10854c;
    }

    public final a2 b(Class cls) {
        z0.c(cls, "messageType");
        a2 a2VarA = (a2) this.f10856b.get(cls);
        if (a2VarA == null) {
            a2VarA = this.f10855a.a(cls);
            z0.c(cls, "messageType");
            a2 a2Var = (a2) this.f10856b.putIfAbsent(cls, a2VarA);
            if (a2Var != null) {
                return a2Var;
            }
        }
        return a2VarA;
    }
}
