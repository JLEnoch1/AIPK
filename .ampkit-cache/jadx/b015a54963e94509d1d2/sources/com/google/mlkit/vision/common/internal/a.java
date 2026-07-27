package com.google.mlkit.vision.common.internal;

import defpackage.g23;
import defpackage.mz2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11632a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    public static class C0471a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f11633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g23 f11634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11635c;

        final int a() {
            return this.f11635c;
        }

        final g23 b() {
            return this.f11634b;
        }

        final Class c() {
            return this.f11633a;
        }
    }

    a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0471a c0471a = (C0471a) it.next();
            Class clsC = c0471a.c();
            if (!this.f11632a.containsKey(clsC) || c0471a.a() >= ((Integer) mz2.k((Integer) map.get(clsC))).intValue()) {
                this.f11632a.put(clsC, c0471a.b());
                map.put(clsC, Integer.valueOf(c0471a.a()));
            }
        }
    }
}
