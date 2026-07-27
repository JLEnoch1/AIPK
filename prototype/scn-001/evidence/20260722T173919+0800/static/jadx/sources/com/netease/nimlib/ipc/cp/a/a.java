package com.netease.nimlib.ipc.cp.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, a> f15235a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f15236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15237c;

    private a(Context context, String str) {
        this.f15236b = context;
        this.f15237c = str;
    }

    public static synchronized a a(Context context, String str) {
        if (!f15235a.containsKey(str)) {
            f15235a.put(str, new a(context, str));
        }
        return f15235a.get(str);
    }

    public int b(String str, String str2) {
        Uri uriA = com.netease.nimlib.ipc.cp.c.a.a(this.f15236b, this.f15237c, str, 1);
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", str);
        contentValues.put("value", str2);
        return this.f15236b.getContentResolver().update(uriA, contentValues, null, null);
    }

    public void c(String str, String str2) {
        Uri uriA = com.netease.nimlib.ipc.cp.c.a.a(this.f15236b, this.f15237c, str, 6);
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", str);
        contentValues.put("value", str2);
        this.f15236b.getContentResolver().update(uriA, contentValues, null, null);
    }

    public String a(String str, String str2) throws Exception {
        Cursor cursorQuery = this.f15236b.getContentResolver().query(com.netease.nimlib.ipc.cp.c.a.a(this.f15236b, this.f15237c, str, 1), null, null, null, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            str2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
        }
        a(cursorQuery);
        return str2;
    }

    private static void a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }
}
