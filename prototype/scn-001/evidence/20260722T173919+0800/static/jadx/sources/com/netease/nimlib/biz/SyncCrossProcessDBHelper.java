package com.netease.nimlib.biz;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class SyncCrossProcessDBHelper {
    private static final String TAG = "SyncCPDBHelper";

    public static String getSpName() {
        return String.format("SP_CP_%s_%s", com.netease.nimlib.c.d(), com.netease.nimlib.e.b());
    }

    public static long queryLongValue(String str, long j) {
        String spName;
        SharedPreferences sharedPreferences;
        Cursor cursorQuery;
        if (!com.netease.nimlib.c.s()) {
            try {
                com.netease.nimlib.log.c.b.a.d(TAG, "failed to queryLongValue");
            } catch (Throwable th) {
                th.printStackTrace();
                Log.i(TAG, "failed to queryLongValue");
            }
            return j;
        }
        try {
            String str2 = com.netease.nimlib.c.b().getPackageName() + ".ipc.provider.preference";
            spName = getSpName();
            sharedPreferences = com.netease.nimlib.c.b().getSharedPreferences(String.format("Core_%s", spName), 4);
            cursorQuery = com.netease.nimlib.c.b().getContentResolver().query(Uri.parse(String.format("content://%s/long/%s/%s", str2, spName, str)), null, null, null, null);
            if (cursorQuery == null) {
                if (sharedPreferences.contains(str)) {
                    long j2 = sharedPreferences.getLong(str, j);
                    com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryLongValue when cursor == null, %d", Long.valueOf(j2)));
                    return j2;
                }
                com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryLongValue when cursor == null", new Object[0]));
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryLongValue key %s", str), e);
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryLongValue name:%s key:%s value:%s", spName, str, "empty"));
            return j;
        }
        long j3 = cursorQuery.getLong(0);
        cursorQuery.close();
        sharedPreferences.edit().putLong(str, j3).apply();
        return j3;
    }

    public static String queryStringValue(String str, String str2) {
        String spName;
        Cursor cursorQuery;
        if (!com.netease.nimlib.c.s()) {
            try {
                com.netease.nimlib.log.c.b.a.d(TAG, "failed to queryStringValue");
            } catch (Throwable th) {
                th.printStackTrace();
                Log.i(TAG, "failed to queryStringValue");
            }
            return str2;
        }
        try {
            String str3 = com.netease.nimlib.c.b().getPackageName() + ".ipc.provider.preference";
            spName = getSpName();
            cursorQuery = com.netease.nimlib.c.b().getContentResolver().query(Uri.parse(String.format("content://%s/string/%s/%s", str3, spName, str)), null, null, null, null);
            if (cursorQuery == null) {
                com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryStringValue when cursor == null", new Object[0]));
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryStringValue key %s", str), e);
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("queryStringValue name:%s key:%s value:%s", spName, str, "empty"));
            return str2;
        }
        String string = cursorQuery.getString(0);
        cursorQuery.close();
        return string;
    }

    public static void saveLongValue(String str, long j) {
        if (com.netease.nimlib.c.s()) {
            try {
                String str2 = com.netease.nimlib.c.b().getPackageName() + ".ipc.provider.preference";
                String spName = getSpName();
                Uri uri = Uri.parse(String.format("content://%s/long/%s/%s", str2, spName, str));
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", str);
                contentValues.put("value", Long.valueOf(j));
                int iUpdate = com.netease.nimlib.c.b().getContentResolver().update(uri, contentValues, null, null);
                if (iUpdate > 0) {
                    com.netease.nimlib.c.b().getSharedPreferences(String.format("Core_%s", spName), 4).edit().putLong(str, j).apply();
                }
                Log.d(TAG, String.format("saveLongValue name:%s key:%s value:%s result:%s", spName, str, Long.valueOf(j), Integer.valueOf(iUpdate)));
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.f(TAG, String.format("saveLongValue key %s Exception %s", str, e.toString()));
            }
        }
    }

    public static void saveStringValue(String str, String str2) {
        if (com.netease.nimlib.c.s()) {
            try {
                String str3 = com.netease.nimlib.c.b().getPackageName() + ".ipc.provider.preference";
                String spName = getSpName();
                Uri uri = Uri.parse(String.format("content://%s/string/%s/%s", str3, spName, str));
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", str);
                contentValues.put("value", str2);
                int iUpdate = com.netease.nimlib.c.b().getContentResolver().update(uri, contentValues, null, null);
                if (iUpdate > 0) {
                    com.netease.nimlib.c.b().getSharedPreferences(String.format("Core_%s", spName), 4).edit().putString(str, str2).apply();
                }
                Log.d(TAG, String.format("saveLongValue name:%s key:%s value:%s result:%s", spName, str, str2, Integer.valueOf(iUpdate)));
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.f(TAG, String.format("saveLongValue key %s Exception %s", str, e.toString()));
            }
        }
    }
}
