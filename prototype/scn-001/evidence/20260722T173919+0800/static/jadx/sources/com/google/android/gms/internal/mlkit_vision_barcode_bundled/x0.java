package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import defpackage.g06;
import defpackage.m06;
import defpackage.m26;
import defpackage.n06;
import defpackage.p26;
import defpackage.r06;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x0<MessageType extends x0<MessageType, BuilderType>, BuilderType extends s0<MessageType, BuilderType>> extends u<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected l2 zzc = l2.c();

    protected static final boolean B(x0 x0Var, boolean z) {
        byte bByteValue = ((Byte) x0Var.F(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zN = t1.a().b(x0Var.getClass()).N(x0Var);
        if (z) {
            x0Var.F(2, true != zN ? null : x0Var, null);
        }
        return zN;
    }

    private final int D(a2 a2Var) {
        return t1.a().b(getClass()).J(this);
    }

    private static x0 E(x0 x0Var, byte[] bArr, int i, int i2, k0 k0Var) throws zzer {
        if (i2 == 0) {
            return x0Var;
        }
        x0 x0VarO = x0Var.o();
        try {
            a2 a2VarB = t1.a().b(x0VarO.getClass());
            a2VarB.M(x0VarO, bArr, 0, i2, new x(k0Var));
            a2VarB.G(x0VarO);
            return x0VarO;
        } catch (zzer e) {
            throw e;
        } catch (zzgr e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzer) {
                throw ((zzer) e3.getCause());
            }
            throw new zzer(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static w0 m(p26 p26Var, Object obj, p26 p26Var2, g06 g06Var, int i, zzhf zzhfVar, Class cls) {
        return new w0(p26Var, obj, p26Var2, new v0(null, i, zzhfVar, false, false), cls);
    }

    static x0 n(Class cls) {
        Map map = zzb;
        x0 x0Var = (x0) map.get(cls);
        if (x0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                x0Var = (x0) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (x0Var == null) {
            x0Var = (x0) ((x0) r2.j(cls)).F(6, null, null);
            if (x0Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, x0Var);
        }
        return x0Var;
    }

    protected static x0 p(x0 x0Var, byte[] bArr, k0 k0Var) throws zzer {
        x0 x0VarE = E(x0Var, bArr, 0, bArr.length, k0Var);
        if (x0VarE == null || B(x0VarE, true)) {
            return x0VarE;
        }
        throw new zzgr(x0VarE).zza();
    }

    protected static m06 q() {
        return p0.e();
    }

    protected static m06 r(m06 m06Var) {
        int size = m06Var.size();
        return m06Var.d(size == 0 ? 10 : size + size);
    }

    protected static n06 s() {
        return y0.e();
    }

    protected static r06 t() {
        return u1.c();
    }

    protected static r06 u(r06 r06Var) {
        int size = r06Var.size();
        return r06Var.d(size == 0 ? 10 : size + size);
    }

    static Object v(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object w(p26 p26Var, String str, Object[] objArr) {
        return new v1(p26Var, str, objArr);
    }

    protected static void z(Class cls, x0 x0Var) {
        x0Var.y();
        zzb.put(cls, x0Var);
    }

    final void A(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean C() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object F(int i, Object obj, Object obj2);

    @Override // defpackage.p26
    public final int a() {
        int iD;
        if (C()) {
            iD = D(null);
            if (iD < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + iD);
            }
        } else {
            iD = this.zzd & Integer.MAX_VALUE;
            if (iD == Integer.MAX_VALUE) {
                iD = D(null);
                if (iD < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + iD);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iD;
            }
        }
        return iD;
    }

    @Override // defpackage.p26
    public final void b(g0 g0Var) throws IOException {
        t1.a().b(getClass()).H(this, h0.L(g0Var));
    }

    @Override // defpackage.p26
    public final /* synthetic */ m26 c() {
        return (s0) F(5, null, null);
    }

    @Override // defpackage.s26
    public final /* synthetic */ p26 d() {
        return (x0) F(6, null, null);
    }

    @Override // defpackage.s26
    public final boolean e() {
        return B(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return t1.a().b(getClass()).L(this, (x0) obj);
    }

    @Override // defpackage.p26
    public final /* synthetic */ m26 g() {
        s0 s0Var = (s0) F(5, null, null);
        s0Var.j(this);
        return s0Var;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.u
    final int h(a2 a2Var) {
        if (C()) {
            int iJ = a2Var.J(this);
            if (iJ >= 0) {
                return iJ;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iJ);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iJ2 = a2Var.J(this);
        if (iJ2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iJ2;
            return iJ2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iJ2);
    }

    public final int hashCode() {
        if (C()) {
            return j();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iJ = j();
        this.zza = iJ;
        return iJ;
    }

    final int j() {
        return t1.a().b(getClass()).I(this);
    }

    protected final s0 k() {
        return (s0) F(5, null, null);
    }

    public final s0 l() {
        s0 s0Var = (s0) F(5, null, null);
        s0Var.j(this);
        return s0Var;
    }

    final x0 o() {
        return (x0) F(4, null, null);
    }

    public final String toString() {
        return o1.a(this, super.toString());
    }

    protected final void x() {
        t1.a().b(getClass()).G(this);
        y();
    }

    final void y() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
