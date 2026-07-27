package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
class bu4 {
    private static volatile bu4 g = null;
    private static boolean h = false;
    private BroadcastReceiver f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    jn2 f2267a = new jn2("udid");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    jn2 f2268b = new jn2("oaid");
    jn2 d = new jn2("vaid");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    jn2 f2269c = new jn2("aaid");
    private hr3 e = new hr3();

    private bu4() {
    }

    private static d64 a(Cursor cursor) {
        String str;
        d64 d64Var = new d64(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else {
            if (!cursor.isClosed()) {
                cursor.moveToFirst();
                int columnIndex = cursor.getColumnIndex("value");
                if (columnIndex >= 0) {
                    d64Var.f20035a = cursor.getString(columnIndex);
                } else {
                    e("parseValue fail, index < 0.");
                }
                int columnIndex2 = cursor.getColumnIndex("code");
                if (columnIndex2 >= 0) {
                    d64Var.f20036b = cursor.getInt(columnIndex2);
                } else {
                    e("parseCode fail, index < 0.");
                }
                int columnIndex3 = cursor.getColumnIndex("expired");
                if (columnIndex3 >= 0) {
                    d64Var.f20037c = cursor.getLong(columnIndex3);
                } else {
                    e("parseExpired fail, index < 0.");
                }
                return d64Var;
            }
            str = "parseValue fail, cursor is closed.";
        }
        e(str);
        return d64Var;
    }

    public static final bu4 b() {
        if (g == null) {
            synchronized (bu4.class) {
                if (g == null) {
                    g = new bu4();
                }
            }
        }
        return g;
    }

    private static String d(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    static void e(String str) {
        if (h) {
            Log.d("OpenIdManager", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean f(Context context) {
        boolean z;
        e("querySupport version : 1.0.8");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
            } catch (Exception e) {
                e("querySupport, Exception : " + e.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery == null) {
                return false;
            }
            d64 d64VarA = a(cursorQuery);
            if (1000 == d64VarA.f20036b) {
                z = "0".equals(d64VarA.f20035a);
            }
            cursorQuery.close();
            return z;
            return false;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String h(Context context, jn2 jn2Var) throws Throwable {
        String str;
        Cursor cursorQuery;
        String strConcat;
        e("queryId : " + jn2Var.f23124c);
        ?? r0 = 0;
        str = null;
        r0 = 0;
        String str2 = null;
        Cursor cursor = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{jn2Var.f23124c}, null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            if (cursorQuery != null) {
                d64 d64VarA = a(cursorQuery);
                String str3 = d64VarA.f20035a;
                jn2Var.c(str3);
                jn2Var.b(d64VarA.f20037c);
                jn2Var.a(d64VarA.f20036b);
                e(jn2Var.f23124c + " errorCode : " + jn2Var.d);
                r0 = str3;
                if (d64VarA.f20036b != 1000) {
                    j(context);
                    r0 = str3;
                    if (!g(context, false)) {
                        strConcat = "not support, forceQuery isSupported: ".concat(String.valueOf(g(context, true)));
                        str2 = str3;
                        e(strConcat);
                        r0 = str2;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } else {
                if (g(context, false)) {
                    strConcat = "forceQuery isSupported : ".concat(String.valueOf(g(context, true)));
                    e(strConcat);
                    r0 = str2;
                }
                if (cursorQuery != null) {
                }
            }
        } catch (Exception e2) {
            e = e2;
            str = str2;
            cursor = cursorQuery;
            e("queryId, Exception : " + e.getMessage());
            if (cursor != null) {
                cursor.close();
            }
            r0 = str;
        } catch (Throwable th2) {
            th = th2;
            r0 = cursorQuery;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
        return r0;
    }

    private static String i(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            e("getAppVersion, Exception : " + e.getMessage());
            return null;
        }
    }

    private synchronized void j(Context context) {
        if (this.f != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        sp4 sp4Var = new sp4();
        this.f = sp4Var;
        context.registerReceiver(sp4Var, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    final String c(Context context, jn2 jn2Var) {
        String str;
        if (jn2Var == null) {
            str = "getId, openId = null.";
        } else {
            if (jn2Var.d()) {
                return jn2Var.f23123b;
            }
            if (g(context, true)) {
                return h(context, jn2Var);
            }
            str = "getId, isSupported = false.";
        }
        e(str);
        return null;
    }

    final boolean g(Context context, boolean z) {
        if (this.e.b() && !z) {
            return this.e.e();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strD = d(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        String strI = i(packageManager, strD);
        if (this.e.b() && this.e.c(strI)) {
            e("use same version cache, safeVersion : ".concat(String.valueOf(strI)));
            return this.e.e();
        }
        this.e.d(strI);
        boolean zF = f(context);
        e("query support, result : ".concat(String.valueOf(zF)));
        this.e.a(zF);
        return zF;
    }
}
