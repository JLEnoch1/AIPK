package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.da;
import defpackage.e31;
import defpackage.k14;
import defpackage.pn1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final da f8692a;

    public static final class a implements da.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f8694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e31 f8695c;

        a(Map map, e31 e31Var) {
            this.f8694b = map;
            this.f8695c = e31Var;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.da.a
        public void a(long j, long j2) {
            int iIntValue;
            Pair pair = (Pair) this.f8694b.get(Long.valueOf(j));
            if (pair != null) {
                int iIntValue2 = ((Number) pair.component1()).intValue();
                int iIntValue3 = ((Number) pair.component2()).intValue();
                iIntValue = ((Number) this.f8695c.invoke(Long.valueOf(j))).intValue();
                this.f8694b.put(Long.valueOf(j), k14.a(Integer.valueOf(iIntValue2 + iIntValue), Integer.valueOf(iIntValue3 + 1)));
            } else {
                iIntValue = -1;
            }
            if (j2 != 0) {
                List listN = kotlin.collections.o.n(Long.valueOf(j));
                while (j2 != 0) {
                    if (this.f8694b.containsKey(Long.valueOf(j2))) {
                        Iterator it = listN.iterator();
                        while (it.hasNext()) {
                            cg.this.f8692a.a(((Number) it.next()).longValue(), j2);
                        }
                        if (iIntValue == -1) {
                            iIntValue = ((Number) this.f8695c.invoke(Long.valueOf(j))).intValue();
                        }
                        Pair pair2 = (Pair) b0.i(this.f8694b, Long.valueOf(j2));
                        this.f8694b.put(Long.valueOf(j2), k14.a(Integer.valueOf(((Number) pair2.component1()).intValue() + iIntValue), Integer.valueOf(((Number) pair2.component2()).intValue() + 1)));
                        listN.clear();
                    } else {
                        listN.add(Long.valueOf(j2));
                    }
                    j2 = cg.this.f8692a.b(j2);
                }
                Iterator it2 = listN.iterator();
                while (it2.hasNext()) {
                    cg.this.f8692a.a(((Number) it2.next()).longValue(), 0L);
                }
            }
        }
    }

    public cg() {
        this(0, 1);
    }

    public cg(int i) {
        this.f8692a = new da(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(long j, long j2) {
        int iA = this.f8692a.a(j);
        boolean z = iA != -1;
        if (z) {
            long j3 = 0;
            if (j2 == 0) {
                this.f8692a.a(j, j2);
            } else {
                long j4 = this.f8692a.f8782b[iA];
                if (j4 != 0) {
                    dd ddVar = new dd(0, 1);
                    long j5 = j4;
                    while (j5 != j3) {
                        ddVar.a(j5);
                        int iA2 = this.f8692a.a(j5);
                        if (iA2 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + j5 + " when going through the dominator chain for " + j4 + ": " + ddVar);
                        }
                        j5 = this.f8692a.f8782b[iA2];
                        j3 = 0;
                    }
                    long j6 = j2;
                    while (j6 != j3 && !ddVar.b(j6)) {
                        int iA3 = this.f8692a.a(j6);
                        if (iA3 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + j6 + " when going through the dominator chain for " + j2);
                        }
                        j6 = this.f8692a.f8782b[iA3];
                    }
                    this.f8692a.a(j, j6);
                }
            }
        }
        return z;
    }

    public /* synthetic */ cg(int i, int i2) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    public final Map<Long, Pair<Integer, Integer>> a(Set<Long> set, e31<? super Long, Integer> e31Var) {
        pn1.f(set, "retainedObjectIds");
        pn1.f(e31Var, "computeSize");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Long.valueOf(((Number) it.next()).longValue()), k14.a(0, 0));
        }
        this.f8692a.a(new a(linkedHashMap, e31Var));
        this.f8692a.c();
        return linkedHashMap;
    }
}
