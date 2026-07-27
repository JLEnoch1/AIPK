package defpackage;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ur1 extends JsonWriter {
    private static final Writer d = new a();
    private static final lr1 e = new lr1("closed");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<zq1> f26873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zq1 f26875c;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public ur1() {
        super(d);
        this.f26873a = new ArrayList();
        this.f26875c = ar1.f1900a;
    }

    private zq1 q() {
        return this.f26873a.get(r0.size() - 1);
    }

    private void r(zq1 zq1Var) {
        if (this.f26874b != null) {
            if (!zq1Var.l() || getSerializeNulls()) {
                ((br1) q()).o(this.f26874b, zq1Var);
            }
            this.f26874b = null;
            return;
        }
        if (this.f26873a.isEmpty()) {
            this.f26875c = zq1Var;
            return;
        }
        zq1 zq1VarQ = q();
        if (!(zq1VarQ instanceof qq1)) {
            throw new IllegalStateException();
        }
        ((qq1) zq1VarQ).o(zq1Var);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginArray() throws IOException {
        qq1 qq1Var = new qq1();
        r(qq1Var);
        this.f26873a.add(qq1Var);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter beginObject() throws IOException {
        br1 br1Var = new br1();
        r(br1Var);
        this.f26873a.add(br1Var);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f26873a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f26873a.add(e);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endArray() throws IOException {
        if (this.f26873a.isEmpty() || this.f26874b != null) {
            throw new IllegalStateException();
        }
        if (!(q() instanceof qq1)) {
            throw new IllegalStateException();
        }
        this.f26873a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter endObject() throws IOException {
        if (this.f26873a.isEmpty() || this.f26874b != null) {
            throw new IllegalStateException();
        }
        if (!(q() instanceof br1)) {
            throw new IllegalStateException();
        }
        this.f26873a.remove(r0.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws IOException {
    }

    public zq1 h() {
        if (this.f26873a.isEmpty()) {
            return this.f26875c;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f26873a);
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter name(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f26873a.isEmpty() || this.f26874b != null) {
            throw new IllegalStateException();
        }
        if (!(q() instanceof br1)) {
            throw new IllegalStateException();
        }
        this.f26874b = str;
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter nullValue() throws IOException {
        r(ar1.f1900a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        r(new lr1(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(boolean z) throws IOException {
        r(new lr1(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            return nullValue();
        }
        r(new lr1(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(double d2) throws IOException {
        if (!isLenient() && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
        }
        r(new lr1(Double.valueOf(d2)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(long j) throws IOException {
        r(new lr1(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        r(new lr1(number));
        return this;
    }
}
