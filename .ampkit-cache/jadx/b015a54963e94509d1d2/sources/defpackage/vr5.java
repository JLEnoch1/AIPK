package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_common.zzah;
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
final class vr5 implements gl2 {
    private static final Charset f = Charset.forName("UTF-8");
    private static final ev0 g;
    private static final ev0 h;
    private static final fl2 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f27196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f27197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f27198c;
    private final fl2 d;
    private final is5 e = new is5(this);

    static {
        ev0.b bVarA = ev0.a("key");
        uq5 uq5Var = new uq5();
        uq5Var.a(1);
        g = bVarA.b(uq5Var.b()).a();
        ev0.b bVarA2 = ev0.a("value");
        uq5 uq5Var2 = new uq5();
        uq5Var2.a(2);
        h = bVarA2.b(uq5Var2.b()).a();
        i = new fl2() { // from class: qr5
            @Override // defpackage.fl2
            public final void a(Object obj, Object obj2) throws IOException {
                vr5.i((Map.Entry) obj, (gl2) obj2);
            }
        };
    }

    vr5(OutputStream outputStream, Map map, Map map2, fl2 fl2Var) {
        this.f27196a = outputStream;
        this.f27197b = map;
        this.f27198c = map2;
        this.d = fl2Var;
    }

    static /* synthetic */ void i(Map.Entry entry, gl2 gl2Var) throws IOException {
        gl2Var.a(g, entry.getKey());
        gl2Var.a(h, entry.getValue());
    }

    private static int j(ev0 ev0Var) {
        jr5 jr5Var = (jr5) ev0Var.c(jr5.class);
        if (jr5Var != null) {
            return jr5Var.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long k(fl2 fl2Var, Object obj) throws IOException {
        zq5 zq5Var = new zq5();
        try {
            OutputStream outputStream = this.f27196a;
            this.f27196a = zq5Var;
            try {
                fl2Var.a(obj, this);
                this.f27196a = outputStream;
                long jH = zq5Var.h();
                zq5Var.close();
                return jH;
            } catch (Throwable th) {
                this.f27196a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                zq5Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    private static jr5 l(ev0 ev0Var) {
        jr5 jr5Var = (jr5) ev0Var.c(jr5.class);
        if (jr5Var != null) {
            return jr5Var;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final vr5 m(fl2 fl2Var, ev0 ev0Var, Object obj, boolean z) throws IOException {
        long jK = k(fl2Var, obj);
        if (z && jK == 0) {
            return this;
        }
        p((j(ev0Var) << 3) | 2);
        q(jK);
        fl2Var.a(obj, this);
        return this;
    }

    private final vr5 n(f64 f64Var, ev0 ev0Var, Object obj, boolean z) throws IOException {
        this.e.a(ev0Var, z);
        f64Var.a(obj, this.e);
        return this;
    }

    private static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void p(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.f27196a;
            if (j == 0) {
                outputStream.write(i2 & 127);
                return;
            } else {
                outputStream.write((i2 & 127) | 128);
                i2 >>>= 7;
            }
        }
    }

    private final void q(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.f27196a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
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
        this.f27196a.write(o(8).putDouble(d).array());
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
        this.f27196a.write(o(4).putFloat(f2).array());
        return this;
    }

    final gl2 e(@NonNull ev0 ev0Var, @Nullable Object obj, boolean z) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            p((j(ev0Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            p(bytes.length);
            this.f27196a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                e(ev0Var, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m(i, ev0Var, (Map.Entry) it2.next(), false);
            }
            return this;
        }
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
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            p((j(ev0Var) << 3) | 2);
            p(bArr.length);
            this.f27196a.write(bArr);
            return this;
        }
        fl2 fl2Var = (fl2) this.f27197b.get(obj.getClass());
        if (fl2Var != null) {
            m(fl2Var, ev0Var, obj, z);
            return this;
        }
        f64 f64Var = (f64) this.f27198c.get(obj.getClass());
        if (f64Var != null) {
            n(f64Var, ev0Var, obj, z);
            return this;
        }
        if (obj instanceof cr5) {
            f(ev0Var, ((cr5) obj).zza(), true);
            return this;
        }
        if (obj instanceof Enum) {
            f(ev0Var, ((Enum) obj).ordinal(), true);
            return this;
        }
        m(this.d, ev0Var, obj, z);
        return this;
    }

    final vr5 f(@NonNull ev0 ev0Var, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return this;
        }
        jr5 jr5VarL = l(ev0Var);
        zzah zzahVar = zzah.DEFAULT;
        int iOrdinal = jr5VarL.zzb().ordinal();
        if (iOrdinal == 0) {
            p(jr5VarL.zza() << 3);
            p(i2);
        } else if (iOrdinal == 1) {
            p(jr5VarL.zza() << 3);
            p((i2 + i2) ^ (i2 >> 31));
        } else if (iOrdinal == 2) {
            p((jr5VarL.zza() << 3) | 5);
            this.f27196a.write(o(4).putInt(i2).array());
        }
        return this;
    }

    final vr5 g(@NonNull ev0 ev0Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return this;
        }
        jr5 jr5VarL = l(ev0Var);
        zzah zzahVar = zzah.DEFAULT;
        int iOrdinal = jr5VarL.zzb().ordinal();
        if (iOrdinal == 0) {
            p(jr5VarL.zza() << 3);
            q(j);
        } else if (iOrdinal == 1) {
            p(jr5VarL.zza() << 3);
            q((j >> 63) ^ (j + j));
        } else if (iOrdinal == 2) {
            p((jr5VarL.zza() << 3) | 1);
            this.f27196a.write(o(8).putLong(j).array());
        }
        return this;
    }

    final vr5 h(@Nullable Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        fl2 fl2Var = (fl2) this.f27197b.get(obj.getClass());
        if (fl2Var == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        fl2Var.a(obj, this);
        return this;
    }
}
