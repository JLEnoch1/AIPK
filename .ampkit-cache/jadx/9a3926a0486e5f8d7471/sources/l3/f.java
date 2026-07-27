package l3;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends JsonWriter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Writer f12057d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.gson.k f12058e = new com.google.gson.k("closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f12059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.gson.f f12061c;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f12057d);
        this.f12059a = new ArrayList();
        this.f12061c = com.google.gson.h.f5896a;
    }

    private com.google.gson.f b() {
        return (com.google.gson.f) this.f12059a.get(r0.size() - 1);
    }

    private void c(com.google.gson.f fVar) {
        if (this.f12060b != null) {
            if (!fVar.e() || getSerializeNulls()) {
                ((com.google.gson.i) b()).h(this.f12060b, fVar);
            }
            this.f12060b = null;
            return;
        }
        if (this.f12059a.isEmpty()) {
            this.f12061c = fVar;
            return;
        }
        com.google.gson.f fVarB = b();
        if (!(fVarB instanceof com.google.gson.e)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.e) fVarB).h(fVar);
    }

    public com.google.gson.f a() {
        if (this.f12059a.isEmpty()) {
            return this.f12061c;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12059a);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginArray() {
        com.google.gson.e eVar = new com.google.gson.e();
        c(eVar);
        this.f12059a.add(eVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginObject() {
        com.google.gson.i iVar = new com.google.gson.i();
        c(iVar);
        this.f12059a.add(iVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12059a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f12059a.add(f12058e);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endArray() {
        if (this.f12059a.isEmpty() || this.f12060b != null) {
            throw new IllegalStateException();
        }
        if (!(b() instanceof com.google.gson.e)) {
            throw new IllegalStateException();
        }
        this.f12059a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endObject() {
        if (this.f12059a.isEmpty() || this.f12060b != null) {
            throw new IllegalStateException();
        }
        if (!(b() instanceof com.google.gson.i)) {
            throw new IllegalStateException();
        }
        this.f12059a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() {
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter name(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f12059a.isEmpty() || this.f12060b != null) {
            throw new IllegalStateException();
        }
        if (!(b() instanceof com.google.gson.i)) {
            throw new IllegalStateException();
        }
        this.f12060b = str;
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter nullValue() {
        c(com.google.gson.h.f5896a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(double d6) {
        if (isLenient() || !(Double.isNaN(d6) || Double.isInfinite(d6))) {
            c(new com.google.gson.k(Double.valueOf(d6)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d6);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(long j6) {
        c(new com.google.gson.k(Long.valueOf(j6)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Boolean bool) {
        if (bool == null) {
            return nullValue();
        }
        c(new com.google.gson.k(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Number number) {
        if (number == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        c(new com.google.gson.k(number));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(String str) {
        if (str == null) {
            return nullValue();
        }
        c(new com.google.gson.k(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(boolean z5) {
        c(new com.google.gson.k(Boolean.valueOf(z5)));
        return this;
    }
}
