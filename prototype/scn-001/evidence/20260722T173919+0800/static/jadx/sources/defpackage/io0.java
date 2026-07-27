package defpackage;

import android.graphics.ColorSpace;
import android.util.Pair;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imageutils.HeifExifUtil;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class io0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final yx<PooledByteBuffer> f22812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final er3<FileInputStream> f22813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private si1 f22814c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    @Nullable
    private lr j;

    @Nullable
    private ColorSpace k;

    public io0(yx<PooledByteBuffer> yxVar) {
        this.f22814c = si1.f26209c;
        this.d = -1;
        this.e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        kz2.b(yx.F(yxVar));
        this.f22812a = yxVar.clone();
        this.f22813b = null;
    }

    public static boolean S(io0 io0Var) {
        return io0Var.d >= 0 && io0Var.f >= 0 && io0Var.g >= 0;
    }

    public static boolean U(@Nullable io0 io0Var) {
        return io0Var != null && io0Var.T();
    }

    private void b0() {
        if (this.f < 0 || this.g < 0) {
            V();
        }
    }

    private bj1 k0() throws Throwable {
        InputStream inputStream;
        try {
            inputStream = getInputStream();
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            bj1 bj1VarB = go.b(inputStream);
            this.k = bj1VarB.a();
            Pair<Integer, Integer> pairB = bj1VarB.b();
            if (pairB != null) {
                this.f = ((Integer) pairB.first).intValue();
                this.g = ((Integer) pairB.second).intValue();
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return bj1VarB;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private Pair<Integer, Integer> l0() {
        Pair<Integer, Integer> pairG = ed4.g(getInputStream());
        if (pairG != null) {
            this.f = ((Integer) pairG.first).intValue();
            this.g = ((Integer) pairG.second).intValue();
        }
        return pairG;
    }

    public static io0 m(io0 io0Var) {
        if (io0Var != null) {
            return io0Var.h();
        }
        return null;
    }

    public static void q(@Nullable io0 io0Var) {
        if (io0Var != null) {
            io0Var.close();
        }
    }

    @Nullable
    public lr A() {
        return this.j;
    }

    public void A0(int i) {
        this.h = i;
    }

    public void C0(int i) {
        this.f = i;
    }

    @Nullable
    public ColorSpace D() {
        b0();
        return this.k;
    }

    public int E() {
        b0();
        return this.e;
    }

    public String F(int i) {
        yx<PooledByteBuffer> yxVarW = w();
        if (yxVarW == null) {
            return "";
        }
        int iMin = Math.min(M(), i);
        byte[] bArr = new byte[iMin];
        try {
            PooledByteBuffer pooledByteBufferA = yxVarW.A();
            if (pooledByteBufferA == null) {
                return "";
            }
            pooledByteBufferA.a(0, bArr, 0, iMin);
            yxVarW.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } finally {
            yxVarW.close();
        }
    }

    public si1 H() {
        b0();
        return this.f22814c;
    }

    public int I() {
        b0();
        return this.d;
    }

    public int J() {
        return this.h;
    }

    public int M() {
        yx<PooledByteBuffer> yxVar = this.f22812a;
        return (yxVar == null || yxVar.A() == null) ? this.i : this.f22812a.A().size();
    }

    public boolean P(int i) {
        if (this.f22814c != jf0.f23052a || this.f22813b != null) {
            return true;
        }
        kz2.g(this.f22812a);
        PooledByteBuffer pooledByteBufferA = this.f22812a.A();
        return pooledByteBufferA.c(i + (-2)) == -1 && pooledByteBufferA.c(i - 1) == -39;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean T() {
        /*
            r1 = this;
            monitor-enter(r1)
            yx<com.facebook.common.memory.PooledByteBuffer> r0 = r1.f22812a     // Catch: java.lang.Throwable -> L13
            boolean r0 = defpackage.yx.F(r0)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            er3<java.io.FileInputStream> r0 = r1.f22813b     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io0.T():boolean");
    }

    public void V() {
        si1 si1VarC = ti1.c(getInputStream());
        this.f22814c = si1VarC;
        Pair<Integer, Integer> pairL0 = jf0.b(si1VarC) ? l0() : k0().b();
        if (si1VarC == jf0.f23052a && this.d == -1) {
            if (pairL0 != null) {
                int iB = vp1.b(getInputStream());
                this.e = iB;
                this.d = vp1.a(iB);
                return;
            }
            return;
        }
        if (si1VarC != jf0.k || this.d != -1) {
            this.d = 0;
            return;
        }
        int iA = HeifExifUtil.a(getInputStream());
        this.e = iA;
        this.d = vp1.a(iA);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        yx.w(this.f22812a);
    }

    public int getHeight() {
        b0();
        return this.g;
    }

    public InputStream getInputStream() {
        er3<FileInputStream> er3Var = this.f22813b;
        if (er3Var != null) {
            return er3Var.get();
        }
        yx yxVarR = yx.r(this.f22812a);
        if (yxVarR == null) {
            return null;
        }
        try {
            return new ey2((PooledByteBuffer) yxVarR.A());
        } finally {
            yx.w(yxVarR);
        }
    }

    public int getWidth() {
        b0();
        return this.f;
    }

    public io0 h() {
        io0 io0Var;
        er3<FileInputStream> er3Var = this.f22813b;
        if (er3Var != null) {
            io0Var = new io0(er3Var, this.i);
        } else {
            yx yxVarR = yx.r(this.f22812a);
            if (yxVarR == null) {
                io0Var = null;
            } else {
                try {
                    io0Var = new io0((yx<PooledByteBuffer>) yxVarR);
                } finally {
                    yx.w(yxVarR);
                }
            }
        }
        if (io0Var != null) {
            io0Var.r(this);
        }
        return io0Var;
    }

    public void o0(@Nullable lr lrVar) {
        this.j = lrVar;
    }

    public void p0(int i) {
        this.e = i;
    }

    public void r(io0 io0Var) {
        this.f22814c = io0Var.H();
        this.f = io0Var.getWidth();
        this.g = io0Var.getHeight();
        this.d = io0Var.I();
        this.e = io0Var.E();
        this.h = io0Var.J();
        this.i = io0Var.M();
        this.j = io0Var.A();
        this.k = io0Var.D();
    }

    public void t0(int i) {
        this.g = i;
    }

    public void v0(si1 si1Var) {
        this.f22814c = si1Var;
    }

    public yx<PooledByteBuffer> w() {
        return yx.r(this.f22812a);
    }

    public void y0(int i) {
        this.d = i;
    }

    public io0(er3<FileInputStream> er3Var) {
        this.f22814c = si1.f26209c;
        this.d = -1;
        this.e = 0;
        this.f = -1;
        this.g = -1;
        this.h = 1;
        this.i = -1;
        kz2.g(er3Var);
        this.f22812a = null;
        this.f22813b = er3Var;
    }

    public io0(er3<FileInputStream> er3Var, int i) {
        this(er3Var);
        this.i = i;
    }
}
