package c1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static void a(long j6, com.google.android.exoplayer2.util.y yVar, a0[] a0VarArr) {
        while (true) {
            if (yVar.a() <= 1) {
                return;
            }
            int iC = c(yVar);
            int iC2 = c(yVar);
            int iD = yVar.d() + iC2;
            if (iC2 == -1 || iC2 > yVar.a()) {
                com.google.android.exoplayer2.util.n.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iD = yVar.e();
            } else if (iC == 4 && iC2 >= 8) {
                int iA = yVar.A();
                int iG = yVar.G();
                int iK = iG == 49 ? yVar.k() : 0;
                int iA2 = yVar.A();
                if (iG == 47) {
                    yVar.N(1);
                }
                boolean z5 = iA == 181 && (iG == 49 || iG == 47) && iA2 == 3;
                if (iG == 49) {
                    z5 &= iK == 1195456820;
                }
                if (z5) {
                    b(j6, yVar, a0VarArr);
                }
            }
            yVar.M(iD);
        }
    }

    public static void b(long j6, com.google.android.exoplayer2.util.y yVar, a0[] a0VarArr) {
        int iA = yVar.A();
        if ((iA & 64) != 0) {
            yVar.N(1);
            int i6 = (iA & 31) * 3;
            int iD = yVar.d();
            for (a0 a0Var : a0VarArr) {
                yVar.M(iD);
                a0Var.a(yVar, i6);
                a0Var.d(j6, 1, i6, 0, null);
            }
        }
    }

    private static int c(com.google.android.exoplayer2.util.y yVar) {
        int i6 = 0;
        while (yVar.a() != 0) {
            int iA = yVar.A();
            i6 += iA;
            if (iA != 255) {
                return i6;
            }
        }
        return -1;
    }
}
