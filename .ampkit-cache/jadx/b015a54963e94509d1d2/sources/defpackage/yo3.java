package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.j;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class yo3 implements qu3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yo3 f28471b = new yo3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28472a;

    private static class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Writer f28473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f28474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f28475c;
        private int d = 0;
        private boolean e = true;
        private int f = 0;

        public a(Writer writer, int i, boolean z) {
            this.f28473a = writer;
            this.f28475c = z;
            this.f28474b = new char[i];
        }

        private void h() throws IOException {
            this.f28473a.write(this.f28474b, 0, this.d);
            this.d = 0;
        }

        private void m(char c2) {
            int i = this.f;
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                if (c2 == '\n') {
                    this.f = 5;
                    return;
                } else {
                    this.f = 4;
                    return;
                }
            }
            if (c2 == '\r') {
                this.f = 3;
            } else if (c2 == '\n') {
                this.f = 6;
            }
        }

        private void q(char[] cArr, int i, int i2) {
            int i3 = i2 + i;
            while (i < i3) {
                char c2 = cArr[i];
                if (Character.isWhitespace(c2)) {
                    this.e = true;
                    m(c2);
                } else if (this.e) {
                    this.e = false;
                    w();
                    char[] cArr2 = this.f28474b;
                    int i4 = this.d;
                    this.d = i4 + 1;
                    cArr2[i4] = c2;
                } else {
                    char[] cArr3 = this.f28474b;
                    int i5 = this.d;
                    this.d = i5 + 1;
                    cArr3[i5] = c2;
                }
                i++;
            }
        }

        private void w() {
            switch (this.f) {
                case 1:
                case 2:
                    char[] cArr = this.f28474b;
                    int i = this.d;
                    this.d = i + 1;
                    cArr[i] = ' ';
                    break;
                case 3:
                case 4:
                    char[] cArr2 = this.f28474b;
                    int i2 = this.d;
                    this.d = i2 + 1;
                    cArr2[i2] = '\r';
                    break;
                case 5:
                    char[] cArr3 = this.f28474b;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    cArr3[i3] = '\r';
                case 6:
                    char[] cArr4 = this.f28474b;
                    int i4 = this.d;
                    this.d = i4 + 1;
                    cArr4[i4] = '\n';
                    break;
            }
            this.f = this.f28475c ? 1 : 2;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            h();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            h();
            this.f28473a.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            while (true) {
                int length = (this.f28474b.length - this.d) - 2;
                if (length >= i2) {
                    q(cArr, i, i2);
                    return;
                } else if (length <= 0) {
                    h();
                } else {
                    q(cArr, i, length);
                    h();
                    i += length;
                    i2 -= length;
                }
            }
        }
    }

    public yo3() {
        this(2048);
    }

    @Override // defpackage.qu3
    public Writer a(Writer writer, Map map) throws TemplateModelException {
        int iIntValue = this.f28472a;
        boolean asBoolean = false;
        if (map != null) {
            try {
                lu3 lu3Var = (lu3) map.get("buffer_size");
                if (lu3Var != null) {
                    iIntValue = lu3Var.getAsNumber().intValue();
                }
                try {
                    j jVar = (j) map.get("single_line");
                    if (jVar != null) {
                        asBoolean = jVar.getAsBoolean();
                    }
                } catch (ClassCastException unused) {
                    throw new TemplateModelException("Expecting boolean argument to single_line");
                }
            } catch (ClassCastException unused2) {
                throw new TemplateModelException("Expecting numerical argument to buffer_size");
            }
        }
        return new a(writer, iIntValue, asBoolean);
    }

    public yo3(int i) {
        this.f28472a = i;
    }
}
