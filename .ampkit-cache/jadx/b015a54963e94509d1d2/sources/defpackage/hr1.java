package defpackage;

import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class hr1 implements kl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mr1 f21977a;

    public hr1(Reader reader) {
        this.f21977a = new mr1(reader);
    }

    public boolean A() throws IOException {
        return this.f21977a.M();
    }

    @Override // defpackage.kl2
    public TimeZone B0(mf1 mf1Var) throws IOException {
        if (this.f21977a.peek() == JsonToken.NULL) {
            this.f21977a.S();
            return null;
        }
        try {
            return TimeZone.getTimeZone(this.f21977a.nextString());
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Error when deserializing TimeZone", e);
            return null;
        }
    }

    public void D() throws IOException {
        this.f21977a.S();
    }

    @Override // defpackage.kl2
    public Date E0(mf1 mf1Var) throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return jl2.a(this.f21977a.nextString(), mf1Var);
        }
        this.f21977a.S();
        return null;
    }

    @Override // defpackage.kl2
    public Integer W() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return Integer.valueOf(this.f21977a.nextInt());
        }
        this.f21977a.S();
        return null;
    }

    @Override // defpackage.kl2
    public <T> T X(mf1 mf1Var, xq1<T> xq1Var) throws Exception {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return xq1Var.a(this, mf1Var);
        }
        this.f21977a.S();
        return null;
    }

    @Override // defpackage.kl2
    public Long Y() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return Long.valueOf(this.f21977a.nextLong());
        }
        this.f21977a.S();
        return null;
    }

    @Override // defpackage.kl2
    public void a0(mf1 mf1Var, Map<String, Object> map, String str) {
        try {
            map.put(str, x0());
        } catch (Exception e) {
            mf1Var.a(SentryLevel.ERROR, e, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // defpackage.kl2
    public void beginObject() throws IOException {
        this.f21977a.beginObject();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f21977a.close();
    }

    @Override // defpackage.kl2
    public float e0() throws IOException {
        return (float) this.f21977a.nextDouble();
    }

    @Override // defpackage.kl2
    public void endObject() throws IOException {
        this.f21977a.endObject();
    }

    @Override // defpackage.kl2
    public String f0() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return this.f21977a.nextString();
        }
        this.f21977a.S();
        return null;
    }

    public void h() throws IOException {
        this.f21977a.h();
    }

    @Override // defpackage.kl2
    public <T> List<T> j0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (this.f21977a.peek() == JsonToken.NULL) {
            this.f21977a.S();
            return null;
        }
        this.f21977a.h();
        ArrayList arrayList = new ArrayList();
        if (this.f21977a.H()) {
            do {
                try {
                    arrayList.add(xq1Var.a(this, mf1Var));
                } catch (Exception e) {
                    mf1Var.b(SentryLevel.WARNING, "Failed to deserialize object in list.", e);
                }
            } while (this.f21977a.peek() == JsonToken.BEGIN_OBJECT);
        }
        this.f21977a.D();
        return arrayList;
    }

    @Override // defpackage.kl2
    public double nextDouble() throws IOException {
        return this.f21977a.nextDouble();
    }

    @Override // defpackage.kl2
    public int nextInt() throws IOException {
        return this.f21977a.nextInt();
    }

    @Override // defpackage.kl2
    public long nextLong() throws IOException {
        return this.f21977a.nextLong();
    }

    @Override // defpackage.kl2
    public String nextName() throws IOException {
        return this.f21977a.nextName();
    }

    @Override // defpackage.kl2
    public String nextString() throws IOException {
        return this.f21977a.nextString();
    }

    @Override // defpackage.kl2
    public JsonToken peek() throws IOException {
        return this.f21977a.peek();
    }

    public void q() throws IOException {
        this.f21977a.D();
    }

    @Override // defpackage.kl2
    public <T> Map<String, List<T>> r0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (peek() == JsonToken.NULL) {
            D();
            return null;
        }
        HashMap map = new HashMap();
        beginObject();
        if (w()) {
            while (true) {
                String strNextName = nextName();
                List<T> listJ0 = j0(mf1Var, xq1Var);
                if (listJ0 != null) {
                    map.put(strNextName, listJ0);
                }
                if (peek() != JsonToken.BEGIN_OBJECT && peek() != JsonToken.NAME) {
                    break;
                }
            }
        }
        endObject();
        return map;
    }

    @Override // defpackage.kl2
    public Float s0() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return Float.valueOf(e0());
        }
        this.f21977a.S();
        return null;
    }

    @Override // defpackage.kl2
    public void setLenient(boolean z) {
        this.f21977a.setLenient(z);
    }

    @Override // defpackage.kl2
    public void skipValue() throws IOException {
        this.f21977a.skipValue();
    }

    @Override // defpackage.kl2
    public Double v() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return Double.valueOf(this.f21977a.nextDouble());
        }
        this.f21977a.S();
        return null;
    }

    public boolean w() throws IOException {
        return this.f21977a.H();
    }

    @Override // defpackage.kl2
    public <T> Map<String, T> w0(mf1 mf1Var, xq1<T> xq1Var) throws IOException {
        if (this.f21977a.peek() == JsonToken.NULL) {
            this.f21977a.S();
            return null;
        }
        this.f21977a.beginObject();
        HashMap map = new HashMap();
        if (this.f21977a.H()) {
            while (true) {
                try {
                    map.put(this.f21977a.nextName(), xq1Var.a(this, mf1Var));
                } catch (Exception e) {
                    mf1Var.b(SentryLevel.WARNING, "Failed to deserialize object in map.", e);
                }
                if (this.f21977a.peek() != JsonToken.BEGIN_OBJECT && this.f21977a.peek() != JsonToken.NAME) {
                    break;
                }
            }
        }
        this.f21977a.endObject();
        return map;
    }

    @Override // defpackage.kl2
    public Object x0() throws IOException {
        return new gr1().e(this);
    }

    @Override // defpackage.kl2
    public Boolean y() throws IOException {
        if (this.f21977a.peek() != JsonToken.NULL) {
            return Boolean.valueOf(this.f21977a.M());
        }
        this.f21977a.S();
        return null;
    }
}
