package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class wr1 implements gl2, g64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private wr1 f27536a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27537b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f27538c;
    private final Map<Class<?>, fl2<?>> d;
    private final Map<Class<?>, f64<?>> e;
    private final fl2<Object> f;
    private final boolean g;

    wr1(@NonNull Writer writer, @NonNull Map<Class<?>, fl2<?>> map, @NonNull Map<Class<?>, f64<?>> map2, fl2<Object> fl2Var, boolean z) {
        this.f27538c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = fl2Var;
        this.g = z;
    }

    private boolean k(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private wr1 n(@NonNull String str, @Nullable Object obj) throws EncodingException, IOException {
        p();
        this.f27538c.name(str);
        if (obj != null) {
            return e(obj, false);
        }
        this.f27538c.nullValue();
        return this;
    }

    private wr1 o(@NonNull String str, @Nullable Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        p();
        this.f27538c.name(str);
        return e(obj, false);
    }

    private void p() throws IOException {
        if (!this.f27537b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        wr1 wr1Var = this.f27536a;
        if (wr1Var != null) {
            wr1Var.p();
            this.f27536a.f27537b = false;
            this.f27536a = null;
            this.f27538c.endObject();
        }
    }

    @Override // defpackage.gl2
    @NonNull
    public gl2 a(@NonNull ev0 ev0Var, @Nullable Object obj) throws IOException {
        return h(ev0Var.b(), obj);
    }

    @Override // defpackage.gl2
    @NonNull
    public gl2 c(@NonNull ev0 ev0Var, long j) throws IOException {
        return g(ev0Var.b(), j);
    }

    @NonNull
    public wr1 d(long j) throws IOException {
        p();
        this.f27538c.value(j);
        return this;
    }

    @NonNull
    wr1 e(@Nullable Object obj, boolean z) throws IOException {
        int i = 0;
        if (z && k(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
        }
        if (obj == null) {
            this.f27538c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f27538c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f27538c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    e(it.next(), false);
                }
                this.f27538c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f27538c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        h((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.f27538c.endObject();
                return this;
            }
            fl2<?> fl2Var = this.d.get(obj.getClass());
            if (fl2Var != null) {
                return m(fl2Var, obj, z);
            }
            f64<?> f64Var = this.e.get(obj.getClass());
            if (f64Var != null) {
                f64Var.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m(this.f, obj, z);
            }
            add(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return j((byte[]) obj);
        }
        this.f27538c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.f27538c.value(r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                d(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.f27538c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.f27538c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                e(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                e(obj2, false);
            }
        }
        this.f27538c.endArray();
        return this;
    }

    @Override // defpackage.g64
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public wr1 add(@Nullable String str) throws IOException {
        p();
        this.f27538c.value(str);
        return this;
    }

    @NonNull
    public wr1 g(@NonNull String str, long j) throws IOException {
        p();
        this.f27538c.name(str);
        return d(j);
    }

    @NonNull
    public wr1 h(@NonNull String str, @Nullable Object obj) throws IOException {
        return this.g ? o(str, obj) : n(str, obj);
    }

    @Override // defpackage.g64
    @NonNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public wr1 b(boolean z) throws IOException {
        p();
        this.f27538c.value(z);
        return this;
    }

    @NonNull
    public wr1 j(@Nullable byte[] bArr) throws IOException {
        p();
        if (bArr == null) {
            this.f27538c.nullValue();
        } else {
            this.f27538c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    void l() throws IOException {
        p();
        this.f27538c.flush();
    }

    wr1 m(fl2<Object> fl2Var, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f27538c.beginObject();
        }
        fl2Var.a(obj, this);
        if (!z) {
            this.f27538c.endObject();
        }
        return this;
    }
}
