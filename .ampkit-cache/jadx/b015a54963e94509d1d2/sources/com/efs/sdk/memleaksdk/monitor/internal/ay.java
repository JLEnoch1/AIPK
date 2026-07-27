package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.cm;
import com.vivo.push.PushClientConstants;
import defpackage.e31;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.wx;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class ay implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8538a = new a(0);
    private static int i = 3000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aq f8539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cn<Long, ba.a.AbstractC0394a> f8540c;
    private final av.b d;
    private Map<Long, ba.a.AbstractC0394a.C0395a> e;
    private final ax f;
    private final bt g;
    private final cj h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        public final am a(File file, bs bsVar, Set<? extends bc> set) {
            pn1.f(file, "$this$openHeapGraph");
            pn1.f(set, "indexedGcRootTypes");
            return a(new ao(file), bsVar, set);
        }

        public final am a(an anVar, bs bsVar, Set<? extends bc> set) throws IOException {
            pn1.f(anVar, "$this$openHeapGraph");
            pn1.f(set, "indexedGcRootTypes");
            n nVarA = anVar.a();
            try {
                ax axVarA = ax.d.a(nVarA);
                wx.a(nVarA, null);
                return az.f8550a.a(anVar, axVarA, bsVar, set).a();
            } finally {
            }
        }
    }

    static final class b extends Lambda implements e31<db<? extends cm.b>, av.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f8542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref$IntRef ref$IntRef) {
            super(1);
            this.f8542b = ref$IntRef;
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final av.c invoke(db<cm.b> dbVar) {
            pn1.f(dbVar, "it");
            long j = dbVar.f8787a;
            cm.b bVar = dbVar.f8788b;
            ay ayVar = ay.this;
            Ref$IntRef ref$IntRef = this.f8542b;
            int i = ref$IntRef.element;
            ref$IntRef.element = i + 1;
            return new av.c(ayVar, bVar, j, i);
        }
    }

    static final class c extends Lambda implements e31<bb, ba.a.AbstractC0394a.C0395a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8543a = new c();

        c() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ba.a.AbstractC0394a.C0395a invoke(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.r();
        }
    }

    static final class d extends Lambda implements e31<bb, ba.a.AbstractC0394a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f8544a = new d();

        d() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ba.a.AbstractC0394a.b invoke(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.q();
        }
    }

    static final class e extends Lambda implements e31<bb, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f8545a = new e();

        e() {
            super(1);
        }

        public final int a(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.G();
        }

        @Override // defpackage.e31
        public /* synthetic */ Integer invoke(bb bbVar) {
            return Integer.valueOf(a(bbVar));
        }
    }

    static final class f extends Lambda implements e31<bb, ba.a.AbstractC0394a.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f8546a = new f();

        f() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ba.a.AbstractC0394a.c invoke(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.t();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    static final class g<T> extends Lambda implements e31<bb, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e31 f8547a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(e31 e31Var) {
            super(1);
            this.f8547a = e31Var;
        }

        /* JADX WARN: Incorrect return type in method signature: (Lcom/efs/sdk/memleaksdk/monitor/internal/bb;)TT; */
        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ba.a.AbstractC0394a invoke(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return (ba.a.AbstractC0394a) this.f8547a.invoke(bbVar);
        }
    }

    static final class h extends Lambda implements e31<bb, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f8548a = new h();

        h() {
            super(1);
        }

        public final int a(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.G();
        }

        @Override // defpackage.e31
        public /* synthetic */ Integer invoke(bb bbVar) {
            return Integer.valueOf(a(bbVar));
        }
    }

    static final class i extends Lambda implements e31<bb, ba.a.AbstractC0394a.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f8549a = new i();

        i() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ba.a.AbstractC0394a.d invoke(bb bbVar) {
            pn1.f(bbVar, "$receiver");
            return bbVar.s();
        }
    }

    public ay(ax axVar, bt btVar, cj cjVar) {
        pn1.f(axVar, "header");
        pn1.f(btVar, "reader");
        pn1.f(cjVar, "index");
        this.f = axVar;
        this.g = btVar;
        this.h = cjVar;
        this.f8539b = new aq();
        this.f8540c = new cn<>(i);
        this.d = a("java.lang.Object");
        this.e = new LinkedHashMap();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public int a() {
        return this.f.f8537c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public aq b() {
        return this.f8539b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public int c() {
        return this.h.f8703b.f8761c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.g.close();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public List<ap> d() {
        return this.h.f8704c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public nh3<av.c> e() {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = f();
        return SequencesKt___SequencesKt.u(this.h.a(), new b(ref$IntRef));
    }

    public int f() {
        return this.h.f8702a.f8761c;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public av b(long j) {
        av.b bVar = this.d;
        if (bVar != null && j == bVar.a()) {
            return this.d;
        }
        cy<cm> cyVarB = this.h.b(j);
        if (cyVarB != null) {
            return a(cyVarB.f8773a, cyVarB.f8774b, j);
        }
        return null;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public av a(long j) {
        av avVarB = b(j);
        if (avVarB != null) {
            return avVarB;
        }
        throw new IllegalArgumentException("Object id " + j + " not found in heap dump.");
    }

    public final String d(long j) {
        String strA = this.h.a(j);
        if (this.f.f8536b == bd.ANDROID || !StringsKt__StringsKt.n0(strA, '[', false, 2, null)) {
            return strA;
        }
        int iQ = StringsKt__StringsKt.Q(strA, '[', 0, false, 6, null);
        int i2 = iQ + 1;
        String strR = kotlin.text.p.r(StringUtil.EMPTY_LIST_STRING, i2);
        char cCharAt = strA.charAt(i2);
        if (cCharAt == 'F') {
            return "float" + strR;
        }
        if (cCharAt == 'L') {
            StringBuilder sb = new StringBuilder();
            String strSubstring = strA.substring(iQ + 2, strA.length() - 1);
            pn1.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append(strR);
            return sb.toString();
        }
        if (cCharAt == 'S') {
            return "short" + strR;
        }
        if (cCharAt == 'Z') {
            return "boolean" + strR;
        }
        if (cCharAt == 'I') {
            return "int" + strR;
        }
        if (cCharAt != 'J') {
            switch (cCharAt) {
                case 'B':
                    return "byte" + strR;
                case 'C':
                    return "char" + strR;
                case 'D':
                    return "double" + strR;
                default:
                    throw new IllegalStateException(("Unexpected type char " + cCharAt).toString());
            }
        }
        return "long" + strR;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    public boolean c(long j) {
        return this.h.c(j);
    }

    public final boolean c(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        return this.h.d.c(aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    @Override // com.efs.sdk.memleaksdk.monitor.internal.au
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public av.b a(String str) {
        int iK;
        Object obj;
        pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
        if (this.f.f8536b != bd.ANDROID && (iK = StringsKt__StringsKt.K(str, '[', 0, false, 6, null)) != -1) {
            int length = (str.length() - iK) / 2;
            String strSubstring = str.substring(0, iK);
            pn1.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            StringBuilder sb = new StringBuilder();
            sb.append(kotlin.text.p.r("[", length));
            switch (strSubstring.hashCode()) {
                case -1325958191:
                    obj = !strSubstring.equals("double") ? 'L' + strSubstring + ';' : 'D';
                    break;
                case 104431:
                    if (strSubstring.equals("int")) {
                        obj = 'I';
                        break;
                    }
                    break;
                case 3039496:
                    if (strSubstring.equals("byte")) {
                        obj = 'B';
                        break;
                    }
                    break;
                case 3052374:
                    if (strSubstring.equals("char")) {
                        obj = 'C';
                        break;
                    }
                    break;
                case 3327612:
                    if (strSubstring.equals("long")) {
                        obj = 'J';
                        break;
                    }
                    break;
                case 97526364:
                    if (strSubstring.equals("float")) {
                        obj = 'F';
                        break;
                    }
                    break;
                case 109413500:
                    if (strSubstring.equals("short")) {
                        obj = 'S';
                        break;
                    }
                    break;
            }
            sb.append(obj);
            str = sb.toString();
        }
        Long lA = this.h.a(str);
        if (lA == null) {
            return null;
        }
        av avVarA = a(lA.longValue());
        if (avVarA != null) {
            return (av.b) avVarA;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.HeapObject.HeapClass");
    }

    public final List<ba.a.AbstractC0394a.C0395a.C0396a> b(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        return this.h.d.b(aVar);
    }

    public final int b(long j, cm.c cVar) {
        int iIntValue;
        int iA;
        pn1.f(cVar, "indexedObject");
        ba.a.AbstractC0394a.c cVar2 = (ba.a.AbstractC0394a.c) this.f8540c.a(Long.valueOf(j));
        if (cVar2 != null) {
            iIntValue = cVar2.f8566a.length;
            iA = a();
        } else {
            long jA = cVar.a() + ((long) a());
            int i2 = br.INT.j;
            iIntValue = ((Number) this.g.a(jA + ((long) i2), i2, e.f8545a)).intValue();
            iA = a();
        }
        return iIntValue * iA;
    }

    public final int b(long j, cm.d dVar) {
        int length;
        int i2;
        pn1.f(dVar, "indexedObject");
        ba.a.AbstractC0394a.d dVar2 = (ba.a.AbstractC0394a.d) this.f8540c.a(Long.valueOf(j));
        if (dVar2 != null) {
            if (dVar2 instanceof ba.a.AbstractC0394a.d.C0397a) {
                length = ((ba.a.AbstractC0394a.d.C0397a) dVar2).f8569a.length;
                i2 = br.BOOLEAN.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.c) {
                length = ((ba.a.AbstractC0394a.d.c) dVar2).f8575a.length;
                i2 = br.CHAR.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.e) {
                length = ((ba.a.AbstractC0394a.d.e) dVar2).f8581a.length;
                i2 = br.FLOAT.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.C0398d) {
                length = ((ba.a.AbstractC0394a.d.C0398d) dVar2).f8578a.length;
                i2 = br.DOUBLE.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.b) {
                length = ((ba.a.AbstractC0394a.d.b) dVar2).f8572a.length;
                i2 = br.BYTE.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.h) {
                length = ((ba.a.AbstractC0394a.d.h) dVar2).f8590a.length;
                i2 = br.SHORT.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.f) {
                length = ((ba.a.AbstractC0394a.d.f) dVar2).f8584a.length;
                i2 = br.INT.j;
            } else if (dVar2 instanceof ba.a.AbstractC0394a.d.g) {
                length = ((ba.a.AbstractC0394a.d.g) dVar2).f8587a.length;
                i2 = br.LONG.j;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return length * i2;
        }
        long jA = dVar.a() + ((long) a());
        int i3 = br.INT.j;
        return ((Number) this.g.a(jA + ((long) i3), i3, h.f8548a)).intValue() * dVar.c().j;
    }

    public final List<ba.a.AbstractC0394a.C0395a.b> a(cm.a aVar) {
        pn1.f(aVar, "indexedClass");
        return this.h.d.a(aVar);
    }

    public final String a(long j, ba.a.AbstractC0394a.C0395a.C0396a c0396a) {
        pn1.f(c0396a, "fieldRecord");
        return this.h.a(j, c0396a.f8558a);
    }

    public final String a(long j, ba.a.AbstractC0394a.C0395a.b bVar) {
        pn1.f(bVar, "fieldRecord");
        return this.h.a(j, bVar.f8560a);
    }

    public final ci a(ba.a.AbstractC0394a.b bVar) {
        pn1.f(bVar, "record");
        return new ci(bVar, a());
    }

    public final ba.a.AbstractC0394a.c a(long j, cm.c cVar) {
        pn1.f(cVar, "indexedObject");
        return (ba.a.AbstractC0394a.c) a(j, cVar, f.f8546a);
    }

    public final ba.a.AbstractC0394a.d a(long j, cm.d dVar) {
        pn1.f(dVar, "indexedObject");
        return (ba.a.AbstractC0394a.d) a(j, dVar, i.f8549a);
    }

    public final ba.a.AbstractC0394a.C0395a a(long j, cm.a aVar) {
        pn1.f(aVar, "indexedObject");
        ba.a.AbstractC0394a.C0395a c0395a = this.e.get(Long.valueOf(j));
        if (c0395a != null) {
            return c0395a;
        }
        ba.a.AbstractC0394a.C0395a c0395a2 = (ba.a.AbstractC0394a.C0395a) a(j, aVar, c.f8543a);
        this.e.put(Long.valueOf(j), c0395a2);
        return c0395a2;
    }

    public final ba.a.AbstractC0394a.b a(long j, cm.b bVar) {
        pn1.f(bVar, "indexedObject");
        return (ba.a.AbstractC0394a.b) a(j, bVar, d.f8544a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <T extends ba.a.AbstractC0394a> T a(long j, cm cmVar, e31<? super bb, ? extends T> e31Var) {
        T t = (T) this.f8540c.a(Long.valueOf(j));
        if (t != null) {
            return t;
        }
        T t2 = (T) this.g.a(cmVar.a(), cmVar.b(), new g(e31Var));
        this.f8540c.a(Long.valueOf(j), t2);
        return t2;
    }

    private final av a(int i2, cm cmVar, long j) {
        if (cmVar instanceof cm.a) {
            return new av.b(this, (cm.a) cmVar, j, i2);
        }
        if (cmVar instanceof cm.b) {
            return new av.c(this, (cm.b) cmVar, j, i2);
        }
        if (cmVar instanceof cm.c) {
            return new av.d(this, (cm.c) cmVar, j, i2);
        }
        if (cmVar instanceof cm.d) {
            return new av.e(this, (cm.d) cmVar, j, i2);
        }
        throw new NoWhenBranchMatchedException();
    }
}
