package r2;

import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.s0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import q2.j;
import r2.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements q2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2.a f13158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f13159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q2.o f13161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f13163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f13164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f13165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f13166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f13167j;

    public static final class a extends a.C0209a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: renamed from: r2.b$b, reason: collision with other inner class name */
    public static final class C0210b implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r2.a f13168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13169b = 5242880;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f13170c = 20480;

        @Override // q2.j.a
        public q2.j a() {
            return new b((r2.a) com.google.android.exoplayer2.util.a.e(this.f13168a), this.f13169b, this.f13170c);
        }

        public C0210b b(int i6) {
            this.f13170c = i6;
            return this;
        }

        public C0210b c(r2.a aVar) {
            this.f13168a = aVar;
            return this;
        }

        public C0210b d(long j6) {
            this.f13169b = j6;
            return this;
        }
    }

    public b(r2.a aVar, long j6, int i6) {
        com.google.android.exoplayer2.util.a.h(j6 > 0 || j6 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j6 != -1 && j6 < 2097152) {
            com.google.android.exoplayer2.util.n.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f13158a = (r2.a) com.google.android.exoplayer2.util.a.e(aVar);
        this.f13159b = j6 == -1 ? Long.MAX_VALUE : j6;
        this.f13160c = i6;
    }

    private void a() {
        OutputStream outputStream = this.f13164g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            s0.n(this.f13164g);
            this.f13164g = null;
            File file = (File) s0.j(this.f13163f);
            this.f13163f = null;
            this.f13158a.b(file, this.f13165h);
        } catch (Throwable th) {
            s0.n(this.f13164g);
            this.f13164g = null;
            File file2 = (File) s0.j(this.f13163f);
            this.f13163f = null;
            file2.delete();
            throw th;
        }
    }

    private void c(q2.o oVar) {
        long j6 = oVar.f13029h;
        this.f13163f = this.f13158a.a((String) s0.j(oVar.f13030i), oVar.f13028g + this.f13166i, j6 != -1 ? Math.min(j6 - this.f13166i, this.f13162e) : -1L);
        OutputStream fileOutputStream = new FileOutputStream(this.f13163f);
        if (this.f13160c > 0) {
            b0 b0Var = this.f13167j;
            if (b0Var == null) {
                this.f13167j = new b0(fileOutputStream, this.f13160c);
            } else {
                b0Var.a(fileOutputStream);
            }
            fileOutputStream = this.f13167j;
        }
        this.f13164g = fileOutputStream;
        this.f13165h = 0L;
    }

    @Override // q2.j
    public void b(q2.o oVar) throws a {
        com.google.android.exoplayer2.util.a.e(oVar.f13030i);
        if (oVar.f13029h == -1 && oVar.d(2)) {
            this.f13161d = null;
            return;
        }
        this.f13161d = oVar;
        this.f13162e = oVar.d(4) ? this.f13159b : Long.MAX_VALUE;
        this.f13166i = 0L;
        try {
            c(oVar);
        } catch (IOException e6) {
            throw new a(e6);
        }
    }

    @Override // q2.j
    public void close() throws a {
        if (this.f13161d == null) {
            return;
        }
        try {
            a();
        } catch (IOException e6) {
            throw new a(e6);
        }
    }

    @Override // q2.j
    public void write(byte[] bArr, int i6, int i7) throws a {
        q2.o oVar = this.f13161d;
        if (oVar == null) {
            return;
        }
        int i8 = 0;
        while (i8 < i7) {
            try {
                if (this.f13165h == this.f13162e) {
                    a();
                    c(oVar);
                }
                int iMin = (int) Math.min(i7 - i8, this.f13162e - this.f13165h);
                ((OutputStream) s0.j(this.f13164g)).write(bArr, i6 + i8, iMin);
                i8 += iMin;
                long j6 = iMin;
                this.f13165h += j6;
                this.f13166i += j6;
            } catch (IOException e6) {
                throw new a(e6);
            }
        }
    }
}
