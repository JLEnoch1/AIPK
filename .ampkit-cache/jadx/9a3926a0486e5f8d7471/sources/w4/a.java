package w4;

import b5.b;
import b5.e;
import e5.k;
import e5.p;
import e5.q;
import f5.f;
import h5.d;
import h5.e;
import i5.f0;
import i5.i0;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f14545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f14546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g5.a f14547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private char[] f14549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f14550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Charset f14551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ThreadFactory f14552h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ExecutorService f14553k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14554l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f14555m;

    public a(File file, char[] cArr) {
        this.f14550f = new e();
        this.f14551g = null;
        this.f14554l = _BufferKt.SEGMENTING_THRESHOLD;
        this.f14555m = new ArrayList();
        if (file == null) {
            throw new IllegalArgumentException("input zip file parameter is null");
        }
        this.f14545a = file;
        this.f14549e = cArr;
        this.f14548d = false;
        this.f14547c = new g5.a();
    }

    private e.b c() {
        if (this.f14548d) {
            if (this.f14552h == null) {
                this.f14552h = Executors.defaultThreadFactory();
            }
            this.f14553k = Executors.newSingleThreadExecutor(this.f14552h);
        }
        return new e.b(this.f14553k, this.f14548d, this.f14547c);
    }

    private k d() {
        return new k(this.f14551g, this.f14554l);
    }

    private void e() {
        p pVar = new p();
        this.f14546b = pVar;
        pVar.q(this.f14545a);
    }

    private RandomAccessFile f() throws IOException {
        if (!f0.p(this.f14545a)) {
            return new RandomAccessFile(this.f14545a, f.READ.getValue());
        }
        c5.a aVar = new c5.a(this.f14545a, f.READ.getValue(), f0.e(this.f14545a));
        aVar.b();
        return aVar;
    }

    private void g() throws a5.a {
        if (this.f14546b != null) {
            return;
        }
        if (!this.f14545a.exists()) {
            e();
            return;
        }
        if (!this.f14545a.canRead()) {
            throw new a5.a("no read access for the input zip file");
        }
        try {
            RandomAccessFile randomAccessFileF = f();
            try {
                p pVarH = new b().h(randomAccessFileF, d());
                this.f14546b = pVarH;
                pVarH.q(this.f14545a);
                if (randomAccessFileF != null) {
                    randomAccessFileF.close();
                }
            } finally {
            }
        } catch (a5.a e6) {
            throw e6;
        } catch (IOException e7) {
            throw new a5.a(e7);
        }
    }

    public void a(String str, q qVar) {
        if (!i0.d(str)) {
            throw new a5.a("file to add is null or empty");
        }
        b(Collections.singletonList(new File(str)), qVar);
    }

    public void b(List list, q qVar) throws a5.a {
        if (list == null || list.size() == 0) {
            throw new a5.a("input file List is null or empty");
        }
        if (qVar == null) {
            throw new a5.a("input parameters are null");
        }
        g();
        if (this.f14546b == null) {
            throw new a5.a("internal error: zip model is null");
        }
        if (this.f14545a.exists() && this.f14546b.h()) {
            throw new a5.a("Zip file already exists. Zip file format does not allow updating split/spanned files");
        }
        new d(this.f14546b, this.f14549e, this.f14550f, c()).e(new d.a(list, qVar, d()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Iterator it = this.f14555m.iterator();
        while (it.hasNext()) {
            ((InputStream) it.next()).close();
        }
        this.f14555m.clear();
    }

    public String toString() {
        return this.f14545a.toString();
    }

    public a(String str, char[] cArr) {
        this(new File(str), cArr);
    }
}
