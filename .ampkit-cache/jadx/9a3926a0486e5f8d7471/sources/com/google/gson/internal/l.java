package com.google.gson.internal;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f5948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0061a f5949b = new C0061a();

        /* JADX INFO: renamed from: com.google.gson.internal.l$a$a, reason: collision with other inner class name */
        static class C0061a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f5950a;

            C0061a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i6) {
                return this.f5950a[i6];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f5950a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i6, int i7) {
                return new String(this.f5950a, i6, i7 - i6);
            }
        }

        a(Appendable appendable) {
            this.f5948a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i6) throws IOException {
            this.f5948a.append((char) i6);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) throws IOException {
            C0061a c0061a = this.f5949b;
            c0061a.f5950a = cArr;
            this.f5948a.append(c0061a, i6, i7 + i6);
        }
    }

    public static void a(com.google.gson.f fVar, JsonWriter jsonWriter) {
        l3.l.U.d(jsonWriter, fVar);
    }

    public static Writer b(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}
