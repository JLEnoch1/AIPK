package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class lm0 implements sn0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f23953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23954c;
    private cz3 d;
    private int f;
    private int g;
    private long h;
    private v0 i;
    private int j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f23952a = new cq2(new byte[18]);
    private int e = 0;
    private long k = -9223372036854775807L;

    public lm0(@Nullable String str) {
        this.f23953b = str;
    }

    private boolean b(cq2 cq2Var, byte[] bArr, int i) {
        int iMin = Math.min(cq2Var.a(), i - this.f);
        cq2Var.j(bArr, this.f, iMin);
        int i2 = this.f + iMin;
        this.f = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    private void g() {
        byte[] bArrE = this.f23952a.e();
        if (this.i == null) {
            v0 v0VarG = mm0.g(bArrE, this.f23954c, this.f23953b, null);
            this.i = v0VarG;
            this.d.d(v0VarG);
        }
        this.j = mm0.a(bArrE);
        this.h = (int) ((((long) mm0.f(bArrE)) * C.MICROS_PER_SECOND) / ((long) this.i.z));
    }

    private boolean h(cq2 cq2Var) {
        while (cq2Var.a() > 0) {
            int i = this.g << 8;
            this.g = i;
            int iF = i | cq2Var.F();
            this.g = iF;
            if (mm0.d(iF)) {
                byte[] bArrE = this.f23952a.e();
                int i2 = this.g;
                bArrE[0] = (byte) ((i2 >> 24) & 255);
                bArrE[1] = (byte) ((i2 >> 16) & 255);
                bArrE[2] = (byte) ((i2 >> 8) & 255);
                bArrE[3] = (byte) (i2 & 255);
                this.f = 4;
                this.g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        mf.i(this.d);
        while (cq2Var.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(cq2Var.a(), this.j - this.f);
                    this.d.a(cq2Var, iMin);
                    int i2 = this.f + iMin;
                    this.f = i2;
                    int i3 = this.j;
                    if (i2 == i3) {
                        long j = this.k;
                        if (j != -9223372036854775807L) {
                            this.d.b(j, 1, i3, 0, null);
                            this.k += this.h;
                        }
                        this.e = 0;
                    }
                } else if (b(cq2Var, this.f23952a.e(), 18)) {
                    g();
                    this.f23952a.S(0);
                    this.d.a(this.f23952a, 18);
                    this.e = 2;
                }
            } else if (h(cq2Var)) {
                this.e = 1;
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.f23954c = dVar.b();
        this.d = ps0Var.f(dVar.c(), 1);
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }
}
