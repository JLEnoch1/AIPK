package defpackage;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class vi0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f27113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f27114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f27115c;
    private final File d;
    private final int e;
    private long f;
    private final int g;
    private Writer i;
    private int k;
    private long h = 0;
    private final LinkedHashMap<String, d> j = new LinkedHashMap<>(0, 0.75f, true);
    private long l = 0;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    private final Callable<Void> n = new a();

    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (vi0.this) {
                if (vi0.this.i == null) {
                    return null;
                }
                vi0.this.o0();
                if (vi0.this.P()) {
                    vi0.this.b0();
                    vi0.this.k = 0;
                }
                return null;
            }
        }
    }

    private static final class b implements ThreadFactory {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f27117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f27118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27119c;

        /* synthetic */ c(vi0 vi0Var, d dVar, a aVar) {
            this(dVar);
        }

        public void a() throws IOException {
            vi0.this.E(this, false);
        }

        public void b() {
            if (this.f27119c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            vi0.this.E(this, true);
            this.f27119c = true;
        }

        public File f(int i) throws IOException {
            File fileK;
            synchronized (vi0.this) {
                if (this.f27117a.f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f27117a.e) {
                    this.f27118b[i] = true;
                }
                fileK = this.f27117a.k(i);
                vi0.this.f27113a.mkdirs();
            }
            return fileK;
        }

        private c(d dVar) {
            this.f27117a = dVar;
            this.f27118b = dVar.e ? null : new boolean[vi0.this.g];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f27121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f27122c;
        File[] d;
        private boolean e;
        private c f;
        private long g;

        /* synthetic */ d(vi0 vi0Var, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != vi0.this.g) {
                throw m(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f27121b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i) {
            return this.f27122c[i];
        }

        public File k(int i) {
            return this.d[i];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f27121b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f27120a = str;
            this.f27121b = new long[vi0.this.g];
            this.f27122c = new File[vi0.this.g];
            this.d = new File[vi0.this.g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < vi0.this.g; i++) {
                sb.append(i);
                this.f27122c[i] = new File(vi0.this.f27113a, sb.toString());
                sb.append(".tmp");
                this.d[i] = new File(vi0.this.f27113a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f27124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f27125c;
        private final File[] d;

        /* synthetic */ e(vi0 vi0Var, String str, long j, File[] fileArr, long[] jArr, a aVar) {
            this(str, j, fileArr, jArr);
        }

        public File a(int i) {
            return this.d[i];
        }

        private e(String str, long j, File[] fileArr, long[] jArr) {
            this.f27123a = str;
            this.f27124b = j;
            this.d = fileArr;
            this.f27125c = jArr;
        }
    }

    private vi0(File file, int i, int i2, long j) {
        this.f27113a = file;
        this.e = i;
        this.f27114b = new File(file, "journal");
        this.f27115c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    private void A() {
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void D(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void E(c cVar, boolean z) throws IOException {
        d dVar = cVar.f27117a;
        if (dVar.f != cVar) {
            throw new IllegalStateException();
        }
        if (z && !dVar.e) {
            for (int i = 0; i < this.g; i++) {
                if (!cVar.f27118b[i]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!dVar.k(i).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File fileK = dVar.k(i2);
            if (!z) {
                F(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i2);
                fileK.renameTo(fileJ);
                long j = dVar.f27121b[i2];
                long length = fileJ.length();
                dVar.f27121b[i2] = length;
                this.h = (this.h - j) + length;
            }
        }
        this.k++;
        dVar.f = null;
        if (dVar.e || z) {
            dVar.e = true;
            this.i.append((CharSequence) "CLEAN");
            this.i.append(' ');
            this.i.append((CharSequence) dVar.f27120a);
            this.i.append((CharSequence) dVar.l());
            this.i.append('\n');
            if (z) {
                long j2 = this.l;
                this.l = 1 + j2;
                dVar.g = j2;
            }
        } else {
            this.j.remove(dVar.f27120a);
            this.i.append((CharSequence) "REMOVE");
            this.i.append(' ');
            this.i.append((CharSequence) dVar.f27120a);
            this.i.append('\n');
        }
        J(this.i);
        if (this.h > this.f || P()) {
            this.m.submit(this.n);
        }
    }

    private static void F(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c I(String str, long j) throws IOException {
        A();
        d dVar = this.j.get(str);
        a aVar = null;
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.j.put(str, dVar);
        } else if (dVar.f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f = cVar;
        this.i.append((CharSequence) "DIRTY");
        this.i.append(' ');
        this.i.append((CharSequence) str);
        this.i.append('\n');
        J(this.i);
        return cVar;
    }

    @TargetApi(26)
    private static void J(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    public static vi0 S(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                l0(file2, file3, false);
            }
        }
        vi0 vi0Var = new vi0(file, i, i2, j);
        if (vi0Var.f27114b.exists()) {
            try {
                vi0Var.U();
                vi0Var.T();
                return vi0Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                vi0Var.delete();
            }
        }
        file.mkdirs();
        vi0 vi0Var2 = new vi0(file, i, i2, j);
        vi0Var2.b0();
        return vi0Var2;
    }

    private void T() throws IOException {
        F(this.f27115c);
        Iterator<d> it = this.j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.g) {
                    this.h += next.f27121b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.g) {
                    F(next.j(i));
                    F(next.k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void U() throws IOException {
        eq3 eq3Var = new eq3(new FileInputStream(this.f27114b), s54.f26092a);
        try {
            String strW = eq3Var.w();
            String strW2 = eq3Var.w();
            String strW3 = eq3Var.w();
            String strW4 = eq3Var.w();
            String strW5 = eq3Var.w();
            if (!"libcore.io.DiskLruCache".equals(strW) || !"1".equals(strW2) || !Integer.toString(this.e).equals(strW3) || !Integer.toString(this.g).equals(strW4) || !"".equals(strW5)) {
                throw new IOException("unexpected journal header: [" + strW + ", " + strW2 + ", " + strW4 + ", " + strW5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    V(eq3Var.w());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (eq3Var.q()) {
                        b0();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f27114b, true), s54.f26092a));
                    }
                    s54.a(eq3Var);
                    return;
                }
            }
        } catch (Throwable th) {
            s54.a(eq3Var);
            throw th;
        }
    }

    private void V(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = this.j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.e = true;
            dVar.f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b0() throws IOException {
        Writer writer = this.i;
        if (writer != null) {
            D(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f27115c), s54.f26092a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.j.values()) {
                if (dVar.f != null) {
                    bufferedWriter.write("DIRTY " + dVar.f27120a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.f27120a + dVar.l() + '\n');
                }
            }
            D(bufferedWriter);
            if (this.f27114b.exists()) {
                l0(this.f27114b, this.d, true);
            }
            l0(this.f27115c, this.f27114b, false);
            this.d.delete();
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f27114b, true), s54.f26092a));
        } catch (Throwable th) {
            D(bufferedWriter);
            throw th;
        }
    }

    private static void l0(File file, File file2, boolean z) throws IOException {
        if (z) {
            F(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() throws IOException {
        while (this.h > this.f) {
            k0(this.j.entrySet().iterator().next().getKey());
        }
    }

    public c H(String str) throws IOException {
        return I(str, -1L);
    }

    public synchronized e M(String str) throws IOException {
        A();
        d dVar = this.j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.f27122c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.k++;
        this.i.append((CharSequence) "READ");
        this.i.append(' ');
        this.i.append((CharSequence) str);
        this.i.append('\n');
        if (P()) {
            this.m.submit(this.n);
        }
        return new e(this, str, dVar.g, dVar.f27122c, dVar.f27121b, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.i == null) {
            return;
        }
        for (d dVar : new ArrayList(this.j.values())) {
            if (dVar.f != null) {
                dVar.f.a();
            }
        }
        o0();
        D(this.i);
        this.i = null;
    }

    public void delete() throws IOException {
        close();
        s54.b(this.f27113a);
    }

    public synchronized boolean k0(String str) throws IOException {
        A();
        d dVar = this.j.get(str);
        if (dVar != null && dVar.f == null) {
            for (int i = 0; i < this.g; i++) {
                File fileJ = dVar.j(i);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.h -= dVar.f27121b[i];
                dVar.f27121b[i] = 0;
            }
            this.k++;
            this.i.append((CharSequence) "REMOVE");
            this.i.append(' ');
            this.i.append((CharSequence) str);
            this.i.append('\n');
            this.j.remove(str);
            if (P()) {
                this.m.submit(this.n);
            }
            return true;
        }
        return false;
    }
}
