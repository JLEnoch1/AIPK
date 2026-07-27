package com.bytedance.sdk.component.m.cw.j.j;

import com.bytedance.sdk.component.utils.vl;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Closeable {
    private final File ae;
    private long g;
    private final File m;
    private final int oq;
    private final File r;
    private final int tl;
    private final File up;
    private Writer vl;
    private int ws;
    final ExecutorService xt;
    static final Pattern j = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream cw = new OutputStream() { // from class: com.bytedance.sdk.component.m.cw.j.j.j.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private long qv = 0;
    private final LinkedHashMap<String, xt> jy = new LinkedHashMap<>(0, 0.75f, true);
    private long az = -1;
    private long av = 0;
    private final Callable<Void> i = new Callable<Void>() { // from class: com.bytedance.sdk.component.m.cw.j.j.j.1
        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (j.this) {
                if (j.this.vl == null) {
                    return null;
                }
                j.this.ae();
                if (j.this.up()) {
                    j.this.r();
                    j.this.ws = 0;
                }
                return null;
            }
        }
    };

    public final class cw implements Closeable {
        private final long cw;
        private final InputStream[] r;
        private final long[] up;
        private final String xt;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.r) {
                com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
            }
        }

        public InputStream j(int i) {
            return this.r[i];
        }

        private cw(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.xt = str;
            this.cw = j;
            this.r = inputStreamArr;
            this.up = jArr;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.m.cw.j.j.j$j, reason: collision with other inner class name */
    public final class C0289j {
        private final boolean[] cw;
        private boolean r;
        private boolean up;
        private final xt xt;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.m.cw.j.j.j$j$j, reason: collision with other inner class name */
        private class C0290j extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0289j.this.r = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0289j.this.r = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0289j.this.r = true;
                }
            }

            private C0290j(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0289j.this.r = true;
                }
            }
        }

        private C0289j(xt xtVar) {
            this.xt = xtVar;
            this.cw = xtVar.r ? null : new boolean[j.this.oq];
        }

        public void xt() throws IOException {
            j.this.j(this, false);
        }

        public OutputStream j(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0290j c0290j;
            if (i < 0 || i >= j.this.oq) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + j.this.oq);
            }
            synchronized (j.this) {
                if (this.xt.up == this) {
                    if (!this.xt.r) {
                        this.cw[i] = true;
                    }
                    File fileXt = this.xt.xt(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileXt);
                    } catch (FileNotFoundException unused) {
                        j.this.r.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileXt);
                        } catch (FileNotFoundException unused2) {
                            return j.cw;
                        }
                    }
                    c0290j = new C0290j(fileOutputStream);
                } else {
                    throw new IllegalStateException();
                }
            }
            return c0290j;
        }

        public void j() throws IOException {
            if (this.r) {
                j.this.j(this, false);
                j.this.cw(this.xt.xt);
            } else {
                j.this.j(this, true);
            }
            this.up = true;
        }
    }

    private final class xt {
        private final long[] cw;
        private long m;
        private boolean r;
        private C0289j up;
        private final String xt;

        private xt(String str) {
            this.xt = str;
            this.cw = new long[j.this.oq];
        }

        private IOException xt(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File xt(int i) {
            return new File(j.this.r, this.xt + "." + i + ".tmp");
        }

        public String j() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.cw) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(String[] strArr) throws IOException {
            if (strArr.length == j.this.oq) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.cw[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw xt(strArr);
                    }
                }
                return;
            }
            throw xt(strArr);
        }

        public File j(int i) {
            return new File(j.this.r, this.xt + "." + i);
        }
    }

    private j(File file, int i, int i2, long j2, ExecutorService executorService) {
        this.r = file;
        this.tl = i;
        this.up = new File(file, "journal");
        this.m = new File(file, "journal.tmp");
        this.ae = new File(file, "journal.bkp");
        this.oq = i2;
        this.g = j2;
        this.xt = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() throws IOException {
        long j2 = this.g;
        long j3 = this.az;
        if (j3 >= 0) {
            j2 = j3;
        }
        while (this.qv > j2) {
            cw(this.jy.entrySet().iterator().next().getKey());
        }
        this.az = -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.vl == null) {
            return;
        }
        for (xt xtVar : new ArrayList(this.jy.values())) {
            if (xtVar.up != null) {
                xtVar.up.xt();
            }
        }
        ae();
        this.vl.close();
        this.vl = null;
    }

    public void delete() throws IOException {
        close();
        r.j(this.r);
    }

    private void cw() throws IOException {
        j(this.m);
        Iterator<xt> it = this.jy.values().iterator();
        while (it.hasNext()) {
            xt next = it.next();
            int i = 0;
            if (next.up == null) {
                while (i < this.oq) {
                    this.qv += next.cw[i];
                    i++;
                }
            } else {
                next.up = null;
                while (i < this.oq) {
                    j(next.j(i));
                    j(next.xt(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void m() {
        if (this.vl == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void r(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.jy.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        xt xtVar = this.jy.get(strSubstring);
        if (xtVar == null) {
            xtVar = new xt(strSubstring);
            this.jy.put(strSubstring, xtVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            xtVar.r = true;
            xtVar.up = null;
            xtVar.j(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            xtVar.up = new C0289j(xtVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean up() {
        int i = this.ws;
        return i >= 2000 && i >= this.jy.size();
    }

    private void xt() throws IOException {
        com.bytedance.sdk.component.m.cw.j.j.cw cwVar = new com.bytedance.sdk.component.m.cw.j.j.cw(new FileInputStream(this.up), r.j);
        try {
            String strJ = cwVar.j();
            String strJ2 = cwVar.j();
            String strJ3 = cwVar.j();
            String strJ4 = cwVar.j();
            String strJ5 = cwVar.j();
            if (!"libcore.io.DiskLruCache".equals(strJ) || !"1".equals(strJ2) || !Integer.toString(this.tl).equals(strJ3) || !Integer.toString(this.oq).equals(strJ4) || !"".equals(strJ5)) {
                throw new IOException("unexpected journal header: [" + strJ + ", " + strJ2 + ", " + strJ4 + ", " + strJ5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    r(cwVar.j());
                    i++;
                } catch (EOFException unused) {
                    this.ws = i - this.jy.size();
                    if (cwVar.xt()) {
                        r();
                    } else {
                        this.vl = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.up, true), r.j));
                    }
                    com.bytedance.sdk.component.m.cw.cw.xt.j(cwVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.m.cw.cw.xt.j(cwVar);
            throw th;
        }
    }

    public static j j(File file, int i, int i2, long j2, ExecutorService executorService) throws IOException {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    j(file2, file3, false);
                }
            }
            j jVar = new j(file, i, i2, j2, executorService);
            if (jVar.up.exists()) {
                try {
                    jVar.xt();
                    jVar.cw();
                    return jVar;
                } catch (IOException e) {
                    vl.xt("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                    jVar.delete();
                }
            }
            file.mkdirs();
            j jVar2 = new j(file, i, i2, j2, executorService);
            jVar2.r();
            return jVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    private void up(String str) {
        if (j.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized boolean cw(String str) throws IOException {
        m();
        up(str);
        xt xtVar = this.jy.get(str);
        if (xtVar != null && xtVar.up == null) {
            for (int i = 0; i < this.oq; i++) {
                File fileJ = xtVar.j(i);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(fileJ)));
                }
                this.qv -= xtVar.cw[i];
                xtVar.cw[i] = 0;
            }
            this.ws++;
            this.vl.append((CharSequence) ("REMOVE " + str + '\n'));
            this.jy.remove(str);
            if (up()) {
                this.xt.submit(this.i);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r() throws IOException {
        Writer writer = this.vl;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.m), r.j));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.tl));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.oq));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (xt xtVar : this.jy.values()) {
                if (xtVar.up != null) {
                    bufferedWriter.write("DIRTY " + xtVar.xt + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + xtVar.xt + xtVar.j() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.up.exists()) {
                j(this.up, this.ae, true);
            }
            j(this.m, this.up, false);
            this.ae.delete();
            this.vl = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.up, true), r.j));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public C0289j xt(String str) throws IOException {
        return j(str, -1L);
    }

    private static void j(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void j(File file, File file2, boolean z) throws IOException {
        if (z) {
            j(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized cw j(String str) throws IOException {
        InputStream inputStream;
        m();
        up(str);
        xt xtVar = this.jy.get(str);
        if (xtVar == null) {
            return null;
        }
        if (!xtVar.r) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.oq];
        for (int i = 0; i < this.oq; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(xtVar.j(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.oq && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
                }
                return null;
            }
        }
        this.ws++;
        this.vl.append((CharSequence) ("READ " + str + '\n'));
        if (up()) {
            this.xt.submit(this.i);
        }
        return new cw(str, xtVar.m, inputStreamArr, xtVar.cw);
    }

    private synchronized C0289j j(String str, long j2) throws IOException {
        m();
        up(str);
        xt xtVar = this.jy.get(str);
        if (j2 != -1 && (xtVar == null || xtVar.m != j2)) {
            return null;
        }
        if (xtVar != null) {
            if (xtVar.up != null) {
                return null;
            }
        } else {
            xtVar = new xt(str);
            this.jy.put(str, xtVar);
        }
        C0289j c0289j = new C0289j(xtVar);
        xtVar.up = c0289j;
        this.vl.write("DIRTY " + str + '\n');
        this.vl.flush();
        return c0289j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(C0289j c0289j, boolean z) throws IOException {
        xt xtVar = c0289j.xt;
        if (xtVar.up == c0289j) {
            if (z && !xtVar.r) {
                for (int i = 0; i < this.oq; i++) {
                    if (c0289j.cw[i]) {
                        if (!xtVar.xt(i).exists()) {
                            c0289j.xt();
                            return;
                        }
                    } else {
                        c0289j.xt();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.oq; i2++) {
                File fileXt = xtVar.xt(i2);
                if (z) {
                    if (fileXt.exists()) {
                        File fileJ = xtVar.j(i2);
                        fileXt.renameTo(fileJ);
                        long j2 = xtVar.cw[i2];
                        long length = fileJ.length();
                        xtVar.cw[i2] = length;
                        this.qv = (this.qv - j2) + length;
                    }
                } else {
                    j(fileXt);
                }
            }
            this.ws++;
            xtVar.up = null;
            if (xtVar.r | z) {
                xtVar.r = true;
                this.vl.write("CLEAN " + xtVar.xt + xtVar.j() + '\n');
                if (z) {
                    long j3 = this.av;
                    this.av = 1 + j3;
                    xtVar.m = j3;
                }
            } else {
                this.jy.remove(xtVar.xt);
                this.vl.write("REMOVE " + xtVar.xt + '\n');
            }
            this.vl.flush();
            if (this.qv > this.g || up()) {
                this.xt.submit(this.i);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void j() throws IOException {
        m();
        ae();
        this.vl.flush();
    }

    public void j(long j2) {
        this.az = j2;
        this.xt.submit(this.i);
    }
}
