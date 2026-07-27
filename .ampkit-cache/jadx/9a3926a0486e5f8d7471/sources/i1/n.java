package i1;

import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f11191a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i6) {
        if ((i6 >>> 8) == 3368816) {
            return true;
        }
        for (int i7 : f11191a) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(c1.j jVar) {
        return c(jVar, true);
    }

    private static boolean c(c1.j jVar, boolean z5) {
        boolean z6;
        boolean z7;
        int i6;
        long jA = jVar.a();
        long j6 = 4096;
        long j7 = -1;
        int i7 = (jA > (-1L) ? 1 : (jA == (-1L) ? 0 : -1));
        if (i7 != 0 && jA <= 4096) {
            j6 = jA;
        }
        int i8 = (int) j6;
        y yVar = new y(64);
        boolean z8 = false;
        int i9 = 0;
        boolean z9 = false;
        while (i9 < i8) {
            yVar.I(8);
            if (!jVar.l(yVar.c(), z8 ? 1 : 0, 8, true)) {
                break;
            }
            long jC = yVar.C();
            int iK = yVar.k();
            if (jC == 1) {
                jVar.n(yVar.c(), 8, 8);
                yVar.L(16);
                jC = yVar.t();
                i6 = 16;
            } else {
                if (jC == 0) {
                    long jA2 = jVar.a();
                    if (jA2 != j7) {
                        jC = (jA2 - jVar.m()) + ((long) 8);
                    }
                }
                i6 = 8;
            }
            long j8 = i6;
            if (jC < j8) {
                return z8;
            }
            i9 += i6;
            if (iK == 1836019574) {
                i8 += (int) jC;
                if (i7 != 0 && i8 > jA) {
                    i8 = (int) jA;
                }
                j7 = -1;
            } else {
                if (iK == 1836019558 || iK == 1836475768) {
                    z6 = true;
                    z7 = true;
                    break;
                }
                int i10 = i7;
                if ((((long) i9) + jC) - j8 >= i8) {
                    break;
                }
                int i11 = (int) (jC - j8);
                i9 += i11;
                if (iK == 1718909296) {
                    if (i11 < 8) {
                        return false;
                    }
                    yVar.I(i11);
                    jVar.n(yVar.c(), 0, i11);
                    int i12 = i11 / 4;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            break;
                        }
                        if (i13 == 1) {
                            yVar.N(4);
                        } else if (a(yVar.k())) {
                            z9 = true;
                            break;
                        }
                        i13++;
                    }
                    if (!z9) {
                        return false;
                    }
                } else if (i11 != 0) {
                    jVar.o(i11);
                }
                i7 = i10;
                j7 = -1;
                z8 = false;
            }
        }
        z6 = true;
        z7 = false;
        if (z9 && z5 == z7) {
            return z6;
        }
        return false;
    }

    public static boolean d(c1.j jVar) {
        return c(jVar, false);
    }
}
