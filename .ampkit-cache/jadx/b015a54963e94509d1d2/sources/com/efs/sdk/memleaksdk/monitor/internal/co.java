package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ap;
import com.efs.sdk.memleaksdk.monitor.internal.av;
import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.bk;
import com.efs.sdk.memleaksdk.monitor.internal.bp;
import com.efs.sdk.memleaksdk.monitor.internal.bx;
import com.efs.sdk.memleaksdk.monitor.internal.cb;
import com.efs.sdk.memleaksdk.monitor.internal.cq;
import defpackage.b00;
import defpackage.c31;
import defpackage.e31;
import defpackage.k14;
import defpackage.pn1;
import defpackage.t43;
import defpackage.z33;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, bw>> f8728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Map<String, bw>> f8729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, bw> f8730c;
    private final Map<String, bw> d;
    private final int e;
    private Map<Long, Short> f;
    private final au g;
    private final bp h;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f8731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f8732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f8733c;

        public a(long j, long j2, String str) {
            pn1.f(str, "fieldName");
            this.f8731a = j;
            this.f8732b = j2;
            this.f8733c = str;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<cq> f8734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final cg f8735b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends cq> list, cg cgVar) {
            pn1.f(list, "pathsToLeakingObjects");
            this.f8734a = list;
            this.f8735b = cgVar;
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Deque<cq> f8736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Deque<cq> f8737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final dd f8738c;
        final dd d;
        final d e;
        boolean f;
        final dd g;
        final int h;
        final boolean i;
        final long j;

        public c(dd ddVar, int i, boolean z, long j, int i2) {
            pn1.f(ddVar, "leakingObjectIds");
            this.g = ddVar;
            this.h = i;
            this.i = z;
            this.j = j;
            this.f8736a = new ArrayDeque();
            this.f8737b = new ArrayDeque();
            this.f8738c = new dd(0, 1);
            this.d = new dd(0, 1);
            this.e = z ? new d.a(i2) : new d.b(i2);
        }

        public final boolean a() {
            return (this.f8736a.isEmpty() ^ true) || (this.f8737b.isEmpty() ^ true);
        }
    }

    public static abstract class d {

        public static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final cg f8739a;

            public a(int i) {
                super((byte) 0);
                this.f8739a = new cg(i);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.co.d
            public boolean a(long j, long j2) {
                return this.f8739a.a(j, j2);
            }
        }

        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final dd f8740a;

            public b(int i) {
                super((byte) 0);
                this.f8740a = new dd(i);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.co.d
            public boolean a(long j, long j2) {
                return !this.f8740a.a(j);
            }
        }

        private d() {
        }

        public /* synthetic */ d(byte b2) {
            this();
        }

        public abstract boolean a(long j, long j2);
    }

    static final class e extends Lambda implements c31<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ av.c f8741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ co f8742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f8743c;
        final /* synthetic */ Map d;
        final /* synthetic */ Map e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(av.c cVar, co coVar, c cVar2, Map map, Map map2) {
            super(0);
            this.f8741a = cVar;
            this.f8742b = coVar;
            this.f8743c = cVar2;
            this.d = map;
            this.e = map2;
        }

        @Override // defpackage.c31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String strG;
            aw awVar;
            at atVarB = this.f8741a.b(t43.b(Thread.class), "name");
            if (atVarB == null || (awVar = atVarB.f8516c) == null || (strG = awVar.g()) == null) {
                strG = "";
            }
            this.e.put(this.f8741a, strG);
            return strG;
        }
    }

    static final class f<T> implements Comparator<Pair<? extends av, ? extends ap>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e31 f8744a;

        f(e31 e31Var) {
            this.f8744a = e31Var;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(Pair<? extends av, ? extends ap> pair, Pair<? extends av, ? extends ap> pair2) {
            av avVarComponent1 = pair.component1();
            ap apVarComponent2 = pair.component2();
            av avVarComponent12 = pair2.component1();
            String name = pair2.component2().getClass().getName();
            String name2 = apVarComponent2.getClass().getName();
            pn1.e(name2, "root1::class.java.name");
            int iCompareTo = name.compareTo(name2);
            return iCompareTo != 0 ? iCompareTo : ((String) this.f8744a.invoke(avVarComponent1)).compareTo((String) this.f8744a.invoke(avVarComponent12));
        }
    }

    static final class g extends Lambda implements e31<av, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f8745a = new g();

        g() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(av avVar) {
            pn1.f(avVar, "graphObject");
            if (avVar instanceof av.b) {
                return ((av.b) avVar).f();
            }
            if (avVar instanceof av.c) {
                return ((av.c) avVar).h();
            }
            if (avVar instanceof av.d) {
                return ((av.d) avVar).f();
            }
            if (avVar instanceof av.e) {
                return ((av.e) avVar).g();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final class h<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return b00.a(((a) t).f8733c, ((a) t2).f8733c);
        }
    }

    public co(au auVar, bp bpVar, List<? extends bw> list) {
        pn1.f(auVar, "graph");
        pn1.f(bpVar, "listener");
        pn1.f(list, "referenceMatchers");
        this.g = auVar;
        this.h = bpVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList<bw> arrayList = new ArrayList();
        for (Object obj : list) {
            bw bwVar = (bw) obj;
            if ((bwVar instanceof be) || ((bwVar instanceof bn) && ((bn) bwVar).f8634b.invoke(this.g).booleanValue())) {
                arrayList.add(obj);
            }
        }
        for (bw bwVar2 : arrayList) {
            bx bxVarA = bwVar2.a();
            if (bxVarA instanceof bx.c) {
                linkedHashMap3.put(((bx.c) bxVarA).f8659b, bwVar2);
            } else if (bxVarA instanceof bx.e) {
                bx.e eVar = (bx.e) bxVarA;
                Map linkedHashMap5 = (Map) linkedHashMap2.get(eVar.f8662b);
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap2.put(eVar.f8662b, linkedHashMap5);
                }
                linkedHashMap5.put(eVar.f8663c, bwVar2);
            } else if (bxVarA instanceof bx.b) {
                bx.b bVar = (bx.b) bxVarA;
                Map linkedHashMap6 = (Map) linkedHashMap.get(bVar.f8656b);
                if (linkedHashMap6 == null) {
                    linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap.put(bVar.f8656b, linkedHashMap6);
                }
                linkedHashMap6.put(bVar.f8657c, bwVar2);
            } else if (bxVarA instanceof bx.d) {
                linkedHashMap4.put(((bx.d) bxVarA).f8661b, bwVar2);
            }
        }
        this.f8728a = linkedHashMap;
        this.f8729b = linkedHashMap2;
        this.f8730c = linkedHashMap3;
        this.d = linkedHashMap4;
        this.e = 1024;
        this.f = new LinkedHashMap();
    }

    private final cq b(c cVar) {
        if (!cVar.f && !cVar.f8736a.isEmpty()) {
            cq cqVarPoll = cVar.f8736a.poll();
            cVar.f8738c.c(cqVarPoll.a());
            pn1.e(cqVarPoll, "removedNode");
            return cqVarPoll;
        }
        cVar.f = true;
        cq cqVarPoll2 = cVar.f8737b.poll();
        cVar.d.c(cqVarPoll2.a());
        pn1.e(cqVarPoll2, "removedNode");
        return cqVarPoll2;
    }

    private final void c(c cVar) {
        bw bwVar;
        List<Pair<av, ap>> listA = a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            av avVar = (av) pair.component1();
            ap apVar = (ap) pair.component2();
            if (apVar instanceof ap.m) {
                Integer numValueOf = Integer.valueOf(((ap.m) apVar).f8482a);
                av.c cVarE = avVar.e();
                pn1.c(cVarE);
                linkedHashMap2.put(numValueOf, k14.a(cVarE, apVar));
                a(cVar, new cq.c.b(apVar.a(), apVar));
            } else if (apVar instanceof ap.d) {
                Pair pair2 = (Pair) linkedHashMap2.get(Integer.valueOf(((ap.d) apVar).f8464a));
                if (pair2 == null) {
                    a(cVar, new cq.c.b(apVar.a(), apVar));
                } else {
                    av.c cVar2 = (av.c) pair2.component1();
                    ap.m mVar = (ap.m) pair2.component2();
                    String strInvoke = (String) linkedHashMap.get(cVar2);
                    if (strInvoke == null) {
                        strInvoke = new e(cVar2, this, cVar, linkedHashMap2, linkedHashMap).invoke();
                    }
                    bw bwVar2 = this.f8730c.get(strInvoke);
                    if (!(bwVar2 instanceof be)) {
                        cq.c.b bVar = new cq.c.b(mVar.a(), apVar);
                        bk.b bVar2 = bk.b.LOCAL;
                        a(cVar, bwVar2 instanceof bn ? new cq.a.C0400a(apVar.a(), bVar, bVar2, "", (bn) bwVar2, 0L, 32) : new cq.a.b(apVar.a(), bVar, bVar2, "", 0L, 16));
                    }
                }
            } else if (apVar instanceof ap.e) {
                if (avVar instanceof av.b) {
                    bwVar = this.d.get(((av.b) avVar).f());
                } else if (avVar instanceof av.c) {
                    bwVar = this.d.get(((av.c) avVar).h());
                } else if (avVar instanceof av.d) {
                    bwVar = this.d.get(((av.d) avVar).f());
                } else {
                    if (!(avVar instanceof av.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bwVar = this.d.get(((av.e) avVar).g());
                }
                if (!(bwVar instanceof be)) {
                    if (bwVar instanceof bn) {
                        a(cVar, new cq.c.a(apVar.a(), apVar, (bn) bwVar));
                    } else {
                        a(cVar, new cq.c.b(apVar.a(), apVar));
                    }
                }
            } else {
                a(cVar, new cq.c.b(apVar.a(), apVar));
            }
        }
    }

    public final b a(Set<Long> set, boolean z) {
        pn1.f(set, "leakingObjectIds");
        this.h.a(bp.b.FINDING_PATHS_TO_RETAINED_OBJECTS);
        av.b bVarA = this.g.a("java.lang.Object");
        return a(new c(a(set), a(bVarA, this.g), z, bVarA != null ? bVarA.a() : -1L, z33.b(this.g.c() / 2, 4)));
    }

    private final int a(av.b bVar, au auVar) {
        if (bVar == null) {
            return 0;
        }
        int i = bVar.i();
        int iA = auVar.a() + br.INT.j;
        if (i == iA) {
            return iA;
        }
        return 0;
    }

    private final dd a(Set<Long> set) {
        dd ddVar = new dd(0, 1);
        ddVar.a(set.size());
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            ddVar.a(((Number) it.next()).longValue());
        }
        return ddVar;
    }

    private final b a(c cVar) {
        c(cVar);
        ArrayList arrayList = new ArrayList();
        while (cVar.a()) {
            cq cqVarB = b(cVar);
            if (cVar.g.b(cqVarB.a())) {
                arrayList.add(cqVarB);
                if (arrayList.size() == cVar.g.a()) {
                    if (!cVar.i) {
                        break;
                    }
                    this.h.a(bp.b.FINDING_DOMINATORS);
                }
            }
            av avVarA = this.g.a(cqVarB.a());
            if (avVarA instanceof av.b) {
                a(cVar, (av.b) avVarA, cqVarB);
            } else if (avVarA instanceof av.c) {
                a(cVar, (av.c) avVarA, cqVarB);
            } else if (avVarA instanceof av.d) {
                a(cVar, (av.d) avVarA, cqVarB);
            }
        }
        d dVar = cVar.e;
        return new b(arrayList, dVar instanceof d.a ? ((d.a) dVar).f8739a : null);
    }

    private final List<Pair<av, ap>> a() {
        g gVar = g.f8745a;
        List<ap> listD = this.g.d();
        ArrayList<ap> arrayList = new ArrayList();
        for (Object obj : listD) {
            if (this.g.c(((ap) obj).a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(arrayList, 10));
        for (ap apVar : arrayList) {
            arrayList2.add(k14.a(this.g.a(apVar.a()), apVar));
        }
        return CollectionsKt___CollectionsKt.f0(arrayList2, new f(gVar));
    }

    private final void a(c cVar, av.b bVar, cq cqVar) {
        cq c0400a;
        Map<String, bw> mapH = this.f8729b.get(bVar.f());
        if (mapH == null) {
            mapH = b0.h();
        }
        for (at atVar : bVar.p()) {
            if (atVar.f8516c.e()) {
                String str = atVar.f8515b;
                if (!pn1.a(str, "$staticOverhead") && !pn1.a(str, "$classOverhead")) {
                    cb cbVar = atVar.f8516c.f8533a;
                    if (cbVar != null) {
                        long j = ((cb.i) cbVar).f8683b;
                        bw bwVar = mapH.get(str);
                        if (bwVar == null) {
                            c0400a = new cq.a.b(j, cqVar, bk.b.STATIC_FIELD, str, 0L, 16);
                        } else if (bwVar instanceof bn) {
                            c0400a = new cq.a.C0400a(j, cqVar, bk.b.STATIC_FIELD, str, (bn) bwVar, 0L, 32);
                        } else {
                            if (!(bwVar instanceof be)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c0400a = null;
                        }
                        if (c0400a != null) {
                            a(cVar, c0400a);
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.ValueHolder.ReferenceHolder");
                    }
                }
            }
        }
    }

    private final void a(c cVar, av.c cVar2, cq cqVar) {
        cq c0400a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<av.b> it = cVar2.i().k().iterator();
        while (it.hasNext()) {
            Map<String, bw> map = this.f8728a.get(it.next().f());
            if (map != null) {
                for (Map.Entry<String, bw> entry : map.entrySet()) {
                    String key = entry.getKey();
                    bw value = entry.getValue();
                    if (!linkedHashMap.containsKey(key)) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        List<a> listA = a(cVar2, a(cVar2.i(), cVar.j));
        if (listA.size() > 1) {
            kotlin.collections.s.v(listA, new h());
        }
        for (a aVar : listA) {
            bw bwVar = (bw) linkedHashMap.get(aVar.f8733c);
            if (bwVar == null) {
                c0400a = new cq.a.b(aVar.f8732b, cqVar, bk.b.INSTANCE_FIELD, aVar.f8733c, aVar.f8731a);
            } else if (bwVar instanceof bn) {
                c0400a = new cq.a.C0400a(aVar.f8732b, cqVar, bk.b.INSTANCE_FIELD, aVar.f8733c, (bn) bwVar, aVar.f8731a);
            } else {
                if (!(bwVar instanceof be)) {
                    throw new NoWhenBranchMatchedException();
                }
                c0400a = null;
            }
            if (c0400a != null) {
                a(cVar, c0400a);
            }
        }
    }

    private final List<a> a(av.c cVar, List<av.b> list) {
        au auVarG = cVar.g();
        ArrayList arrayList = new ArrayList();
        ch chVar = null;
        int iA = 0;
        for (av.b bVar : list) {
            for (ba.a.AbstractC0394a.C0395a.C0396a c0396a : bVar.o()) {
                if (c0396a.f8559b != 2) {
                    iA += a(auVarG, c0396a);
                } else {
                    if (chVar == null) {
                        chVar = new ch(cVar.b(), auVarG.a());
                    }
                    chVar.a(iA);
                    long jA = chVar.a();
                    if (jA != 0) {
                        arrayList.add(new a(bVar.a(), jA, bVar.a(c0396a)));
                    }
                    iA = 0;
                }
            }
        }
        return arrayList;
    }

    private final List<av.b> a(av.b bVar, long j) {
        ArrayList arrayList = new ArrayList();
        while (bVar != null && bVar.a() != j) {
            arrayList.add(bVar);
            bVar = bVar.j();
        }
        return arrayList;
    }

    private final void a(c cVar, av.d dVar, cq cqVar) {
        long[] jArr = dVar.b().f8566a;
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            if (j != 0 && this.g.c(j)) {
                arrayList.add(Long.valueOf(j));
            }
        }
        for (Object obj : arrayList) {
            int i3 = i + 1;
            if (i < 0) {
                kotlin.collections.o.r();
            }
            a(cVar, new cq.a.b(((Number) obj).longValue(), cqVar, bk.b.ARRAY_ENTRY, String.valueOf(i), 0L, 16));
            i = i3;
        }
    }

    private final boolean a(av.c cVar) {
        if (kotlin.text.p.z(cVar.h(), "java.util", false, 2, null) || kotlin.text.p.z(cVar.h(), "android.util", false, 2, null) || kotlin.text.p.z(cVar.h(), "java.lang.String", false, 2, null)) {
            return false;
        }
        Short sh = this.f.get(Long.valueOf(cVar.j()));
        if (sh == null) {
            sh = (short) 0;
        }
        if (sh.shortValue() < this.e) {
            this.f.put(Long.valueOf(cVar.j()), Short.valueOf((short) (sh.shortValue() + 1)));
        }
        return sh.shortValue() >= this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(c cVar, cq cqVar) {
        boolean z;
        boolean z2;
        if (cqVar.a() == 0) {
            return;
        }
        boolean z3 = false;
        if (cVar.f || (cqVar instanceof cq.b) || ((cqVar instanceof cq.c) && (((cq.c) cqVar).b() instanceof ap.m))) {
            z = true;
        } else {
            if (cqVar instanceof cq.a.b) {
                cq.a.b bVar = (cq.a.b) cqVar;
                if (!(bVar.b() instanceof cq.c) || !(((cq.c) bVar.b()).b() instanceof ap.d)) {
                }
            }
            z = false;
        }
        boolean zA = cVar.e.a(cqVar.a(), cqVar instanceof cq.c ? 0L : ((cq.a) cqVar).b().a());
        if (zA && (z || cVar.f8738c.b(cqVar.a()) || !cVar.d.b(cqVar.a()))) {
            return;
        }
        if (zA) {
            cVar.f8736a.add(cqVar);
            cVar.f8738c.a(cqVar.a());
            for (cq cqVar2 : cVar.f8737b) {
                if (cqVar2.a() == cqVar.a()) {
                    cVar.f8737b.remove(cqVar2);
                    cVar.d.c(cqVar.a());
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (!cVar.g.b(cqVar.a())) {
            av avVarA = this.g.a(cqVar.a());
            if (!(avVarA instanceof av.b)) {
                if (avVarA instanceof av.c) {
                    av.c cVar2 = (av.c) avVarA;
                    if (!cVar2.f() && !pn1.a(cVar2.h(), "java.lang.String") && cVar2.i().g() > cVar.h) {
                        Iterator<av.b> it = cVar2.i().k().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = true;
                                break;
                            }
                            av.b next = it.next();
                            if (!(next.a() == cVar.j || !next.h())) {
                                z2 = false;
                                break;
                            }
                        }
                        if (z2 || a(cVar2)) {
                            z3 = true;
                        }
                    }
                } else {
                    if (avVarA instanceof av.d) {
                        if (cp.a((av.d) avVarA)) {
                        }
                    } else if (!(avVarA instanceof av.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z3 = true;
                }
            }
            if (z3) {
                return;
            }
        }
        if (z) {
            cVar.f8737b.add(cqVar);
            cVar.d.a(cqVar.a());
        } else {
            cVar.f8736a.add(cqVar);
            cVar.f8738c.a(cqVar.a());
        }
    }

    private final int a(au auVar, ba.a.AbstractC0394a.C0395a.C0396a c0396a) {
        int i = c0396a.f8559b;
        if (i == 2) {
            return auVar.a();
        }
        if (i != br.BOOLEAN.i) {
            if (i == br.CHAR.i) {
                return 2;
            }
            if (i != br.FLOAT.i) {
                if (i != br.DOUBLE.i) {
                    if (i != br.BYTE.i) {
                        if (i == br.SHORT.i) {
                            return 2;
                        }
                        if (i != br.INT.i) {
                            if (i != br.LONG.i) {
                                throw new IllegalStateException("Unknown type " + c0396a.f8559b);
                            }
                        }
                    }
                }
                return 8;
            }
            return 4;
        }
        return 1;
    }
}
