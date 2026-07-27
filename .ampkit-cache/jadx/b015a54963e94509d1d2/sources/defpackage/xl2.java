package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class xl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27799c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final cq2 k = new cq2(255);

    xl2() {
    }

    public boolean a(os0 os0Var, boolean z) throws IOException {
        b();
        this.k.O(27);
        if (!qs0.b(os0Var, this.k.e(), 0, 27, z) || this.k.H() != 1332176723) {
            return false;
        }
        int iF = this.k.F();
        this.f27797a = iF;
        if (iF != 0) {
            if (z) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f27798b = this.k.F();
        this.f27799c = this.k.t();
        this.d = this.k.v();
        this.e = this.k.v();
        this.f = this.k.v();
        int iF2 = this.k.F();
        this.g = iF2;
        this.h = iF2 + 27;
        this.k.O(iF2);
        if (!qs0.b(os0Var, this.k.e(), 0, this.g, z)) {
            return false;
        }
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.F();
            this.i += this.j[i];
        }
        return true;
    }

    public void b() {
        this.f27797a = 0;
        this.f27798b = 0;
        this.f27799c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean c(os0 os0Var) throws IOException {
        return d(os0Var, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.skip(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(os0 os0Var, long j) throws IOException {
        mf.a(os0Var.getPosition() == os0Var.i());
        this.k.O(4);
        while (true) {
            if ((j != -1 && os0Var.getPosition() + 4 >= j) || !qs0.b(os0Var, this.k.e(), 0, 4, true)) {
                break;
            }
            this.k.S(0);
            if (this.k.H() == 1332176723) {
                os0Var.e();
                return true;
            }
            os0Var.m(1);
        }
    }
}
