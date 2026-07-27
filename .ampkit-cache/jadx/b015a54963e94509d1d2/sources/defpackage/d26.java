package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import defpackage.ev0;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class d26 implements gl2 {
    private static final Charset f = Charset.forName("UTF-8");
    private static final ev0 g;
    private static final ev0 h;
    private static final fl2 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f20004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f20005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f20006c;
    private final fl2 d;
    private final l26 e = new l26(this);

    static {
        ev0.b bVarA = ev0.a("key");
        r16 r16Var = new r16();
        r16Var.a(1);
        g = bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("value");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        h = bVarA2.b(r16Var2.b()).a();
        i = new fl2() { // from class: b26
            @Override // defpackage.fl2
            public final void a(Object obj, Object obj2) throws IOException {
                d26.i((Map.Entry) obj, (gl2) obj2);
            }
        };
    }

    d26(OutputStream outputStream, Map map, Map map2, fl2 fl2Var) {
        this.f20004a = outputStream;
        this.f20005b = map;
        this.f20006c = map2;
        this.d = fl2Var;
    }

    static /* synthetic */ void i(Map.Entry entry, gl2 gl2Var) throws IOException {
        gl2Var.a(g, entry.getKey());
        gl2Var.a(h, entry.getValue());
    }

    private static int j(ev0 ev0Var) {
        y16 y16Var = (y16) ev0Var.c(y16.class);
        if (y16Var != null) {
            return y16Var.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long k(fl2 fl2Var, Object obj) throws IOException {
        t16 t16Var = new t16();
        try {
            OutputStream outputStream = this.f20004a;
            this.f20004a = t16Var;
            try {
                fl2Var.a(obj, this);
                this.f20004a = outputStream;
                long jH = t16Var.h();
                t16Var.close();
                return jH;
            } catch (Throwable th) {
                this.f20004a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                t16Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static y16 l(ev0 ev0Var) {
        y16 y16Var = (y16) ev0Var.c(y16.class);
        if (y16Var != null) {
            return y16Var;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final d26 m(fl2 fl2Var, ev0 ev0Var, Object obj, boolean z) throws IOException {
        long jK = k(fl2Var, obj);
        if (z && jK == 0) {
            return this;
        }
        p((j(ev0Var) << 3) | 2);
        q(jK);
        fl2Var.a(obj, this);
        return this;
    }

    private final d26 n(f64 f64Var, ev0 ev0Var, Object obj, boolean z) throws IOException {
        this.e.a(ev0Var, z);
        f64Var.a(obj, this.e);
        return this;
    }

    private static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void p(int i2) throws IOException {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & (-128)) == 0) {
                this.f20004a.write(i3);
                return;
            } else {
                this.f20004a.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    private final void q(long j) throws IOException {
        while (true) {
            int i2 = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.f20004a.write(i2);
                return;
            } else {
                this.f20004a.write(i2 | 128);
                j >>>= 7;
            }
        }
    }

    @Override // defpackage.gl2
    @NonNull
    public final gl2 a(@NonNull ev0 ev0Var, @Nullable Object obj) throws IOException {
        e(ev0Var, obj, true);
        return this;
    }

    final gl2 b(@NonNull ev0 ev0Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        p((j(ev0Var) << 3) | 1);
        this.f20004a.write(o(8).putDouble(d).array());
        return this;
    }

    @Override // defpackage.gl2
    @NonNull
    public final /* synthetic */ gl2 c(@NonNull ev0 ev0Var, long j) throws IOException {
        g(ev0Var, j, true);
        return this;
    }

    final gl2 d(@NonNull ev0 ev0Var, float f2, boolean z) throws IOException {
        if (z && f2 == 0.0f) {
            return this;
        }
        p((j(ev0Var) << 3) | 5);
        this.f20004a.write(o(4).putFloat(f2).array());
        return this;
    }

    final gl2 e(@NonNull ev0 ev0Var, @Nullable Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    p((j(ev0Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    p(bytes.length);
                    this.f20004a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    e(ev0Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m(i, ev0Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    b(ev0Var, ((Double) obj).doubleValue(), z);
                    return this;
                }
                if (obj instanceof Float) {
                    d(ev0Var, ((Float) obj).floatValue(), z);
                    return this;
                }
                if (obj instanceof Number) {
                    g(ev0Var, ((Number) obj).longValue(), z);
                    return this;
                }
                if (obj instanceof Boolean) {
                    f(ev0Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    fl2 fl2Var = (fl2) this.f20005b.get(obj.getClass());
                    if (fl2Var != null) {
                        m(fl2Var, ev0Var, obj, z);
                        return this;
                    }
                    f64 f64Var = (f64) this.f20006c.get(obj.getClass());
                    if (f64Var != null) {
                        n(f64Var, ev0Var, obj, z);
                        return this;
                    }
                    if (obj instanceof v16) {
                        f(ev0Var, ((v16) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        f(ev0Var, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    m(this.d, ev0Var, obj, z);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    p((j(ev0Var) << 3) | 2);
                    p(bArr.length);
                    this.f20004a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final d26 f(@NonNull ev0 ev0Var, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            y16 y16VarL = l(ev0Var);
            int iOrdinal = y16VarL.zzb().ordinal();
            if (iOrdinal == 0) {
                p(y16VarL.zza() << 3);
                p(i2);
            } else if (iOrdinal == 1) {
                p(y16VarL.zza() << 3);
                p((i2 + i2) ^ (i2 >> 31));
            } else if (iOrdinal == 2) {
                p((y16VarL.zza() << 3) | 5);
                this.f20004a.write(o(4).putInt(i2).array());
            }
        }
        return this;
    }

    final d26 g(@NonNull ev0 ev0Var, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            y16 y16VarL = l(ev0Var);
            int iOrdinal = y16VarL.zzb().ordinal();
            if (iOrdinal == 0) {
                p(y16VarL.zza() << 3);
                q(j);
            } else if (iOrdinal == 1) {
                p(y16VarL.zza() << 3);
                q((j >> 63) ^ (j + j));
            } else if (iOrdinal == 2) {
                p((y16VarL.zza() << 3) | 1);
                this.f20004a.write(o(8).putLong(j).array());
            }
        }
        return this;
    }

    final d26 h(@Nullable Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        fl2 fl2Var = (fl2) this.f20005b.get(obj.getClass());
        if (fl2Var == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        fl2Var.a(obj, this);
        return this;
    }
}
