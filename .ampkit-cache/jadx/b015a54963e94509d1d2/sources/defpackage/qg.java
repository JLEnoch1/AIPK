package defpackage;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import defpackage.n;
import defpackage.pg;
import defpackage.ux0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class qg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f25546a = p54.n0("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25549c;
        public long d;
        private final boolean e;
        private final cq2 f;
        private final cq2 g;
        private int h;
        private int i;

        public a(cq2 cq2Var, cq2 cq2Var2, boolean z) throws ParserException {
            this.g = cq2Var;
            this.f = cq2Var2;
            this.e = z;
            cq2Var2.S(12);
            this.f25547a = cq2Var2.J();
            cq2Var.S(12);
            this.i = cq2Var.J();
            qs0.a(cq2Var.o() == 1, "first_chunk must be 1");
            this.f25548b = -1;
        }

        public boolean a() {
            int i = this.f25548b + 1;
            this.f25548b = i;
            if (i == this.f25547a) {
                return false;
            }
            this.d = this.e ? this.f.K() : this.f.H();
            if (this.f25548b == this.h) {
                this.f25549c = this.g.J();
                this.g.T(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.J() - 1 : -1;
            }
            return true;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f25551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f25552c;
        private final long d;

        public b(String str, byte[] bArr, long j, long j2) {
            this.f25550a = str;
            this.f25551b = bArr;
            this.f25552c = j;
            this.d = j2;
        }
    }

    private interface c {
        int a();

        int b();

        int c();
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final uy3[] f25553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public v0 f25554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25555c;
        public int d = 0;

        public d(int i) {
            this.f25553a = new uy3[i];
        }
    }

    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f25557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final cq2 f25558c;

        public e(pg.b bVar, v0 v0Var) {
            cq2 cq2Var = bVar.f25239b;
            this.f25558c = cq2Var;
            cq2Var.S(12);
            int iJ = cq2Var.J();
            if ("audio/raw".equals(v0Var.l)) {
                int iE0 = p54.e0(v0Var.A, v0Var.y);
                if (iJ == 0 || iJ % iE0 != 0) {
                    yy1.i("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iE0 + ", stsz sample size: " + iJ);
                    iJ = iE0;
                }
            }
            this.f25556a = iJ == 0 ? -1 : iJ;
            this.f25557b = cq2Var.J();
        }

        @Override // qg.c
        public int a() {
            int i = this.f25556a;
            return i == -1 ? this.f25558c.J() : i;
        }

        @Override // qg.c
        public int b() {
            return this.f25556a;
        }

        @Override // qg.c
        public int c() {
            return this.f25557b;
        }
    }

    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cq2 f25559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f25560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25561c;
        private int d;
        private int e;

        public f(pg.b bVar) {
            cq2 cq2Var = bVar.f25239b;
            this.f25559a = cq2Var;
            cq2Var.S(12);
            this.f25561c = cq2Var.J() & 255;
            this.f25560b = cq2Var.J();
        }

        @Override // qg.c
        public int a() {
            int i = this.f25561c;
            if (i == 8) {
                return this.f25559a.F();
            }
            if (i == 16) {
                return this.f25559a.L();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int iF = this.f25559a.F();
            this.e = iF;
            return (iF & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) >> 4;
        }

        @Override // qg.c
        public int b() {
            return -1;
        }

        @Override // qg.c
        public int c() {
            return this.f25560b;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f25563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f25564c;

        public g(int i, long j, int i2) {
            this.f25562a = i;
            this.f25563b = j;
            this.f25564c = i2;
        }
    }

    public static List<dz3> A(pg.a aVar, o41 o41Var, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2, o31<ty3, ty3> o31Var) throws ParserException {
        ty3 ty3VarApply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < aVar.d.size(); i++) {
            pg.a aVar2 = aVar.d.get(i);
            if (aVar2.f25236a == 1953653099 && (ty3VarApply = o31Var.apply(z(aVar2, (pg.b) mf.e(aVar.g(1836476516)), j, drmInitData, z, z2))) != null) {
                arrayList.add(v(ty3VarApply, (pg.a) mf.e(((pg.a) mf.e(((pg.a) mf.e(aVar2.f(1835297121))).f(1835626086))).f(1937007212)), o41Var));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> B(pg.b bVar) {
        cq2 cq2Var = bVar.f25239b;
        cq2Var.S(8);
        Metadata metadataC = null;
        Metadata metadataU = null;
        while (cq2Var.a() >= 8) {
            int iF = cq2Var.f();
            int iO = cq2Var.o();
            int iO2 = cq2Var.o();
            if (iO2 == 1835365473) {
                cq2Var.S(iF);
                metadataC = C(cq2Var, iF + iO);
            } else if (iO2 == 1936553057) {
                cq2Var.S(iF);
                metadataU = u(cq2Var, iF + iO);
            }
            cq2Var.S(iF + iO);
        }
        return Pair.create(metadataC, metadataU);
    }

    @Nullable
    private static Metadata C(cq2 cq2Var, int i) {
        cq2Var.T(8);
        e(cq2Var);
        while (cq2Var.f() < i) {
            int iF = cq2Var.f();
            int iO = cq2Var.o();
            if (cq2Var.o() == 1768715124) {
                cq2Var.S(iF);
                return l(cq2Var, iF + iO);
            }
            cq2Var.S(iF + iO);
        }
        return null;
    }

    private static void D(cq2 cq2Var, int i, int i2, int i3, int i4, int i5, @Nullable DrmInitData drmInitData, d dVar, int i6) throws ParserException {
        DrmInitData drmInitData2;
        int i7;
        int i8;
        byte[] bArr;
        float f2;
        List<byte[]> list;
        String str;
        int i9 = i2;
        int i10 = i3;
        DrmInitData drmInitDataC = drmInitData;
        d dVar2 = dVar;
        cq2Var.S(i9 + 8 + 8);
        cq2Var.T(16);
        int iL = cq2Var.L();
        int iL2 = cq2Var.L();
        cq2Var.T(50);
        int iF = cq2Var.f();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair<Integer, uy3> pairS = s(cq2Var, i9, i10);
            if (pairS != null) {
                iIntValue = ((Integer) pairS.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((uy3) pairS.second).f26934b);
                dVar2.f25553a[i6] = (uy3) pairS.second;
            }
            cq2Var.S(iF);
        }
        String str2 = "video/3gpp";
        String str3 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fQ = 1.0f;
        byte[] bArrR = null;
        String str4 = null;
        List<byte[]> listOf = null;
        int i11 = -1;
        int iB = -1;
        int i12 = -1;
        int iC = -1;
        ByteBuffer byteBuffer = null;
        b bVarI = null;
        boolean z = false;
        while (true) {
            if (iF - i9 >= i10) {
                drmInitData2 = drmInitDataC;
                break;
            }
            cq2Var.S(iF);
            int iF2 = cq2Var.f();
            String str5 = str2;
            int iO = cq2Var.o();
            if (iO == 0) {
                drmInitData2 = drmInitDataC;
                if (cq2Var.f() - i9 == i10) {
                    break;
                }
            } else {
                drmInitData2 = drmInitDataC;
            }
            qs0.a(iO > 0, "childAtomSize must be positive");
            int iO2 = cq2Var.o();
            if (iO2 == 1635148611) {
                qs0.a(str3 == null, null);
                cq2Var.S(iF2 + 8);
                hj hjVarB = hj.b(cq2Var);
                listOf = hjVarB.f21907a;
                dVar2.f25555c = hjVarB.f21908b;
                if (!z) {
                    fQ = hjVarB.e;
                }
                str4 = hjVarB.f;
                str = "video/avc";
            } else if (iO2 == 1752589123) {
                qs0.a(str3 == null, null);
                cq2Var.S(iF2 + 8);
                hd1 hd1VarA = hd1.a(cq2Var);
                listOf = hd1VarA.f21826a;
                dVar2.f25555c = hd1VarA.f21827b;
                if (!z) {
                    fQ = hd1VarA.e;
                }
                str4 = hd1VarA.f;
                str = "video/hevc";
            } else {
                if (iO2 == 1685480259 || iO2 == 1685485123) {
                    i7 = iL2;
                    i8 = iIntValue;
                    bArr = bArrR;
                    f2 = fQ;
                    list = listOf;
                    lk0 lk0VarA = lk0.a(cq2Var);
                    if (lk0VarA != null) {
                        str4 = lk0VarA.f23938c;
                        str3 = "video/dolby-vision";
                    }
                } else if (iO2 == 1987076931) {
                    qs0.a(str3 == null, null);
                    str = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else if (iO2 == 1635135811) {
                    qs0.a(str3 == null, null);
                    str = "video/av01";
                } else if (iO2 == 1668050025) {
                    ByteBuffer byteBufferA = byteBuffer == null ? a() : byteBuffer;
                    byteBufferA.position(21);
                    byteBufferA.putShort(cq2Var.B());
                    byteBufferA.putShort(cq2Var.B());
                    byteBuffer = byteBufferA;
                    i7 = iL2;
                    i8 = iIntValue;
                    iF += iO;
                    i9 = i2;
                    i10 = i3;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataC = drmInitData2;
                    iIntValue = i8;
                    iL2 = i7;
                } else if (iO2 == 1835295606) {
                    ByteBuffer byteBufferA2 = byteBuffer == null ? a() : byteBuffer;
                    short sB = cq2Var.B();
                    short sB2 = cq2Var.B();
                    short sB3 = cq2Var.B();
                    i8 = iIntValue;
                    short sB4 = cq2Var.B();
                    short sB5 = cq2Var.B();
                    List<byte[]> list2 = listOf;
                    short sB6 = cq2Var.B();
                    byte[] bArr2 = bArrR;
                    short sB7 = cq2Var.B();
                    float f3 = fQ;
                    short sB8 = cq2Var.B();
                    long jH = cq2Var.H();
                    long jH2 = cq2Var.H();
                    i7 = iL2;
                    byteBufferA2.position(1);
                    byteBufferA2.putShort(sB5);
                    byteBufferA2.putShort(sB6);
                    byteBufferA2.putShort(sB);
                    byteBufferA2.putShort(sB2);
                    byteBufferA2.putShort(sB3);
                    byteBufferA2.putShort(sB4);
                    byteBufferA2.putShort(sB7);
                    byteBufferA2.putShort(sB8);
                    byteBufferA2.putShort((short) (jH / ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT));
                    byteBufferA2.putShort((short) (jH2 / ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT));
                    byteBuffer = byteBufferA2;
                    listOf = list2;
                    bArrR = bArr2;
                    fQ = f3;
                    iF += iO;
                    i9 = i2;
                    i10 = i3;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataC = drmInitData2;
                    iIntValue = i8;
                    iL2 = i7;
                } else {
                    i7 = iL2;
                    i8 = iIntValue;
                    bArr = bArrR;
                    f2 = fQ;
                    list = listOf;
                    if (iO2 == 1681012275) {
                        qs0.a(str3 == null, null);
                        str3 = str5;
                    } else if (iO2 == 1702061171) {
                        qs0.a(str3 == null, null);
                        bVarI = i(cq2Var, iF2);
                        String str6 = bVarI.f25550a;
                        byte[] bArr3 = bVarI.f25551b;
                        listOf = bArr3 != null ? ImmutableList.of(bArr3) : list;
                        str3 = str6;
                        bArrR = bArr;
                        fQ = f2;
                        iF += iO;
                        i9 = i2;
                        i10 = i3;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i8;
                        iL2 = i7;
                    } else if (iO2 == 1885434736) {
                        fQ = q(cq2Var, iF2);
                        listOf = list;
                        bArrR = bArr;
                        z = true;
                        iF += iO;
                        i9 = i2;
                        i10 = i3;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i8;
                        iL2 = i7;
                    } else if (iO2 == 1937126244) {
                        bArrR = r(cq2Var, iF2, iO);
                        listOf = list;
                        fQ = f2;
                        iF += iO;
                        i9 = i2;
                        i10 = i3;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i8;
                        iL2 = i7;
                    } else if (iO2 == 1936995172) {
                        int iF3 = cq2Var.F();
                        cq2Var.T(3);
                        if (iF3 == 0) {
                            int iF4 = cq2Var.F();
                            if (iF4 == 0) {
                                i11 = 0;
                            } else if (iF4 == 1) {
                                i11 = 1;
                            } else if (iF4 == 2) {
                                i11 = 2;
                            } else if (iF4 == 3) {
                                i11 = 3;
                            }
                        }
                    } else if (iO2 == 1668246642) {
                        int iO3 = cq2Var.o();
                        if (iO3 == 1852009592 || iO3 == 1852009571) {
                            int iL3 = cq2Var.L();
                            int iL4 = cq2Var.L();
                            cq2Var.T(2);
                            boolean z2 = iO == 19 && (cq2Var.F() & 128) != 0;
                            iB = ry.b(iL3);
                            i12 = z2 ? 1 : 2;
                            iC = ry.c(iL4);
                        } else {
                            yy1.i("AtomParsers", "Unsupported color type: " + pg.a(iO3));
                        }
                    }
                }
                listOf = list;
                bArrR = bArr;
                fQ = f2;
                iF += iO;
                i9 = i2;
                i10 = i3;
                dVar2 = dVar;
                str2 = str5;
                drmInitDataC = drmInitData2;
                iIntValue = i8;
                iL2 = i7;
            }
            str3 = str;
            i7 = iL2;
            i8 = iIntValue;
            iF += iO;
            i9 = i2;
            i10 = i3;
            dVar2 = dVar;
            str2 = str5;
            drmInitDataC = drmInitData2;
            iIntValue = i8;
            iL2 = i7;
        }
        int i13 = iL2;
        byte[] bArr4 = bArrR;
        float f4 = fQ;
        List<byte[]> list3 = listOf;
        if (str3 == null) {
            return;
        }
        v0.b bVarO = new v0.b().T(i4).g0(str3).K(str4).n0(iL).S(i13).c0(f4).f0(i5).d0(bArr4).j0(i11).V(list3).O(drmInitData2);
        int i14 = iB;
        int i15 = i12;
        int i16 = iC;
        if (i14 != -1 || i15 != -1 || i16 != -1 || byteBuffer != null) {
            bVarO.L(new ry(i14, i15, i16, byteBuffer != null ? byteBuffer.array() : null));
        }
        if (bVarI != null) {
            bVarO.I(Ints.m(bVarI.f25552c)).b0(Ints.m(bVarI.d));
        }
        dVar.f25554b = bVarO.G();
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[p54.q(4, 0, length)] && jArr[p54.q(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    private static int c(cq2 cq2Var, int i, int i2, int i3) throws ParserException {
        int iF = cq2Var.f();
        qs0.a(iF >= i2, null);
        while (iF - i2 < i3) {
            cq2Var.S(iF);
            int iO = cq2Var.o();
            qs0.a(iO > 0, "childAtomSize must be positive");
            if (cq2Var.o() == i) {
                return iF;
            }
            iF += iO;
        }
        return -1;
    }

    private static int d(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static void e(cq2 cq2Var) {
        int iF = cq2Var.f();
        cq2Var.T(4);
        if (cq2Var.o() != 1751411826) {
            iF += 4;
        }
        cq2Var.S(iF);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void f(cq2 cq2Var, int i, int i2, int i3, int i4, String str, boolean z, @Nullable DrmInitData drmInitData, d dVar, int i5) throws ParserException {
        int iL;
        int iO;
        int iIntValue;
        int iJ;
        String str2;
        String str3;
        int i6;
        int i7 = i2;
        int i8 = i3;
        DrmInitData drmInitDataC = drmInitData;
        cq2Var.S(i7 + 8 + 8);
        if (z) {
            iL = cq2Var.L();
            cq2Var.T(6);
        } else {
            cq2Var.T(8);
            iL = 0;
        }
        if (iL == 0 || iL == 1) {
            int iL2 = cq2Var.L();
            cq2Var.T(6);
            int iG = cq2Var.G();
            cq2Var.S(cq2Var.f() - 4);
            iO = cq2Var.o();
            if (iL == 1) {
                cq2Var.T(16);
            }
            iIntValue = iG;
            iJ = iL2;
        } else {
            if (iL != 2) {
                return;
            }
            cq2Var.T(16);
            iIntValue = (int) Math.round(cq2Var.m());
            iJ = cq2Var.J();
            cq2Var.T(20);
            iO = 0;
        }
        int iF = cq2Var.f();
        int iIntValue2 = i;
        if (iIntValue2 == 1701733217) {
            Pair<Integer, uy3> pairS = s(cq2Var, i7, i8);
            if (pairS != null) {
                iIntValue2 = ((Integer) pairS.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((uy3) pairS.second).f26934b);
                dVar.f25553a[i5] = (uy3) pairS.second;
            }
            cq2Var.S(iF);
        }
        if (iIntValue2 == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue2 == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue2 == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue2 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue2 == 1685353320 || iIntValue2 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue2 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue2 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue2 == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue2 != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue2 == 1819304813 || iIntValue2 == 1936684916) {
                    i6 = 2;
                } else if (iIntValue2 == 1953984371) {
                    i6 = 268435456;
                } else if (iIntValue2 == 778924082 || iIntValue2 == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue2 == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue2 == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (iIntValue2 == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue2 == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue2 == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue2 == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue2 == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue2 == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i6 = -1;
                    str3 = null;
                }
                String str4 = str3;
                b bVarI = null;
                String str5 = null;
                List<byte[]> listOf = null;
                while (iF - i7 < i8) {
                    cq2Var.S(iF);
                    int iO2 = cq2Var.o();
                    qs0.a(iO2 > 0, "childAtomSize must be positive");
                    int iO3 = cq2Var.o();
                    if (iO3 == 1835557187) {
                        int i9 = iO2 - 13;
                        byte[] bArr = new byte[i9];
                        cq2Var.S(iF + 13);
                        cq2Var.j(bArr, 0, i9);
                        listOf = ImmutableList.of(bArr);
                    } else if (iO3 == 1702061171 || (z && iO3 == 2002876005)) {
                        int iC = iO3 == 1702061171 ? iF : c(cq2Var, 1702061171, iF, iO2);
                        if (iC != -1) {
                            bVarI = i(cq2Var, iC);
                            str4 = bVarI.f25550a;
                            byte[] bArr2 = bVarI.f25551b;
                            if (bArr2 != null) {
                                if ("audio/mp4a-latm".equals(str4)) {
                                    n.b bVarF = n.f(bArr2);
                                    iIntValue = bVarF.f24449a;
                                    iJ = bVarF.f24450b;
                                    str5 = bVarF.f24451c;
                                }
                                listOf = ImmutableList.of(bArr2);
                            }
                        }
                        iF += iO2;
                        i7 = i2;
                        i8 = i3;
                    } else {
                        if (iO3 == 1684103987) {
                            cq2Var.S(iF + 8);
                            dVar.f25554b = u0.d(cq2Var, Integer.toString(i4), str, drmInitDataC);
                        } else if (iO3 == 1684366131) {
                            cq2Var.S(iF + 8);
                            dVar.f25554b = u0.h(cq2Var, Integer.toString(i4), str, drmInitDataC);
                        } else if (iO3 == 1684103988) {
                            cq2Var.S(iF + 8);
                            dVar.f25554b = y0.b(cq2Var, Integer.toString(i4), str, drmInitDataC);
                        } else if (iO3 == 1684892784) {
                            if (iO <= 0) {
                                throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + iO, null);
                            }
                            iIntValue = iO;
                            iJ = 2;
                        } else if (iO3 == 1684305011) {
                            dVar.f25554b = new v0.b().T(i4).g0(str4).J(iJ).h0(iIntValue).O(drmInitDataC).X(str).G();
                        } else if (iO3 == 1682927731) {
                            int i10 = iO2 - 8;
                            byte[] bArr3 = f25546a;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i10);
                            cq2Var.S(iF + 8);
                            cq2Var.j(bArrCopyOf, bArr3.length, i10);
                            listOf = to2.a(bArrCopyOf);
                        } else if (iO3 == 1684425825) {
                            int i11 = iO2 - 12;
                            byte[] bArr4 = new byte[i11 + 4];
                            bArr4[0] = 102;
                            bArr4[1] = 76;
                            bArr4[2] = 97;
                            bArr4[3] = 67;
                            cq2Var.S(iF + 12);
                            cq2Var.j(bArr4, 4, i11);
                            listOf = ImmutableList.of(bArr4);
                            iF += iO2;
                            i7 = i2;
                            i8 = i3;
                        } else {
                            if (iO3 == 1634492771) {
                                int i12 = iO2 - 12;
                                byte[] bArr5 = new byte[i12];
                                cq2Var.S(iF + 12);
                                cq2Var.j(bArr5, 0, i12);
                                Pair<Integer, Integer> pairG = ky.g(bArr5);
                                iIntValue = ((Integer) pairG.first).intValue();
                                int iIntValue3 = ((Integer) pairG.second).intValue();
                                listOf = ImmutableList.of(bArr5);
                                iJ = iIntValue3;
                            }
                            iF += iO2;
                            i7 = i2;
                            i8 = i3;
                        }
                        iF += iO2;
                        i7 = i2;
                        i8 = i3;
                    }
                    iF += iO2;
                    i7 = i2;
                    i8 = i3;
                }
                if (dVar.f25554b == null || str4 == null) {
                }
                v0.b bVarX = new v0.b().T(i4).g0(str4).K(str5).J(iJ).h0(iIntValue).a0(i6).V(listOf).O(drmInitDataC).X(str);
                if (bVarI != null) {
                    bVarX.I(Ints.m(bVarI.f25552c)).b0(Ints.m(bVarI.d));
                }
                dVar.f25554b = bVarX.G();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i6 = -1;
        String str42 = str3;
        b bVarI2 = null;
        String str52 = null;
        List<byte[]> listOf2 = null;
        while (iF - i7 < i8) {
        }
        if (dVar.f25554b == null) {
        }
    }

    @Nullable
    static Pair<Integer, uy3> g(cq2 cq2Var, int i, int i2) throws ParserException {
        int i3 = i + 8;
        String strC = null;
        Integer numValueOf = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            cq2Var.S(i3);
            int iO = cq2Var.o();
            int iO2 = cq2Var.o();
            if (iO2 == 1718775137) {
                numValueOf = Integer.valueOf(cq2Var.o());
            } else if (iO2 == 1935894637) {
                cq2Var.T(4);
                strC = cq2Var.C(4);
            } else if (iO2 == 1935894633) {
                i4 = i3;
                i5 = iO;
            }
            i3 += iO;
        }
        if (!"cenc".equals(strC) && !"cbc1".equals(strC) && !"cens".equals(strC) && !"cbcs".equals(strC)) {
            return null;
        }
        qs0.a(numValueOf != null, "frma atom is mandatory");
        qs0.a(i4 != -1, "schi atom is mandatory");
        uy3 uy3VarT = t(cq2Var, i4, i5, strC);
        qs0.a(uy3VarT != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (uy3) p54.j(uy3VarT));
    }

    @Nullable
    private static Pair<long[], long[]> h(pg.a aVar) {
        pg.b bVarG = aVar.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        cq2 cq2Var = bVarG.f25239b;
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        int iJ = cq2Var.J();
        long[] jArr = new long[iJ];
        long[] jArr2 = new long[iJ];
        for (int i = 0; i < iJ; i++) {
            jArr[i] = iC == 1 ? cq2Var.K() : cq2Var.H();
            jArr2[i] = iC == 1 ? cq2Var.y() : cq2Var.o();
            if (cq2Var.B() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            cq2Var.T(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static b i(cq2 cq2Var, int i) {
        cq2Var.S(i + 8 + 4);
        cq2Var.T(1);
        j(cq2Var);
        cq2Var.T(2);
        int iF = cq2Var.F();
        if ((iF & 128) != 0) {
            cq2Var.T(2);
        }
        if ((iF & 64) != 0) {
            cq2Var.T(cq2Var.F());
        }
        if ((iF & 32) != 0) {
            cq2Var.T(2);
        }
        cq2Var.T(1);
        j(cq2Var);
        String strH = eb2.h(cq2Var.F());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new b(strH, null, -1L, -1L);
        }
        cq2Var.T(4);
        long jH = cq2Var.H();
        long jH2 = cq2Var.H();
        cq2Var.T(1);
        int iJ = j(cq2Var);
        byte[] bArr = new byte[iJ];
        cq2Var.j(bArr, 0, iJ);
        return new b(strH, bArr, jH2 > 0 ? jH2 : -1L, jH > 0 ? jH : -1L);
    }

    private static int j(cq2 cq2Var) {
        int iF = cq2Var.F();
        int i = iF & 127;
        while ((iF & 128) == 128) {
            iF = cq2Var.F();
            i = (i << 7) | (iF & 127);
        }
        return i;
    }

    private static int k(cq2 cq2Var) {
        cq2Var.S(16);
        return cq2Var.o();
    }

    @Nullable
    private static Metadata l(cq2 cq2Var, int i) {
        cq2Var.T(8);
        ArrayList arrayList = new ArrayList();
        while (cq2Var.f() < i) {
            Metadata.Entry entryC = ha2.c(cq2Var);
            if (entryC != null) {
                arrayList.add(entryC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> m(cq2 cq2Var) {
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        cq2Var.T(iC == 0 ? 8 : 16);
        long jH = cq2Var.H();
        cq2Var.T(iC == 0 ? 4 : 8);
        int iL = cq2Var.L();
        return Pair.create(Long.valueOf(jH), "" + ((char) (((iL >> 10) & 31) + 96)) + ((char) (((iL >> 5) & 31) + 96)) + ((char) ((iL & 31) + 96)));
    }

    @Nullable
    public static Metadata n(pg.a aVar) {
        pg.b bVarG = aVar.g(1751411826);
        pg.b bVarG2 = aVar.g(1801812339);
        pg.b bVarG3 = aVar.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || k(bVarG.f25239b) != 1835299937) {
            return null;
        }
        cq2 cq2Var = bVarG2.f25239b;
        cq2Var.S(12);
        int iO = cq2Var.o();
        String[] strArr = new String[iO];
        for (int i = 0; i < iO; i++) {
            int iO2 = cq2Var.o();
            cq2Var.T(4);
            strArr[i] = cq2Var.C(iO2 - 8);
        }
        cq2 cq2Var2 = bVarG3.f25239b;
        cq2Var2.S(8);
        ArrayList arrayList = new ArrayList();
        while (cq2Var2.a() > 8) {
            int iF = cq2Var2.f();
            int iO3 = cq2Var2.o();
            int iO4 = cq2Var2.o() - 1;
            if (iO4 < 0 || iO4 >= iO) {
                yy1.i("AtomParsers", "Skipped metadata with unknown key index: " + iO4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryF = ha2.f(cq2Var2, iF + iO3, strArr[iO4]);
                if (mdtaMetadataEntryF != null) {
                    arrayList.add(mdtaMetadataEntryF);
                }
            }
            cq2Var2.S(iF + iO3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void o(cq2 cq2Var, int i, int i2, int i3, d dVar) {
        cq2Var.S(i2 + 8 + 8);
        if (i == 1835365492) {
            cq2Var.z();
            String strZ = cq2Var.z();
            if (strZ != null) {
                dVar.f25554b = new v0.b().T(i3).g0(strZ).G();
            }
        }
    }

    private static long p(cq2 cq2Var) {
        cq2Var.S(8);
        cq2Var.T(pg.c(cq2Var.o()) != 0 ? 16 : 8);
        return cq2Var.H();
    }

    private static float q(cq2 cq2Var, int i) {
        cq2Var.S(i + 8);
        return cq2Var.J() / cq2Var.J();
    }

    @Nullable
    private static byte[] r(cq2 cq2Var, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            cq2Var.S(i3);
            int iO = cq2Var.o();
            if (cq2Var.o() == 1886547818) {
                return Arrays.copyOfRange(cq2Var.e(), i3, iO + i3);
            }
            i3 += iO;
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, uy3> s(cq2 cq2Var, int i, int i2) throws ParserException {
        Pair<Integer, uy3> pairG;
        int iF = cq2Var.f();
        while (iF - i < i2) {
            cq2Var.S(iF);
            int iO = cq2Var.o();
            qs0.a(iO > 0, "childAtomSize must be positive");
            if (cq2Var.o() == 1936289382 && (pairG = g(cq2Var, iF, iO)) != null) {
                return pairG;
            }
            iF += iO;
        }
        return null;
    }

    @Nullable
    private static uy3 t(cq2 cq2Var, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            cq2Var.S(i5);
            int iO = cq2Var.o();
            if (cq2Var.o() == 1952804451) {
                int iC = pg.c(cq2Var.o());
                cq2Var.T(1);
                if (iC == 0) {
                    cq2Var.T(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iF = cq2Var.F();
                    i3 = iF & 15;
                    i4 = (iF & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) >> 4;
                }
                boolean z = cq2Var.F() == 1;
                int iF2 = cq2Var.F();
                byte[] bArr2 = new byte[16];
                cq2Var.j(bArr2, 0, 16);
                if (z && iF2 == 0) {
                    int iF3 = cq2Var.F();
                    bArr = new byte[iF3];
                    cq2Var.j(bArr, 0, iF3);
                }
                return new uy3(z, str, iF2, bArr2, i4, i3, bArr);
            }
            i5 += iO;
        }
    }

    @Nullable
    private static Metadata u(cq2 cq2Var, int i) {
        cq2Var.T(12);
        while (cq2Var.f() < i) {
            int iF = cq2Var.f();
            int iO = cq2Var.o();
            if (cq2Var.o() == 1935766900) {
                if (iO < 14) {
                    return null;
                }
                cq2Var.T(5);
                int iF2 = cq2Var.F();
                if (iF2 != 12 && iF2 != 13) {
                    return null;
                }
                float f2 = iF2 == 12 ? 240.0f : 120.0f;
                cq2Var.T(1);
                return new Metadata(new SmtaMetadataEntry(f2, cq2Var.F()));
            }
            cq2Var.S(iF + iO);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0424 A[EDGE_INSN: B:211:0x0424->B:170:0x0424 BREAK  A[LOOP:2: B:153:0x03c3->B:169:0x041d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static dz3 v(ty3 ty3Var, pg.a aVar, o41 o41Var) throws ParserException {
        c fVar;
        boolean z;
        int iJ;
        int iJ2;
        int iJ3;
        int iB;
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        int i6;
        ty3 ty3Var2;
        int i7;
        long[] jArr;
        int[] iArr;
        int i8;
        long j;
        long[] jArr2;
        int[] iArr2;
        int iO;
        int i9;
        long[] jArr3;
        int i10;
        int i11;
        long[] jArr4;
        int i12;
        boolean z4;
        int i13;
        long[] jArr5;
        int i14;
        long[] jArr6;
        int[] iArr3;
        int i15;
        boolean z5;
        int i16;
        int i17;
        pg.b bVarG = aVar.g(1937011578);
        if (bVarG != null) {
            fVar = new e(bVarG, ty3Var.f);
        } else {
            pg.b bVarG2 = aVar.g(1937013298);
            if (bVarG2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            fVar = new f(bVarG2);
        }
        int iC = fVar.c();
        if (iC == 0) {
            return new dz3(ty3Var, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        pg.b bVarG3 = aVar.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (pg.b) mf.e(aVar.g(1668232756));
            z = true;
        } else {
            z = false;
        }
        cq2 cq2Var = bVarG3.f25239b;
        cq2 cq2Var2 = ((pg.b) mf.e(aVar.g(1937011555))).f25239b;
        cq2 cq2Var3 = ((pg.b) mf.e(aVar.g(1937011827))).f25239b;
        pg.b bVarG4 = aVar.g(1937011571);
        cq2 cq2Var4 = bVarG4 != null ? bVarG4.f25239b : null;
        pg.b bVarG5 = aVar.g(1668576371);
        cq2 cq2Var5 = bVarG5 != null ? bVarG5.f25239b : null;
        a aVar2 = new a(cq2Var2, cq2Var, z);
        cq2Var3.S(12);
        int iJ4 = cq2Var3.J() - 1;
        int iJ5 = cq2Var3.J();
        int iJ6 = cq2Var3.J();
        if (cq2Var5 != null) {
            cq2Var5.S(12);
            iJ = cq2Var5.J();
        } else {
            iJ = 0;
        }
        if (cq2Var4 != null) {
            cq2Var4.S(12);
            iJ2 = cq2Var4.J();
            if (iJ2 > 0) {
                iJ3 = cq2Var4.J() - 1;
                iB = fVar.b();
                String str = ty3Var.f.l;
                if (iB == -1 && (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iJ4 == 0 && iJ == 0 && iJ2 == 0)) {
                    i = iJ2;
                    z2 = true;
                } else {
                    i = iJ2;
                    z2 = false;
                }
                if (z2) {
                    long[] jArrCopyOf = new long[iC];
                    int[] iArrCopyOf = new int[iC];
                    long[] jArrCopyOf2 = new long[iC];
                    int[] iArrCopyOf2 = new int[iC];
                    int iJ7 = iJ3;
                    int i18 = 0;
                    int i19 = 0;
                    int iO2 = 0;
                    int i20 = 0;
                    int iJ8 = 0;
                    long j2 = 0;
                    long j3 = 0;
                    int i21 = iJ;
                    int i22 = iJ6;
                    int i23 = iJ5;
                    int i24 = iJ4;
                    int i25 = i;
                    while (true) {
                        i2 = i24;
                        if (i18 >= iC) {
                            i3 = i23;
                            i4 = iO2;
                            i5 = i20;
                            break;
                        }
                        long j4 = j3;
                        int i26 = i20;
                        boolean zA = true;
                        while (i26 == 0) {
                            zA = aVar2.a();
                            if (!zA) {
                                break;
                            }
                            int i27 = i23;
                            long j5 = aVar2.d;
                            i26 = aVar2.f25549c;
                            j4 = j5;
                            i23 = i27;
                            i22 = i22;
                            iC = iC;
                        }
                        int i28 = iC;
                        i3 = i23;
                        int i29 = i22;
                        if (!zA) {
                            yy1.i("AtomParsers", "Unexpected end of chunk data");
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i18);
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i18);
                            iC = i18;
                            i4 = iO2;
                            i5 = i26;
                            break;
                        }
                        if (cq2Var5 != null) {
                            while (iJ8 == 0 && i21 > 0) {
                                iJ8 = cq2Var5.J();
                                iO2 = cq2Var5.o();
                                i21--;
                            }
                            iJ8--;
                        }
                        int i30 = iO2;
                        jArrCopyOf[i18] = j4;
                        int iA = fVar.a();
                        iArrCopyOf[i18] = iA;
                        if (iA > i19) {
                            i19 = iA;
                        }
                        jArrCopyOf2[i18] = j2 + ((long) i30);
                        iArrCopyOf2[i18] = cq2Var4 == null ? 1 : 0;
                        if (i18 == iJ7) {
                            iArrCopyOf2[i18] = 1;
                            i25--;
                            if (i25 > 0) {
                                iJ7 = ((cq2) mf.e(cq2Var4)).J() - 1;
                            }
                        }
                        int i31 = iJ7;
                        j2 += (long) i29;
                        int iJ9 = i3 - 1;
                        if (iJ9 != 0 || i2 <= 0) {
                            iO = i29;
                            i9 = i2;
                        } else {
                            iJ9 = cq2Var3.J();
                            iO = cq2Var3.o();
                            i9 = i2 - 1;
                        }
                        int i32 = iJ9;
                        long j6 = j4 + ((long) iArrCopyOf[i18]);
                        i20 = i26 - 1;
                        i18++;
                        j3 = j6;
                        iJ7 = i31;
                        i22 = iO;
                        iC = i28;
                        iO2 = i30;
                        i24 = i9;
                        i23 = i32;
                    }
                    long j7 = j2 + ((long) i4);
                    if (cq2Var5 != null) {
                        while (i21 > 0) {
                            if (cq2Var5.J() != 0) {
                                z3 = false;
                                break;
                            }
                            cq2Var5.o();
                            i21--;
                        }
                        z3 = true;
                        if (i25 != 0 && i3 == 0 && i5 == 0 && i2 == 0) {
                            i6 = iJ8;
                            if (i6 == 0 && z3) {
                                ty3Var2 = ty3Var;
                            }
                            i7 = iC;
                            jArr = jArrCopyOf;
                            iArr = iArrCopyOf;
                            i8 = i19;
                            j = j7;
                            jArr2 = jArrCopyOf2;
                            iArr2 = iArrCopyOf2;
                        } else {
                            i6 = iJ8;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("Inconsistent stbl box for track ");
                        ty3Var2 = ty3Var;
                        sb.append(ty3Var2.f26621a);
                        sb.append(": remainingSynchronizationSamples ");
                        sb.append(i25);
                        sb.append(", remainingSamplesAtTimestampDelta ");
                        sb.append(i3);
                        sb.append(", remainingSamplesInChunk ");
                        sb.append(i5);
                        sb.append(", remainingTimestampDeltaChanges ");
                        sb.append(i2);
                        sb.append(", remainingSamplesAtTimestampOffset ");
                        sb.append(i6);
                        sb.append(z3 ? ", ctts invalid" : "");
                        yy1.i("AtomParsers", sb.toString());
                        i7 = iC;
                        jArr = jArrCopyOf;
                        iArr = iArrCopyOf;
                        i8 = i19;
                        j = j7;
                        jArr2 = jArrCopyOf2;
                        iArr2 = iArrCopyOf2;
                    } else {
                        z3 = true;
                        if (i25 != 0) {
                            i6 = iJ8;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Inconsistent stbl box for track ");
                            ty3Var2 = ty3Var;
                            sb2.append(ty3Var2.f26621a);
                            sb2.append(": remainingSynchronizationSamples ");
                            sb2.append(i25);
                            sb2.append(", remainingSamplesAtTimestampDelta ");
                            sb2.append(i3);
                            sb2.append(", remainingSamplesInChunk ");
                            sb2.append(i5);
                            sb2.append(", remainingTimestampDeltaChanges ");
                            sb2.append(i2);
                            sb2.append(", remainingSamplesAtTimestampOffset ");
                            sb2.append(i6);
                            sb2.append(z3 ? ", ctts invalid" : "");
                            yy1.i("AtomParsers", sb2.toString());
                            i7 = iC;
                            jArr = jArrCopyOf;
                            iArr = iArrCopyOf;
                            i8 = i19;
                            j = j7;
                            jArr2 = jArrCopyOf2;
                            iArr2 = iArrCopyOf2;
                        }
                    }
                } else {
                    int i33 = aVar2.f25547a;
                    long[] jArr7 = new long[i33];
                    int[] iArr4 = new int[i33];
                    while (aVar2.a()) {
                        int i34 = aVar2.f25548b;
                        jArr7[i34] = aVar2.d;
                        iArr4[i34] = aVar2.f25549c;
                    }
                    ux0.b bVarA = ux0.a(iB, jArr7, iArr4, iJ6);
                    long[] jArr8 = bVarA.f26924a;
                    int[] iArr5 = bVarA.f26925b;
                    int i35 = bVarA.f26926c;
                    long[] jArr9 = bVarA.d;
                    int[] iArr6 = bVarA.e;
                    long j8 = bVarA.f;
                    ty3Var2 = ty3Var;
                    i7 = iC;
                    jArr = jArr8;
                    iArr = iArr5;
                    i8 = i35;
                    iArr2 = iArr6;
                    j = j8;
                    jArr2 = jArr9;
                }
                long jR0 = p54.R0(j, C.MICROS_PER_SECOND, ty3Var2.f26623c);
                jArr3 = ty3Var2.h;
                if (jArr3 != null) {
                    p54.T0(jArr2, C.MICROS_PER_SECOND, ty3Var2.f26623c);
                    return new dz3(ty3Var, jArr, iArr, i8, jArr2, iArr2, jR0);
                }
                if (jArr3.length == 1 && ty3Var2.f26622b == 1 && jArr2.length >= 2) {
                    long j9 = ((long[]) mf.e(ty3Var2.i))[0];
                    long jR02 = j9 + p54.R0(ty3Var2.h[0], ty3Var2.f26623c, ty3Var2.d);
                    i10 = i7;
                    if (b(jArr2, j, j9, jR02)) {
                        long jR03 = p54.R0(j9 - jArr2[0], ty3Var2.f.z, ty3Var2.f26623c);
                        i11 = i8;
                        long jR04 = p54.R0(j - jR02, ty3Var2.f.z, ty3Var2.f26623c);
                        if ((jR03 != 0 || jR04 != 0) && jR03 <= 2147483647L && jR04 <= 2147483647L) {
                            o41Var.f24725a = (int) jR03;
                            o41Var.f24726b = (int) jR04;
                            p54.T0(jArr2, C.MICROS_PER_SECOND, ty3Var2.f26623c);
                            return new dz3(ty3Var, jArr, iArr, i11, jArr2, iArr2, p54.R0(ty3Var2.h[0], C.MICROS_PER_SECOND, ty3Var2.d));
                        }
                    }
                    jArr4 = ty3Var2.h;
                    if (jArr4.length != 1 && jArr4[0] == 0) {
                        long j10 = ((long[]) mf.e(ty3Var2.i))[0];
                        for (int i36 = 0; i36 < jArr2.length; i36++) {
                            jArr2[i36] = p54.R0(jArr2[i36] - j10, C.MICROS_PER_SECOND, ty3Var2.f26623c);
                        }
                        return new dz3(ty3Var, jArr, iArr, i11, jArr2, iArr2, p54.R0(j - j10, C.MICROS_PER_SECOND, ty3Var2.f26623c));
                    }
                    boolean z6 = ty3Var2.f26622b != 1;
                    int[] iArr7 = new int[jArr4.length];
                    int[] iArr8 = new int[jArr4.length];
                    long[] jArr10 = (long[]) mf.e(ty3Var2.i);
                    i12 = 0;
                    z4 = false;
                    int i37 = 0;
                    i13 = 0;
                    while (true) {
                        jArr5 = ty3Var2.h;
                        if (i12 < jArr5.length) {
                            break;
                        }
                        long[] jArr11 = jArr;
                        int[] iArr9 = iArr;
                        long j11 = jArr10[i12];
                        if (j11 != -1) {
                            int i38 = i13;
                            boolean z7 = z4;
                            int i39 = i37;
                            long jR05 = p54.R0(jArr5[i12], ty3Var2.f26623c, ty3Var2.d);
                            iArr7[i12] = p54.i(jArr2, j11, true, true);
                            iArr8[i12] = p54.e(jArr2, j11 + jR05, z6, false);
                            while (true) {
                                i17 = iArr7[i12];
                                i16 = iArr8[i12];
                                if (i17 >= i16 || (iArr2[i17] & 1) != 0) {
                                    break;
                                }
                                iArr7[i12] = i17 + 1;
                            }
                            i37 = i39 + (i16 - i17);
                            z5 = z7 | (i38 != i17);
                        } else {
                            z5 = z4;
                            i16 = i13;
                        }
                        i12++;
                        z4 = z5;
                        i13 = i16;
                        jArr = jArr11;
                        iArr = iArr9;
                    }
                    long[] jArr12 = jArr;
                    int[] iArr10 = iArr;
                    boolean z8 = z4;
                    i14 = 0;
                    boolean z9 = z8 | (i37 != i10);
                    long[] jArr13 = !z9 ? new long[i37] : jArr12;
                    int[] iArr11 = !z9 ? new int[i37] : iArr10;
                    int i40 = !z9 ? 0 : i11;
                    int[] iArr12 = !z9 ? new int[i37] : iArr2;
                    long[] jArr14 = new long[i37];
                    int i41 = i40;
                    int[] iArr13 = iArr10;
                    long j12 = 0;
                    int i42 = 0;
                    while (i14 < ty3Var2.h.length) {
                        long j13 = ty3Var2.i[i14];
                        int i43 = iArr7[i14];
                        int[] iArr14 = iArr7;
                        int i44 = iArr8[i14];
                        int[] iArr15 = iArr8;
                        if (z9) {
                            int i45 = i44 - i43;
                            System.arraycopy(jArr12, i43, jArr13, i42, i45);
                            jArr6 = jArr12;
                            iArr3 = iArr13;
                            System.arraycopy(iArr3, i43, iArr11, i42, i45);
                            System.arraycopy(iArr2, i43, iArr12, i42, i45);
                        } else {
                            jArr6 = jArr12;
                            iArr3 = iArr13;
                        }
                        int i46 = i41;
                        while (i43 < i44) {
                            int i47 = i46;
                            int i48 = i44;
                            long[] jArr15 = jArr2;
                            int[] iArr16 = iArr2;
                            int[] iArr17 = iArr12;
                            long j14 = j12;
                            jArr14[i42] = p54.R0(j12, C.MICROS_PER_SECOND, ty3Var2.d) + p54.R0(Math.max(0L, jArr2[i43] - j13), C.MICROS_PER_SECOND, ty3Var2.f26623c);
                            if (z9) {
                                i15 = i47;
                                if (iArr11[i42] > i15) {
                                    i46 = iArr3[i43];
                                }
                                i42++;
                                i43++;
                                i44 = i48;
                                j12 = j14;
                                jArr2 = jArr15;
                                iArr2 = iArr16;
                                iArr12 = iArr17;
                            } else {
                                i15 = i47;
                            }
                            i46 = i15;
                            i42++;
                            i43++;
                            i44 = i48;
                            j12 = j14;
                            jArr2 = jArr15;
                            iArr2 = iArr16;
                            iArr12 = iArr17;
                        }
                        long[] jArr16 = jArr2;
                        long j15 = j12 + ty3Var2.h[i14];
                        i14++;
                        i41 = i46;
                        iArr13 = iArr3;
                        j12 = j15;
                        iArr7 = iArr14;
                        jArr2 = jArr16;
                        iArr2 = iArr2;
                        iArr8 = iArr15;
                        jArr12 = jArr6;
                        iArr12 = iArr12;
                    }
                    return new dz3(ty3Var, jArr13, iArr11, i41, jArr14, iArr12, p54.R0(j12, C.MICROS_PER_SECOND, ty3Var2.d));
                }
                i10 = i7;
                i11 = i8;
                jArr4 = ty3Var2.h;
                if (jArr4.length != 1) {
                }
                if (ty3Var2.f26622b != 1) {
                }
                int[] iArr72 = new int[jArr4.length];
                int[] iArr82 = new int[jArr4.length];
                long[] jArr102 = (long[]) mf.e(ty3Var2.i);
                i12 = 0;
                z4 = false;
                int i372 = 0;
                i13 = 0;
                while (true) {
                    jArr5 = ty3Var2.h;
                    if (i12 < jArr5.length) {
                    }
                    i12++;
                    z4 = z5;
                    i13 = i16;
                    jArr = jArr11;
                    iArr = iArr9;
                }
                long[] jArr122 = jArr;
                int[] iArr102 = iArr;
                boolean z82 = z4;
                i14 = 0;
                boolean z92 = z82 | (i372 != i10);
                if (!z92) {
                }
                if (!z92) {
                }
                if (!z92) {
                }
                if (!z92) {
                }
                long[] jArr142 = new long[i372];
                int i412 = i40;
                int[] iArr132 = iArr102;
                long j122 = 0;
                int i422 = 0;
                while (i14 < ty3Var2.h.length) {
                }
                return new dz3(ty3Var, jArr13, iArr11, i412, jArr142, iArr12, p54.R0(j122, C.MICROS_PER_SECOND, ty3Var2.d));
            }
            cq2Var4 = null;
        } else {
            iJ2 = 0;
        }
        iJ3 = -1;
        iB = fVar.b();
        String str2 = ty3Var.f.l;
        if (iB == -1) {
            i = iJ2;
            z2 = false;
        }
        if (z2) {
        }
        long jR06 = p54.R0(j, C.MICROS_PER_SECOND, ty3Var2.f26623c);
        jArr3 = ty3Var2.h;
        if (jArr3 != null) {
        }
    }

    private static d w(cq2 cq2Var, int i, int i2, String str, @Nullable DrmInitData drmInitData, boolean z) throws ParserException {
        int i3;
        cq2Var.S(12);
        int iO = cq2Var.o();
        d dVar = new d(iO);
        for (int i4 = 0; i4 < iO; i4++) {
            int iF = cq2Var.f();
            int iO2 = cq2Var.o();
            qs0.a(iO2 > 0, "childAtomSize must be positive");
            int iO3 = cq2Var.o();
            if (iO3 == 1635148593 || iO3 == 1635148595 || iO3 == 1701733238 || iO3 == 1831958048 || iO3 == 1836070006 || iO3 == 1752589105 || iO3 == 1751479857 || iO3 == 1932670515 || iO3 == 1211250227 || iO3 == 1987063864 || iO3 == 1987063865 || iO3 == 1635135537 || iO3 == 1685479798 || iO3 == 1685479729 || iO3 == 1685481573 || iO3 == 1685481521) {
                i3 = iF;
                D(cq2Var, iO3, i3, iO2, i, i2, drmInitData, dVar, i4);
            } else if (iO3 == 1836069985 || iO3 == 1701733217 || iO3 == 1633889587 || iO3 == 1700998451 || iO3 == 1633889588 || iO3 == 1835823201 || iO3 == 1685353315 || iO3 == 1685353317 || iO3 == 1685353320 || iO3 == 1685353324 || iO3 == 1685353336 || iO3 == 1935764850 || iO3 == 1935767394 || iO3 == 1819304813 || iO3 == 1936684916 || iO3 == 1953984371 || iO3 == 778924082 || iO3 == 778924083 || iO3 == 1835557169 || iO3 == 1835560241 || iO3 == 1634492771 || iO3 == 1634492791 || iO3 == 1970037111 || iO3 == 1332770163 || iO3 == 1716281667) {
                i3 = iF;
                f(cq2Var, iO3, iF, iO2, i, str, z, drmInitData, dVar, i4);
            } else {
                if (iO3 == 1414810956 || iO3 == 1954034535 || iO3 == 2004251764 || iO3 == 1937010800 || iO3 == 1664495672) {
                    x(cq2Var, iO3, iF, iO2, i, str, dVar);
                } else if (iO3 == 1835365492) {
                    o(cq2Var, iO3, iF, i, dVar);
                } else if (iO3 == 1667329389) {
                    dVar.f25554b = new v0.b().T(i).g0("application/x-camera-motion").G();
                }
                i3 = iF;
            }
            cq2Var.S(i3 + iO2);
        }
        return dVar;
    }

    private static void x(cq2 cq2Var, int i, int i2, int i3, int i4, String str, d dVar) {
        cq2Var.S(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j = LocationRequestCompat.PASSIVE_INTERVAL;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                cq2Var.j(bArr, 0, i5);
                immutableListOf = ImmutableList.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f25554b = new v0.b().T(i4).g0(str2).X(str).k0(j).V(immutableListOf).G();
    }

    private static g y(cq2 cq2Var) {
        boolean z;
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        cq2Var.T(iC == 0 ? 8 : 16);
        int iO = cq2Var.o();
        cq2Var.T(4);
        int iF = cq2Var.f();
        int i = iC == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            }
            if (cq2Var.e()[iF + i3] != -1) {
                z = false;
                break;
            }
            i3++;
        }
        long j = -9223372036854775807L;
        if (z) {
            cq2Var.T(i);
        } else {
            long jH = iC == 0 ? cq2Var.H() : cq2Var.K();
            if (jH != 0) {
                j = jH;
            }
        }
        cq2Var.T(16);
        int iO2 = cq2Var.o();
        int iO3 = cq2Var.o();
        cq2Var.T(4);
        int iO4 = cq2Var.o();
        int iO5 = cq2Var.o();
        if (iO2 == 0 && iO3 == 65536 && iO4 == -65536 && iO5 == 0) {
            i2 = 90;
        } else if (iO2 == 0 && iO3 == -65536 && iO4 == 65536 && iO5 == 0) {
            i2 = 270;
        } else if (iO2 == -65536 && iO3 == 0 && iO4 == 0 && iO5 == -65536) {
            i2 = 180;
        }
        return new g(iO, j, i2);
    }

    @Nullable
    private static ty3 z(pg.a aVar, pg.b bVar, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        pg.b bVar2;
        long j2;
        long[] jArr;
        long[] jArr2;
        pg.a aVarF;
        Pair<long[], long[]> pairH;
        pg.a aVar2 = (pg.a) mf.e(aVar.f(1835297121));
        int iD = d(k(((pg.b) mf.e(aVar2.g(1751411826))).f25239b));
        if (iD == -1) {
            return null;
        }
        g gVarY = y(((pg.b) mf.e(aVar.g(1953196132))).f25239b);
        if (j == -9223372036854775807L) {
            bVar2 = bVar;
            j2 = gVarY.f25563b;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long jP = p(bVar2.f25239b);
        long jR0 = j2 != -9223372036854775807L ? p54.R0(j2, C.MICROS_PER_SECOND, jP) : -9223372036854775807L;
        pg.a aVar3 = (pg.a) mf.e(((pg.a) mf.e(aVar2.f(1835626086))).f(1937007212));
        Pair<Long, String> pairM = m(((pg.b) mf.e(aVar2.g(1835296868))).f25239b);
        pg.b bVarG = aVar3.g(1937011556);
        if (bVarG == null) {
            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarW = w(bVarG.f25239b, gVarY.f25562a, gVarY.f25564c, (String) pairM.second, drmInitData, z2);
        if (z || (aVarF = aVar.f(1701082227)) == null || (pairH = h(aVarF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairH.first;
            jArr2 = (long[]) pairH.second;
            jArr = jArr3;
        }
        if (dVarW.f25554b == null) {
            return null;
        }
        return new ty3(gVarY.f25562a, iD, ((Long) pairM.first).longValue(), jP, jR0, dVarW.f25554b, dVarW.d, dVarW.f25553a, dVarW.f25555c, jArr, jArr2);
    }
}
