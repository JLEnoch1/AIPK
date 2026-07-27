package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import com.efs.sdk.memleaksdk.monitor.internal.bg;
import com.efs.sdk.memleaksdk.monitor.internal.bi;
import com.efs.sdk.memleaksdk.monitor.internal.bk;
import com.efs.sdk.memleaksdk.monitor.internal.bp;
import com.efs.sdk.memleaksdk.monitor.internal.by;
import com.efs.sdk.memleaksdk.monitor.internal.co;
import com.efs.sdk.memleaksdk.monitor.internal.cq;
import defpackage.c31;
import defpackage.e31;
import defpackage.k14;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
public final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bp f8489a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final au f8490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<bw> f8491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f8492c;
        final List<Object> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(au auVar, List<? extends bw> list, boolean z, List<? extends Object> list2) {
            pn1.f(auVar, "graph");
            pn1.f(list, "referenceMatchers");
            pn1.f(list2, "objectInspectors");
            this.f8490a = auVar;
            this.f8491b = list;
            this.f8492c = z;
            this.d = list2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final av f8493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final bi.b f8494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f8495c;
        final Set<String> d;

        public b(av avVar, bi.b bVar, String str, Set<String> set) {
            pn1.f(avVar, "heapObject");
            pn1.f(bVar, "leakingStatus");
            pn1.f(str, "leakingStatusReason");
            pn1.f(set, "labels");
            this.f8493a = avVar;
            this.f8494b = bVar;
            this.f8495c = str;
            this.d = set;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<al> f8496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<bm> f8497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<bi> f8498c;

        public c(List<al> list, List<bm> list2, List<bi> list3) {
            pn1.f(list, "applicationLeaks");
            pn1.f(list2, "libraryLeaks");
            pn1.f(list3, "unreachableObjects");
            this.f8496a = list;
            this.f8497b = list2;
            this.f8498c = list3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return pn1.a(this.f8496a, cVar.f8496a) && pn1.a(this.f8497b, cVar.f8497b) && pn1.a(this.f8498c, cVar.f8498c);
        }

        public int hashCode() {
            List<al> list = this.f8496a;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            List<bm> list2 = this.f8497b;
            int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<bi> list3 = this.f8498c;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            return "LeaksAndUnreachableObjects(applicationLeaks=" + this.f8496a + ", libraryLeaks=" + this.f8497b + ", unreachableObjects=" + this.f8498c + ")";
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final cq.c f8499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<cq.a> f8500b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(cq.c cVar, List<? extends cq.a> list) {
            pn1.f(cVar, "root");
            pn1.f(list, "childPath");
            this.f8499a = cVar;
            this.f8500b = list;
        }

        public final List<cq> a() {
            return CollectionsKt___CollectionsKt.a0(kotlin.collections.n.e(this.f8499a), this.f8500b);
        }
    }

    public static abstract class e {

        public static final class a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final cq f8501a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f8502b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, cq cqVar) {
                super((byte) 0);
                pn1.f(cqVar, "pathNode");
                this.f8502b = j;
                this.f8501a = cqVar;
            }
        }

        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Map<Long, e> f8503a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f8504b;

            public b(long j) {
                super((byte) 0);
                this.f8504b = j;
                this.f8503a = new LinkedHashMap();
            }

            public long a() {
                return this.f8504b;
            }

            public String toString() {
                return "ParentNode(objectId=" + a() + ", children=" + this.f8503a + ')';
            }
        }

        private e() {
        }

        public /* synthetic */ e(byte b2) {
            this();
        }
    }

    static final class f extends Lambda implements e31<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f8505a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref$IntRef ref$IntRef) {
            super(1);
            this.f8505a = ref$IntRef;
        }

        public final Integer a(int i) {
            if (i < this.f8505a.element) {
                return Integer.valueOf(i + 1);
            }
            return null;
        }

        @Override // defpackage.e31
        public /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    static final class g extends Lambda implements e31<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f8506a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref$IntRef ref$IntRef) {
            super(1);
            this.f8506a = ref$IntRef;
        }

        public final Integer a(int i) {
            if (i > this.f8506a.element) {
                return Integer.valueOf(i - 1);
            }
            return null;
        }

        @Override // defpackage.e31
        public /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    static final class h extends Lambda implements e31<Long, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f8507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cr f8508b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Map map, cr crVar) {
            super(1);
            this.f8507a = map;
            this.f8508b = crVar;
        }

        public final int a(long j) {
            Integer num = (Integer) this.f8507a.get(Long.valueOf(j));
            return (num != null ? num.intValue() : 0) + this.f8508b.a(j);
        }

        @Override // defpackage.e31
        public /* synthetic */ Integer invoke(Long l) {
            return Integer.valueOf(a(l.longValue()));
        }
    }

    static final class i extends Lambda implements c31<e.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f8509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.b f8510b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(long j, e.b bVar) {
            super(0);
            this.f8509a = j;
            this.f8510b = bVar;
        }

        @Override // defpackage.c31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e.b invoke() {
            e.b bVar = new e.b(this.f8509a);
            this.f8510b.f8503a.put(Long.valueOf(this.f8509a), bVar);
            return bVar;
        }
    }

    public ar(bp bpVar) {
        pn1.f(bpVar, "listener");
        this.f8489a = bpVar;
    }

    private final List<b> b(List<bo> list) {
        int i2;
        Pair pairA;
        Pair pairA2;
        int size = list.size() - 1;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = size;
        ArrayList arrayList = new ArrayList();
        List<bo> list2 = list;
        Iterator<T> it = list2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Pair<bi.b, String> pairA3 = a((bo) it.next(), i3 == size);
            if (i3 == size) {
                int i4 = as.f8512b[pairA3.getFirst().ordinal()];
                if (i4 != 1) {
                    if (i4 == 2) {
                        pairA3 = k14.a(bi.b.LEAKING, "This is the leaking object");
                    } else {
                        if (i4 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairA3 = k14.a(bi.b.LEAKING, "This is the leaking object. Conflicts with " + pairA3.getSecond());
                    }
                }
            }
            arrayList.add(pairA3);
            bi.b bVarComponent1 = pairA3.component1();
            if (bVarComponent1 == bi.b.NOT_LEAKING) {
                ref$IntRef.element = i3;
                ref$IntRef2.element = size;
            } else if (bVarComponent1 == bi.b.LEAKING && ref$IntRef2.element == size) {
                ref$IntRef2.element = i3;
            }
            i3++;
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(ct.a(a(((bo) it2.next()).d), '.'));
        }
        int i5 = ref$IntRef.element;
        int i6 = 0;
        while (i6 < i5) {
            Pair pair = (Pair) arrayList.get(i6);
            bi.b bVar = (bi.b) pair.component1();
            String str = (String) pair.component2();
            int i7 = i6 + 1;
            for (Number number : SequencesKt__SequencesKt.i(Integer.valueOf(i7), new f(ref$IntRef))) {
                bi.b bVar2 = (bi.b) ((Pair) arrayList.get(number.intValue())).getFirst();
                bi.b bVar3 = bi.b.NOT_LEAKING;
                if (bVar2 == bVar3) {
                    String str2 = (String) arrayList2.get(number.intValue());
                    int i8 = as.f8513c[bVar.ordinal()];
                    if (i8 == 1) {
                        pairA2 = k14.a(bVar3, str2 + "↓ is not leaking");
                    } else if (i8 == 2) {
                        pairA2 = k14.a(bVar3, str2 + "↓ is not leaking and " + str);
                    } else {
                        if (i8 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pairA2 = k14.a(bVar3, str2 + "↓ is not leaking. Conflicts with " + str);
                    }
                    arrayList.set(i6, pairA2);
                    i6 = i7;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        int i9 = ref$IntRef2.element;
        int i10 = size - 1;
        if (i9 < i10 && i10 >= (i2 = i9 + 1)) {
            while (true) {
                Pair pair2 = (Pair) arrayList.get(i10);
                bi.b bVar4 = (bi.b) pair2.component1();
                String str3 = (String) pair2.component2();
                for (Number number2 : SequencesKt__SequencesKt.i(Integer.valueOf(i10 - 1), new g(ref$IntRef2))) {
                    bi.b bVar5 = (bi.b) ((Pair) arrayList.get(number2.intValue())).getFirst();
                    bi.b bVar6 = bi.b.LEAKING;
                    if (bVar5 == bVar6) {
                        String str4 = (String) arrayList2.get(number2.intValue());
                        int i11 = as.d[bVar4.ordinal()];
                        if (i11 == 1) {
                            pairA = k14.a(bVar6, str4 + "↑ is leaking");
                        } else {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw new IllegalStateException("Should never happen");
                            }
                            pairA = k14.a(bVar6, str4 + "↑ is leaking and " + str3);
                        }
                        arrayList.set(i10, pairA);
                        if (i10 == i2) {
                            break;
                        }
                        i10--;
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.p.s(list2, 10));
        int i12 = 0;
        for (Object obj : list2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.o.r();
            }
            bo boVar = (bo) obj;
            Pair pair3 = (Pair) arrayList.get(i12);
            arrayList3.add(new b(boVar.d, (bi.b) pair3.component1(), (String) pair3.component2(), boVar.f8636a));
            i12 = i13;
        }
        return arrayList3;
    }

    public final c a(a aVar, Set<Long> set) {
        pn1.f(aVar, "$this$findLeaks");
        pn1.f(set, "leakingObjectIds");
        co.b bVarA = new co(aVar.f8490a, this.f8489a, aVar.f8491b).a(set, aVar.f8492c);
        List<bi> listA = a(aVar, bVarA, set);
        List<d> listA2 = a(bVarA.f8734a);
        List<List<b>> listA3 = a(aVar, listA2);
        cg cgVar = bVarA.f8735b;
        Pair<List<al>, List<bm>> pairA = a(aVar, listA2, listA3, cgVar != null ? a(aVar, listA3, cgVar) : null);
        return new c(pairA.component1(), pairA.component2(), listA);
    }

    private final List<d> a(List<? extends cq> list) {
        e.b bVar = new e.b(0L);
        for (cq cqVar : list) {
            ArrayList arrayList = new ArrayList();
            cq cqVarB = cqVar;
            while (cqVarB instanceof cq.a) {
                arrayList.add(0, Long.valueOf(cqVarB.a()));
                cqVarB = ((cq.a) cqVarB).b();
            }
            arrayList.add(0, Long.valueOf(cqVarB.a()));
            a(cqVar, arrayList, 0, bVar);
        }
        ArrayList<cq> arrayList2 = new ArrayList();
        a(bVar, arrayList2);
        if (arrayList2.size() != list.size()) {
            by.a aVar = by.f8664a;
            if (by.f8664a != null) {
                list.size();
                arrayList2.size();
            }
        } else {
            by.a aVar2 = by.f8664a;
            if (by.f8664a != null) {
                arrayList2.size();
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.p.s(arrayList2, 10));
        for (cq cqVarB2 : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            while (cqVarB2 instanceof cq.a) {
                arrayList4.add(0, cqVarB2);
                cqVarB2 = ((cq.a) cqVarB2).b();
            }
            if (cqVarB2 != null) {
                arrayList3.add(new d((cq.c) cqVarB2, arrayList4));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.internal.ReferencePathNode.RootNode");
            }
        }
        return arrayList3;
    }

    private final void a(cq cqVar, List<Long> list, int i2, e.b bVar) {
        while (true) {
            long jLongValue = list.get(i2).longValue();
            if (i2 == kotlin.collections.o.l(list)) {
                bVar.f8503a.put(Long.valueOf(jLongValue), new e.a(jLongValue, cqVar));
                return;
            }
            e.b bVarInvoke = bVar.f8503a.get(Long.valueOf(jLongValue));
            if (bVarInvoke == null) {
                bVarInvoke = new i(jLongValue, bVar).invoke();
            }
            if (!(bVarInvoke instanceof e.b)) {
                return;
            }
            i2++;
            bVar = (e.b) bVarInvoke;
        }
    }

    private final Pair<List<al>, List<bm>> a(a aVar, List<d> list, List<? extends List<b>> list2, Map<Long, Pair<Integer, Integer>> map) {
        Object next;
        cq.b bVar;
        this.f8489a.a(bp.b.BUILDING_LEAK_TRACES);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.o.r();
            }
            d dVar = (d) obj;
            List<bi> listA = a(list2.get(i2), map);
            bg bgVar = new bg(bg.b.k.a(dVar.f8499a.b()), a(aVar, dVar.f8500b, listA), (bi) CollectionsKt___CollectionsKt.W(listA));
            Object obj2 = dVar.f8499a;
            if (obj2 instanceof cq.b) {
                bVar = (cq.b) obj2;
            } else {
                Iterator<T> it = dVar.f8500b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((cq.a) next) instanceof cq.b) {
                        break;
                    }
                }
                bVar = (cq.b) next;
            }
            if (bVar != null) {
                bn bnVarF = bVar.f();
                String strA = ct.a(bnVarF.a().toString());
                Object objA = linkedHashMap2.get(strA);
                if (objA == null) {
                    objA = k14.a(bnVarF, new ArrayList());
                    linkedHashMap2.put(strA, objA);
                }
                ((List) ((Pair) objA).getSecond()).add(bgVar);
            } else {
                String strC = bgVar.c();
                Object arrayList = linkedHashMap.get(strC);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strC, arrayList);
                }
                ((List) arrayList).add(bgVar);
            }
            i2 = i3;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new al((List) ((Map.Entry) it2.next()).getValue()));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) ((Map.Entry) it3.next()).getValue();
            bn bnVar = (bn) pair.component1();
            arrayList3.add(new bm((List) pair.component2(), bnVar.a(), bnVar.f8633a));
        }
        return k14.a(arrayList2, arrayList3);
    }

    private final List<List<b>> a(a aVar, List<d> list) {
        this.f8489a.a(bp.b.INSPECTING_OBJECTS);
        List<d> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<cq> listA = ((d) it.next()).a();
            List<cq> list3 = listA;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(list3, 10));
            int i2 = 0;
            for (Object obj : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.o.r();
                }
                bo boVar = new bo(aVar.f8490a.a(((cq) obj).a()));
                Object obj2 = i3 < listA.size() ? (cq) listA.get(i3) : null;
                if (obj2 instanceof cq.b) {
                    boVar.f8636a.add("Library leak match: " + ((cq.b) obj2).f().a());
                }
                arrayList2.add(boVar);
                i2 = i3;
            }
            arrayList.add(arrayList2);
        }
        Iterator<T> it2 = aVar.d.iterator();
        while (it2.hasNext()) {
            it2.next();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((List) it3.next()).iterator();
                while (it4.hasNext()) {
                    it4.next();
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.p.s(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList3.add(b((List) it5.next()));
        }
        return arrayList3;
    }

    private final Map<Long, Pair<Integer, Integer>> a(a aVar, List<? extends List<b>> list, cg cgVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                bi.b bVar = ((b) obj).f8494b;
                if (bVar == bi.b.UNKNOWN || bVar == bi.b.LEAKING) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(kotlin.collections.p.s(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((b) it2.next()).f8493a.a()));
            }
            kotlin.collections.t.w(arrayList, arrayList3);
        }
        Set<Long> setM0 = CollectionsKt___CollectionsKt.m0(arrayList);
        this.f8489a.a(bp.b.COMPUTING_NATIVE_RETAINED_SIZE);
        Map<Long, Integer> mapA = new cc(aVar.f8490a).a();
        this.f8489a.a(bp.b.COMPUTING_RETAINED_SIZE);
        return cgVar.a(setM0, new h(mapA, new cr(aVar.f8490a)));
    }

    private final List<bi> a(List<b> list, Map<Long, Pair<Integer, Integer>> map) {
        bi.c cVar;
        List<b> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list2, 10));
        for (b bVar : list2) {
            av avVar = bVar.f8493a;
            String strA = a(avVar);
            if (avVar instanceof av.b) {
                cVar = bi.c.CLASS;
            } else if (!(avVar instanceof av.d) && !(avVar instanceof av.e)) {
                cVar = bi.c.INSTANCE;
            } else {
                cVar = bi.c.ARRAY;
            }
            bi.c cVar2 = cVar;
            Integer second = null;
            Pair<Integer, Integer> pair = map != null ? map.get(Long.valueOf(bVar.f8493a.a())) : null;
            long jA = avVar.a();
            Set<String> set = bVar.d;
            bi.b bVar2 = bVar.f8494b;
            String str = bVar.f8495c;
            Integer first = pair != null ? pair.getFirst() : null;
            if (pair != null) {
                second = pair.getSecond();
            }
            arrayList.add(new bi(jA, cVar2, strA, set, bVar2, str, first, second));
        }
        return arrayList;
    }

    private final List<bk> a(a aVar, List<? extends cq.a> list, List<bi> list2) {
        String strF;
        List<? extends cq.a> list3 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list3, 10));
        int i2 = 0;
        for (Object obj : list3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.o.r();
            }
            cq.a aVar2 = (cq.a) obj;
            bi biVar = list2.get(i2);
            bk.b bVarC = aVar2.c();
            if (aVar2.e() != 0) {
                av.b bVarD = aVar.f8490a.a(aVar2.e()).d();
                pn1.c(bVarD);
                strF = bVarD.f();
            } else {
                strF = list2.get(i2).f8614b;
            }
            arrayList.add(new bk(biVar, bVarC, strF, aVar2.d()));
            i2 = i3;
        }
        return arrayList;
    }

    private final Pair<bi.b, String> a(bo boVar, boolean z) {
        String strU;
        bi.b bVar = bi.b.UNKNOWN;
        if (!boVar.f8638c.isEmpty()) {
            bVar = bi.b.NOT_LEAKING;
            strU = CollectionsKt___CollectionsKt.U(boVar.f8638c, " and ", null, null, 0, null, null, 62, null);
        } else {
            strU = "";
        }
        Set<String> set = boVar.f8637b;
        if (!set.isEmpty()) {
            String strU2 = CollectionsKt___CollectionsKt.U(set, " and ", null, null, 0, null, null, 62, null);
            if (bVar != bi.b.NOT_LEAKING) {
                bVar = bi.b.LEAKING;
                strU = strU2;
            } else if (z) {
                bVar = bi.b.LEAKING;
                strU = strU2 + ". Conflicts with " + strU;
            } else {
                strU = strU + ". Conflicts with " + strU2;
            }
        }
        return k14.a(bVar, strU);
    }

    private final String a(av avVar) {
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

    private final List<bi> a(a aVar, co.b bVar, Set<Long> set) {
        List<cq> list = bVar.f8734a;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((cq) it.next()).a()));
        }
        Set setG = i0.g(set, CollectionsKt___CollectionsKt.m0(arrayList));
        ArrayList<bo> arrayList2 = new ArrayList(kotlin.collections.p.s(setG, 10));
        Iterator it2 = setG.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new bo(aVar.f8490a.a(((Number) it2.next()).longValue())));
        }
        Iterator<T> it3 = aVar.d.iterator();
        while (it3.hasNext()) {
            it3.next();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.p.s(arrayList2, 10));
        for (bo boVar : arrayList2) {
            Pair<bi.b, String> pairA = a(boVar, true);
            bi.b bVarComponent1 = pairA.component1();
            String strComponent2 = pairA.component2();
            int i2 = as.f8511a[bVarComponent1.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    strComponent2 = "This is a leaking object";
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strComponent2 = "This is a leaking object. Conflicts with " + strComponent2;
                }
            }
            arrayList3.add(new b(boVar.d, bi.b.LEAKING, strComponent2, boVar.f8636a));
        }
        return a(arrayList3, (Map<Long, Pair<Integer, Integer>>) null);
    }

    private final void a(e.b bVar, List<cq> list) {
        for (e eVar : bVar.f8503a.values()) {
            if (eVar instanceof e.b) {
                a((e.b) eVar, list);
            } else if (eVar instanceof e.a) {
                list.add(((e.a) eVar).f8501a);
            }
        }
    }
}
