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
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(long r18, long r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            com.efs.sdk.memleaksdk.monitor.internal.da r5 = r0.f8692a
            int r5 = r5.a(r1)
            r6 = 1
            r7 = 0
            r8 = -1
            if (r5 == r8) goto L13
            r9 = 1
            goto L14
        L13:
            r9 = 0
        L14:
            if (r9 == 0) goto Lab
            r10 = 0
            int r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r12 != 0) goto L1e
            goto Lab
        L1e:
            com.efs.sdk.memleaksdk.monitor.internal.da r12 = r0.f8692a
            long[] r12 = r12.f8782b
            r13 = r12[r5]
            int r5 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r5 == 0) goto Lb0
            com.efs.sdk.memleaksdk.monitor.internal.dd r5 = new com.efs.sdk.memleaksdk.monitor.internal.dd
            r5.<init>(r7, r6)
            r6 = r13
        L2e:
            java.lang.String r12 = " when going through the dominator chain for "
            java.lang.String r15 = "Did not find dominator for "
            int r16 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r16 == 0) goto L6e
            r5.a(r6)
            com.efs.sdk.memleaksdk.monitor.internal.da r10 = r0.f8692a
            int r10 = r10.a(r6)
            if (r10 == r8) goto L4b
            com.efs.sdk.memleaksdk.monitor.internal.da r6 = r0.f8692a
            long[] r6 = r6.f8782b
            r10 = r6[r10]
            r6 = r10
            r10 = 0
            goto L2e
        L4b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r15)
            r2.append(r6)
            r2.append(r12)
            r2.append(r13)
            java.lang.String r3 = ": "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L6e:
            r6 = r3
        L6f:
            int r13 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r13 == 0) goto La5
            boolean r13 = r5.b(r6)
            if (r13 == 0) goto L7a
            goto La5
        L7a:
            com.efs.sdk.memleaksdk.monitor.internal.da r13 = r0.f8692a
            int r13 = r13.a(r6)
            if (r13 == r8) goto L8a
            com.efs.sdk.memleaksdk.monitor.internal.da r6 = r0.f8692a
            long[] r6 = r6.f8782b
            r13 = r6[r13]
            r6 = r13
            goto L6f
        L8a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r15)
            r2.append(r6)
            r2.append(r12)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        La5:
            com.efs.sdk.memleaksdk.monitor.internal.da r3 = r0.f8692a
            r3.a(r1, r6)
            goto Lb0
        Lab:
            com.efs.sdk.memleaksdk.monitor.internal.da r5 = r0.f8692a
            r5.a(r1, r3)
        Lb0:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.efs.sdk.memleaksdk.monitor.internal.cg.a(long, long):boolean");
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
