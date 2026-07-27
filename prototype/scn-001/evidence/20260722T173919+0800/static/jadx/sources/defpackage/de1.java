package defpackage;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class de1 implements qu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f20118a = "&lt;".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f20119b = "&gt;".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f20120c = "&amp;".toCharArray();
    private static final char[] d = "&quot;".toCharArray();

    @Override // defpackage.qu3
    public Writer a(Writer writer, Map map) {
        return new a(writer);
    }

    class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Writer f20121a;

        a(Writer writer) {
            this.f20121a = writer;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f20121a.flush();
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            if (i == 34) {
                this.f20121a.write(de1.d, 0, 6);
                return;
            }
            if (i == 38) {
                this.f20121a.write(de1.f20120c, 0, 5);
                return;
            }
            if (i == 60) {
                this.f20121a.write(de1.f20118a, 0, 4);
            } else if (i != 62) {
                this.f20121a.write(i);
            } else {
                this.f20121a.write(de1.f20119b, 0, 4);
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            int i3 = i2 + i;
            int i4 = i;
            while (i < i3) {
                char c2 = cArr[i];
                if (c2 == '\"') {
                    this.f20121a.write(cArr, i4, i - i4);
                    this.f20121a.write(de1.d, 0, 6);
                } else if (c2 == '&') {
                    this.f20121a.write(cArr, i4, i - i4);
                    this.f20121a.write(de1.f20120c, 0, 5);
                } else if (c2 == '<') {
                    this.f20121a.write(cArr, i4, i - i4);
                    this.f20121a.write(de1.f20118a, 0, 4);
                } else if (c2 != '>') {
                    i++;
                } else {
                    this.f20121a.write(cArr, i4, i - i4);
                    this.f20121a.write(de1.f20119b, 0, 4);
                }
                i4 = i + 1;
                i++;
            }
            int i5 = i3 - i4;
            if (i5 > 0) {
                this.f20121a.write(cArr, i4, i5);
            }
        }
    }
}
