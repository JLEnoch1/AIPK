package c1;

import c1.s;
import com.google.android.exoplayer2.f1;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f3350a;

        public a(s sVar) {
            this.f3350a = sVar;
        }
    }

    public static boolean a(j jVar) {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(4);
        jVar.n(yVar.c(), 0, 4);
        return yVar.C() == 1716281667;
    }

    public static int b(j jVar) throws f1 {
        jVar.g();
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(2);
        jVar.n(yVar.c(), 0, 2);
        int iG = yVar.G();
        int i6 = iG >> 2;
        jVar.g();
        if (i6 == 16382) {
            return iG;
        }
        throw new f1("First frame does not start with sync code.");
    }

    public static n1.a c(j jVar, boolean z5) {
        n1.a aVarA = new u().a(jVar, z5 ? null : s1.h.f13414b);
        if (aVarA == null || aVarA.h() == 0) {
            return null;
        }
        return aVarA;
    }

    public static n1.a d(j jVar, boolean z5) {
        jVar.g();
        long jM = jVar.m();
        n1.a aVarC = c(jVar, z5);
        jVar.h((int) (jVar.m() - jM));
        return aVarC;
    }

    public static boolean e(j jVar, a aVar) {
        s sVarB;
        jVar.g();
        com.google.android.exoplayer2.util.x xVar = new com.google.android.exoplayer2.util.x(new byte[4]);
        jVar.n(xVar.f4816a, 0, 4);
        boolean zG = xVar.g();
        int iH = xVar.h(7);
        int iH2 = xVar.h(24) + 4;
        if (iH == 0) {
            sVarB = i(jVar);
        } else {
            s sVar = aVar.f3350a;
            if (sVar == null) {
                throw new IllegalArgumentException();
            }
            if (iH == 3) {
                sVarB = sVar.c(g(jVar, iH2));
            } else if (iH == 4) {
                sVarB = sVar.d(k(jVar, iH2));
            } else {
                if (iH != 6) {
                    jVar.h(iH2);
                    return zG;
                }
                sVarB = sVar.b(Collections.singletonList(f(jVar, iH2)));
            }
        }
        aVar.f3350a = sVarB;
        return zG;
    }

    private static q1.a f(j jVar, int i6) {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(i6);
        jVar.readFully(yVar.c(), 0, i6);
        yVar.N(4);
        int iK = yVar.k();
        String strY = yVar.y(yVar.k(), com.google.common.base.b.f5711a);
        String strX = yVar.x(yVar.k());
        int iK2 = yVar.k();
        int iK3 = yVar.k();
        int iK4 = yVar.k();
        int iK5 = yVar.k();
        int iK6 = yVar.k();
        byte[] bArr = new byte[iK6];
        yVar.i(bArr, 0, iK6);
        return new q1.a(iK, strY, strX, iK2, iK3, iK4, iK5, bArr);
    }

    private static s.a g(j jVar, int i6) {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(i6);
        jVar.readFully(yVar.c(), 0, i6);
        return h(yVar);
    }

    public static s.a h(com.google.android.exoplayer2.util.y yVar) {
        yVar.N(1);
        int iD = yVar.D();
        long jD = ((long) yVar.d()) + ((long) iD);
        int i6 = iD / 18;
        long[] jArrCopyOf = new long[i6];
        long[] jArrCopyOf2 = new long[i6];
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            long jT = yVar.t();
            if (jT == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i7);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i7);
                break;
            }
            jArrCopyOf[i7] = jT;
            jArrCopyOf2[i7] = yVar.t();
            yVar.N(2);
            i7++;
        }
        yVar.N((int) (jD - ((long) yVar.d())));
        return new s.a(jArrCopyOf, jArrCopyOf2);
    }

    private static s i(j jVar) {
        byte[] bArr = new byte[38];
        jVar.readFully(bArr, 0, 38);
        return new s(bArr, 4);
    }

    public static void j(j jVar) throws f1 {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(4);
        jVar.readFully(yVar.c(), 0, 4);
        if (yVar.C() != 1716281667) {
            throw new f1("Failed to read FLAC stream marker.");
        }
    }

    private static List k(j jVar, int i6) {
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(i6);
        jVar.readFully(yVar.c(), 0, i6);
        yVar.N(4);
        return Arrays.asList(c0.i(yVar, false, false).f3298b);
    }
}
