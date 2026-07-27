package com.bytedance.sdk.component.cw.xt.j.j;

import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.j.vl;
import com.bytedance.sdk.component.cw.j.w;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Closeable, Flushable {
    static final Pattern j = Pattern.compile("[a-z0-9_-]{1,120}");
    static final /* synthetic */ boolean jy = true;
    int ae;
    private final File av;
    private final File az;
    final File cw;
    private final Runnable f;
    boolean g;
    private final int i;
    private long kt;
    final LinkedHashMap<String, xt> m;
    private long mi;
    boolean oq;
    boolean qv;
    final int r;
    private final Executor tj;
    boolean tl;
    com.bytedance.sdk.component.cw.j.r up;
    boolean vl;
    private long w;
    private final File ws;
    final com.bytedance.sdk.component.cw.xt.j.m.j xt;

    public final class cw implements Closeable {
        private final long cw;
        final /* synthetic */ r j;
        private final mi[] r;
        private final String xt;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (mi miVar : this.r) {
                com.bytedance.sdk.component.cw.xt.j.cw.j(miVar);
            }
        }

        public j j() throws IOException {
            return this.j.j(this.xt, this.cw);
        }
    }

    private com.bytedance.sdk.component.cw.j.r ae() throws FileNotFoundException {
        return vl.j(new up(this.xt.cw(this.ws)) { // from class: com.bytedance.sdk.component.cw.xt.j.j.r.1
            static final /* synthetic */ boolean j = true;

            @Override // com.bytedance.sdk.component.cw.xt.j.j.up
            protected void j(IOException iOException) {
                if (!j && !Thread.holdsLock(r.this)) {
                    throw new AssertionError();
                }
                r.this.tl = true;
            }
        });
    }

    private synchronized void g() {
        if (r()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void m() throws IOException {
        com.bytedance.sdk.component.cw.j.up upVarJ = vl.j(this.xt.j(this.ws));
        try {
            String strAv = upVarJ.av();
            String strAv2 = upVarJ.av();
            String strAv3 = upVarJ.av();
            String strAv4 = upVarJ.av();
            String strAv5 = upVarJ.av();
            if (!"libcore.io.DiskLruCache".equals(strAv) || !"1".equals(strAv2) || !Integer.toString(this.i).equals(strAv3) || !Integer.toString(this.r).equals(strAv4) || !"".equals(strAv5)) {
                throw new IOException("unexpected journal header: [" + strAv + ", " + strAv2 + ", " + strAv4 + ", " + strAv5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    j(upVarJ.av());
                    i++;
                } catch (EOFException unused) {
                    this.ae = i - this.m.size();
                    if (upVarJ.up()) {
                        this.up = ae();
                    } else {
                        xt();
                    }
                    com.bytedance.sdk.component.cw.xt.j.cw.j(upVarJ);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarJ);
            throw th;
        }
    }

    private void tl() throws IOException {
        this.xt.delete(this.az);
        Iterator<xt> it = this.m.values().iterator();
        while (it.hasNext()) {
            xt next = it.next();
            int i = 0;
            if (next.m == null) {
                while (i < this.r) {
                    this.mi += next.xt[i];
                    i++;
                }
            } else {
                next.m = null;
                while (i < this.r) {
                    this.xt.delete(next.cw[i]);
                    this.xt.delete(next.r[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.g && !this.oq) {
            for (xt xtVar : (xt[]) this.m.values().toArray(new xt[this.m.size()])) {
                j jVar = xtVar.m;
                if (jVar != null) {
                    jVar.cw();
                }
            }
            up();
            this.up.close();
            this.up = null;
            this.oq = true;
            return;
        }
        this.oq = true;
    }

    boolean cw() {
        int i = this.ae;
        return i >= 2000 && i >= this.m.size();
    }

    public void delete() throws IOException {
        close();
        this.xt.m(this.cw);
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.g) {
            g();
            up();
            this.up.flush();
        }
    }

    public synchronized void j() throws IOException {
        if (!jy && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.g) {
            return;
        }
        if (this.xt.r(this.av)) {
            if (this.xt.r(this.ws)) {
                this.xt.delete(this.av);
            } else {
                this.xt.j(this.av, this.ws);
            }
        }
        if (this.xt.r(this.ws)) {
            try {
                m();
                tl();
                this.g = true;
                return;
            } catch (IOException e) {
                com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(5, "DiskLruCache " + this.cw + " is corrupt: " + e.getMessage() + ", removing", e);
                try {
                    delete();
                    this.oq = false;
                    xt();
                    this.g = true;
                } catch (Throwable th) {
                    this.oq = false;
                    throw th;
                }
            }
        }
        xt();
        this.g = true;
    }

    public synchronized boolean r() {
        return this.oq;
    }

    void up() throws IOException {
        while (this.mi > this.w) {
            j(this.m.values().iterator().next());
        }
        this.qv = false;
    }

    synchronized void xt() throws IOException {
        com.bytedance.sdk.component.cw.j.r rVar = this.up;
        if (rVar != null) {
            rVar.close();
        }
        com.bytedance.sdk.component.cw.j.r rVarJ = vl.j(this.xt.xt(this.az));
        try {
            rVarJ.xt("libcore.io.DiskLruCache").g(10);
            rVarJ.xt("1").g(10);
            rVarJ.vl(this.i).g(10);
            rVarJ.vl(this.r).g(10);
            rVarJ.g(10);
            for (xt xtVar : this.m.values()) {
                if (xtVar.m != null) {
                    rVarJ.xt("DIRTY").g(32);
                    rVarJ.xt(xtVar.j);
                    rVarJ.g(10);
                } else {
                    rVarJ.xt("CLEAN").g(32);
                    rVarJ.xt(xtVar.j);
                    xtVar.j(rVarJ);
                    rVarJ.g(10);
                }
            }
            rVarJ.close();
            if (this.xt.r(this.ws)) {
                this.xt.j(this.ws, this.av);
            }
            this.xt.j(this.az, this.ws);
            this.xt.delete(this.av);
            this.up = ae();
            this.tl = false;
            this.vl = false;
        } catch (Throwable th) {
            rVarJ.close();
            throw th;
        }
    }

    public final class j {
        final xt j;
        private boolean r;
        final boolean[] xt;

        j(xt xtVar) {
            this.j = xtVar;
            this.xt = xtVar.up ? null : new boolean[r.this.r];
        }

        public void cw() throws IOException {
            synchronized (r.this) {
                if (this.r) {
                    throw new IllegalStateException();
                }
                if (this.j.m == this) {
                    r.this.j(this, false);
                }
                this.r = true;
            }
        }

        void j() {
            if (this.j.m != this) {
                return;
            }
            int i = 0;
            while (true) {
                r rVar = r.this;
                if (i >= rVar.r) {
                    this.j.m = null;
                    return;
                } else {
                    try {
                        rVar.xt.delete(this.j.r[i]);
                    } catch (IOException unused) {
                    }
                    i++;
                }
            }
        }

        public void xt() throws IOException {
            synchronized (r.this) {
                if (this.r) {
                    throw new IllegalStateException();
                }
                if (this.j.m == this) {
                    r.this.j(this, true);
                }
                this.r = true;
            }
        }

        public w j(int i) {
            synchronized (r.this) {
                if (!this.r) {
                    xt xtVar = this.j;
                    if (xtVar.m != this) {
                        return vl.j();
                    }
                    if (!xtVar.up) {
                        this.xt[i] = true;
                    }
                    try {
                        return new up(r.this.xt.xt(xtVar.r[i])) { // from class: com.bytedance.sdk.component.cw.xt.j.j.r.j.1
                            @Override // com.bytedance.sdk.component.cw.xt.j.j.up
                            protected void j(IOException iOException) {
                                synchronized (r.this) {
                                    j.this.j();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return vl.j();
                    }
                }
                throw new IllegalStateException();
            }
        }
    }

    private final class xt {
        long ae;
        final File[] cw;
        final String j;
        j m;
        final File[] r;
        boolean up;
        final long[] xt;

        xt(String str) {
            this.j = str;
            int i = r.this.r;
            this.xt = new long[i];
            this.cw = new File[i];
            this.r = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < r.this.r; i2++) {
                sb.append(i2);
                this.cw[i2] = new File(r.this.cw, sb.toString());
                sb.append(".tmp");
                this.r[i2] = new File(r.this.cw, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException xt(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        void j(String[] strArr) throws IOException {
            if (strArr.length != r.this.r) {
                throw xt(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.xt[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw xt(strArr);
                }
            }
        }

        void j(com.bytedance.sdk.component.cw.j.r rVar) throws IOException {
            for (long j : this.xt) {
                rVar.g(32).vl(j);
            }
        }
    }

    private void j(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(32, i);
            if (iIndexOf2 == -1) {
                strSubstring = str.substring(i);
                if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                    this.m.remove(strSubstring);
                    return;
                }
            } else {
                strSubstring = str.substring(i, iIndexOf2);
            }
            xt xtVar = this.m.get(strSubstring);
            if (xtVar == null) {
                xtVar = new xt(strSubstring);
                this.m.put(strSubstring, xtVar);
            }
            if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
                String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
                xtVar.up = true;
                xtVar.m = null;
                xtVar.j(strArrSplit);
                return;
            }
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                xtVar.m = new j(xtVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    private void xt(String str) {
        if (j.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    synchronized j j(String str, long j2) throws IOException {
        j();
        g();
        xt(str);
        xt xtVar = this.m.get(str);
        if (j2 != -1 && (xtVar == null || xtVar.ae != j2)) {
            return null;
        }
        if (xtVar != null && xtVar.m != null) {
            return null;
        }
        if (!this.qv && !this.vl) {
            this.up.xt("DIRTY").g(32).xt(str).g(10);
            this.up.flush();
            if (this.tl) {
                return null;
            }
            if (xtVar == null) {
                xtVar = new xt(str);
                this.m.put(str, xtVar);
            }
            j jVar = new j(xtVar);
            xtVar.m = jVar;
            return jVar;
        }
        this.tj.execute(this.f);
        return null;
    }

    synchronized void j(j jVar, boolean z) throws IOException {
        xt xtVar = jVar.j;
        if (xtVar.m == jVar) {
            if (z && !xtVar.up) {
                for (int i = 0; i < this.r; i++) {
                    if (jVar.xt[i]) {
                        if (!this.xt.r(xtVar.r[i])) {
                            jVar.cw();
                            return;
                        }
                    } else {
                        jVar.cw();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.r; i2++) {
                File file = xtVar.r[i2];
                if (z) {
                    if (this.xt.r(file)) {
                        File file2 = xtVar.cw[i2];
                        this.xt.j(file, file2);
                        long j2 = xtVar.xt[i2];
                        long jUp = this.xt.up(file2);
                        xtVar.xt[i2] = jUp;
                        this.mi = (this.mi - j2) + jUp;
                    }
                } else {
                    this.xt.delete(file);
                }
            }
            this.ae++;
            xtVar.m = null;
            if (xtVar.up | z) {
                xtVar.up = true;
                this.up.xt("CLEAN").g(32);
                this.up.xt(xtVar.j);
                xtVar.j(this.up);
                this.up.g(10);
                if (z) {
                    long j3 = this.kt;
                    this.kt = 1 + j3;
                    xtVar.ae = j3;
                }
            } else {
                this.m.remove(xtVar.j);
                this.up.xt("REMOVE").g(32);
                this.up.xt(xtVar.j);
                this.up.g(10);
            }
            this.up.flush();
            if (this.mi > this.w || cw()) {
                this.tj.execute(this.f);
            }
            return;
        }
        throw new IllegalStateException();
    }

    boolean j(xt xtVar) throws IOException {
        j jVar = xtVar.m;
        if (jVar != null) {
            jVar.j();
        }
        for (int i = 0; i < this.r; i++) {
            this.xt.delete(xtVar.cw[i]);
            long j2 = this.mi;
            long[] jArr = xtVar.xt;
            this.mi = j2 - jArr[i];
            jArr[i] = 0;
        }
        this.ae++;
        this.up.xt("REMOVE").g(32).xt(xtVar.j).g(10);
        this.m.remove(xtVar.j);
        if (cw()) {
            this.tj.execute(this.f);
        }
        return true;
    }
}
