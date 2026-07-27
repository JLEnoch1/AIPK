package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.core.tl;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class l80 {
    private static Boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f23842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    final String f23843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f23844c;
    final int d;

    @NonNull
    final Context e;
    public u80 h;

    @Nullable
    SQLiteDatabase i;

    @Nullable
    private Integer l;
    final List<g33> f = new ArrayList();
    final Map<Integer, zn3> g = new HashMap();
    private int j = 0;
    private int k = 0;
    private int m = 0;

    class a implements DatabaseErrorHandler {
        a() {
        }

        @Override // android.database.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        }
    }

    l80(Context context, String str, int i, boolean z, int i2) {
        this.e = context;
        this.f23843b = str;
        this.f23842a = z;
        this.f23844c = i;
        this.d = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Cursor F(jo3 jo3Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        jo3Var.a(sQLiteQuery);
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(nn2 nn2Var) {
        Boolean boolD = nn2Var.d();
        boolean z = Boolean.TRUE.equals(boolD) && nn2Var.b();
        if (z) {
            int i = this.k + 1;
            this.k = i;
            this.l = Integer.valueOf(i);
        }
        if (!w(nn2Var)) {
            if (z) {
                this.l = null;
            }
        } else if (z) {
            HashMap map = new HashMap();
            map.put("transactionId", this.l);
            nn2Var.success(map);
        } else {
            if (Boolean.FALSE.equals(boolD)) {
                this.l = null;
            }
            nn2Var.success(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        while (!this.f.isEmpty() && this.l == null) {
            this.f.get(0).a();
            this.f.remove(0);
        }
    }

    private void P(@NonNull nn2 nn2Var, Runnable runnable) {
        Integer transactionId = nn2Var.getTransactionId();
        Integer num = this.l;
        if (num == null) {
            runnable.run();
            return;
        }
        if (transactionId == null || !(transactionId.equals(num) || transactionId.intValue() == -1)) {
            this.f.add(new g33(nn2Var, runnable));
            return;
        }
        runnable.run();
        if (this.l != null || this.f.isEmpty()) {
            return;
        }
        this.h.b(this, new Runnable() { // from class: j80
            @Override // java.lang.Runnable
            public final void run() {
                this.f22969a.O();
            }
        });
    }

    @VisibleForTesting
    protected static boolean i(Context context, String str, boolean z) {
        try {
            String packageName = context.getPackageName();
            return (Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L)) : y(context, packageName, 128)).metaData.getBoolean(str, z);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @VisibleForTesting
    protected static boolean j(Context context) {
        return i(context, "com.tekartik.sqflite.wal_enabled", false);
    }

    private void l(int i) {
        zn3 zn3Var = this.g.get(Integer.valueOf(i));
        if (zn3Var != null) {
            m(zn3Var);
        }
    }

    private void m(@NonNull zn3 zn3Var) {
        try {
            int i = zn3Var.f28743a;
            if (iz1.c(this.d)) {
                Log.d("Sqflite", A() + "closing cursor " + i);
            }
            this.g.remove(Integer.valueOf(i));
            zn3Var.f28745c.close();
        } catch (Exception unused) {
        }
    }

    private Map<String, Object> n(Cursor cursor, @Nullable Integer num) {
        HashMap map = null;
        ArrayList arrayList = null;
        int columnCount = 0;
        while (cursor.moveToNext()) {
            if (map == null) {
                ArrayList arrayList2 = new ArrayList();
                HashMap map2 = new HashMap();
                columnCount = cursor.getColumnCount();
                map2.put("columns", Arrays.asList(cursor.getColumnNames()));
                map2.put("rows", arrayList2);
                arrayList = arrayList2;
                map = map2;
            }
            arrayList.add(w54.a(cursor, columnCount));
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return map == null ? new HashMap() : map;
    }

    static void o(String str) {
        SQLiteDatabase.deleteDatabase(new File(str));
    }

    private boolean p(nn2 nn2Var) {
        if (!w(nn2Var)) {
            return false;
        }
        nn2Var.success(null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean H(nn2 nn2Var) throws Throwable {
        Exception e;
        Cursor cursorRawQuery;
        if (!w(nn2Var)) {
            return false;
        }
        tl.xt xtVar = 0;
        if (nn2Var.f()) {
            nn2Var.success(null);
            return true;
        }
        try {
            try {
                cursorRawQuery = C().rawQuery("SELECT changes(), last_insert_rowid()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery.getInt(0) == 0) {
                                if (iz1.b(this.d)) {
                                    Log.d("Sqflite", A() + "no changes (id was " + cursorRawQuery.getLong(1) + ")");
                                }
                                nn2Var.success(null);
                                cursorRawQuery.close();
                                return true;
                            }
                            long j = cursorRawQuery.getLong(1);
                            if (iz1.b(this.d)) {
                                Log.d("Sqflite", A() + "inserted " + j);
                            }
                            nn2Var.success(Long.valueOf(j));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        D(e, nn2Var);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return false;
                    }
                }
                Log.e("Sqflite", A() + "fail to read changes for Insert");
                nn2Var.success(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Throwable th) {
                th = th;
                xtVar = "SELECT changes(), last_insert_rowid()";
                if (xtVar != 0) {
                    xtVar.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (xtVar != 0) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [nn2, on2] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, jo3] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [l80] */
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public boolean I(@NonNull nn2 nn2Var) throws Throwable {
        Integer num = (Integer) nn2Var.a("cursorPageSize");
        final ?? E = nn2Var.e();
        if (iz1.b(this.d)) {
            Log.d("Sqflite", A() + E);
        }
        zn3 zn3Var = null;
        try {
            try {
                E = z().rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: k80
                    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                        return l80.F(E, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                    }
                }, E.c(), q20.f25440a, null);
                try {
                    Map<String, Object> mapN = n(E, num);
                    if ((num == null || E.isLast() || E.isAfterLast()) ? false : true) {
                        int i = this.m + 1;
                        this.m = i;
                        mapN.put("cursorId", Integer.valueOf(i));
                        zn3 zn3Var2 = new zn3(i, num.intValue(), E);
                        try {
                            this.g.put(Integer.valueOf(i), zn3Var2);
                            zn3Var = zn3Var2;
                        } catch (Exception e) {
                            e = e;
                            zn3Var = zn3Var2;
                            D(e, nn2Var);
                            if (zn3Var != null) {
                                m(zn3Var);
                            }
                            if (zn3Var == null && E != 0) {
                                E.close();
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            zn3Var = zn3Var2;
                            if (zn3Var == null && E != 0) {
                                E.close();
                            }
                            throw th;
                        }
                    }
                    nn2Var.success(mapN);
                    if (zn3Var == null && E != 0) {
                        E.close();
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            E = 0;
        } catch (Throwable th3) {
            th = th3;
            E = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean J(@NonNull nn2 nn2Var) throws Throwable {
        boolean z;
        int iIntValue = ((Integer) nn2Var.a("cursorId")).intValue();
        boolean zEquals = Boolean.TRUE.equals(nn2Var.a("cancel"));
        if (iz1.c(this.d)) {
            StringBuilder sb = new StringBuilder();
            sb.append(A());
            sb.append("cursor ");
            sb.append(iIntValue);
            sb.append(zEquals ? " cancel" : " next");
            Log.d("Sqflite", sb.toString());
        }
        zn3 zn3Var = null;
        if (zEquals) {
            l(iIntValue);
            nn2Var.success(null);
            return true;
        }
        zn3 zn3Var2 = this.g.get(Integer.valueOf(iIntValue));
        boolean z2 = false;
        try {
            if (zn3Var2 == null) {
                throw new IllegalStateException("Cursor " + iIntValue + " not found");
            }
            Cursor cursor = zn3Var2.f28745c;
            Map<String, Object> mapN = n(cursor, Integer.valueOf(zn3Var2.f28744b));
            z = (cursor.isLast() || cursor.isAfterLast()) ? false : true;
            if (z) {
                try {
                    try {
                        mapN.put("cursorId", Integer.valueOf(iIntValue));
                    } catch (Exception e) {
                        e = e;
                        D(e, nn2Var);
                        if (zn3Var2 != null) {
                            m(zn3Var2);
                        } else {
                            zn3Var = zn3Var2;
                        }
                        if (!z && zn3Var != null) {
                            m(zn3Var);
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    if (!z2 && zn3Var2 != null) {
                        m(zn3Var2);
                    }
                    throw th;
                }
            }
            nn2Var.success(mapN);
            if (!z) {
                m(zn3Var2);
            }
            return true;
        } catch (Exception e2) {
            e = e2;
            z = false;
        } catch (Throwable th2) {
            th = th2;
            if (!z2) {
                m(zn3Var2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public boolean K(nn2 nn2Var) throws Throwable {
        if (!w(nn2Var)) {
            return false;
        }
        Cursor cursor = null;
        if (nn2Var.f()) {
            nn2Var.success(null);
            return true;
        }
        try {
            try {
                Cursor cursorRawQuery = C().rawQuery("SELECT changes()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i = cursorRawQuery.getInt(0);
                            if (iz1.b(this.d)) {
                                Log.d("Sqflite", A() + "changed " + i);
                            }
                            nn2Var.success(Integer.valueOf(i));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e) {
                        e = e;
                        cursor = cursorRawQuery;
                        D(e, nn2Var);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.e("Sqflite", A() + "fail to read changes for Update/Delete");
                nn2Var.success(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean w(nn2 nn2Var) {
        jo3 jo3VarE = nn2Var.e();
        if (iz1.b(this.d)) {
            Log.d("Sqflite", A() + jo3VarE);
        }
        Boolean boolD = nn2Var.d();
        try {
            C().execSQL(jo3VarE.c(), jo3VarE.d());
            u(boolD);
            return true;
        } catch (Exception e) {
            D(e, nn2Var);
            return false;
        }
    }

    public static boolean x(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    static ApplicationInfo y(Context context, String str, int i) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getApplicationInfo(str, i);
    }

    String A() {
        return "[" + B() + "] ";
    }

    String B() {
        Thread threadCurrentThread = Thread.currentThread();
        return "" + this.f23844c + Constants.ACCEPT_TIME_SEPARATOR_SP + threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
    }

    public SQLiteDatabase C() {
        return this.i;
    }

    void D(Exception exc, nn2 nn2Var) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            nn2Var.error("sqlite_error", "open_failed " + this.f23843b, null);
            return;
        }
        if (exc instanceof SQLException) {
            nn2Var.error("sqlite_error", exc.getMessage(), lo3.a(nn2Var));
        } else {
            nn2Var.error("sqlite_error", exc.getMessage(), lo3.a(nn2Var));
        }
    }

    synchronized boolean E() {
        return this.j > 0;
    }

    public void L() {
        if (n == null) {
            Boolean boolValueOf = Boolean.valueOf(j(this.e));
            n = boolValueOf;
            if (boolValueOf.booleanValue() && iz1.c(this.d)) {
                Log.d("Sqflite", A() + "[sqflite] WAL enabled");
            }
        }
        this.i = SQLiteDatabase.openDatabase(this.f23843b, null, n.booleanValue() ? 805306368 : 268435456);
    }

    public void M() {
        this.i = SQLiteDatabase.openDatabase(this.f23843b, null, 1, new a());
    }

    public void N(@NonNull final nn2 nn2Var) {
        P(nn2Var, new Runnable() { // from class: h80
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f21771a.J(nn2Var);
            }
        });
    }

    void h(MethodCall methodCall, MethodChannel.Result result) {
        nl nlVar;
        String method;
        ua2 ua2Var = new ua2(methodCall, result);
        boolean zF = ua2Var.f();
        boolean zH = ua2Var.h();
        List list = (List) ua2Var.a("operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nlVar = new nl((Map) it.next(), zF);
            method = nlVar.getMethod();
            method.hashCode();
            switch (method) {
                case "execute":
                    if (!p(nlVar)) {
                        if (!zH) {
                            nlVar.n(result);
                            return;
                        }
                        nlVar.o(arrayList);
                        break;
                    } else {
                        nlVar.p(arrayList);
                        break;
                    }
                    break;
                case "insert":
                    if (!H(nlVar)) {
                        if (!zH) {
                            nlVar.n(result);
                            return;
                        }
                        nlVar.o(arrayList);
                        break;
                    } else {
                        nlVar.p(arrayList);
                        break;
                    }
                    break;
                case "update":
                    if (!K(nlVar)) {
                        if (!zH) {
                            nlVar.n(result);
                            return;
                        }
                        nlVar.o(arrayList);
                        break;
                    } else {
                        nlVar.p(arrayList);
                        break;
                    }
                    break;
                case "query":
                    if (!I(nlVar)) {
                        if (!zH) {
                            nlVar.n(result);
                            return;
                        }
                        nlVar.o(arrayList);
                        break;
                    } else {
                        nlVar.p(arrayList);
                        break;
                    }
                    break;
                default:
                    result.error("bad_param", "Batch method '" + method + "' not supported", null);
                    return;
            }
        }
        if (zF) {
            result.success(null);
        } else {
            result.success(arrayList);
        }
    }

    public void insert(final nn2 nn2Var) {
        P(nn2Var, new Runnable() { // from class: e80
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f20407a.H(nn2Var);
            }
        });
    }

    public void k() {
        if (!this.g.isEmpty() && iz1.b(this.d)) {
            Log.d("Sqflite", A() + this.g.size() + " cursor(s) are left opened");
        }
        this.i.close();
    }

    public void query(@NonNull final nn2 nn2Var) {
        P(nn2Var, new Runnable() { // from class: f80
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f20726a.I(nn2Var);
            }
        });
    }

    synchronized void u(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.j++;
        } else if (Boolean.FALSE.equals(bool)) {
            this.j--;
        }
    }

    public void update(@NonNull final nn2 nn2Var) {
        P(nn2Var, new Runnable() { // from class: g80
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f21482a.K(nn2Var);
            }
        });
    }

    public void v(@NonNull final nn2 nn2Var) {
        P(nn2Var, new Runnable() { // from class: i80
            @Override // java.lang.Runnable
            public final void run() {
                this.f22127a.G(nn2Var);
            }
        });
    }

    public SQLiteDatabase z() {
        return this.i;
    }
}
