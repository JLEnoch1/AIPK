package r2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.s0;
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

/* JADX INFO: loaded from: classes.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f13217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f13218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f13219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f13220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f13221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f13222f;

    private static final class a implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String[] f13223e = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z0.b f13224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f13225b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f13227d;

        public a(z0.b bVar) {
            this.f13224a = bVar;
        }

        private void i(SQLiteDatabase sQLiteDatabase, k kVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            l.t(kVar.c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(kVar.f13210a));
            contentValues.put("key", kVar.f13211b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) com.google.android.exoplayer2.util.a.e(this.f13227d), null, contentValues);
        }

        private static void j(z0.b bVar, String str) throws z0.a {
            try {
                String strN = n(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    z0.d.c(writableDatabase, 1, str);
                    l(writableDatabase, strN);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e6) {
                throw new z0.a(e6);
            }
        }

        private void k(SQLiteDatabase sQLiteDatabase, int i6) {
            sQLiteDatabase.delete((String) com.google.android.exoplayer2.util.a.e(this.f13227d), "id = ?", new String[]{Integer.toString(i6)});
        }

        private static void l(SQLiteDatabase sQLiteDatabase, String str) {
            String strValueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(strValueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf) : new String("DROP TABLE IF EXISTS "));
        }

        private Cursor m() {
            return this.f13224a.getReadableDatabase().query((String) com.google.android.exoplayer2.util.a.e(this.f13227d), f13223e, null, null, null, null, null);
        }

        private static String n(String str) {
            String strValueOf = String.valueOf(str);
            return strValueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(strValueOf) : new String("ExoPlayerCacheIndex");
        }

        private void o(SQLiteDatabase sQLiteDatabase) throws z0.a {
            z0.d.d(sQLiteDatabase, 1, (String) com.google.android.exoplayer2.util.a.e(this.f13226c), 1);
            l(sQLiteDatabase, (String) com.google.android.exoplayer2.util.a.e(this.f13227d));
            String str = this.f13227d;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        @Override // r2.l.c
        public boolean a() {
            return z0.d.b(this.f13224a.getReadableDatabase(), 1, (String) com.google.android.exoplayer2.util.a.e(this.f13226c)) != -1;
        }

        @Override // r2.l.c
        public void b(HashMap map) throws z0.a {
            if (this.f13225b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f13224a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i6 = 0; i6 < this.f13225b.size(); i6++) {
                    try {
                        k kVar = (k) this.f13225b.valueAt(i6);
                        if (kVar == null) {
                            k(writableDatabase, this.f13225b.keyAt(i6));
                        } else {
                            i(writableDatabase, kVar);
                        }
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f13225b.clear();
            } catch (SQLException e6) {
                throw new z0.a(e6);
            }
        }

        @Override // r2.l.c
        public void c(HashMap map) throws z0.a {
            try {
                SQLiteDatabase writableDatabase = this.f13224a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    o(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        i(writableDatabase, (k) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f13225b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e6) {
                throw new z0.a(e6);
            }
        }

        @Override // r2.l.c
        public void d(long j6) {
            String hexString = Long.toHexString(j6);
            this.f13226c = hexString;
            this.f13227d = n(hexString);
        }

        @Override // r2.l.c
        public void e(k kVar) {
            this.f13225b.put(kVar.f13210a, kVar);
        }

        @Override // r2.l.c
        public void f(HashMap map, SparseArray sparseArray) throws z0.a {
            com.google.android.exoplayer2.util.a.g(this.f13225b.size() == 0);
            try {
                if (z0.d.b(this.f13224a.getReadableDatabase(), 1, (String) com.google.android.exoplayer2.util.a.e(this.f13226c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f13224a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        o(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM = m();
                while (cursorM.moveToNext()) {
                    try {
                        k kVar = new k(cursorM.getInt(0), cursorM.getString(1), l.q(new DataInputStream(new ByteArrayInputStream(cursorM.getBlob(2)))));
                        map.put(kVar.f13211b, kVar);
                        sparseArray.put(kVar.f13210a, kVar.f13211b);
                    } finally {
                    }
                }
                cursorM.close();
            } catch (SQLiteException e6) {
                map.clear();
                sparseArray.clear();
                throw new z0.a(e6);
            }
        }

        @Override // r2.l.c
        public void g(k kVar, boolean z5) {
            if (z5) {
                this.f13225b.delete(kVar.f13210a);
            } else {
                this.f13225b.put(kVar.f13210a, null);
            }
        }

        @Override // r2.l.c
        public void h() throws z0.a {
            j(this.f13224a, (String) com.google.android.exoplayer2.util.a.e(this.f13226c));
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f13228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f13229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f13230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f13231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.b f13232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f13233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b0 f13234g;

        public b(File file, byte[] bArr, boolean z5) {
            Cipher cipherI;
            SecretKeySpec secretKeySpec;
            com.google.android.exoplayer2.util.a.g((bArr == null && z5) ? false : true);
            if (bArr != null) {
                com.google.android.exoplayer2.util.a.a(bArr.length == 16);
                try {
                    cipherI = l.i();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e6) {
                    throw new IllegalStateException(e6);
                }
            } else {
                com.google.android.exoplayer2.util.a.a(!z5);
                cipherI = null;
                secretKeySpec = null;
            }
            this.f13228a = z5;
            this.f13229b = cipherI;
            this.f13230c = secretKeySpec;
            this.f13231d = z5 ? new SecureRandom() : null;
            this.f13232e = new com.google.android.exoplayer2.util.b(file);
        }

        private int i(k kVar, int i6) {
            int iHashCode = (kVar.f13210a * 31) + kVar.f13211b.hashCode();
            if (i6 >= 2) {
                return (iHashCode * 31) + kVar.c().hashCode();
            }
            long jA = m.a(kVar.c());
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }

        private k j(int i6, DataInputStream dataInputStream) throws IOException {
            p pVarQ;
            int i7 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i6 < 2) {
                long j6 = dataInputStream.readLong();
                o oVar = new o();
                o.g(oVar, j6);
                pVarQ = p.f13237c.e(oVar);
            } else {
                pVarQ = l.q(dataInputStream);
            }
            return new k(i7, utf, pVarQ);
        }

        private boolean k(HashMap map, SparseArray sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f13232e.c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f13232e.d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int i6 = dataInputStream.readInt();
                if (i6 >= 0 && i6 <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f13229b == null) {
                            s0.n(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f13229b.init(2, (Key) s0.j(this.f13230c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f13229b));
                        } catch (InvalidAlgorithmParameterException e6) {
                            e = e6;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e7) {
                            e = e7;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f13228a) {
                        this.f13233f = true;
                    }
                    int i7 = dataInputStream.readInt();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i7; i9++) {
                        k kVarJ = j(i6, dataInputStream);
                        map.put(kVarJ.f13211b, kVarJ);
                        sparseArray.put(kVarJ.f13210a, kVarJ.f13211b);
                        i8 += i(kVarJ, i6);
                    }
                    int i10 = dataInputStream.readInt();
                    boolean z5 = dataInputStream.read() == -1;
                    if (i10 == i8 && z5) {
                        s0.n(dataInputStream);
                        return true;
                    }
                    s0.n(dataInputStream);
                    return false;
                }
                s0.n(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    s0.n(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    s0.n(dataInputStream2);
                }
                throw th;
            }
        }

        private void l(k kVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(kVar.f13210a);
            dataOutputStream.writeUTF(kVar.f13211b);
            l.t(kVar.c(), dataOutputStream);
        }

        private void m(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamF = this.f13232e.f();
                b0 b0Var = this.f13234g;
                if (b0Var == null) {
                    this.f13234g = new b0(outputStreamF);
                } else {
                    b0Var.a(outputStreamF);
                }
                b0 b0Var2 = this.f13234g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(b0Var2);
                try {
                    dataOutputStream2.writeInt(2);
                    int i6 = 0;
                    dataOutputStream2.writeInt(this.f13228a ? 1 : 0);
                    if (this.f13228a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) s0.j(this.f13231d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) s0.j(this.f13229b)).init(1, (Key) s0.j(this.f13230c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(b0Var2, this.f13229b));
                        } catch (InvalidAlgorithmParameterException e6) {
                            e = e6;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e7) {
                            e = e7;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (k kVar : map.values()) {
                        l(kVar, dataOutputStream2);
                        i6 += i(kVar, 2);
                    }
                    dataOutputStream2.writeInt(i6);
                    this.f13232e.b(dataOutputStream2);
                    s0.n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    s0.n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // r2.l.c
        public boolean a() {
            return this.f13232e.c();
        }

        @Override // r2.l.c
        public void b(HashMap map) throws Throwable {
            if (this.f13233f) {
                c(map);
            }
        }

        @Override // r2.l.c
        public void c(HashMap map) throws Throwable {
            m(map);
            this.f13233f = false;
        }

        @Override // r2.l.c
        public void d(long j6) {
        }

        @Override // r2.l.c
        public void e(k kVar) {
            this.f13233f = true;
        }

        @Override // r2.l.c
        public void f(HashMap map, SparseArray sparseArray) {
            com.google.android.exoplayer2.util.a.g(!this.f13233f);
            if (k(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f13232e.a();
        }

        @Override // r2.l.c
        public void g(k kVar, boolean z5) {
            this.f13233f = true;
        }

        @Override // r2.l.c
        public void h() {
            this.f13232e.a();
        }
    }

    private interface c {
        boolean a();

        void b(HashMap map);

        void c(HashMap map);

        void d(long j6);

        void e(k kVar);

        void f(HashMap map, SparseArray sparseArray);

        void g(k kVar, boolean z5);

        void h();
    }

    public l(z0.b bVar, File file, byte[] bArr, boolean z5, boolean z6) {
        com.google.android.exoplayer2.util.a.g((bVar == null && file == null) ? false : true);
        this.f13217a = new HashMap();
        this.f13218b = new SparseArray();
        this.f13219c = new SparseBooleanArray();
        this.f13220d = new SparseBooleanArray();
        a aVar = bVar != null ? new a(bVar) : null;
        b bVar2 = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z5) : null;
        if (aVar == null || (bVar2 != null && z6)) {
            this.f13221e = (c) s0.j(bVar2);
            this.f13222f = aVar;
        } else {
            this.f13221e = aVar;
            this.f13222f = bVar2;
        }
    }

    private k d(String str) {
        int iL = l(this.f13218b);
        k kVar = new k(iL, str);
        this.f13217a.put(str, kVar);
        this.f13218b.put(iL, str);
        this.f13220d.put(iL, true);
        this.f13221e.e(kVar);
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher i() {
        if (s0.f4801a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    static int l(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i6 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i6 < size && i6 == sparseArray.keyAt(i6)) {
            i6++;
        }
        return i6;
    }

    public static boolean o(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p q(DataInputStream dataInputStream) throws IOException {
        int i6 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < i6; i7++) {
            String utf = dataInputStream.readUTF();
            int i8 = dataInputStream.readInt();
            if (i8 < 0) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid value size: ");
                sb.append(i8);
                throw new IOException(sb.toString());
            }
            int iMin = Math.min(i8, 10485760);
            byte[] bArrCopyOf = s0.f4806f;
            int i9 = 0;
            while (i9 != i8) {
                int i10 = i9 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i10);
                dataInputStream.readFully(bArrCopyOf, i9, iMin);
                iMin = Math.min(i8 - i10, 10485760);
                i9 = i10;
            }
            map.put(utf, bArrCopyOf);
        }
        return new p(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(p pVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setF = pVar.f();
        dataOutputStream.writeInt(setF.size());
        for (Map.Entry entry : setF) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void e(String str, o oVar) {
        k kVarM = m(str);
        if (kVarM.b(oVar)) {
            this.f13221e.e(kVarM);
        }
    }

    public int f(String str) {
        return m(str).f13210a;
    }

    public k g(String str) {
        return (k) this.f13217a.get(str);
    }

    public Collection h() {
        return Collections.unmodifiableCollection(this.f13217a.values());
    }

    public n j(String str) {
        k kVarG = g(str);
        return kVarG != null ? kVarG.c() : p.f13237c;
    }

    public String k(int i6) {
        return (String) this.f13218b.get(i6);
    }

    public k m(String str) {
        k kVar = (k) this.f13217a.get(str);
        return kVar == null ? d(str) : kVar;
    }

    public void n(long j6) {
        c cVar;
        this.f13221e.d(j6);
        c cVar2 = this.f13222f;
        if (cVar2 != null) {
            cVar2.d(j6);
        }
        if (this.f13221e.a() || (cVar = this.f13222f) == null || !cVar.a()) {
            this.f13221e.f(this.f13217a, this.f13218b);
        } else {
            this.f13222f.f(this.f13217a, this.f13218b);
            this.f13221e.c(this.f13217a);
        }
        c cVar3 = this.f13222f;
        if (cVar3 != null) {
            cVar3.h();
            this.f13222f = null;
        }
    }

    public void p(String str) {
        k kVar = (k) this.f13217a.get(str);
        if (kVar != null && kVar.f() && kVar.h()) {
            this.f13217a.remove(str);
            int i6 = kVar.f13210a;
            boolean z5 = this.f13220d.get(i6);
            this.f13221e.g(kVar, z5);
            SparseArray sparseArray = this.f13218b;
            if (z5) {
                sparseArray.remove(i6);
                this.f13220d.delete(i6);
            } else {
                sparseArray.put(i6, null);
                this.f13219c.put(i6, true);
            }
        }
    }

    public void r() {
        int size = this.f13217a.size();
        String[] strArr = new String[size];
        this.f13217a.keySet().toArray(strArr);
        for (int i6 = 0; i6 < size; i6++) {
            p(strArr[i6]);
        }
    }

    public void s() {
        this.f13221e.b(this.f13217a);
        int size = this.f13219c.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f13218b.remove(this.f13219c.keyAt(i6));
        }
        this.f13219c.clear();
        this.f13220d.clear();
    }
}
