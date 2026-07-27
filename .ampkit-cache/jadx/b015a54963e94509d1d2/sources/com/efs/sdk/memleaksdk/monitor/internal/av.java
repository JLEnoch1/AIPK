package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.cm;
import com.vivo.push.PushClientConstants;
import defpackage.c31;
import defpackage.e31;
import defpackage.k14;
import defpackage.ks1;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.ut1;
import defpackage.ws1;
import defpackage.zr1;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public abstract class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Set<String> f8517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8518b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, br> f8519c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public static final class b extends av {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private nh3<b> f8520c;
        private final ay d;
        private final cm.a e;
        private final long f;
        private final int g;

        static final class a extends Lambda implements e31<b, b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f8521a = new a();

            a() {
                super(1);
            }

            @Override // defpackage.e31
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke(b bVar) {
                pn1.f(bVar, "it");
                return bVar.j();
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.av$b$b, reason: collision with other inner class name */
        static final class C0393b extends Lambda implements e31<c, Boolean> {
            C0393b() {
                super(1);
            }

            public final boolean a(c cVar) {
                pn1.f(cVar, "it");
                return cVar.f8524c.f8715a == b.this.a();
            }

            @Override // defpackage.e31
            public /* synthetic */ Boolean invoke(c cVar) {
                return Boolean.valueOf(a(cVar));
            }
        }

        static final class c extends Lambda implements e31<ba.a.AbstractC0394a.C0395a.b, at> {
            c() {
                super(1);
            }

            @Override // defpackage.e31
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final at invoke(ba.a.AbstractC0394a.C0395a.b bVar) {
                pn1.f(bVar, "fieldRecord");
                b bVar2 = b.this;
                return new at(bVar2, bVar2.d.a(b.this.a(), bVar), new aw(b.this.d, bVar.f8561b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ay ayVar, cm.a aVar, long j, int i) {
            super((byte) 0);
            pn1.f(ayVar, "hprofGraph");
            pn1.f(aVar, "indexedObject");
            this.d = ayVar;
            this.e = aVar;
            this.f = j;
            this.g = i;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public int c() {
            return (int) this.e.b();
        }

        public final String f() {
            return this.d.d(a());
        }

        public final int g() {
            return this.e.f8713b;
        }

        public final boolean h() {
            return this.d.c(this.e);
        }

        public final int i() {
            int iA = 0;
            for (ba.a.AbstractC0394a.C0395a.C0396a c0396a : o()) {
                iA += c0396a.f8559b == 2 ? this.d.a() : ((Number) b0.i(br.m, Integer.valueOf(c0396a.f8559b))).intValue();
            }
            return iA;
        }

        public final b j() {
            long j = this.e.f8712a;
            if (j == 0) {
                return null;
            }
            av avVarA = this.d.a(j);
            if (avVarA != null) {
                return (b) avVarA;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        }

        public final nh3<b> k() {
            if (this.f8520c == null) {
                this.f8520c = SequencesKt__SequencesKt.i(this, a.f8521a);
            }
            nh3<b> nh3Var = this.f8520c;
            pn1.c(nh3Var);
            return nh3Var;
        }

        public final nh3<c> l() {
            return SequencesKt___SequencesKt.l(this.d.e(), new C0393b());
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public ba.a.AbstractC0394a.C0395a b() {
            return this.d.a(a(), this.e);
        }

        public final List<ba.a.AbstractC0394a.C0395a.b> n() {
            return this.d.a(this.e);
        }

        public final List<ba.a.AbstractC0394a.C0395a.C0396a> o() {
            return this.d.b(this.e);
        }

        public final nh3<at> p() {
            return SequencesKt___SequencesKt.u(CollectionsKt___CollectionsKt.H(n()), new c());
        }

        public String toString() {
            return "class " + f();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public long a() {
            return this.f;
        }

        public final at b(String str) {
            pn1.f(str, "fieldName");
            return a(str);
        }

        public final String a(ba.a.AbstractC0394a.C0395a.C0396a c0396a) {
            pn1.f(c0396a, "fieldRecord");
            return this.d.a(a(), c0396a);
        }

        public final at a(String str) {
            pn1.f(str, "fieldName");
            for (ba.a.AbstractC0394a.C0395a.b bVar : n()) {
                if (pn1.a(this.d.a(a(), bVar), str)) {
                    return new at(this, str, new aw(this.d, bVar.f8561b));
                }
            }
            return null;
        }
    }

    public static final class c extends av {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final cm.b f8524c;
        private final ay d;
        private final long e;
        private final int f;

        static final class a extends Lambda implements e31<b, nh3<? extends at>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ut1 f8526b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ws1 f8527c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ut1 ut1Var, ws1 ws1Var) {
                super(1);
                this.f8526b = ut1Var;
                this.f8527c = ws1Var;
            }

            @Override // defpackage.e31
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final nh3<at> invoke(final b bVar) {
                pn1.f(bVar, "heapClass");
                return SequencesKt___SequencesKt.u(CollectionsKt___CollectionsKt.H(bVar.o()), new e31<ba.a.AbstractC0394a.C0395a.C0396a, at>() { // from class: com.efs.sdk.memleaksdk.monitor.internal.av.c.a.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final at invoke(ba.a.AbstractC0394a.C0395a.C0396a c0396a) {
                        pn1.f(c0396a, "fieldRecord");
                        return new at(bVar, c.this.d.a(bVar.a(), c0396a), new aw(c.this.d, ((ci) a.this.f8526b.getValue()).a(c0396a)));
                    }
                });
            }
        }

        static final class b extends Lambda implements c31<ci> {
            b() {
                super(0);
            }

            @Override // defpackage.c31
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ci invoke() {
                return c.this.d.a(c.this.b());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ay ayVar, cm.b bVar, long j, int i) {
            super((byte) 0);
            pn1.f(ayVar, "hprofGraph");
            pn1.f(bVar, "indexedObject");
            this.d = ayVar;
            this.f8524c = bVar;
            this.e = j;
            this.f = i;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public int c() {
            return (int) this.f8524c.b();
        }

        public final boolean f() {
            return av.f8517a.contains(h());
        }

        public au g() {
            return this.d;
        }

        public final String h() {
            return this.d.d(this.f8524c.f8715a);
        }

        public final b i() {
            av avVarA = this.d.a(this.f8524c.f8715a);
            if (avVarA != null) {
                return (b) avVarA;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
        }

        public final long j() {
            return this.f8524c.f8715a;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public ba.a.AbstractC0394a.b b() {
            return this.d.a(a(), this.f8524c);
        }

        public final nh3<at> l() {
            return SequencesKt__SequencesKt.e(SequencesKt___SequencesKt.u(i().k(), new a(kotlin.b.a(new b()), null)));
        }

        public final String m() {
            char[] cArrI;
            aw awVar;
            aw awVar2;
            Integer numB = null;
            if (!pn1.a(h(), "java.lang.String")) {
                return null;
            }
            at atVarB = b("java.lang.String", "count");
            Integer numB2 = (atVarB == null || (awVar2 = atVarB.f8516c) == null) ? null : awVar2.b();
            if (numB2 != null && numB2.intValue() == 0) {
                return "";
            }
            at atVarB2 = b("java.lang.String", "value");
            pn1.c(atVarB2);
            av avVarF = atVarB2.f8516c.f();
            pn1.c(avVarF);
            ba.a.AbstractC0394a abstractC0394aB = avVarF.b();
            if (abstractC0394aB instanceof ba.a.AbstractC0394a.d.c) {
                at atVarB3 = b("java.lang.String", "offset");
                if (atVarB3 != null && (awVar = atVarB3.f8516c) != null) {
                    numB = awVar.b();
                }
                if (numB2 == null || numB == null) {
                    cArrI = ((ba.a.AbstractC0394a.d.c) abstractC0394aB).f8575a;
                } else {
                    int iIntValue = numB.intValue() + numB2.intValue();
                    ba.a.AbstractC0394a.d.c cVar = (ba.a.AbstractC0394a.d.c) abstractC0394aB;
                    char[] cArr = cVar.f8575a;
                    cArrI = kotlin.collections.j.i(cVar.f8575a, numB.intValue(), iIntValue > cArr.length ? cArr.length : numB2.intValue() + numB.intValue());
                }
                return new String(cArrI);
            }
            if (abstractC0394aB instanceof ba.a.AbstractC0394a.d.b) {
                byte[] bArr = ((ba.a.AbstractC0394a.d.b) abstractC0394aB).f8572a;
                Charset charsetForName = Charset.forName("UTF-8");
                pn1.e(charsetForName, "Charset.forName(\"UTF-8\")");
                return new String(bArr, charsetForName);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("'value' field ");
            at atVarB4 = b("java.lang.String", "value");
            pn1.c(atVarB4);
            sb.append(atVarB4.f8516c);
            sb.append(" was expected to be either");
            sb.append(" a char or byte array in string instance with id ");
            sb.append(a());
            throw new UnsupportedOperationException(sb.toString());
        }

        public String toString() {
            return "instance @" + a() + " of " + h();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public long a() {
            return this.e;
        }

        public final at b(ks1<? extends Object> ks1Var, String str) {
            pn1.f(ks1Var, "declaringClass");
            pn1.f(str, "fieldName");
            return a(ks1Var, str);
        }

        public final boolean a(String str) {
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            Iterator<b> it = i().k().iterator();
            while (it.hasNext()) {
                if (pn1.a(it.next().f(), str)) {
                    return true;
                }
            }
            return false;
        }

        public final at b(String str, String str2) {
            pn1.f(str, "declaringClassName");
            pn1.f(str2, "fieldName");
            return a(str, str2);
        }

        public final at a(ks1<? extends Object> ks1Var, String str) {
            pn1.f(ks1Var, "declaringClass");
            pn1.f(str, "fieldName");
            String name = zr1.a(ks1Var).getName();
            pn1.e(name, "declaringClass.java.name");
            return a(name, str);
        }

        public final at a(String str, String str2) {
            at next;
            pn1.f(str, "declaringClassName");
            pn1.f(str2, "fieldName");
            Iterator<at> it = l().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                at atVar = next;
                if (pn1.a(atVar.f8514a.f(), str) && pn1.a(atVar.f8515b, str2)) {
                    break;
                }
            }
            return next;
        }
    }

    public static final class d extends av {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ay f8531c;
        private final cm.c d;
        private final long e;
        private final int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ay ayVar, cm.c cVar, long j, int i) {
            super((byte) 0);
            pn1.f(ayVar, "hprofGraph");
            pn1.f(cVar, "indexedObject");
            this.f8531c = ayVar;
            this.d = cVar;
            this.e = j;
            this.f = i;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public long a() {
            return this.e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public int c() {
            return (int) this.d.b();
        }

        public final String f() {
            return this.f8531c.d(this.d.f8718a);
        }

        public final int g() {
            return this.f8531c.b(a(), this.d);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ba.a.AbstractC0394a.c b() {
            return this.f8531c.a(a(), this.d);
        }

        public String toString() {
            return "object array @" + a() + " of " + f();
        }
    }

    public static final class e extends av {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ay f8532c;
        private final cm.d d;
        private final long e;
        private final int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ay ayVar, cm.d dVar, long j, int i) {
            super((byte) 0);
            pn1.f(ayVar, "hprofGraph");
            pn1.f(dVar, "indexedObject");
            this.f8532c = ayVar;
            this.d = dVar;
            this.e = j;
            this.f = i;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public long a() {
            return this.e;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        public int c() {
            return (int) this.d.b();
        }

        public final int f() {
            return this.f8532c.b(a(), this.d);
        }

        public final String g() {
            StringBuilder sb = new StringBuilder();
            String strName = this.d.c().name();
            Locale locale = Locale.US;
            pn1.e(locale, "Locale.US");
            if (strName == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            pn1.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
            sb.append(StringUtil.EMPTY_LIST_STRING);
            return sb.toString();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.av
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ba.a.AbstractC0394a.d b() {
            return this.f8532c.a(a(), this.d);
        }

        public String toString() {
            return "primitive array @" + a() + " of " + g();
        }
    }

    static {
        br[] brVarArrValues = br.values();
        ArrayList arrayList = new ArrayList(brVarArrValues.length);
        for (br brVar : brVarArrValues) {
            StringBuilder sb = new StringBuilder();
            String strName = brVar.name();
            Locale locale = Locale.US;
            pn1.e(locale, "Locale.US");
            if (strName == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strName.toLowerCase(locale);
            pn1.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
            sb.append(StringUtil.EMPTY_LIST_STRING);
            arrayList.add(k14.a(sb.toString(), brVar));
        }
        f8519c = b0.r(arrayList);
        String name = Boolean.class.getName();
        pn1.e(name, "Boolean::class.javaObjectType.name");
        String name2 = Character.class.getName();
        pn1.e(name2, "Char::class.javaObjectType.name");
        String name3 = Float.class.getName();
        pn1.e(name3, "Float::class.javaObjectType.name");
        String name4 = Double.class.getName();
        pn1.e(name4, "Double::class.javaObjectType.name");
        String name5 = Byte.class.getName();
        pn1.e(name5, "Byte::class.javaObjectType.name");
        String name6 = Short.class.getName();
        pn1.e(name6, "Short::class.javaObjectType.name");
        String name7 = Integer.class.getName();
        pn1.e(name7, "Int::class.javaObjectType.name");
        String name8 = Long.class.getName();
        pn1.e(name8, "Long::class.javaObjectType.name");
        f8517a = h0.f(name, name2, name3, name4, name5, name6, name7, name8);
    }

    private av() {
    }

    public /* synthetic */ av(byte b2) {
        this();
    }

    public abstract long a();

    public abstract ba.a.AbstractC0394a b();

    public abstract int c();

    public final b d() {
        if (this instanceof b) {
            return (b) this;
        }
        return null;
    }

    public final c e() {
        if (this instanceof c) {
            return (c) this;
        }
        return null;
    }
}
