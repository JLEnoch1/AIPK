package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.rv0;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends com.facebook.soloader.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Context f9150c;

    @Nullable
    protected String d;

    @Nullable
    private String[] e;
    private final Map<String, Object> f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f9151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f9152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f9153c;
        final /* synthetic */ File d;
        final /* synthetic */ rv0 e;

        a(File file, byte[] bArr, c cVar, File file2, rv0 rv0Var) {
            this.f9151a = file;
            this.f9152b = bArr;
            this.f9153c = cVar;
            this.d = file2;
            this.e = rv0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    Log.v("fb-UnpackingSoSource", "starting syncer worker");
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.f9151a, "rw");
                    try {
                        randomAccessFile.write(this.f9152b);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        randomAccessFile.close();
                        randomAccessFile = new RandomAccessFile(new File(i.this.f9137a, "dso_manifest"), "rw");
                        try {
                            this.f9153c.b(randomAccessFile);
                            randomAccessFile.close();
                            h.e(i.this.f9137a);
                            i.q(this.d, (byte) 1);
                        } finally {
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } finally {
                Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + i.this.f9137a + " (from syncer thread)");
                this.e.close();
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9155b;

        public b(String str, String str2) {
            this.f9154a = str;
            this.f9155b = str2;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b[] f9156a;

        public c(b[] bVarArr) {
            this.f9156a = bVarArr;
        }

        static final c a(DataInput dataInput) throws IOException {
            if (dataInput.readByte() != 1) {
                throw new RuntimeException("wrong dso manifest version");
            }
            int i = dataInput.readInt();
            if (i < 0) {
                throw new RuntimeException("illegal number of shared libraries");
            }
            b[] bVarArr = new b[i];
            for (int i2 = 0; i2 < i; i2++) {
                bVarArr[i2] = new b(dataInput.readUTF(), dataInput.readUTF());
            }
            return new c(bVarArr);
        }

        public final void b(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(1);
            dataOutput.writeInt(this.f9156a.length);
            int i = 0;
            while (true) {
                b[] bVarArr = this.f9156a;
                if (i >= bVarArr.length) {
                    return;
                }
                dataOutput.writeUTF(bVarArr[i].f9154a);
                dataOutput.writeUTF(this.f9156a[i].f9155b);
                i++;
            }
        }
    }

    protected static final class d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f9157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InputStream f9158b;

        public d(b bVar, InputStream inputStream) {
            this.f9157a = bVar;
            this.f9158b = inputStream;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f9158b.close();
        }
    }

    protected static abstract class e implements Closeable {
        protected e() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public abstract boolean h();

        public abstract d q() throws IOException;
    }

    protected static abstract class f implements Closeable {
        protected f() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        protected abstract c h() throws IOException;

        protected abstract e q() throws IOException;
    }

    protected i(Context context, String str) {
        super(k(context, str), 1);
        this.f = new HashMap();
        this.f9150c = context;
    }

    private void g(b[] bVarArr) throws IOException {
        String[] list = this.f9137a.list();
        if (list == null) {
            throw new IOException("unable to list directory " + this.f9137a);
        }
        for (String str : list) {
            if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_deps") && !str.equals("dso_manifest")) {
                boolean z = false;
                for (int i = 0; !z && i < bVarArr.length; i++) {
                    if (bVarArr[i].f9154a.equals(str)) {
                        z = true;
                    }
                }
                if (!z) {
                    File file = new File(this.f9137a, str);
                    Log.v("fb-UnpackingSoSource", "deleting unaccounted-for file " + file);
                    h.b(file);
                }
            }
        }
    }

    private void h(d dVar, byte[] bArr) throws IOException {
        RandomAccessFile randomAccessFile;
        Log.i("fb-UnpackingSoSource", "extracting DSO " + dVar.f9157a.f9154a);
        if (!this.f9137a.setWritable(true, true)) {
            throw new IOException("cannot make directory writable for us: " + this.f9137a);
        }
        File file = new File(this.f9137a, dVar.f9157a.f9154a);
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (IOException e2) {
            Log.w("fb-UnpackingSoSource", "error overwriting " + file + " trying to delete and start over", e2);
            h.b(file);
            randomAccessFile = new RandomAccessFile(file, "rw");
        }
        try {
            try {
                int iAvailable = dVar.f9158b.available();
                if (iAvailable > 1) {
                    h.c(randomAccessFile.getFD(), iAvailable);
                }
                h.a(randomAccessFile, dVar.f9158b, Integer.MAX_VALUE, bArr);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (file.setExecutable(true, false)) {
                    return;
                }
                throw new IOException("cannot make file executable: " + file);
            } catch (IOException e3) {
                h.b(file);
                throw e3;
            }
        } finally {
            randomAccessFile.close();
        }
    }

    private Object j(String str) {
        Object obj;
        synchronized (this.f) {
            obj = this.f.get(str);
            if (obj == null) {
                obj = new Object();
                this.f.put(str, obj);
            }
        }
        return obj;
    }

    public static File k(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + HXBridgeUtil.SPLIT_MARK + str);
    }

    private boolean n(rv0 rv0Var, int i, byte[] bArr) throws IOException {
        byte b2;
        c cVar;
        File file = new File(this.f9137a, "dso_state");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            b2 = randomAccessFile.readByte();
        } catch (EOFException unused) {
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
            }
        }
        if (b2 != 1) {
            Log.v("fb-UnpackingSoSource", "dso store " + this.f9137a + " regeneration interrupted: wiping clean");
            b2 = 0;
        }
        randomAccessFile.close();
        File file2 = new File(this.f9137a, "dso_deps");
        randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            int length = (int) randomAccessFile.length();
            byte[] bArr2 = new byte[length];
            if (randomAccessFile.read(bArr2) != length) {
                Log.v("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                b2 = 0;
            }
            if (!Arrays.equals(bArr2, bArr)) {
                Log.v("fb-UnpackingSoSource", "deps mismatch on deps store: regenerating");
                b2 = 0;
            }
            if (b2 == 0 || (i & 2) != 0) {
                Log.v("fb-UnpackingSoSource", "so store dirty: regenerating");
                q(file, (byte) 0);
                f fVarL = l();
                try {
                    c cVarH = fVarL.h();
                    e eVarQ = fVarL.q();
                    try {
                        o(b2, cVarH, eVarQ);
                        if (eVarQ != null) {
                            eVarQ.close();
                        }
                        fVarL.close();
                        cVar = cVarH;
                    } finally {
                    }
                } finally {
                }
            } else {
                cVar = null;
            }
            randomAccessFile.close();
            if (cVar == null) {
                return false;
            }
            a aVar = new a(file2, bArr, cVar, file, rv0Var);
            if ((i & 1) != 0) {
                new Thread(aVar, "SoSync:" + this.f9137a.getName()).start();
            } else {
                aVar.run();
            }
            return true;
        } catch (Throwable th2) {
            try {
                throw th2;
            } finally {
            }
        }
    }

    private void o(byte b2, c cVar, e eVar) throws IOException {
        c cVarA;
        Log.v("fb-UnpackingSoSource", "regenerating DSO store " + getClass().getName());
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f9137a, "dso_manifest"), "rw");
        try {
            if (b2 == 1) {
                try {
                    cVarA = c.a(randomAccessFile);
                } catch (Exception e2) {
                    Log.i("fb-UnpackingSoSource", "error reading existing DSO manifest", e2);
                    cVarA = null;
                }
            } else {
                cVarA = null;
            }
            if (cVarA == null) {
                cVarA = new c(new b[0]);
            }
            g(cVar.f9156a);
            byte[] bArr = new byte[32768];
            while (eVar.h()) {
                d dVarQ = eVar.q();
                boolean z = true;
                int i = 0;
                while (z) {
                    try {
                        b[] bVarArr = cVarA.f9156a;
                        if (i >= bVarArr.length) {
                            break;
                        }
                        if (bVarArr[i].f9154a.equals(dVarQ.f9157a.f9154a) && cVarA.f9156a[i].f9155b.equals(dVarQ.f9157a.f9155b)) {
                            z = false;
                        }
                        i++;
                    } finally {
                    }
                }
                if (z) {
                    h(dVarQ, bArr);
                }
                if (dVarQ != null) {
                    dVarQ.close();
                }
            }
            randomAccessFile.close();
            Log.v("fb-UnpackingSoSource", "Finished regenerating DSO store " + getClass().getName());
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(File file, byte b2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.write(b2);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // com.facebook.soloader.c, com.facebook.soloader.g
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        int iE;
        synchronized (j(str)) {
            iE = e(str, i, this.f9137a, threadPolicy);
        }
        return iE;
    }

    @Override // com.facebook.soloader.g
    protected void b(int i) throws IOException {
        h.h(this.f9137a);
        rv0 rv0VarB = rv0.b(new File(this.f9137a, "dso_lock"));
        try {
            Log.v("fb-UnpackingSoSource", "locked dso store " + this.f9137a);
            if (n(rv0VarB, i, i())) {
                rv0VarB = null;
            } else {
                Log.i("fb-UnpackingSoSource", "dso store is up-to-date: " + this.f9137a);
            }
        } finally {
            if (rv0VarB != null) {
                Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + this.f9137a);
                rv0VarB.close();
            } else {
                Log.v("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f9137a + " (syncer thread started)");
            }
        }
    }

    protected byte[] i() throws IOException {
        Parcel parcelObtain = Parcel.obtain();
        f fVarL = l();
        try {
            b[] bVarArr = fVarL.h().f9156a;
            parcelObtain.writeByte((byte) 1);
            parcelObtain.writeInt(bVarArr.length);
            for (int i = 0; i < bVarArr.length; i++) {
                parcelObtain.writeString(bVarArr[i].f9154a);
                parcelObtain.writeString(bVarArr[i].f9155b);
            }
            fVarL.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (fVarL != null) {
                    try {
                        fVarL.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    protected abstract f l() throws IOException;

    protected synchronized void m(String str) throws IOException {
        synchronized (j(str)) {
            this.d = str;
            b(2);
        }
    }

    public void p(String[] strArr) {
        this.e = strArr;
    }
}
