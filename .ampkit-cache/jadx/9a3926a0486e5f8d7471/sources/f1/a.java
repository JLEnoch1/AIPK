package f1;

import c1.a0;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import f1.e;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f9971e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9974d;

    public a(a0 a0Var) {
        super(a0Var);
    }

    @Override // f1.e
    protected boolean b(y yVar) throws e.a {
        s0.b bVarF0;
        if (this.f9972b) {
            yVar.N(1);
        } else {
            int iA = yVar.A();
            int i6 = (iA >> 4) & 15;
            this.f9974d = i6;
            if (i6 == 2) {
                bVarF0 = new s0.b().e0("audio/mpeg").H(1).f0(f9971e[(iA >> 2) & 3]);
            } else if (i6 == 7 || i6 == 8) {
                bVarF0 = new s0.b().e0(i6 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").H(1).f0(8000);
            } else {
                if (i6 != 10) {
                    int i7 = this.f9974d;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Audio format not supported: ");
                    sb.append(i7);
                    throw new e.a(sb.toString());
                }
                this.f9972b = true;
            }
            this.f9995a.e(bVarF0.E());
            this.f9973c = true;
            this.f9972b = true;
        }
        return true;
    }

    @Override // f1.e
    protected boolean c(y yVar, long j6) {
        if (this.f9974d == 2) {
            int iA = yVar.a();
            this.f9995a.a(yVar, iA);
            this.f9995a.d(j6, 1, iA, 0, null);
            return true;
        }
        int iA2 = yVar.A();
        if (iA2 != 0 || this.f9973c) {
            if (this.f9974d == 10 && iA2 != 1) {
                return false;
            }
            int iA3 = yVar.a();
            this.f9995a.a(yVar, iA3);
            this.f9995a.d(j6, 1, iA3, 0, null);
            return true;
        }
        int iA4 = yVar.a();
        byte[] bArr = new byte[iA4];
        yVar.i(bArr, 0, iA4);
        a.b bVarG = com.google.android.exoplayer2.audio.a.g(bArr);
        this.f9995a.e(new s0.b().e0("audio/mp4a-latm").I(bVarG.f3444c).H(bVarG.f3443b).f0(bVarG.f3442a).T(Collections.singletonList(bArr)).E());
        this.f9973c = true;
        return false;
    }
}
