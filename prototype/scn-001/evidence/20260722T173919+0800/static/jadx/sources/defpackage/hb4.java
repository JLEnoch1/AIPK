package defpackage;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class hb4 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21822b;

        private a(int i, long j) {
            this.f21821a = i;
            this.f21822b = j;
        }

        public static a a(os0 os0Var, cq2 cq2Var) throws IOException {
            os0Var.o(cq2Var.e(), 0, 8);
            cq2Var.S(0);
            return new a(cq2Var.o(), cq2Var.v());
        }
    }

    public static boolean a(os0 os0Var) throws IOException {
        cq2 cq2Var = new cq2(8);
        int i = a.a(os0Var, cq2Var).f21821a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        os0Var.o(cq2Var.e(), 0, 4);
        cq2Var.S(0);
        int iO = cq2Var.o();
        if (iO == 1463899717) {
            return true;
        }
        yy1.c("WavHeaderReader", "Unsupported form type: " + iO);
        return false;
    }

    public static gb4 b(os0 os0Var) throws IOException {
        byte[] bArr;
        cq2 cq2Var = new cq2(16);
        a aVarD = d(1718449184, os0Var, cq2Var);
        mf.g(aVarD.f21822b >= 16);
        os0Var.o(cq2Var.e(), 0, 16);
        cq2Var.S(0);
        int iX = cq2Var.x();
        int iX2 = cq2Var.x();
        int iW = cq2Var.w();
        int iW2 = cq2Var.w();
        int iX3 = cq2Var.x();
        int iX4 = cq2Var.x();
        int i = ((int) aVarD.f21822b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            os0Var.o(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = p54.f;
        }
        os0Var.m((int) (os0Var.i() - os0Var.getPosition()));
        return new gb4(iX, iX2, iW, iW2, iX3, iX4, bArr);
    }

    public static long c(os0 os0Var) throws IOException {
        cq2 cq2Var = new cq2(8);
        a aVarA = a.a(os0Var, cq2Var);
        if (aVarA.f21821a != 1685272116) {
            os0Var.e();
            return -1L;
        }
        os0Var.k(8);
        cq2Var.S(0);
        os0Var.o(cq2Var.e(), 0, 8);
        long jT = cq2Var.t();
        os0Var.m(((int) aVarA.f21822b) + 8);
        return jT;
    }

    private static a d(int i, os0 os0Var, cq2 cq2Var) throws IOException {
        a aVarA = a.a(os0Var, cq2Var);
        while (aVarA.f21821a != i) {
            yy1.i("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f21821a);
            long j = aVarA.f21822b + 8;
            if (j > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + aVarA.f21821a);
            }
            os0Var.m((int) j);
            aVarA = a.a(os0Var, cq2Var);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(os0 os0Var) throws IOException {
        os0Var.e();
        a aVarD = d(1684108385, os0Var, new cq2(8));
        os0Var.m(8);
        return Pair.create(Long.valueOf(os0Var.getPosition()), Long.valueOf(aVarD.f21822b));
    }
}
