package defpackage;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class tr1 extends JsonReader {
    private static final Reader e = new a();
    private static final Object f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f26564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f26566c;
    private int[] d;

    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    }

    public tr1(zq1 zq1Var) {
        super(e);
        this.f26564a = new Object[32];
        this.f26565b = 0;
        this.f26566c = new String[32];
        this.d = new int[32];
        A(zq1Var);
    }

    private void A(Object obj) {
        int i = this.f26565b;
        Object[] objArr = this.f26564a;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f26564a = Arrays.copyOf(objArr, i2);
            this.d = Arrays.copyOf(this.d, i2);
            this.f26566c = (String[]) Arrays.copyOf(this.f26566c, i2);
        }
        Object[] objArr2 = this.f26564a;
        int i3 = this.f26565b;
        this.f26565b = i3 + 1;
        objArr2[i3] = obj;
    }

    private void b(JsonToken jsonToken) throws IOException {
        if (peek() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + peek() + locationString());
    }

    private Object h() {
        return this.f26564a[this.f26565b - 1];
    }

    private String locationString() {
        return " at path " + getPath();
    }

    private Object q() {
        Object[] objArr = this.f26564a;
        int i = this.f26565b - 1;
        this.f26565b = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() throws IOException {
        b(JsonToken.BEGIN_ARRAY);
        A(((qq1) h()).iterator());
        this.d[this.f26565b - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() throws IOException {
        b(JsonToken.BEGIN_OBJECT);
        A(((br1) h()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26564a = new Object[]{f};
        this.f26565b = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() throws IOException {
        b(JsonToken.END_ARRAY);
        q();
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() throws IOException {
        b(JsonToken.END_OBJECT);
        q();
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.f26565b) {
            Object[] objArr = this.f26564a;
            Object obj = objArr[i];
            if (obj instanceof qq1) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.d[i]);
                    sb.append(']');
                }
            } else if (obj instanceof br1) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f26566c[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() throws IOException {
        JsonToken jsonTokenPeek = peek();
        return (jsonTokenPeek == JsonToken.END_OBJECT || jsonTokenPeek == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws IOException {
        b(JsonToken.BOOLEAN);
        boolean zO = ((lr1) q()).o();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zO;
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        double dP = ((lr1) h()).p();
        if (!isLenient() && (Double.isNaN(dP) || Double.isInfinite(dP))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dP);
        }
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dP;
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        int iA = ((lr1) h()).a();
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iA;
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
        }
        long jI = ((lr1) h()).i();
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jI;
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextName() throws IOException {
        b(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) h()).next();
        String str = (String) entry.getKey();
        this.f26566c[this.f26565b - 1] = str;
        A(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() throws IOException {
        b(JsonToken.NULL);
        q();
        int i = this.f26565b;
        if (i > 0) {
            int[] iArr = this.d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String nextString() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenPeek == jsonToken || jsonTokenPeek == JsonToken.NUMBER) {
            String strJ = ((lr1) q()).j();
            int i = this.f26565b;
            if (i > 0) {
                int[] iArr = this.d;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strJ;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public JsonToken peek() throws IOException {
        if (this.f26565b == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objH = h();
        if (objH instanceof Iterator) {
            boolean z = this.f26564a[this.f26565b - 2] instanceof br1;
            Iterator it = (Iterator) objH;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            A(it.next());
            return peek();
        }
        if (objH instanceof br1) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objH instanceof qq1) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (!(objH instanceof lr1)) {
            if (objH instanceof ar1) {
                return JsonToken.NULL;
            }
            if (objH == f) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        lr1 lr1Var = (lr1) objH;
        if (lr1Var.x()) {
            return JsonToken.STRING;
        }
        if (lr1Var.t()) {
            return JsonToken.BOOLEAN;
        }
        if (lr1Var.v()) {
            return JsonToken.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() throws IOException {
        if (peek() == JsonToken.NAME) {
            nextName();
            this.f26566c[this.f26565b - 2] = "null";
        } else {
            q();
            int i = this.f26565b;
            if (i > 0) {
                this.f26566c[i - 1] = "null";
            }
        }
        int i2 = this.f26565b;
        if (i2 > 0) {
            int[] iArr = this.d;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return tr1.class.getSimpleName();
    }

    public void w() throws IOException {
        b(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) h()).next();
        A(entry.getValue());
        A(new lr1((String) entry.getKey()));
    }
}
