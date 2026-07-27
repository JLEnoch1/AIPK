package m1;

import android.util.Pair;
import c1.j;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12203b;

        private a(int i6, long j6) {
            this.f12202a = i6;
            this.f12203b = j6;
        }

        public static a a(j jVar, y yVar) {
            jVar.n(yVar.c(), 0, 8);
            yVar.M(0);
            return new a(yVar.k(), yVar.q());
        }
    }

    public static c a(j jVar) {
        a aVarA;
        byte[] bArr;
        com.google.android.exoplayer2.util.a.e(jVar);
        y yVar = new y(16);
        if (a.a(jVar, yVar).f12202a != 1380533830) {
            return null;
        }
        jVar.n(yVar.c(), 0, 4);
        yVar.M(0);
        int iK = yVar.k();
        if (iK != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(iK);
            n.c("WavHeaderReader", sb.toString());
            return null;
        }
        while (true) {
            aVarA = a.a(jVar, yVar);
            if (aVarA.f12202a == 1718449184) {
                break;
            }
            jVar.o((int) aVarA.f12203b);
        }
        com.google.android.exoplayer2.util.a.g(aVarA.f12203b >= 16);
        jVar.n(yVar.c(), 0, 16);
        yVar.M(0);
        int iS = yVar.s();
        int iS2 = yVar.s();
        int iR = yVar.r();
        int iR2 = yVar.r();
        int iS3 = yVar.s();
        int iS4 = yVar.s();
        int i6 = ((int) aVarA.f12203b) - 16;
        if (i6 > 0) {
            byte[] bArr2 = new byte[i6];
            jVar.n(bArr2, 0, i6);
            bArr = bArr2;
        } else {
            bArr = s0.f4806f;
        }
        return new c(iS, iS2, iR, iR2, iS3, iS4, bArr);
    }

    public static Pair b(j jVar) throws f1 {
        com.google.android.exoplayer2.util.a.e(jVar);
        jVar.g();
        y yVar = new y(8);
        while (true) {
            a aVarA = a.a(jVar, yVar);
            int i6 = aVarA.f12202a;
            if (i6 == 1684108385) {
                jVar.h(8);
                long jP = jVar.p();
                long j6 = aVarA.f12203b + jP;
                long jA = jVar.a();
                if (jA != -1 && j6 > jA) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("Data exceeds input length: ");
                    sb.append(j6);
                    sb.append(", ");
                    sb.append(jA);
                    n.h("WavHeaderReader", sb.toString());
                    j6 = jA;
                }
                return Pair.create(Long.valueOf(jP), Long.valueOf(j6));
            }
            if (i6 != 1380533830 && i6 != 1718449184) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Ignoring unknown WAV chunk: ");
                sb2.append(i6);
                n.h("WavHeaderReader", sb2.toString());
            }
            long j7 = aVarA.f12203b + 8;
            if (aVarA.f12202a == 1380533830) {
                j7 = 12;
            }
            if (j7 > 2147483647L) {
                int i7 = aVarA.f12202a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i7);
                throw new f1(sb3.toString());
            }
            jVar.h((int) j7);
        }
    }
}
