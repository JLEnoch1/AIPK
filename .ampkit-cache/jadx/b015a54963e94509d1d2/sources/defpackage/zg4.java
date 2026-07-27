package defpackage;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class zg4 implements qu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f28706a = "&lt;".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f28707b = "&gt;".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f28708c = "&amp;".toCharArray();
    private static final char[] d = "&quot;".toCharArray();
    private static final char[] e = "&apos;".toCharArray();

    @Override // defpackage.qu3
    public Writer a(Writer writer, Map map) {
        return new a(writer);
    }

    class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Writer f28709a;

        a(Writer writer) {
            this.f28709a = writer;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f28709a.flush();
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            if (i == 34) {
                this.f28709a.write(zg4.d, 0, 6);
                return;
            }
            if (i == 60) {
                this.f28709a.write(zg4.f28706a, 0, 4);
                return;
            }
            if (i == 62) {
                this.f28709a.write(zg4.f28707b, 0, 4);
                return;
            }
            if (i == 38) {
                this.f28709a.write(zg4.f28708c, 0, 5);
            } else if (i != 39) {
                this.f28709a.write(i);
            } else {
                this.f28709a.write(zg4.e, 0, 6);
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            int i3 = i2 + i;
            int i4 = i;
            while (i < i3) {
                char c2 = cArr[i];
                if (c2 == '\"') {
                    this.f28709a.write(cArr, i4, i - i4);
                    this.f28709a.write(zg4.d, 0, 6);
                } else if (c2 == '<') {
                    this.f28709a.write(cArr, i4, i - i4);
                    this.f28709a.write(zg4.f28706a, 0, 4);
                } else if (c2 == '>') {
                    this.f28709a.write(cArr, i4, i - i4);
                    this.f28709a.write(zg4.f28707b, 0, 4);
                } else if (c2 == '&') {
                    this.f28709a.write(cArr, i4, i - i4);
                    this.f28709a.write(zg4.f28708c, 0, 5);
                } else if (c2 != '\'') {
                    i++;
                } else {
                    this.f28709a.write(cArr, i4, i - i4);
                    this.f28709a.write(zg4.e, 0, 6);
                }
                i4 = i + 1;
                i++;
            }
            int i5 = i3 - i4;
            if (i5 > 0) {
                this.f28709a.write(cArr, i4, i5);
            }
        }
    }
}
