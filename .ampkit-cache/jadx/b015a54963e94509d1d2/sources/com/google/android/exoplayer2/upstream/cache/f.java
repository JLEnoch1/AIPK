package com.google.android.exoplayer2.upstream.cache;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.common.collect.ImmutableSet;
import com.litepal_n.crud.LitePalSupport;
import defpackage.de0;
import defpackage.k64;
import defpackage.mf;
import defpackage.o80;
import defpackage.p54;
import defpackage.q30;
import defpackage.r30;
import defpackage.r34;
import defpackage.s30;
import defpackage.ug;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, e> f10162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<String> f10163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f10164c;
    private final SparseBooleanArray d;
    private c e;

    @Nullable
    private c f;

    private static final class a implements c {
        private static final String[] e = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o80 f10165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<e> f10166b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f10167c;
        private String d;

        public a(o80 o80Var) {
            this.f10165a = o80Var;
        }

        public static void delete(o80 o80Var, long j) throws DatabaseIOException {
            delete(o80Var, Long.toHexString(j));
        }

        private void h(SQLiteDatabase sQLiteDatabase, e eVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f.t(eVar.c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(eVar.f10157a));
            contentValues.put("key", eVar.f10158b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) mf.e(this.d), null, contentValues);
        }

        private void i(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) mf.e(this.d), "id = ?", new String[]{Integer.toString(i)});
        }

        private static void j(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor k() {
            return this.f10165a.getReadableDatabase().query((String) mf.e(this.d), e, null, null, null, null, null);
        }

        private static String l(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        private void m(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            k64.d(sQLiteDatabase, 1, (String) mf.e(this.f10167c), 1);
            j(sQLiteDatabase, (String) mf.e(this.d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void a(e eVar, boolean z) {
            if (z) {
                this.f10166b.delete(eVar.f10157a);
            } else {
                this.f10166b.put(eVar.f10157a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public boolean b() throws DatabaseIOException {
            try {
                return k64.b(this.f10165a.getReadableDatabase(), 1, (String) mf.e(this.f10167c)) != -1;
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void c(HashMap<String, e> map) throws IOException {
            if (this.f10166b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f10165a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.f10166b.size(); i++) {
                    try {
                        e eVarValueAt = this.f10166b.valueAt(i);
                        if (eVarValueAt == null) {
                            i(writableDatabase, this.f10166b.keyAt(i));
                        } else {
                            h(writableDatabase, eVarValueAt);
                        }
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f10166b.clear();
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void d(long j) {
            String hexString = Long.toHexString(j);
            this.f10167c = hexString;
            this.d = l(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void e(HashMap<String, e> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f10165a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m(writableDatabase);
                    Iterator<e> it = map.values().iterator();
                    while (it.hasNext()) {
                        h(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f10166b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void f(e eVar) {
            this.f10166b.put(eVar.f10157a, eVar);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void g(HashMap<String, e> map, SparseArray<String> sparseArray) throws IOException {
            mf.g(this.f10166b.size() == 0);
            try {
                if (k64.b(this.f10165a.getReadableDatabase(), 1, (String) mf.e(this.f10167c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f10165a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorK = k();
                while (cursorK.moveToNext()) {
                    try {
                        e eVar = new e(cursorK.getInt(0), (String) mf.e(cursorK.getString(1)), f.q(new DataInputStream(new ByteArrayInputStream(cursorK.getBlob(2)))));
                        map.put(eVar.f10158b, eVar);
                        sparseArray.put(eVar.f10157a, eVar.f10158b);
                    } finally {
                    }
                }
                cursorK.close();
            } catch (SQLiteException e2) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e2);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void delete() throws DatabaseIOException {
            delete(this.f10165a, (String) mf.e(this.f10167c));
        }

        private static void delete(o80 o80Var, String str) throws DatabaseIOException {
            try {
                String strL = l(str);
                SQLiteDatabase writableDatabase = o80Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    k64.c(writableDatabase, 1, str);
                    j(writableDatabase, strL);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f10168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final Cipher f10169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final SecretKeySpec f10170c;

        @Nullable
        private final SecureRandom d;
        private final ug e;
        private boolean f;

        @Nullable
        private g g;

        public b(File file, @Nullable byte[] bArr, boolean z) {
            Cipher cipherI;
            SecretKeySpec secretKeySpec;
            mf.g((bArr == null && z) ? false : true);
            if (bArr != null) {
                mf.a(bArr.length == 16);
                try {
                    cipherI = f.i();
                    secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                mf.a(!z);
                cipherI = null;
                secretKeySpec = null;
            }
            this.f10168a = z;
            this.f10169b = cipherI;
            this.f10170c = secretKeySpec;
            this.d = z ? new SecureRandom() : null;
            this.e = new ug(file);
        }

        private int h(e eVar, int i) {
            int iHashCode = (eVar.f10157a * 31) + eVar.f10158b.hashCode();
            if (i >= 2) {
                return (iHashCode * 31) + eVar.c().hashCode();
            }
            long jA = q30.a(eVar.c());
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }

        private e i(int i, DataInputStream dataInputStream) throws IOException {
            de0 de0VarQ;
            int i2 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i < 2) {
                long j = dataInputStream.readLong();
                s30 s30Var = new s30();
                s30.g(s30Var, j);
                de0VarQ = de0.f20115c.d(s30Var);
            } else {
                de0VarQ = f.q(dataInputStream);
            }
            return new e(i2, utf, de0VarQ);
        }

        private boolean j(HashMap<String, e> map, SparseArray<String> sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.e.b()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.e.c());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int i = dataInputStream.readInt();
                if (i >= 0 && i <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f10169b == null) {
                            p54.n(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f10169b.init(2, (Key) p54.j(this.f10170c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f10169b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f10168a) {
                        this.f = true;
                    }
                    int i2 = dataInputStream.readInt();
                    int iH = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        e eVarI = i(i, dataInputStream);
                        map.put(eVarI.f10158b, eVarI);
                        sparseArray.put(eVarI.f10157a, eVarI.f10158b);
                        iH += h(eVarI, i);
                    }
                    int i4 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (i4 == iH && z) {
                        p54.n(dataInputStream);
                        return true;
                    }
                    p54.n(dataInputStream);
                    return false;
                }
                p54.n(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    p54.n(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    p54.n(dataInputStream2);
                }
                throw th;
            }
        }

        private void k(e eVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(eVar.f10157a);
            dataOutputStream.writeUTF(eVar.f10158b);
            f.t(eVar.c(), dataOutputStream);
        }

        private void l(HashMap<String, e> map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamE = this.e.e();
                g gVar = this.g;
                if (gVar == null) {
                    this.g = new g(outputStreamE);
                } else {
                    gVar.b(outputStreamE);
                }
                g gVar2 = this.g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(gVar2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iH = 0;
                    dataOutputStream2.writeInt(this.f10168a ? 1 : 0);
                    if (this.f10168a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) p54.j(this.d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) p54.j(this.f10169b)).init(1, (Key) p54.j(this.f10170c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(gVar2, this.f10169b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (e eVar : map.values()) {
                        k(eVar, dataOutputStream2);
                        iH += h(eVar, 2);
                    }
                    dataOutputStream2.writeInt(iH);
                    this.e.a(dataOutputStream2);
                    p54.n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    p54.n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void a(e eVar, boolean z) {
            this.f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public boolean b() {
            return this.e.b();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void c(HashMap<String, e> map) throws Throwable {
            if (this.f) {
                e(map);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void d(long j) {
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void delete() {
            this.e.delete();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void e(HashMap<String, e> map) throws Throwable {
            l(map);
            this.f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void f(e eVar) {
            this.f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void g(HashMap<String, e> map, SparseArray<String> sparseArray) {
            mf.g(!this.f);
            if (j(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.e.delete();
        }
    }

    private interface c {
        void a(e eVar, boolean z);

        boolean b() throws IOException;

        void c(HashMap<String, e> map) throws IOException;

        void d(long j);

        void delete() throws IOException;

        void e(HashMap<String, e> map) throws IOException;

        void f(e eVar);

        void g(HashMap<String, e> map, SparseArray<String> sparseArray) throws IOException;
    }

    public f(@Nullable o80 o80Var, @Nullable File file, @Nullable byte[] bArr, boolean z, boolean z2) {
        mf.g((o80Var == null && file == null) ? false : true);
        this.f10162a = new HashMap<>();
        this.f10163b = new SparseArray<>();
        this.f10164c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        a aVar = o80Var != null ? new a(o80Var) : null;
        b bVar = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z) : null;
        if (aVar == null || (bVar != null && z2)) {
            this.e = (c) p54.j(bVar);
            this.f = aVar;
        } else {
            this.e = aVar;
            this.f = bVar;
        }
    }

    private e d(String str) {
        int iL = l(this.f10163b);
        e eVar = new e(iL, str);
        this.f10162a.put(str, eVar);
        this.f10163b.put(iL, str);
        this.d.put(iL, true);
        this.e.f(eVar);
        return eVar;
    }

    @WorkerThread
    public static void delete(o80 o80Var, long j) throws DatabaseIOException {
        a.delete(o80Var, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"GetInstance"})
    public static Cipher i() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (p54.f25124a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    @VisibleForTesting
    static int l(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    public static boolean o(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static de0 q(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException("Invalid value size: " + i3);
            }
            int iMin = Math.min(i3, BmLocated.ALIGN_RIGHT_BOTTOM);
            byte[] bArrCopyOf = p54.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, BmLocated.ALIGN_RIGHT_BOTTOM);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new de0(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(de0 de0Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setE = de0Var.e();
        dataOutputStream.writeInt(setE.size());
        for (Map.Entry<String, byte[]> entry : setE) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public void e(String str, s30 s30Var) {
        e eVarM = m(str);
        if (eVarM.b(s30Var)) {
            this.e.f(eVarM);
        }
    }

    public int f(String str) {
        return m(str).f10157a;
    }

    @Nullable
    public e g(String str) {
        return this.f10162a.get(str);
    }

    public Collection<e> h() {
        return Collections.unmodifiableCollection(this.f10162a.values());
    }

    public r30 j(String str) {
        e eVarG = g(str);
        return eVarG != null ? eVarG.c() : de0.f20115c;
    }

    @Nullable
    public String k(int i) {
        return this.f10163b.get(i);
    }

    public e m(String str) {
        e eVar = this.f10162a.get(str);
        return eVar == null ? d(str) : eVar;
    }

    @WorkerThread
    public void n(long j) throws IOException {
        c cVar;
        this.e.d(j);
        c cVar2 = this.f;
        if (cVar2 != null) {
            cVar2.d(j);
        }
        if (this.e.b() || (cVar = this.f) == null || !cVar.b()) {
            this.e.g(this.f10162a, this.f10163b);
        } else {
            this.f.g(this.f10162a, this.f10163b);
            this.e.e(this.f10162a);
        }
        c cVar3 = this.f;
        if (cVar3 != null) {
            cVar3.delete();
            this.f = null;
        }
    }

    public void p(String str) {
        e eVar = this.f10162a.get(str);
        if (eVar != null && eVar.f() && eVar.h()) {
            this.f10162a.remove(str);
            int i = eVar.f10157a;
            boolean z = this.d.get(i);
            this.e.a(eVar, z);
            if (z) {
                this.f10163b.remove(i);
                this.d.delete(i);
            } else {
                this.f10163b.put(i, null);
                this.f10164c.put(i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        r34 it = ImmutableSet.copyOf((Collection) this.f10162a.keySet()).iterator();
        while (it.hasNext()) {
            p((String) it.next());
        }
    }

    @WorkerThread
    public void s() throws IOException {
        this.e.c(this.f10162a);
        int size = this.f10164c.size();
        for (int i = 0; i < size; i++) {
            this.f10163b.remove(this.f10164c.keyAt(i));
        }
        this.f10164c.clear();
        this.d.clear();
    }
}
