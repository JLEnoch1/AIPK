package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ap;
import com.efs.sdk.memleaksdk.monitor.internal.bq;
import com.efs.sdk.memleaksdk.monitor.internal.by;
import com.efs.sdk.memleaksdk.monitor.internal.cm;
import com.efs.sdk.memleaksdk.monitor.internal.cu;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.ResponseCode;
import com.vivo.push.PushClientConstants;
import defpackage.e31;
import defpackage.k34;
import defpackage.nh3;
import defpackage.pn1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
public final class cj {
    public static final b e = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cs f8702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cs f8703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<ap> f8704c;
    public final cf d;
    private final int f;
    private final dc<String> g;
    private final da h;
    private final cs i;
    private final cs j;
    private final bs k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final boolean p;
    private final int q;

    static final class a implements bq {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f8706c;
        private final int d;
        private final dc<String> e;
        private final da f;
        private final byte[] g;
        private int h;
        private final cu i;
        private final cu j;
        private final cu k;
        private final cu l;
        private final List<ap> m;
        private final int n;
        private final int o;
        private final int p;
        private final int q;
        private final int r;

        public a(boolean z, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.n = i5;
            this.o = i6;
            this.p = i7;
            this.q = i8;
            this.r = i9;
            int i10 = z ? 8 : 4;
            this.f8705b = i10;
            b bVar = cj.e;
            int iA = bVar.a(j);
            this.f8706c = iA;
            int iA2 = bVar.a(i9);
            this.d = iA2;
            this.e = new dc<>();
            this.f = new da(i);
            this.g = new byte[i9];
            this.i = new cu(iA + i10 + 4 + i5 + iA2, z, i, 0.0d, 8);
            this.j = new cu(iA + i10 + i6, z, i2, 0.0d, 8);
            this.k = new cu(i10 + iA + i7, z, i3, 0.0d, 8);
            this.l = new cu(iA + 1 + i8, z, i4, 0.0d, 8);
            this.m = new ArrayList();
        }

        private final void a(bb bbVar, int i) {
            int i2 = 1;
            if (1 > i) {
                return;
            }
            while (true) {
                byte[] bArr = this.g;
                int i3 = this.h;
                this.h = i3 + 1;
                bArr[i3] = bbVar.I();
                if (i2 == i) {
                    return;
                } else {
                    i2++;
                }
            }
        }

        private final short a() {
            byte[] bArr = this.g;
            int i = this.h;
            return (short) ((bArr[i - 1] & 255) | ((bArr[i - 2] & 255) << 8));
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.bq
        public void a(bc bcVar, long j, bb bbVar) throws IOException {
            pn1.f(bcVar, RemoteMessageConst.Notification.TAG);
            pn1.f(bbVar, "reader");
            switch (ck.f8710a[bcVar.ordinal()]) {
                case 1:
                    this.e.a(bbVar.N(), bbVar.b(j - ((long) this.f8705b)));
                    return;
                case 2:
                    br brVar = br.INT;
                    bbVar.a(brVar.j);
                    long jN = bbVar.N();
                    bbVar.a(brVar.j);
                    this.f.a(jN, bbVar.N());
                    return;
                case 3:
                    ap.n nVarA = bbVar.a();
                    if (nVarA.a() != 0) {
                        this.m.add(nVarA);
                    }
                    k34 k34Var = k34.f23233a;
                    return;
                case 4:
                    ap.e eVarB = bbVar.b();
                    if (eVarB.a() != 0) {
                        this.m.add(eVarB);
                    }
                    k34 k34Var2 = k34.f23233a;
                    return;
                case 5:
                    ap.f fVarC = bbVar.c();
                    if (fVarC.a() != 0) {
                        this.m.add(fVarC);
                    }
                    k34 k34Var3 = k34.f23233a;
                    return;
                case 6:
                    ap.d dVarD = bbVar.d();
                    if (dVarD.a() != 0) {
                        this.m.add(dVarD);
                    }
                    k34 k34Var4 = k34.f23233a;
                    return;
                case 7:
                    ap.i iVarE = bbVar.e();
                    if (iVarE.a() != 0) {
                        this.m.add(iVarE);
                    }
                    k34 k34Var5 = k34.f23233a;
                    return;
                case 8:
                    ap.k kVarF = bbVar.f();
                    if (kVarF.a() != 0) {
                        this.m.add(kVarF);
                    }
                    k34 k34Var6 = k34.f23233a;
                    return;
                case 9:
                    ap.l lVarG = bbVar.g();
                    if (lVarG.a() != 0) {
                        this.m.add(lVarG);
                    }
                    k34 k34Var7 = k34.f23233a;
                    return;
                case 10:
                    ap.h hVarH = bbVar.h();
                    if (hVarH.a() != 0) {
                        this.m.add(hVarH);
                    }
                    k34 k34Var8 = k34.f23233a;
                    return;
                case 11:
                    ap.m mVarI = bbVar.i();
                    if (mVarI.a() != 0) {
                        this.m.add(mVarI);
                    }
                    k34 k34Var9 = k34.f23233a;
                    return;
                case 12:
                    ap.c cVarJ = bbVar.j();
                    if (cVarJ.a() != 0) {
                        this.m.add(cVarJ);
                    }
                    k34 k34Var10 = k34.f23233a;
                    return;
                case 13:
                    ap.b bVarK = bbVar.k();
                    if (bVarK.a() != 0) {
                        this.m.add(bVarK);
                    }
                    k34 k34Var11 = k34.f23233a;
                    return;
                case 14:
                    ap.a aVarL = bbVar.l();
                    if (aVarL.a() != 0) {
                        this.m.add(aVarL);
                    }
                    k34 k34Var12 = k34.f23233a;
                    return;
                case 15:
                    ap.j jVarM = bbVar.m();
                    if (jVarM.a() != 0) {
                        this.m.add(jVarM);
                    }
                    k34 k34Var13 = k34.f23233a;
                    return;
                case 16:
                    ap.p pVarN = bbVar.n();
                    if (pVarN.a() != 0) {
                        this.m.add(pVarN);
                    }
                    k34 k34Var14 = k34.f23233a;
                    return;
                case 17:
                    ap.g gVarO = bbVar.o();
                    if (gVarO.a() != 0) {
                        this.m.add(gVarO);
                    }
                    k34 k34Var15 = k34.f23233a;
                    return;
                case 18:
                    ap.o oVarP = bbVar.p();
                    if (oVarP.a() != 0) {
                        this.m.add(oVarP);
                    }
                    k34 k34Var16 = k34.f23233a;
                    return;
                case 19:
                    long j2 = bbVar.f8594a;
                    long jN2 = bbVar.N();
                    bbVar.a(br.INT.j);
                    long jN3 = bbVar.N();
                    bbVar.a(this.f8705b * 5);
                    int iG = bbVar.G();
                    bbVar.v();
                    int i = this.h;
                    long j3 = bbVar.f8594a;
                    int i2 = 2;
                    a(bbVar, 2);
                    int iA = a() & ResponseCode.RES_UNKNOWN;
                    int i3 = 0;
                    while (i3 < iA) {
                        a(bbVar, this.f8705b);
                        a(bbVar, 1);
                        int i4 = iA;
                        int i5 = this.g[this.h - 1] & 255;
                        if (i5 == 2) {
                            a(bbVar, this.f8705b);
                        } else {
                            a(bbVar, ((Number) b0.i(br.m, Integer.valueOf(i5))).intValue());
                        }
                        i3++;
                        iA = i4;
                        i2 = 2;
                    }
                    a(bbVar, i2);
                    int iA2 = a() & ResponseCode.RES_UNKNOWN;
                    for (int i6 = 0; i6 < iA2; i6++) {
                        a(bbVar, this.f8705b);
                        a(bbVar, 1);
                    }
                    long j4 = bbVar.f8594a;
                    int i7 = (int) (j4 - j3);
                    cu.a aVarA = this.i.a(jN2);
                    aVarA.a(j2, this.f8706c);
                    aVarA.a(jN3);
                    aVarA.a(iG);
                    aVarA.a(j4 - j2, this.n);
                    aVarA.a(i, this.d);
                    k34 k34Var17 = k34.f23233a;
                    int i8 = i + i7;
                    if (i8 == this.h) {
                        return;
                    }
                    throw new IllegalArgumentException(("Expected " + this.h + " to have moved by " + i7 + " and be equal to " + i8).toString());
                case 20:
                    long j5 = bbVar.f8594a;
                    long jN4 = bbVar.N();
                    bbVar.a(br.INT.j);
                    long jN5 = bbVar.N();
                    bbVar.a(bbVar.G());
                    long j6 = bbVar.f8594a - j5;
                    cu.a aVarA2 = this.j.a(jN4);
                    aVarA2.a(j5, this.f8706c);
                    aVarA2.a(jN5);
                    aVarA2.a(j6, this.o);
                    k34 k34Var18 = k34.f23233a;
                    return;
                case 21:
                    long j7 = bbVar.f8594a;
                    long jN6 = bbVar.N();
                    bbVar.a(br.INT.j);
                    int iG2 = bbVar.G();
                    long jN7 = bbVar.N();
                    bbVar.a(this.f8705b * iG2);
                    long j8 = bbVar.f8594a - j7;
                    cu.a aVarA3 = this.k.a(jN6);
                    aVarA3.a(j7, this.f8706c);
                    aVarA3.a(jN7);
                    aVarA3.a(j8, this.p);
                    k34 k34Var19 = k34.f23233a;
                    return;
                case 22:
                    long j9 = bbVar.f8594a;
                    long jN8 = bbVar.N();
                    bbVar.a(br.INT.j);
                    int iG3 = bbVar.G();
                    br brVar2 = (br) b0.i(br.n, Integer.valueOf(bbVar.E()));
                    bbVar.a(iG3 * brVar2.j);
                    long j10 = bbVar.f8594a - j9;
                    cu.a aVarA4 = this.l.a(jN8);
                    aVarA4.a(j9, this.f8706c);
                    aVarA4.a((byte) brVar2.ordinal());
                    aVarA4.a(j10, this.q);
                    k34 k34Var20 = k34.f23233a;
                    return;
                default:
                    return;
            }
        }

        public final cj a(bs bsVar, ax axVar) {
            pn1.f(axVar, "hprofHeader");
            if (this.h == this.g.length) {
                return new cj(this.f8706c, this.e, this.f, this.i.a(), this.j.a(), this.k.a(), this.l.a(), this.m, bsVar, this.n, this.o, this.p, this.q, axVar.f8536b != bd.ANDROID, new cf(this.f8705b, this.g), this.d, (byte) 0);
            }
            throw new IllegalArgumentException(("Read " + this.h + " into fields bytes instead of expected " + this.g.length).toString());
        }
    }

    public static final class b {

        public static final class a implements bq {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref$IntRef f8707b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref$LongRef f8708c;
            final /* synthetic */ Ref$IntRef d;
            final /* synthetic */ Ref$IntRef e;
            final /* synthetic */ Ref$LongRef f;
            final /* synthetic */ Ref$IntRef g;
            final /* synthetic */ Ref$LongRef h;
            final /* synthetic */ Ref$IntRef i;
            final /* synthetic */ Ref$LongRef j;

            public a(Ref$IntRef ref$IntRef, Ref$LongRef ref$LongRef, Ref$IntRef ref$IntRef2, Ref$IntRef ref$IntRef3, Ref$LongRef ref$LongRef2, Ref$IntRef ref$IntRef4, Ref$LongRef ref$LongRef3, Ref$IntRef ref$IntRef5, Ref$LongRef ref$LongRef4) {
                this.f8707b = ref$IntRef;
                this.f8708c = ref$LongRef;
                this.d = ref$IntRef2;
                this.e = ref$IntRef3;
                this.f = ref$LongRef2;
                this.g = ref$IntRef4;
                this.h = ref$LongRef3;
                this.i = ref$IntRef5;
                this.j = ref$LongRef4;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.bq
            public void a(bc bcVar, long j, bb bbVar) throws IOException {
                pn1.f(bcVar, RemoteMessageConst.Notification.TAG);
                pn1.f(bbVar, "reader");
                long j2 = bbVar.f8594a;
                int i = cl.f8711a[bcVar.ordinal()];
                if (i == 1) {
                    this.f8707b.element++;
                    bbVar.u();
                    long j3 = bbVar.f8594a;
                    bbVar.w();
                    bbVar.x();
                    Ref$LongRef ref$LongRef = this.f8708c;
                    ref$LongRef.element = Math.max(ref$LongRef.element, bbVar.f8594a - j2);
                    this.d.element += (int) (bbVar.f8594a - j3);
                    return;
                }
                if (i == 2) {
                    this.e.element++;
                    bbVar.y();
                    Ref$LongRef ref$LongRef2 = this.f;
                    ref$LongRef2.element = Math.max(ref$LongRef2.element, bbVar.f8594a - j2);
                    return;
                }
                if (i == 3) {
                    this.g.element++;
                    bbVar.A();
                    Ref$LongRef ref$LongRef3 = this.h;
                    ref$LongRef3.element = Math.max(ref$LongRef3.element, bbVar.f8594a - j2);
                    return;
                }
                if (i != 4) {
                    return;
                }
                this.i.element++;
                bbVar.B();
                Ref$LongRef ref$LongRef4 = this.j;
                ref$LongRef4.element = Math.max(ref$LongRef4.element, bbVar.f8594a - j2);
            }
        }

        private b() {
        }

        public /* synthetic */ b(byte b2) {
            this();
        }

        final int a(long j) {
            int i = 0;
            while (j != 0) {
                j >>= 8;
                i++;
            }
            return i;
        }

        public final cj a(bz bzVar, ax axVar, bs bsVar, Set<? extends bc> set) throws IOException {
            Ref$IntRef ref$IntRef;
            boolean z;
            pn1.f(bzVar, "reader");
            pn1.f(axVar, "hprofHeader");
            pn1.f(set, "indexedGcRootTags");
            Ref$LongRef ref$LongRef = new Ref$LongRef();
            ref$LongRef.element = 0L;
            Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            ref$LongRef2.element = 0L;
            Ref$LongRef ref$LongRef3 = new Ref$LongRef();
            ref$LongRef3.element = 0L;
            Ref$LongRef ref$LongRef4 = new Ref$LongRef();
            ref$LongRef4.element = 0L;
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            ref$IntRef2.element = 0;
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            ref$IntRef3.element = 0;
            Ref$IntRef ref$IntRef4 = new Ref$IntRef();
            ref$IntRef4.element = 0;
            Ref$IntRef ref$IntRef5 = new Ref$IntRef();
            ref$IntRef5.element = 0;
            Ref$IntRef ref$IntRef6 = new Ref$IntRef();
            ref$IntRef6.element = 0;
            bc bcVar = bc.CLASS_DUMP;
            bc bcVar2 = bc.INSTANCE_DUMP;
            bc bcVar3 = bc.OBJECT_ARRAY_DUMP;
            bc bcVar4 = bc.PRIMITIVE_ARRAY_DUMP;
            Set<? extends bc> setOf = EnumSet.of(bcVar, bcVar2, bcVar3, bcVar4);
            pn1.e(setOf, "EnumSet.of(CLASS_DUMP, I…MP, PRIMITIVE_ARRAY_DUMP)");
            bq.a aVar = bq.f8646a;
            long jA = bzVar.a(setOf, new a(ref$IntRef2, ref$LongRef, ref$IntRef6, ref$IntRef3, ref$LongRef2, ref$IntRef4, ref$LongRef3, ref$IntRef5, ref$LongRef4));
            int iA = a(ref$LongRef.element);
            int iA2 = a(ref$LongRef2.element);
            int iA3 = a(ref$LongRef3.element);
            int iA4 = a(ref$LongRef4.element);
            if (axVar.f8537c == 8) {
                ref$IntRef = ref$IntRef2;
                z = true;
            } else {
                ref$IntRef = ref$IntRef2;
                z = false;
            }
            a aVar2 = new a(z, jA, ref$IntRef.element, ref$IntRef3.element, ref$IntRef4.element, ref$IntRef5.element, iA, iA2, iA3, iA4, ref$IntRef6.element);
            EnumSet enumSetOf = EnumSet.of(bc.STRING_IN_UTF8, bc.LOAD_CLASS, bcVar, bcVar2, bcVar3, bcVar4);
            pn1.e(enumSetOf, "EnumSet.of(\n        STRI…MITIVE_ARRAY_DUMP\n      )");
            bzVar.a(i0.h(enumSetOf, CollectionsKt___CollectionsKt.Q(bc.N, set)), aVar2);
            by.a aVar3 = by.f8664a;
            by.a aVar4 = by.f8664a;
            return aVar2.a(bsVar, axVar);
        }
    }

    static final class c extends Lambda implements e31<db<? extends cd>, db<? extends cm.b>> {
        c() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final db<cm.b> invoke(db<cd> dbVar) {
            pn1.f(dbVar, "it");
            long j = dbVar.f8787a;
            cd cdVar = dbVar.f8788b;
            return de.a(j, new cm.b(cdVar.a(cj.this.f), cdVar.b(), cdVar.a(cj.this.m)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private cj(int i, dc<String> dcVar, da daVar, cs csVar, cs csVar2, cs csVar3, cs csVar4, List<? extends ap> list, bs bsVar, int i2, int i3, int i4, int i5, boolean z, cf cfVar, int i6) {
        this.f = i;
        this.g = dcVar;
        this.h = daVar;
        this.f8702a = csVar;
        this.f8703b = csVar2;
        this.i = csVar3;
        this.j = csVar4;
        this.f8704c = list;
        this.k = bsVar;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = z;
        this.d = cfVar;
        this.q = i6;
    }

    private final String d(long j) {
        String strA = this.g.a(j);
        if (strA != null) {
            return strA;
        }
        throw new IllegalArgumentException("Hprof string " + j + " not in cache");
    }

    public final boolean c(long j) {
        return (this.f8702a.a(j) == null && this.f8703b.a(j) == null && this.i.a(j) == null && this.j.a(j) == null) ? false : true;
    }

    public /* synthetic */ cj(int i, dc dcVar, da daVar, cs csVar, cs csVar2, cs csVar3, cs csVar4, List list, bs bsVar, int i2, int i3, int i4, int i5, boolean z, cf cfVar, int i6, byte b2) {
        this(i, dcVar, daVar, csVar, csVar2, csVar3, csVar4, list, bsVar, i2, i3, i4, i5, z, cfVar, i6);
    }

    public final String a(long j, long j2) {
        String strD = d(j2);
        if (this.k == null) {
            return strD;
        }
        String strA = this.k.a(d(this.h.b(j)), strD);
        return strA != null ? strA : strD;
    }

    public final cy<cm> b(long j) {
        int iB = this.f8702a.b(j);
        if (iB >= 0) {
            return de.a(iB, a(this.f8702a.a(iB)));
        }
        int iB2 = this.f8703b.b(j);
        if (iB2 >= 0) {
            cd cdVarA = this.f8703b.a(iB2);
            return de.a(this.f8702a.f8761c + iB2, new cm.b(cdVarA.a(this.f), cdVarA.b(), cdVarA.a(this.m)));
        }
        int iB3 = this.i.b(j);
        if (iB3 >= 0) {
            cd cdVarA2 = this.i.a(iB3);
            return de.a(this.f8702a.f8761c + this.f8703b.f8761c + iB3, new cm.c(cdVarA2.a(this.f), cdVarA2.b(), cdVarA2.a(this.n)));
        }
        int iB4 = this.j.b(j);
        if (iB4 < 0) {
            return null;
        }
        cd cdVarA3 = this.j.a(iB4);
        return de.a(this.f8702a.f8761c + this.f8703b.f8761c + iB4 + this.j.f8761c, new cm.d(cdVarA3.a(this.f), br.values()[cdVarA3.a()], cdVarA3.a(this.o)));
    }

    public final String a(long j) {
        String strA;
        String strD = d(this.h.b(j));
        bs bsVar = this.k;
        String str = (bsVar == null || (strA = bsVar.a(strD)) == null) ? strD : strA;
        return this.p ? kotlin.text.p.u(str, '/', '.', false, 4, null) : str;
    }

    public final Long a(String str) {
        db<String> next;
        cz next2;
        pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
        if (this.p) {
            str = kotlin.text.p.u(str, '.', '/', false, 4, null);
        }
        Iterator<db<String>> it = this.g.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (pn1.a(next.f8788b, str)) {
                break;
            }
        }
        db<String> dbVar = next;
        Long lValueOf = dbVar != null ? Long.valueOf(dbVar.f8787a) : null;
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue();
        Iterator<cz> it2 = this.h.b().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (next2.f8776b == jLongValue) {
                break;
            }
        }
        cz czVar = next2;
        if (czVar != null) {
            return Long.valueOf(czVar.f8775a);
        }
        return null;
    }

    public final nh3<db<cm.b>> a() {
        return SequencesKt___SequencesKt.u(this.f8703b.a(), new c());
    }

    private final cm.a a(cd cdVar) {
        return new cm.a(cdVar.a(this.f), cdVar.b(), cdVar.c(), cdVar.a(this.l), (int) cdVar.a(this.q));
    }
}
