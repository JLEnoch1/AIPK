package i1;

import android.util.Pair;
import c1.t;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.audio.d1;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import i1.a;
import i1.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n1.a;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f11081a = s0.h0("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f11086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final y f11087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final y f11088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f11089h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f11090i;

        public a(y yVar, y yVar2, boolean z5) {
            this.f11088g = yVar;
            this.f11087f = yVar2;
            this.f11086e = z5;
            yVar2.M(12);
            this.f11082a = yVar2.E();
            yVar.M(12);
            this.f11090i = yVar.E();
            com.google.android.exoplayer2.util.a.h(yVar.k() == 1, "first_chunk must be 1");
            this.f11083b = -1;
        }

        public boolean a() {
            int i6 = this.f11083b + 1;
            this.f11083b = i6;
            if (i6 == this.f11082a) {
                return false;
            }
            this.f11085d = this.f11086e ? this.f11087f.F() : this.f11087f.C();
            if (this.f11083b == this.f11089h) {
                this.f11084c = this.f11088g.E();
                this.f11088g.N(4);
                int i7 = this.f11090i - 1;
                this.f11090i = i7;
                this.f11089h = i7 > 0 ? this.f11088g.E() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: i1.b$b, reason: collision with other inner class name */
    private interface InterfaceC0178b {
        int a();

        int b();

        int c();
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p[] f11091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.android.exoplayer2.s0 f11092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11093c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11094d = 0;

        public c(int i6) {
            this.f11091a = new p[i6];
        }
    }

    static final class d implements InterfaceC0178b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f11097c;

        public d(a.b bVar) {
            y yVar = bVar.f11080b;
            this.f11097c = yVar;
            yVar.M(12);
            int iE = yVar.E();
            this.f11095a = iE == 0 ? -1 : iE;
            this.f11096b = yVar.E();
        }

        @Override // i1.b.InterfaceC0178b
        public int a() {
            return this.f11095a;
        }

        @Override // i1.b.InterfaceC0178b
        public int b() {
            return this.f11096b;
        }

        @Override // i1.b.InterfaceC0178b
        public int c() {
            int i6 = this.f11095a;
            return i6 == -1 ? this.f11097c.E() : i6;
        }
    }

    static final class e implements InterfaceC0178b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f11098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11102e;

        public e(a.b bVar) {
            y yVar = bVar.f11080b;
            this.f11098a = yVar;
            yVar.M(12);
            this.f11100c = yVar.E() & 255;
            this.f11099b = yVar.E();
        }

        @Override // i1.b.InterfaceC0178b
        public int a() {
            return -1;
        }

        @Override // i1.b.InterfaceC0178b
        public int b() {
            return this.f11099b;
        }

        @Override // i1.b.InterfaceC0178b
        public int c() {
            int i6 = this.f11100c;
            if (i6 == 8) {
                return this.f11098a.A();
            }
            if (i6 == 16) {
                return this.f11098a.G();
            }
            int i7 = this.f11101d;
            this.f11101d = i7 + 1;
            if (i7 % 2 != 0) {
                return this.f11102e & 15;
            }
            int iA = this.f11098a.A();
            this.f11102e = iA;
            return (iA & 240) >> 4;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11105c;

        public f(int i6, long j6, int i7) {
            this.f11103a = i6;
            this.f11104b = j6;
            this.f11105c = i7;
        }
    }

    private static void A(y yVar, int i6, int i7, int i8, int i9, int i10, com.google.android.exoplayer2.drm.k kVar, c cVar, int i11) throws f1 {
        com.google.android.exoplayer2.drm.k kVar2;
        List list;
        String str;
        List list2;
        String str2;
        int i12 = i7;
        com.google.android.exoplayer2.drm.k kVarG = kVar;
        yVar.M(i12 + 8 + 8);
        yVar.N(16);
        int iG = yVar.G();
        int iG2 = yVar.G();
        yVar.N(50);
        int iD = yVar.d();
        String str3 = null;
        int iIntValue = i6;
        if (iIntValue == 1701733238) {
            Pair pairQ = q(yVar, i12, i8);
            if (pairQ != null) {
                iIntValue = ((Integer) pairQ.first).intValue();
                kVarG = kVarG == null ? null : kVarG.g(((p) pairQ.second).f11204b);
                cVar.f11091a[i11] = (p) pairQ.second;
            }
            yVar.M(iD);
        }
        byte[] bArrP = null;
        List listOf = null;
        String str4 = null;
        float fO = 1.0f;
        int i13 = -1;
        boolean z5 = false;
        while (true) {
            if (iD - i12 >= i8) {
                kVar2 = kVarG;
                list = listOf;
                break;
            }
            yVar.M(iD);
            int iD2 = yVar.d();
            kVar2 = kVarG;
            int iK = yVar.k();
            if (iK == 0) {
                list = listOf;
                if (yVar.d() - i12 == i8) {
                    break;
                }
            } else {
                list = listOf;
            }
            com.google.android.exoplayer2.util.a.h(iK > 0, "childAtomSize should be positive");
            int iK2 = yVar.k();
            if (iK2 == 1635148611) {
                com.google.android.exoplayer2.util.a.g(str4 == null);
                yVar.M(iD2 + 8);
                s2.a aVarB = s2.a.b(yVar);
                list2 = aVarB.f13434a;
                cVar.f11093c = aVarB.f13435b;
                if (!z5) {
                    fO = aVarB.f13438e;
                }
                str2 = "video/avc";
            } else if (iK2 == 1752589123) {
                com.google.android.exoplayer2.util.a.g(str4 == null);
                yVar.M(iD2 + 8);
                s2.e eVarA = s2.e.a(yVar);
                list2 = eVarA.f13457a;
                cVar.f11093c = eVarA.f13458b;
                str2 = "video/hevc";
            } else {
                if (iK2 == 1685480259 || iK2 == 1685485123) {
                    s2.c cVarA = s2.c.a(yVar);
                    if (cVarA != null) {
                        str3 = cVarA.f13446c;
                        str4 = "video/dolby-vision";
                    }
                } else {
                    if (iK2 == 1987076931) {
                        com.google.android.exoplayer2.util.a.g(str4 == null);
                        str = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    } else if (iK2 == 1635135811) {
                        com.google.android.exoplayer2.util.a.g(str4 == null);
                        str = "video/av01";
                    } else if (iK2 == 1681012275) {
                        com.google.android.exoplayer2.util.a.g(str4 == null);
                        str = "video/3gpp";
                    } else {
                        if (iK2 == 1702061171) {
                            com.google.android.exoplayer2.util.a.g(str4 == null);
                            Pair pairG = g(yVar, iD2);
                            String str5 = (String) pairG.first;
                            byte[] bArr = (byte[]) pairG.second;
                            listOf = bArr != null ? com.google.common.collect.y.of(bArr) : list;
                            str4 = str5;
                        } else if (iK2 == 1885434736) {
                            listOf = list;
                            fO = o(yVar, iD2);
                            z5 = true;
                        } else if (iK2 == 1937126244) {
                            listOf = list;
                            bArrP = p(yVar, iD2, iK);
                        } else if (iK2 == 1936995172) {
                            int iA = yVar.A();
                            yVar.N(3);
                            if (iA == 0) {
                                int iA2 = yVar.A();
                                if (iA2 == 0) {
                                    listOf = list;
                                    i13 = 0;
                                } else if (iA2 == 1) {
                                    listOf = list;
                                    i13 = 1;
                                } else if (iA2 == 2) {
                                    listOf = list;
                                    i13 = 2;
                                } else if (iA2 == 3) {
                                    listOf = list;
                                    i13 = 3;
                                }
                            }
                        }
                        iD += iK;
                        i12 = i7;
                        kVarG = kVar2;
                    }
                    listOf = list;
                    str4 = str;
                    iD += iK;
                    i12 = i7;
                    kVarG = kVar2;
                }
                listOf = list;
                iD += iK;
                i12 = i7;
                kVarG = kVar2;
            }
            str4 = str2;
            listOf = list2;
            iD += iK;
            i12 = i7;
            kVarG = kVar2;
        }
        if (str4 == null) {
            return;
        }
        cVar.f11092b = new s0.b().R(i9).e0(str4).I(str3).j0(iG).Q(iG2).a0(fO).d0(i10).b0(bArrP).h0(i13).T(list).L(kVar2).E();
    }

    private static boolean a(long[] jArr, long j6, long j7, long j8) {
        int length = jArr.length - 1;
        return jArr[0] <= j7 && j7 < jArr[com.google.android.exoplayer2.util.s0.r(4, 0, length)] && jArr[com.google.android.exoplayer2.util.s0.r(jArr.length - 4, 0, length)] < j8 && j8 <= j6;
    }

    private static int b(y yVar, int i6, int i7) {
        int iD = yVar.d();
        while (iD - i6 < i7) {
            yVar.M(iD);
            int iK = yVar.k();
            com.google.android.exoplayer2.util.a.h(iK > 0, "childAtomSize should be positive");
            if (yVar.k() == 1702061171) {
                return iD;
            }
            iD += iK;
        }
        return -1;
    }

    private static int c(int i6) {
        if (i6 == 1936684398) {
            return 1;
        }
        if (i6 == 1986618469) {
            return 2;
        }
        if (i6 == 1952807028 || i6 == 1935832172 || i6 == 1937072756 || i6 == 1668047728) {
            return 3;
        }
        return i6 == 1835365473 ? 4 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void d(y yVar, int i6, int i7, int i8, int i9, String str, boolean z5, com.google.android.exoplayer2.drm.k kVar, c cVar, int i10) {
        int iG;
        int iIntValue;
        int iE;
        com.google.android.exoplayer2.drm.k kVarG;
        String str2;
        String str3;
        int i11;
        int i12;
        com.google.android.exoplayer2.s0 s0VarE;
        int i13 = i7;
        int i14 = i8;
        yVar.M(i13 + 8 + 8);
        if (z5) {
            iG = yVar.G();
            yVar.N(6);
        } else {
            yVar.N(8);
            iG = 0;
        }
        boolean z6 = true;
        if (iG == 0 || iG == 1) {
            int iG2 = yVar.G();
            yVar.N(6);
            int iB = yVar.B();
            if (iG == 1) {
                yVar.N(16);
            }
            iIntValue = iB;
            iE = iG2;
        } else {
            if (iG != 2) {
                return;
            }
            yVar.N(16);
            iIntValue = (int) Math.round(yVar.j());
            iE = yVar.E();
            yVar.N(20);
        }
        int iD = yVar.d();
        int iIntValue2 = i6;
        if (iIntValue2 == 1701733217) {
            Pair pairQ = q(yVar, i13, i14);
            if (pairQ != null) {
                iIntValue2 = ((Integer) pairQ.first).intValue();
                kVarG = kVar == null ? null : kVar.g(((p) pairQ.second).f11204b);
                cVar.f11091a[i10] = (p) pairQ.second;
            } else {
                kVarG = kVar;
            }
            yVar.M(iD);
        } else {
            kVarG = kVar;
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
        } else if (iIntValue2 == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue2 != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue2 == 1819304813 || iIntValue2 == 1936684916) {
                    i11 = 2;
                } else if (iIntValue2 == 1953984371) {
                    i11 = 268435456;
                } else if (iIntValue2 == 778924082 || iIntValue2 == 778924083) {
                    str2 = "audio/mpeg";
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
                } else {
                    i11 = -1;
                    str3 = null;
                }
                String str4 = str3;
                String str5 = null;
                List listOf = null;
                while (iD - i13 < i14) {
                    yVar.M(iD);
                    int iK = yVar.k();
                    if (iK <= 0) {
                        z6 = false;
                    }
                    com.google.android.exoplayer2.util.a.h(z6, "childAtomSize should be positive");
                    int iK2 = yVar.k();
                    if (iK2 == 1702061171) {
                        z6 = true;
                        i12 = 1702061171;
                    } else if (z5 && iK2 == 2002876005) {
                        i12 = 1702061171;
                        z6 = true;
                    } else {
                        if (iK2 == 1684103987) {
                            yVar.M(iD + 8);
                            s0VarE = com.google.android.exoplayer2.audio.b.c(yVar, Integer.toString(i9), str, kVarG);
                        } else if (iK2 == 1684366131) {
                            yVar.M(iD + 8);
                            s0VarE = com.google.android.exoplayer2.audio.b.g(yVar, Integer.toString(i9), str, kVarG);
                        } else if (iK2 == 1684103988) {
                            yVar.M(iD + 8);
                            s0VarE = com.google.android.exoplayer2.audio.c.b(yVar, Integer.toString(i9), str, kVarG);
                        } else if (iK2 == 1684305011) {
                            s0VarE = new s0.b().R(i9).e0(str4).H(iE).f0(iIntValue).L(kVarG).V(str).E();
                        } else {
                            if (iK2 == 1682927731) {
                                int i15 = iK - 8;
                                byte[] bArr = f11081a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + i15);
                                yVar.M(iD + 8);
                                yVar.i(bArrCopyOf, bArr.length, i15);
                                listOf = d1.a(bArrCopyOf);
                                z6 = true;
                            } else if (iK2 == 1684425825) {
                                int i16 = iK - 12;
                                byte[] bArr2 = new byte[i16 + 4];
                                bArr2[0] = 102;
                                z6 = true;
                                bArr2[1] = 76;
                                bArr2[2] = 97;
                                bArr2[3] = 67;
                                yVar.M(iD + 12);
                                yVar.i(bArr2, 4, i16);
                                listOf = com.google.common.collect.y.of(bArr2);
                            } else {
                                z6 = true;
                                if (iK2 == 1634492771) {
                                    int i17 = iK - 12;
                                    byte[] bArr3 = new byte[i17];
                                    yVar.M(iD + 12);
                                    yVar.i(bArr3, 0, i17);
                                    Pair pairF = com.google.android.exoplayer2.util.d.f(bArr3);
                                    iIntValue = ((Integer) pairF.first).intValue();
                                    int iIntValue3 = ((Integer) pairF.second).intValue();
                                    listOf = com.google.common.collect.y.of(bArr3);
                                    iE = iIntValue3;
                                }
                            }
                            iD += iK;
                            i13 = i7;
                            i14 = i8;
                        }
                        cVar.f11092b = s0VarE;
                        z6 = true;
                        iD += iK;
                        i13 = i7;
                        i14 = i8;
                    }
                    int iB2 = iK2 == i12 ? iD : b(yVar, iD, iK);
                    if (iB2 != -1) {
                        Pair pairG = g(yVar, iB2);
                        str4 = (String) pairG.first;
                        byte[] bArr4 = (byte[]) pairG.second;
                        if (bArr4 != null) {
                            if ("audio/mp4a-latm".equals(str4)) {
                                a.b bVarG = com.google.android.exoplayer2.audio.a.g(bArr4);
                                iIntValue = bVarG.f3442a;
                                iE = bVarG.f3443b;
                                str5 = bVarG.f3444c;
                            }
                            listOf = com.google.common.collect.y.of(bArr4);
                        }
                    }
                    iD += iK;
                    i13 = i7;
                    i14 = i8;
                }
                if (cVar.f11092b == null || str4 == null) {
                }
                cVar.f11092b = new s0.b().R(i9).e0(str4).I(str5).H(iE).f0(iIntValue).Y(i11).T(listOf).L(kVarG).V(str).E();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i11 = -1;
        String str42 = str3;
        String str52 = null;
        List listOf2 = null;
        while (iD - i13 < i14) {
        }
        if (cVar.f11092b == null) {
        }
    }

    static Pair e(y yVar, int i6, int i7) {
        int i8 = i6 + 8;
        String strX = null;
        Integer numValueOf = null;
        int i9 = -1;
        int i10 = 0;
        while (i8 - i6 < i7) {
            yVar.M(i8);
            int iK = yVar.k();
            int iK2 = yVar.k();
            if (iK2 == 1718775137) {
                numValueOf = Integer.valueOf(yVar.k());
            } else if (iK2 == 1935894637) {
                yVar.N(4);
                strX = yVar.x(4);
            } else if (iK2 == 1935894633) {
                i9 = i8;
                i10 = iK;
            }
            i8 += iK;
        }
        if (!"cenc".equals(strX) && !"cbc1".equals(strX) && !"cens".equals(strX) && !"cbcs".equals(strX)) {
            return null;
        }
        com.google.android.exoplayer2.util.a.j(numValueOf, "frma atom is mandatory");
        com.google.android.exoplayer2.util.a.h(i9 != -1, "schi atom is mandatory");
        return Pair.create(numValueOf, (p) com.google.android.exoplayer2.util.a.j(r(yVar, i9, i10, strX), "tenc atom is mandatory"));
    }

    private static Pair f(a.C0177a c0177a) {
        a.b bVarG = c0177a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        y yVar = bVarG.f11080b;
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        int iE = yVar.E();
        long[] jArr = new long[iE];
        long[] jArr2 = new long[iE];
        for (int i6 = 0; i6 < iE; i6++) {
            jArr[i6] = iC == 1 ? yVar.F() : yVar.C();
            jArr2[i6] = iC == 1 ? yVar.t() : yVar.k();
            if (yVar.w() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            yVar.N(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair g(y yVar, int i6) {
        yVar.M(i6 + 8 + 4);
        yVar.N(1);
        h(yVar);
        yVar.N(2);
        int iA = yVar.A();
        if ((iA & 128) != 0) {
            yVar.N(2);
        }
        if ((iA & 64) != 0) {
            yVar.N(yVar.G());
        }
        if ((iA & 32) != 0) {
            yVar.N(2);
        }
        yVar.N(1);
        h(yVar);
        String strF = com.google.android.exoplayer2.util.q.f(yVar.A());
        if ("audio/mpeg".equals(strF) || "audio/vnd.dts".equals(strF) || "audio/vnd.dts.hd".equals(strF)) {
            return Pair.create(strF, null);
        }
        yVar.N(12);
        yVar.N(1);
        int iH = h(yVar);
        byte[] bArr = new byte[iH];
        yVar.i(bArr, 0, iH);
        return Pair.create(strF, bArr);
    }

    private static int h(y yVar) {
        int iA = yVar.A();
        int i6 = iA & 127;
        while ((iA & 128) == 128) {
            iA = yVar.A();
            i6 = (i6 << 7) | (iA & 127);
        }
        return i6;
    }

    private static int i(y yVar) {
        yVar.M(16);
        return yVar.k();
    }

    private static n1.a j(y yVar, int i6) {
        yVar.N(8);
        ArrayList arrayList = new ArrayList();
        while (yVar.d() < i6) {
            a.b bVarC = i.c(yVar);
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new n1.a(arrayList);
    }

    private static Pair k(y yVar) {
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        yVar.N(iC == 0 ? 8 : 16);
        long jC = yVar.C();
        yVar.N(iC == 0 ? 4 : 8);
        int iG = yVar.G();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((iG >> 10) & 31) + 96));
        sb.append((char) (((iG >> 5) & 31) + 96));
        sb.append((char) ((iG & 31) + 96));
        return Pair.create(Long.valueOf(jC), sb.toString());
    }

    public static n1.a l(a.C0177a c0177a) {
        a.b bVarG = c0177a.g(1751411826);
        a.b bVarG2 = c0177a.g(1801812339);
        a.b bVarG3 = c0177a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || i(bVarG.f11080b) != 1835299937) {
            return null;
        }
        y yVar = bVarG2.f11080b;
        yVar.M(12);
        int iK = yVar.k();
        String[] strArr = new String[iK];
        for (int i6 = 0; i6 < iK; i6++) {
            int iK2 = yVar.k();
            yVar.N(4);
            strArr[i6] = yVar.x(iK2 - 8);
        }
        y yVar2 = bVarG3.f11080b;
        yVar2.M(8);
        ArrayList arrayList = new ArrayList();
        while (yVar2.a() > 8) {
            int iD = yVar2.d();
            int iK3 = yVar2.k();
            int iK4 = yVar2.k() - 1;
            if (iK4 < 0 || iK4 >= iK) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(iK4);
                com.google.android.exoplayer2.util.n.h("AtomParsers", sb.toString());
            } else {
                h hVarF = i.f(yVar2, iD + iK3, strArr[iK4]);
                if (hVarF != null) {
                    arrayList.add(hVarF);
                }
            }
            yVar2.M(iD + iK3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new n1.a(arrayList);
    }

    private static void m(y yVar, int i6, int i7, int i8, c cVar) {
        yVar.M(i7 + 8 + 8);
        if (i6 == 1835365492) {
            yVar.u();
            String strU = yVar.u();
            if (strU != null) {
                cVar.f11092b = new s0.b().R(i8).e0(strU).E();
            }
        }
    }

    private static long n(y yVar) {
        yVar.M(8);
        yVar.N(i1.a.c(yVar.k()) != 0 ? 16 : 8);
        return yVar.C();
    }

    private static float o(y yVar, int i6) {
        yVar.M(i6 + 8);
        return yVar.E() / yVar.E();
    }

    private static byte[] p(y yVar, int i6, int i7) {
        int i8 = i6 + 8;
        while (i8 - i6 < i7) {
            yVar.M(i8);
            int iK = yVar.k();
            if (yVar.k() == 1886547818) {
                return Arrays.copyOfRange(yVar.c(), i8, iK + i8);
            }
            i8 += iK;
        }
        return null;
    }

    private static Pair q(y yVar, int i6, int i7) {
        Pair pairE;
        int iD = yVar.d();
        while (iD - i6 < i7) {
            yVar.M(iD);
            int iK = yVar.k();
            com.google.android.exoplayer2.util.a.h(iK > 0, "childAtomSize should be positive");
            if (yVar.k() == 1936289382 && (pairE = e(yVar, iD, iK)) != null) {
                return pairE;
            }
            iD += iK;
        }
        return null;
    }

    private static p r(y yVar, int i6, int i7, String str) {
        int i8;
        int i9;
        int i10 = i6 + 8;
        while (true) {
            byte[] bArr = null;
            if (i10 - i6 >= i7) {
                return null;
            }
            yVar.M(i10);
            int iK = yVar.k();
            if (yVar.k() == 1952804451) {
                int iC = i1.a.c(yVar.k());
                yVar.N(1);
                if (iC == 0) {
                    yVar.N(1);
                    i9 = 0;
                    i8 = 0;
                } else {
                    int iA = yVar.A();
                    i8 = iA & 15;
                    i9 = (iA & 240) >> 4;
                }
                boolean z5 = yVar.A() == 1;
                int iA2 = yVar.A();
                byte[] bArr2 = new byte[16];
                yVar.i(bArr2, 0, 16);
                if (z5 && iA2 == 0) {
                    int iA3 = yVar.A();
                    bArr = new byte[iA3];
                    yVar.i(bArr, 0, iA3);
                }
                return new p(z5, str, iA2, bArr2, i9, i8, bArr);
            }
            i10 += iK;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x042b A[EDGE_INSN: B:208:0x042b->B:170:0x042b BREAK  A[LOOP:2: B:153:0x03cb->B:169:0x0421], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static r s(o oVar, a.C0177a c0177a, t tVar) throws f1 {
        InterfaceC0178b eVar;
        boolean z5;
        int iE;
        int iE2;
        int iE3;
        int iA;
        int i6;
        int i7;
        boolean z6;
        int i8;
        int i9;
        int i10;
        boolean z7;
        int i11;
        o oVar2;
        int i12;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i13;
        int i14;
        long j6;
        int[] iArr2;
        int iK;
        int i15;
        long[] jArr3;
        int i16;
        int[] iArr3;
        long j7;
        long[] jArr4;
        long[] jArr5;
        int i17;
        long[] jArr6;
        int i18;
        boolean z8;
        int[] iArr4;
        int i19;
        int[] iArr5;
        int[] iArr6;
        long[] jArr7;
        int[] iArr7;
        int i20;
        long[] jArr8;
        int i21;
        int i22;
        a.b bVarG = c0177a.g(1937011578);
        if (bVarG != null) {
            eVar = new d(bVarG);
        } else {
            a.b bVarG2 = c0177a.g(1937013298);
            if (bVarG2 == null) {
                throw new f1("Track has no sample table size information");
            }
            eVar = new e(bVarG2);
        }
        int iB = eVar.b();
        if (iB == 0) {
            return new r(oVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        a.b bVarG3 = c0177a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1668232756));
            z5 = true;
        } else {
            z5 = false;
        }
        y yVar = bVarG3.f11080b;
        y yVar2 = ((a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1937011555))).f11080b;
        y yVar3 = ((a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1937011827))).f11080b;
        a.b bVarG4 = c0177a.g(1937011571);
        y yVar4 = bVarG4 != null ? bVarG4.f11080b : null;
        a.b bVarG5 = c0177a.g(1668576371);
        y yVar5 = bVarG5 != null ? bVarG5.f11080b : null;
        a aVar = new a(yVar2, yVar, z5);
        yVar3.M(12);
        int iE4 = yVar3.E() - 1;
        int iE5 = yVar3.E();
        int iE6 = yVar3.E();
        if (yVar5 != null) {
            yVar5.M(12);
            iE = yVar5.E();
        } else {
            iE = 0;
        }
        if (yVar4 != null) {
            yVar4.M(12);
            iE2 = yVar4.E();
            if (iE2 > 0) {
                iE3 = yVar4.E() - 1;
                iA = eVar.a();
                String str = oVar.f11197f.f4184n;
                if (iA == -1 && (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iE4 == 0 && iE == 0 && iE2 == 0)) {
                    i6 = iE4;
                    i7 = iE5;
                    z6 = true;
                } else {
                    i6 = iE4;
                    i7 = iE5;
                    z6 = false;
                }
                if (z6) {
                    long[] jArrCopyOf = new long[iB];
                    int[] iArrCopyOf = new int[iB];
                    long[] jArrCopyOf2 = new long[iB];
                    int[] iArrCopyOf2 = new int[iB];
                    int iE7 = iE3;
                    int i23 = 0;
                    int i24 = 0;
                    int iK2 = 0;
                    int i25 = 0;
                    int iE8 = 0;
                    long j8 = 0;
                    long j9 = 0;
                    int i26 = iE;
                    int i27 = iE6;
                    int i28 = i7;
                    while (true) {
                        if (i23 >= iB) {
                            i8 = i28;
                            i9 = iK2;
                            i10 = i25;
                            break;
                        }
                        long j10 = j9;
                        int i29 = i25;
                        boolean zA = true;
                        while (i29 == 0) {
                            zA = aVar.a();
                            if (!zA) {
                                break;
                            }
                            int i30 = i28;
                            long j11 = aVar.f11085d;
                            i29 = aVar.f11084c;
                            j10 = j11;
                            i28 = i30;
                            i27 = i27;
                            iB = iB;
                        }
                        int i31 = iB;
                        i8 = i28;
                        int i32 = i27;
                        if (!zA) {
                            com.google.android.exoplayer2.util.n.h("AtomParsers", "Unexpected end of chunk data");
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i23);
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i23);
                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i23);
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i23);
                            iB = i23;
                            i9 = iK2;
                            i10 = i29;
                            break;
                        }
                        if (yVar5 != null) {
                            while (iE8 == 0 && i26 > 0) {
                                iE8 = yVar5.E();
                                iK2 = yVar5.k();
                                i26--;
                            }
                            iE8--;
                        }
                        int i33 = iK2;
                        jArrCopyOf[i23] = j10;
                        int iC = eVar.c();
                        iArrCopyOf[i23] = iC;
                        if (iC > i24) {
                            i24 = iC;
                        }
                        jArrCopyOf2[i23] = j8 + ((long) i33);
                        iArrCopyOf2[i23] = yVar4 == null ? 1 : 0;
                        if (i23 == iE7) {
                            iArrCopyOf2[i23] = 1;
                            iE2--;
                            if (iE2 > 0) {
                                iE7 = ((y) com.google.android.exoplayer2.util.a.e(yVar4)).E() - 1;
                            }
                        }
                        int i34 = iE7;
                        j8 += (long) i32;
                        int iE9 = i8 - 1;
                        if (iE9 != 0 || i6 <= 0) {
                            iK = i32;
                            i15 = i6;
                        } else {
                            iE9 = yVar3.E();
                            iK = yVar3.k();
                            i15 = i6 - 1;
                        }
                        int i35 = iE9;
                        long j12 = j10 + ((long) iArrCopyOf[i23]);
                        i25 = i29 - 1;
                        i23++;
                        j9 = j12;
                        iE7 = i34;
                        i27 = iK;
                        iB = i31;
                        iK2 = i33;
                        int i36 = i15;
                        i28 = i35;
                        i6 = i36;
                    }
                    long j13 = j8 + ((long) i9);
                    if (yVar5 != null) {
                        while (i26 > 0) {
                            if (yVar5.E() != 0) {
                                z7 = false;
                                break;
                            }
                            yVar5.k();
                            i26--;
                        }
                        z7 = true;
                        if (iE2 != 0 && i8 == 0 && i10 == 0 && i6 == 0) {
                            i11 = iE8;
                            if (i11 == 0 && z7) {
                                oVar2 = oVar;
                                i12 = iB;
                            }
                            jArr = jArrCopyOf;
                            iArr = iArrCopyOf;
                            jArr2 = jArrCopyOf2;
                            i13 = i24;
                            i14 = i12;
                            j6 = j13;
                            iArr2 = iArrCopyOf2;
                        } else {
                            i11 = iE8;
                        }
                        oVar2 = oVar;
                        int i37 = oVar2.f11192a;
                        String str2 = z7 ? ", ctts invalid" : HttpUrl.FRAGMENT_ENCODE_SET;
                        i12 = iB;
                        StringBuilder sb = new StringBuilder(str2.length() + 262);
                        sb.append("Inconsistent stbl box for track ");
                        sb.append(i37);
                        sb.append(": remainingSynchronizationSamples ");
                        sb.append(iE2);
                        sb.append(", remainingSamplesAtTimestampDelta ");
                        sb.append(i8);
                        sb.append(", remainingSamplesInChunk ");
                        sb.append(i10);
                        sb.append(", remainingTimestampDeltaChanges ");
                        sb.append(i6);
                        sb.append(", remainingSamplesAtTimestampOffset ");
                        sb.append(i11);
                        sb.append(str2);
                        com.google.android.exoplayer2.util.n.h("AtomParsers", sb.toString());
                        jArr = jArrCopyOf;
                        iArr = iArrCopyOf;
                        jArr2 = jArrCopyOf2;
                        i13 = i24;
                        i14 = i12;
                        j6 = j13;
                        iArr2 = iArrCopyOf2;
                    } else {
                        z7 = true;
                        if (iE2 != 0) {
                            i11 = iE8;
                            oVar2 = oVar;
                            int i372 = oVar2.f11192a;
                            if (z7) {
                            }
                            i12 = iB;
                            StringBuilder sb2 = new StringBuilder(str2.length() + 262);
                            sb2.append("Inconsistent stbl box for track ");
                            sb2.append(i372);
                            sb2.append(": remainingSynchronizationSamples ");
                            sb2.append(iE2);
                            sb2.append(", remainingSamplesAtTimestampDelta ");
                            sb2.append(i8);
                            sb2.append(", remainingSamplesInChunk ");
                            sb2.append(i10);
                            sb2.append(", remainingTimestampDeltaChanges ");
                            sb2.append(i6);
                            sb2.append(", remainingSamplesAtTimestampOffset ");
                            sb2.append(i11);
                            sb2.append(str2);
                            com.google.android.exoplayer2.util.n.h("AtomParsers", sb2.toString());
                            jArr = jArrCopyOf;
                            iArr = iArrCopyOf;
                            jArr2 = jArrCopyOf2;
                            i13 = i24;
                            i14 = i12;
                            j6 = j13;
                            iArr2 = iArrCopyOf2;
                        }
                    }
                } else {
                    int i38 = aVar.f11082a;
                    long[] jArr9 = new long[i38];
                    int[] iArr8 = new int[i38];
                    while (aVar.a()) {
                        int i39 = aVar.f11083b;
                        jArr9[i39] = aVar.f11085d;
                        iArr8[i39] = aVar.f11084c;
                    }
                    d.b bVarA = i1.d.a(iA, jArr9, iArr8, iE6);
                    long[] jArr10 = bVarA.f11110a;
                    int[] iArr9 = bVarA.f11111b;
                    i13 = bVarA.f11112c;
                    long[] jArr11 = bVarA.f11113d;
                    int[] iArr10 = bVarA.f11114e;
                    long j14 = bVarA.f11115f;
                    i14 = iB;
                    jArr = jArr10;
                    iArr = iArr9;
                    jArr2 = jArr11;
                    iArr2 = iArr10;
                    j6 = j14;
                    oVar2 = oVar;
                }
                long jF0 = com.google.android.exoplayer2.util.s0.F0(j6, 1000000L, oVar2.f11194c);
                jArr3 = oVar2.f11199h;
                if (jArr3 != null) {
                    com.google.android.exoplayer2.util.s0.H0(jArr2, 1000000L, oVar2.f11194c);
                    return new r(oVar, jArr, iArr, i13, jArr2, iArr2, jF0);
                }
                if (jArr3.length == 1 && oVar2.f11193b == 1 && jArr2.length >= 2) {
                    long j15 = ((long[]) com.google.android.exoplayer2.util.a.e(oVar2.f11200i))[0];
                    long jF02 = j15 + com.google.android.exoplayer2.util.s0.F0(oVar2.f11199h[0], oVar2.f11194c, oVar2.f11195d);
                    i16 = i14;
                    if (a(jArr2, j6, j15, jF02)) {
                        long jF03 = com.google.android.exoplayer2.util.s0.F0(j15 - jArr2[0], oVar2.f11197f.B, oVar2.f11194c);
                        iArr3 = iArr2;
                        j7 = j6;
                        long jF04 = com.google.android.exoplayer2.util.s0.F0(j6 - jF02, oVar2.f11197f.B, oVar2.f11194c);
                        if ((jF03 != 0 || jF04 != 0) && jF03 <= 2147483647L && jF04 <= 2147483647L) {
                            tVar.f3368a = (int) jF03;
                            tVar.f3369b = (int) jF04;
                            com.google.android.exoplayer2.util.s0.H0(jArr2, 1000000L, oVar2.f11194c);
                            return new r(oVar, jArr, iArr, i13, jArr2, iArr3, com.google.android.exoplayer2.util.s0.F0(oVar2.f11199h[0], 1000000L, oVar2.f11195d));
                        }
                    }
                    jArr4 = oVar2.f11199h;
                    if (jArr4.length != 1 && jArr4[0] == 0) {
                        long j16 = ((long[]) com.google.android.exoplayer2.util.a.e(oVar2.f11200i))[0];
                        for (int i40 = 0; i40 < jArr2.length; i40++) {
                            jArr2[i40] = com.google.android.exoplayer2.util.s0.F0(jArr2[i40] - j16, 1000000L, oVar2.f11194c);
                        }
                        return new r(oVar, jArr, iArr, i13, jArr2, iArr3, com.google.android.exoplayer2.util.s0.F0(j7 - j16, 1000000L, oVar2.f11194c));
                    }
                    boolean z9 = oVar2.f11193b != 1;
                    int[] iArr11 = new int[jArr4.length];
                    int[] iArr12 = new int[jArr4.length];
                    jArr5 = (long[]) com.google.android.exoplayer2.util.a.e(oVar2.f11200i);
                    i17 = 0;
                    boolean z10 = false;
                    int i41 = 0;
                    int i42 = 0;
                    while (true) {
                        jArr6 = oVar2.f11199h;
                        if (i17 < jArr6.length) {
                            break;
                        }
                        long j17 = jArr5[i17];
                        if (j17 != -1) {
                            long j18 = jArr6[i17];
                            i20 = i13;
                            jArr8 = jArr5;
                            jArr7 = jArr;
                            iArr7 = iArr;
                            long jF05 = com.google.android.exoplayer2.util.s0.F0(j18, oVar2.f11194c, oVar2.f11195d);
                            iArr11[i17] = com.google.android.exoplayer2.util.s0.i(jArr2, j17, true, true);
                            iArr12[i17] = com.google.android.exoplayer2.util.s0.e(jArr2, j17 + jF05, z9, false);
                            while (true) {
                                i21 = iArr11[i17];
                                i22 = iArr12[i17];
                                if (i21 >= i22 || (iArr3[i21] & 1) != 0) {
                                    break;
                                }
                                iArr11[i17] = i21 + 1;
                            }
                            i41 += i22 - i21;
                            z10 = (i42 != i21) | z10;
                            i42 = i22;
                        } else {
                            jArr7 = jArr;
                            iArr7 = iArr;
                            i20 = i13;
                            jArr8 = jArr5;
                        }
                        i17++;
                        jArr5 = jArr8;
                        i13 = i20;
                        jArr = jArr7;
                        iArr = iArr7;
                    }
                    long[] jArr12 = jArr;
                    int[] iArr13 = iArr;
                    int i43 = i13;
                    i18 = 0;
                    z8 = z10 | (i41 == i16);
                    long[] jArr13 = !z8 ? new long[i41] : jArr12;
                    int[] iArr14 = !z8 ? new int[i41] : iArr13;
                    if (z8) {
                        i43 = 0;
                    }
                    int[] iArr15 = !z8 ? new int[i41] : iArr3;
                    long[] jArr14 = new long[i41];
                    int i44 = 0;
                    long j19 = 0;
                    while (i18 < oVar2.f11199h.length) {
                        long j20 = oVar2.f11200i[i18];
                        int i45 = iArr11[i18];
                        int i46 = iArr12[i18];
                        int[] iArr16 = iArr12;
                        if (z8) {
                            int i47 = i46 - i45;
                            iArr4 = iArr11;
                            System.arraycopy(jArr12, i45, jArr13, i44, i47);
                            iArr5 = iArr13;
                            System.arraycopy(iArr5, i45, iArr14, i44, i47);
                            i19 = i43;
                            iArr6 = iArr3;
                            System.arraycopy(iArr6, i45, iArr15, i44, i47);
                        } else {
                            iArr4 = iArr11;
                            i19 = i43;
                            iArr5 = iArr13;
                            iArr6 = iArr3;
                        }
                        int i48 = i19;
                        while (i45 < i46) {
                            int[] iArr17 = iArr5;
                            int i49 = i18;
                            long[] jArr15 = jArr2;
                            long[] jArr16 = jArr13;
                            long j21 = j19;
                            jArr14[i44] = com.google.android.exoplayer2.util.s0.F0(j19, 1000000L, oVar2.f11195d) + com.google.android.exoplayer2.util.s0.F0(Math.max(0L, jArr2[i45] - j20), 1000000L, oVar2.f11194c);
                            if (z8 && iArr14[i44] > i48) {
                                i48 = iArr17[i45];
                            }
                            i44++;
                            i45++;
                            i18 = i49;
                            j19 = j21;
                            jArr2 = jArr15;
                            iArr5 = iArr17;
                            jArr13 = jArr16;
                        }
                        int[] iArr18 = iArr5;
                        int i50 = i18;
                        j19 += oVar2.f11199h[i50];
                        i18 = i50 + 1;
                        iArr3 = iArr6;
                        jArr2 = jArr2;
                        iArr11 = iArr4;
                        iArr13 = iArr18;
                        jArr13 = jArr13;
                        i43 = i48;
                        iArr12 = iArr16;
                    }
                    return new r(oVar, jArr13, iArr14, i43, jArr14, iArr15, com.google.android.exoplayer2.util.s0.F0(j19, 1000000L, oVar2.f11195d));
                }
                i16 = i14;
                iArr3 = iArr2;
                j7 = j6;
                jArr4 = oVar2.f11199h;
                if (jArr4.length != 1) {
                }
                if (oVar2.f11193b != 1) {
                }
                int[] iArr112 = new int[jArr4.length];
                int[] iArr122 = new int[jArr4.length];
                jArr5 = (long[]) com.google.android.exoplayer2.util.a.e(oVar2.f11200i);
                i17 = 0;
                boolean z102 = false;
                int i412 = 0;
                int i422 = 0;
                while (true) {
                    jArr6 = oVar2.f11199h;
                    if (i17 < jArr6.length) {
                    }
                    i17++;
                    jArr5 = jArr8;
                    i13 = i20;
                    jArr = jArr7;
                    iArr = iArr7;
                }
                long[] jArr122 = jArr;
                int[] iArr132 = iArr;
                int i432 = i13;
                i18 = 0;
                z8 = z102 | (i412 == i16);
                if (!z8) {
                }
                if (!z8) {
                }
                if (z8) {
                }
                if (!z8) {
                }
                long[] jArr142 = new long[i412];
                int i442 = 0;
                long j192 = 0;
                while (i18 < oVar2.f11199h.length) {
                }
                return new r(oVar, jArr13, iArr14, i432, jArr142, iArr15, com.google.android.exoplayer2.util.s0.F0(j192, 1000000L, oVar2.f11195d));
            }
            yVar4 = null;
        } else {
            iE2 = 0;
        }
        iE3 = -1;
        iA = eVar.a();
        String str3 = oVar.f11197f.f4184n;
        if (iA == -1) {
            i6 = iE4;
            i7 = iE5;
            z6 = false;
        }
        if (z6) {
        }
        long jF06 = com.google.android.exoplayer2.util.s0.F0(j6, 1000000L, oVar2.f11194c);
        jArr3 = oVar2.f11199h;
        if (jArr3 != null) {
        }
    }

    private static c t(y yVar, int i6, int i7, String str, com.google.android.exoplayer2.drm.k kVar, boolean z5) throws f1 {
        int i8;
        yVar.M(12);
        int iK = yVar.k();
        c cVar = new c(iK);
        for (int i9 = 0; i9 < iK; i9++) {
            int iD = yVar.d();
            int iK2 = yVar.k();
            com.google.android.exoplayer2.util.a.h(iK2 > 0, "childAtomSize should be positive");
            int iK3 = yVar.k();
            if (iK3 == 1635148593 || iK3 == 1635148595 || iK3 == 1701733238 || iK3 == 1836070006 || iK3 == 1752589105 || iK3 == 1751479857 || iK3 == 1932670515 || iK3 == 1987063864 || iK3 == 1987063865 || iK3 == 1635135537 || iK3 == 1685479798 || iK3 == 1685479729 || iK3 == 1685481573 || iK3 == 1685481521) {
                i8 = iD;
                A(yVar, iK3, i8, iK2, i6, i7, kVar, cVar, i9);
            } else if (iK3 == 1836069985 || iK3 == 1701733217 || iK3 == 1633889587 || iK3 == 1700998451 || iK3 == 1633889588 || iK3 == 1685353315 || iK3 == 1685353317 || iK3 == 1685353320 || iK3 == 1685353324 || iK3 == 1935764850 || iK3 == 1935767394 || iK3 == 1819304813 || iK3 == 1936684916 || iK3 == 1953984371 || iK3 == 778924082 || iK3 == 778924083 || iK3 == 1634492771 || iK3 == 1634492791 || iK3 == 1970037111 || iK3 == 1332770163 || iK3 == 1716281667) {
                i8 = iD;
                d(yVar, iK3, iD, iK2, i6, str, z5, kVar, cVar, i9);
            } else {
                if (iK3 == 1414810956 || iK3 == 1954034535 || iK3 == 2004251764 || iK3 == 1937010800 || iK3 == 1664495672) {
                    u(yVar, iK3, iD, iK2, i6, str, cVar);
                } else if (iK3 == 1835365492) {
                    m(yVar, iK3, iD, i6, cVar);
                } else if (iK3 == 1667329389) {
                    cVar.f11092b = new s0.b().R(i6).e0("application/x-camera-motion").E();
                }
                i8 = iD;
            }
            yVar.M(i8 + iK2);
        }
        return cVar;
    }

    private static void u(y yVar, int i6, int i7, int i8, int i9, String str, c cVar) {
        yVar.M(i7 + 8 + 8);
        String str2 = "application/ttml+xml";
        com.google.common.collect.y yVarOf = null;
        long j6 = Long.MAX_VALUE;
        if (i6 != 1414810956) {
            if (i6 == 1954034535) {
                int i10 = (i8 - 8) - 8;
                byte[] bArr = new byte[i10];
                yVar.i(bArr, 0, i10);
                yVarOf = com.google.common.collect.y.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i6 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i6 == 1937010800) {
                j6 = 0;
            } else {
                if (i6 != 1664495672) {
                    throw new IllegalStateException();
                }
                cVar.f11094d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        cVar.f11092b = new s0.b().R(i9).e0(str2).V(str).i0(j6).T(yVarOf).E();
    }

    private static f v(y yVar) {
        boolean z5;
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        yVar.N(iC == 0 ? 8 : 16);
        int iK = yVar.k();
        yVar.N(4);
        int iD = yVar.d();
        int i6 = iC == 0 ? 4 : 8;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i8 >= i6) {
                z5 = true;
                break;
            }
            if (yVar.c()[iD + i8] != -1) {
                z5 = false;
                break;
            }
            i8++;
        }
        long j6 = -9223372036854775807L;
        if (z5) {
            yVar.N(i6);
        } else {
            long jC = iC == 0 ? yVar.C() : yVar.F();
            if (jC != 0) {
                j6 = jC;
            }
        }
        yVar.N(16);
        int iK2 = yVar.k();
        int iK3 = yVar.k();
        yVar.N(4);
        int iK4 = yVar.k();
        int iK5 = yVar.k();
        if (iK2 == 0 && iK3 == 65536 && iK4 == -65536 && iK5 == 0) {
            i7 = 90;
        } else if (iK2 == 0 && iK3 == -65536 && iK4 == 65536 && iK5 == 0) {
            i7 = 270;
        } else if (iK2 == -65536 && iK3 == 0 && iK4 == 0 && iK5 == -65536) {
            i7 = 180;
        }
        return new f(iK, j6, i7);
    }

    private static o w(a.C0177a c0177a, a.b bVar, long j6, com.google.android.exoplayer2.drm.k kVar, boolean z5, boolean z6) throws f1 {
        a.b bVar2;
        long j7;
        long[] jArr;
        long[] jArr2;
        a.C0177a c0177aF;
        Pair pairF;
        a.C0177a c0177a2 = (a.C0177a) com.google.android.exoplayer2.util.a.e(c0177a.f(1835297121));
        int iC = c(i(((a.b) com.google.android.exoplayer2.util.a.e(c0177a2.g(1751411826))).f11080b));
        if (iC == -1) {
            return null;
        }
        f fVarV = v(((a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1953196132))).f11080b);
        if (j6 == -9223372036854775807L) {
            bVar2 = bVar;
            j7 = fVarV.f11104b;
        } else {
            bVar2 = bVar;
            j7 = j6;
        }
        long jN = n(bVar2.f11080b);
        long jF0 = j7 != -9223372036854775807L ? com.google.android.exoplayer2.util.s0.F0(j7, 1000000L, jN) : -9223372036854775807L;
        a.C0177a c0177a3 = (a.C0177a) com.google.android.exoplayer2.util.a.e(((a.C0177a) com.google.android.exoplayer2.util.a.e(c0177a2.f(1835626086))).f(1937007212));
        Pair pairK = k(((a.b) com.google.android.exoplayer2.util.a.e(c0177a2.g(1835296868))).f11080b);
        c cVarT = t(((a.b) com.google.android.exoplayer2.util.a.e(c0177a3.g(1937011556))).f11080b, fVarV.f11103a, fVarV.f11105c, (String) pairK.second, kVar, z6);
        if (z5 || (c0177aF = c0177a.f(1701082227)) == null || (pairF = f(c0177aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairF.first;
            jArr2 = (long[]) pairF.second;
            jArr = jArr3;
        }
        if (cVarT.f11092b == null) {
            return null;
        }
        return new o(fVarV.f11103a, iC, ((Long) pairK.first).longValue(), jN, jF0, cVarT.f11092b, cVarT.f11094d, cVarT.f11091a, cVarT.f11093c, jArr, jArr2);
    }

    public static List x(a.C0177a c0177a, t tVar, long j6, com.google.android.exoplayer2.drm.k kVar, boolean z5, boolean z6, com.google.common.base.e eVar) {
        o oVar;
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < c0177a.f11079d.size(); i6++) {
            a.C0177a c0177a2 = (a.C0177a) c0177a.f11079d.get(i6);
            if (c0177a2.f11076a == 1953653099 && (oVar = (o) eVar.apply(w(c0177a2, (a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1836476516)), j6, kVar, z5, z6))) != null) {
                arrayList.add(s(oVar, (a.C0177a) com.google.android.exoplayer2.util.a.e(((a.C0177a) com.google.android.exoplayer2.util.a.e(((a.C0177a) com.google.android.exoplayer2.util.a.e(c0177a2.f(1835297121))).f(1835626086))).f(1937007212)), tVar));
            }
        }
        return arrayList;
    }

    public static n1.a y(a.b bVar, boolean z5) {
        if (z5) {
            return null;
        }
        y yVar = bVar.f11080b;
        yVar.M(8);
        while (yVar.a() >= 8) {
            int iD = yVar.d();
            int iK = yVar.k();
            if (yVar.k() == 1835365473) {
                yVar.M(iD);
                return z(yVar, iD + iK);
            }
            yVar.M(iD + iK);
        }
        return null;
    }

    private static n1.a z(y yVar, int i6) {
        yVar.N(12);
        while (yVar.d() < i6) {
            int iD = yVar.d();
            int iK = yVar.k();
            if (yVar.k() == 1768715124) {
                yVar.M(iD);
                return j(yVar, iD + iK);
            }
            yVar.M(iD + iK);
        }
        return null;
    }
}
