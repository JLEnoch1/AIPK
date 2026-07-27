package j1;

import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.y;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f11393j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y f11394k = new y(255);

    f() {
    }

    private static boolean a(c1.j jVar, byte[] bArr, int i6, int i7, boolean z5) throws EOFException {
        try {
            return jVar.l(bArr, i6, i7, z5);
        } catch (EOFException e6) {
            if (z5) {
                return false;
            }
            throw e6;
        }
    }

    public boolean b(c1.j jVar, boolean z5) throws f1 {
        c();
        this.f11394k.I(27);
        if (!a(jVar, this.f11394k.c(), 0, 27, z5) || this.f11394k.C() != 1332176723) {
            return false;
        }
        int iA = this.f11394k.A();
        this.f11384a = iA;
        if (iA != 0) {
            if (z5) {
                return false;
            }
            throw new f1("unsupported bit stream revision");
        }
        this.f11385b = this.f11394k.A();
        this.f11386c = this.f11394k.o();
        this.f11387d = this.f11394k.q();
        this.f11388e = this.f11394k.q();
        this.f11389f = this.f11394k.q();
        int iA2 = this.f11394k.A();
        this.f11390g = iA2;
        this.f11391h = iA2 + 27;
        this.f11394k.I(iA2);
        jVar.n(this.f11394k.c(), 0, this.f11390g);
        for (int i6 = 0; i6 < this.f11390g; i6++) {
            this.f11393j[i6] = this.f11394k.A();
            this.f11392i += this.f11393j[i6];
        }
        return true;
    }

    public void c() {
        this.f11384a = 0;
        this.f11385b = 0;
        this.f11386c = 0L;
        this.f11387d = 0L;
        this.f11388e = 0L;
        this.f11389f = 0L;
        this.f11390g = 0;
        this.f11391h = 0;
        this.f11392i = 0;
    }

    public boolean d(c1.j jVar) {
        return e(jVar, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r9.p() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r9.c(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(c1.j jVar, long j6) {
        com.google.android.exoplayer2.util.a.a(jVar.p() == jVar.m());
        while (true) {
            if ((j6 != -1 && jVar.p() + 4 >= j6) || !a(jVar, this.f11394k.c(), 0, 4, true)) {
                break;
            }
            this.f11394k.I(4);
            if (this.f11394k.C() == 1332176723) {
                jVar.g();
                return true;
            }
            jVar.h(1);
        }
    }
}
