package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public final class dq3 {
    public static zq1 a(JsonReader jsonReader) throws JsonParseException {
        boolean z;
        try {
            try {
                jsonReader.peek();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return q14.X.read(jsonReader);
            } catch (EOFException e2) {
                e = e2;
                if (z) {
                    return ar1.f1900a;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    public static void b(zq1 zq1Var, JsonWriter jsonWriter) throws IOException {
        q14.X.write(jsonWriter, zq1Var);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f20242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0668a f20243b = new C0668a();

        /* JADX INFO: renamed from: dq3$a$a, reason: collision with other inner class name */
        static class C0668a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f20244a;

            C0668a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f20244a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f20244a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f20244a, i, i2 - i);
            }
        }

        a(Appendable appendable) {
            this.f20242a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C0668a c0668a = this.f20243b;
            c0668a.f20244a = cArr;
            this.f20242a.append(c0668a, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f20242a.append((char) i);
        }
    }
}
