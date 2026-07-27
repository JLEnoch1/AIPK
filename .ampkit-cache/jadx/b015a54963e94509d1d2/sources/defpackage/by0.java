package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class by0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2310a;
    }

    private static boolean a(cq2 cq2Var, fy0 fy0Var, int i) {
        int iJ = j(cq2Var, i);
        return iJ != -1 && iJ <= fy0Var.f21396b;
    }

    private static boolean b(cq2 cq2Var, int i) {
        return cq2Var.F() == p54.u(cq2Var.e(), i, cq2Var.f() - 1, 0);
    }

    private static boolean c(cq2 cq2Var, fy0 fy0Var, boolean z, a aVar) {
        try {
            long jM = cq2Var.M();
            if (!z) {
                jM *= (long) fy0Var.f21396b;
            }
            aVar.f2310a = jM;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(cq2 cq2Var, fy0 fy0Var, int i, a aVar) {
        int iF = cq2Var.f();
        long jH = cq2Var.H();
        long j = jH >>> 16;
        if (j != i) {
            return false;
        }
        return g((int) (15 & (jH >> 4)), fy0Var) && f((int) ((jH >> 1) & 7), fy0Var) && !(((jH & 1) > 1L ? 1 : ((jH & 1) == 1L ? 0 : -1)) == 0) && c(cq2Var, fy0Var, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, aVar) && a(cq2Var, fy0Var, (int) ((jH >> 12) & 15)) && e(cq2Var, fy0Var, (int) ((jH >> 8) & 15)) && b(cq2Var, iF);
    }

    private static boolean e(cq2 cq2Var, fy0 fy0Var, int i) {
        int i2 = fy0Var.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == fy0Var.f;
        }
        if (i == 12) {
            return cq2Var.F() * 1000 == i2;
        }
        if (i > 14) {
            return false;
        }
        int iL = cq2Var.L();
        if (i == 14) {
            iL *= 10;
        }
        return iL == i2;
    }

    private static boolean f(int i, fy0 fy0Var) {
        return i == 0 || i == fy0Var.i;
    }

    private static boolean g(int i, fy0 fy0Var) {
        return i <= 7 ? i == fy0Var.g - 1 : i <= 10 && fy0Var.g == 2;
    }

    public static boolean h(os0 os0Var, fy0 fy0Var, int i, a aVar) throws IOException {
        long jI = os0Var.i();
        byte[] bArr = new byte[2];
        os0Var.o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            os0Var.e();
            os0Var.k((int) (jI - os0Var.getPosition()));
            return false;
        }
        cq2 cq2Var = new cq2(16);
        System.arraycopy(bArr, 0, cq2Var.e(), 0, 2);
        cq2Var.R(qs0.c(os0Var, cq2Var.e(), 2, 14));
        os0Var.e();
        os0Var.k((int) (jI - os0Var.getPosition()));
        return d(cq2Var, fy0Var, i, aVar);
    }

    public static long i(os0 os0Var, fy0 fy0Var) throws IOException {
        os0Var.e();
        os0Var.k(1);
        byte[] bArr = new byte[1];
        os0Var.o(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        os0Var.k(2);
        int i = z ? 7 : 6;
        cq2 cq2Var = new cq2(i);
        cq2Var.R(qs0.c(os0Var, cq2Var.e(), 0, i));
        os0Var.e();
        a aVar = new a();
        if (c(cq2Var, fy0Var, z, aVar)) {
            return aVar.f2310a;
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static int j(cq2 cq2Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return cq2Var.F() + 1;
            case 7:
                return cq2Var.L() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
