package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.f;
import defpackage.pp0;
import defpackage.tr3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@WorkerThread
public class db3 implements zp0, tr3 {
    private static final qo0 e = qo0.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vc3 f20082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ox f20083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ox f20084c;
    private final aq0 d;

    interface b<T, U> {
        U apply(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f20085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f20086b;

        private c(String str, String str2) {
            this.f20085a = str;
            this.f20086b = str2;
        }
    }

    interface d<T> {
        T a();
    }

    @Inject
    db3(ox oxVar, ox oxVar2, aq0 aq0Var, vc3 vc3Var) {
        this.f20082a = vc3Var;
        this.f20083b = oxVar;
        this.f20084c = oxVar2;
        this.d = aq0Var;
    }

    @Nullable
    private Long A(SQLiteDatabase sQLiteDatabase, k04 k04Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(k04Var.b(), String.valueOf(q03.a(k04Var.d()))));
        if (k04Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(k04Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) L0(sQLiteDatabase.query("transport_contexts", new String[]{bx.d}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), za3.a());
    }

    private Map<Long, Set<c>> A0(SQLiteDatabase sQLiteDatabase, List<rs2> list) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        L0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), ra3.a(map));
        return map;
    }

    private static byte[] C0(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private boolean E() {
        return q() * w() >= this.d.f();
    }

    private List<rs2> F(List<rs2> list, Map<Long, Set<c>> map) {
        ListIterator<rs2> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            rs2 next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                pp0.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.f20085a, cVar.f20086b);
                }
                listIterator.set(rs2.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    private byte[] F0(long j) {
        return (byte[]) L0(h().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), qa3.a());
    }

    static /* synthetic */ Object I(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    private <T> T I0(d<T> dVar, b<Throwable, T> bVar) {
        long time = this.f20084c.getTime();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.f20084c.getTime() >= ((long) this.d.b()) + time) {
                    return bVar.apply(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    static /* synthetic */ Object J(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    private static qo0 J0(@Nullable String str) {
        return str == null ? e : qo0.b(str);
    }

    private static String K0(Iterable<rs2> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<rs2> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @VisibleForTesting
    static <T> T L0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    static /* synthetic */ SQLiteDatabase M(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    static /* synthetic */ Long P(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    static /* synthetic */ Long S(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    static /* synthetic */ Boolean T(db3 db3Var, k04 k04Var, SQLiteDatabase sQLiteDatabase) {
        Long lA = db3Var.A(sQLiteDatabase, k04Var);
        return lA == null ? Boolean.FALSE : (Boolean) L0(db3Var.h().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lA.toString()}), wa3.a());
    }

    static /* synthetic */ List U(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(k04.a().b(cursor.getString(1)).d(q03.b(cursor.getInt(2))).c(C0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    static /* synthetic */ List V(SQLiteDatabase sQLiteDatabase) {
        return (List) L0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), va3.a());
    }

    static /* synthetic */ List b0(db3 db3Var, k04 k04Var, SQLiteDatabase sQLiteDatabase) {
        List<rs2> listY0 = db3Var.y0(sQLiteDatabase, k04Var);
        return db3Var.F(listY0, db3Var.A0(sQLiteDatabase, listY0));
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        I0(sa3.b(sQLiteDatabase), ta3.a());
    }

    private long g(SQLiteDatabase sQLiteDatabase, k04 k04Var) {
        Long lA = A(sQLiteDatabase, k04Var);
        if (lA != null) {
            return lA.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", k04Var.b());
        contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(q03.a(k04Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (k04Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(k04Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    static /* synthetic */ Object k0(db3 db3Var, List list, k04 k04Var, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            pp0.a aVarK = pp0.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                aVarK.h(new mo0(J0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new mo0(J0(cursor.getString(4)), db3Var.F0(j)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(rs2.a(j, k04Var, aVarK.d()));
        }
        return null;
    }

    static /* synthetic */ Object l0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    static /* synthetic */ Long o0(db3 db3Var, k04 k04Var, pp0 pp0Var, SQLiteDatabase sQLiteDatabase) {
        if (db3Var.E()) {
            return -1L;
        }
        long jG = db3Var.g(sQLiteDatabase, k04Var);
        int iE = db3Var.d.e();
        byte[] bArrA = pp0Var.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jG));
        contentValues.put("transport_name", pp0Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(pp0Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(pp0Var.k()));
        contentValues.put("payload_encoding", pp0Var.e().b().a());
        contentValues.put("code", pp0Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert(f.ax, null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : pp0Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    static /* synthetic */ byte[] p0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private long q() {
        return h().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    static /* synthetic */ Object t0(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    static /* synthetic */ Object v0(long j, k04 k04Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{k04Var.b(), String.valueOf(q03.a(k04Var.d()))}) < 1) {
            contentValues.put("backend_name", k04Var.b());
            contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(q03.a(k04Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private long w() {
        return h().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private List<rs2> y0(SQLiteDatabase sQLiteDatabase, k04 k04Var) {
        ArrayList arrayList = new ArrayList();
        Long lA = A(sQLiteDatabase, k04Var);
        if (lA == null) {
            return arrayList;
        }
        L0(sQLiteDatabase.query(f.ax, new String[]{bx.d, "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lA.toString()}, null, null, null, String.valueOf(this.d.d())), pa3.a(this, arrayList, k04Var));
        return arrayList;
    }

    @Override // defpackage.zp0
    public boolean C(k04 k04Var) {
        return ((Boolean) D(cb3.a(this, k04Var))).booleanValue();
    }

    @VisibleForTesting
    <T> T D(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseH = h();
        sQLiteDatabaseH.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseH);
            sQLiteDatabaseH.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseH.endTransaction();
        }
    }

    @Override // defpackage.zp0
    public void D0(k04 k04Var, long j) {
        D(la3.a(j, k04Var));
    }

    @Override // defpackage.zp0
    public void K(Iterable<rs2> iterable) {
        if (iterable.iterator().hasNext()) {
            D(ab3.a("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + K0(iterable)));
        }
    }

    @Override // defpackage.tr3
    public <T> T b(tr3.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseH = h();
        d(sQLiteDatabaseH);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseH.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseH.endTransaction();
        }
    }

    @Override // defpackage.zp0
    public int cleanUp() {
        return ((Integer) D(oa3.a(this.f20083b.getTime() - this.d.c()))).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f20082a.close();
    }

    @Override // defpackage.zp0
    public void e(Iterable<rs2> iterable) {
        if (iterable.iterator().hasNext()) {
            h().compileStatement("DELETE FROM events WHERE _id in " + K0(iterable)).execute();
        }
    }

    @Override // defpackage.zp0
    public Iterable<rs2> f(k04 k04Var) {
        return (Iterable) D(ma3.a(this, k04Var));
    }

    @Override // defpackage.zp0
    public long g0(k04 k04Var) {
        return ((Long) L0(h().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{k04Var.b(), String.valueOf(q03.a(k04Var.d()))}), bb3.a())).longValue();
    }

    @VisibleForTesting
    SQLiteDatabase h() {
        vc3 vc3Var = this.f20082a;
        vc3Var.getClass();
        return (SQLiteDatabase) I0(ua3.b(vc3Var), xa3.a());
    }

    @Override // defpackage.zp0
    public Iterable<k04> t() {
        return (Iterable) D(na3.a());
    }

    @Override // defpackage.zp0
    @Nullable
    public rs2 u0(k04 k04Var, pp0 pp0Var) {
        tz1.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", k04Var.d(), pp0Var.j(), k04Var.b());
        long jLongValue = ((Long) D(ya3.a(this, k04Var, pp0Var))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return rs2.a(jLongValue, k04Var, pp0Var);
    }
}
