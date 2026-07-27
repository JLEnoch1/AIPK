package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.common.collect.ImmutableList;
import defpackage.fy0;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cy0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public fy0 f19971a;

        public a(@Nullable fy0 fy0Var) {
            this.f19971a = fy0Var;
        }
    }

    public static boolean a(os0 os0Var) throws IOException {
        cq2 cq2Var = new cq2(4);
        os0Var.o(cq2Var.e(), 0, 4);
        return cq2Var.H() == 1716281667;
    }

    public static int b(os0 os0Var) throws IOException {
        os0Var.e();
        cq2 cq2Var = new cq2(2);
        os0Var.o(cq2Var.e(), 0, 2);
        int iL = cq2Var.L();
        if ((iL >> 2) == 16382) {
            os0Var.e();
            return iL;
        }
        os0Var.e();
        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    @Nullable
    public static Metadata c(os0 os0Var, boolean z) throws IOException {
        Metadata metadataA = new jh1().a(os0Var, z ? null : ih1.f22229b);
        if (metadataA == null || metadataA.e() == 0) {
            return null;
        }
        return metadataA;
    }

    @Nullable
    public static Metadata d(os0 os0Var, boolean z) throws IOException {
        os0Var.e();
        long jI = os0Var.i();
        Metadata metadataC = c(os0Var, z);
        os0Var.m((int) (os0Var.i() - jI));
        return metadataC;
    }

    public static boolean e(os0 os0Var, a aVar) throws IOException {
        os0Var.e();
        bq2 bq2Var = new bq2(new byte[4]);
        os0Var.o(bq2Var.f2211a, 0, 4);
        boolean zG = bq2Var.g();
        int iH = bq2Var.h(7);
        int iH2 = bq2Var.h(24) + 4;
        if (iH == 0) {
            aVar.f19971a = h(os0Var);
        } else {
            fy0 fy0Var = aVar.f19971a;
            if (fy0Var == null) {
                throw new IllegalArgumentException();
            }
            if (iH == 3) {
                aVar.f19971a = fy0Var.b(f(os0Var, iH2));
            } else if (iH == 4) {
                aVar.f19971a = fy0Var.c(j(os0Var, iH2));
            } else if (iH == 6) {
                cq2 cq2Var = new cq2(iH2);
                os0Var.readFully(cq2Var.e(), 0, iH2);
                cq2Var.T(4);
                aVar.f19971a = fy0Var.a(ImmutableList.of(PictureFrame.a(cq2Var)));
            } else {
                os0Var.m(iH2);
            }
        }
        return zG;
    }

    private static fy0.a f(os0 os0Var, int i) throws IOException {
        cq2 cq2Var = new cq2(i);
        os0Var.readFully(cq2Var.e(), 0, i);
        return g(cq2Var);
    }

    public static fy0.a g(cq2 cq2Var) {
        cq2Var.T(1);
        int I = cq2Var.I();
        long jF = ((long) cq2Var.f()) + ((long) I);
        int i = I / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jY = cq2Var.y();
            if (jY == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jY;
            jArrCopyOf2[i2] = cq2Var.y();
            cq2Var.T(2);
            i2++;
        }
        cq2Var.T((int) (jF - ((long) cq2Var.f())));
        return new fy0.a(jArrCopyOf, jArrCopyOf2);
    }

    private static fy0 h(os0 os0Var) throws IOException {
        byte[] bArr = new byte[38];
        os0Var.readFully(bArr, 0, 38);
        return new fy0(bArr, 4);
    }

    public static void i(os0 os0Var) throws IOException {
        cq2 cq2Var = new cq2(4);
        os0Var.readFully(cq2Var.e(), 0, 4);
        if (cq2Var.H() != 1716281667) {
            throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(os0 os0Var, int i) throws IOException {
        cq2 cq2Var = new cq2(i);
        os0Var.readFully(cq2Var.e(), 0, i);
        cq2Var.T(4);
        return Arrays.asList(ya4.j(cq2Var, false, false).f28353b);
    }
}
