package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.taobao.accs.common.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gq {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static al f584a = new al(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f19540a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f583a = System.currentTimeMillis();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f586a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<a> f588a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f587a = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f585a = null;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19541a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public long f589a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19542b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public long f591b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f592b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f590a = str;
            this.f589a = j;
            this.f19541a = i;
            this.f19542b = i2;
            this.f592b = str2;
            this.f591b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f590a, this.f590a) && TextUtils.equals(aVar.f592b, this.f592b) && aVar.f19541a == this.f19541a && aVar.f19542b == this.f19542b && Math.abs(aVar.f589a - this.f589a) <= PushUIConfig.dismissTime;
        }
    }

    public static int a(Context context) {
        if (f19540a == -1) {
            f19540a = b(context);
        }
        return f19540a;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f583a;
            f583a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * ((long) (i == 0 ? 13 : 11))) / 10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m494a(Context context) {
        com.xiaomi.push.providers.a aVar = f585a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f585a = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized String m495a(Context context) {
        if (TextUtils.isEmpty(f587a)) {
            return "";
        }
        return f587a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m497a(Context context) {
        f19540a = b(context);
    }

    private static void a(Context context, String str, long j, boolean z, long j2) {
        int iA;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iA = a(context))) {
            return;
        }
        synchronized (f586a) {
            zIsEmpty = f588a.isEmpty();
            a(new a(str, j2, iA, z ? 1 : 0, iA == 0 ? m495a(context) : "", j));
        }
        if (zIsEmpty) {
            f584a.a(new gr(context), PushUIConfig.dismissTime);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(a aVar) {
        for (a aVar2 : f588a) {
            if (aVar2.a(aVar)) {
                aVar2.f591b += aVar.f591b;
                return;
            }
        }
        f588a.add(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized void m498a(String str) {
        if (!l.d() && !TextUtils.isEmpty(str)) {
            f587a = str;
        }
    }

    private static int b(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return -1;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f969a) {
                SQLiteDatabase writableDatabase = m494a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("package_name", aVar.f590a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f589a));
                        contentValues.put(com.umeng.analytics.pro.bt.T, Integer.valueOf(aVar.f19541a));
                        contentValues.put("bytes", Long.valueOf(aVar.f591b));
                        contentValues.put("rcv", Integer.valueOf(aVar.f19542b));
                        contentValues.put(Constants.KEY_IMSI, aVar.f592b);
                        writableDatabase.insert(com.umeng.analytics.pro.f.F, null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLiteException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
