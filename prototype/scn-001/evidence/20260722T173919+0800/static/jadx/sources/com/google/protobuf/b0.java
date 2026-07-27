package com.google.protobuf;

import com.google.protobuf.x;
import defpackage.du1;
import defpackage.s34;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b0 f11687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f11688b;

    private static final class b extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?> f11689c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j) {
            return (List) f1.E(obj, j);
        }

        private static <L> List<L> g(Object obj, long j, int i) {
            Object obj2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                List<L> a0Var = listF instanceof du1 ? new a0(i) : ((listF instanceof s0) && (listF instanceof x.j)) ? ((x.j) listF).b2(i) : new ArrayList<>(i);
                f1.T(obj, j, a0Var);
                return a0Var;
            }
            if (f11689c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                f1.T(obj, j, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listF instanceof s34)) {
                    if (!(listF instanceof s0) || !(listF instanceof x.j)) {
                        return listF;
                    }
                    x.j jVar = (x.j) listF;
                    if (jVar.F()) {
                        return listF;
                    }
                    x.j jVarB2 = jVar.b2(listF.size() + i);
                    f1.T(obj, j, jVarB2);
                    return jVarB2;
                }
                a0 a0Var2 = new a0(listF.size() + i);
                a0Var2.addAll((s34) listF);
                f1.T(obj, j, a0Var2);
                obj2 = a0Var2;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.protobuf.b0
        void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) f1.E(obj, j);
            if (list instanceof du1) {
                objUnmodifiableList = ((du1) list).J();
            } else {
                if (f11689c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof s0) && (list instanceof x.j)) {
                    x.j jVar = (x.j) list;
                    if (jVar.F()) {
                        jVar.q();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            f1.T(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.b0
        <E> void d(Object obj, Object obj2, long j) {
            List listF = f(obj2, j);
            List listG = g(obj, j, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            f1.T(obj, j, listF);
        }

        @Override // com.google.protobuf.b0
        <L> List<L> e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    private static final class c extends b0 {
        private c() {
            super();
        }

        static <E> x.j<E> f(Object obj, long j) {
            return (x.j) f1.E(obj, j);
        }

        @Override // com.google.protobuf.b0
        void c(Object obj, long j) {
            f(obj, j).q();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.protobuf.x$j, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.protobuf.b0
        <E> void d(Object obj, Object obj2, long j) {
            x.j jVarF = f(obj, j);
            ?? F = f(obj2, j);
            int size = jVarF.size();
            int size2 = F.size();
            ?? r0 = jVarF;
            r0 = jVarF;
            if (size > 0 && size2 > 0) {
                boolean zF = jVarF.F();
                ?? B2 = jVarF;
                if (!zF) {
                    B2 = jVarF.b2(size2 + size);
                }
                B2.addAll(F);
                r0 = B2;
            }
            if (size > 0) {
                F = r0;
            }
            f1.T(obj, j, F);
        }

        @Override // com.google.protobuf.b0
        <L> List<L> e(Object obj, long j) {
            x.j jVarF = f(obj, j);
            if (jVarF.F()) {
                return jVarF;
            }
            int size = jVarF.size();
            x.j jVarB2 = jVarF.b2(size == 0 ? 10 : size * 2);
            f1.T(obj, j, jVarB2);
            return jVarB2;
        }
    }

    static {
        f11687a = new b();
        f11688b = new c();
    }

    private b0() {
    }

    static b0 a() {
        return f11687a;
    }

    static b0 b() {
        return f11688b;
    }

    abstract void c(Object obj, long j);

    abstract <L> void d(Object obj, Object obj2, long j);

    abstract <L> List<L> e(Object obj, long j);
}
