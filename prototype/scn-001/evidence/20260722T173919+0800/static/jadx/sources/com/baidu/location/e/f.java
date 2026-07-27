package com.baidu.location.e;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class f {
    private static final String d;
    private static final String e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteDatabase f4260b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4259a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4261c = new a(this);

    private class a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4264c;
        private String d = null;
        private boolean e = false;
        private boolean f = false;
        private f g;

        a(f fVar) {
            this.g = fVar;
            this.dB = new HashMap();
            this.f4263b = 0;
            this.f4264c = -1L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (this.e) {
                return;
            }
            this.d = this.g.b();
            long j = this.f4264c;
            if (j != -1 && j + 86400000 <= System.currentTimeMillis()) {
                this.f4263b = 0;
                this.f4264c = -1L;
            }
            if (this.d == null || this.f4263b >= 2) {
                return;
            }
            this.e = true;
            ExecutorService executorServiceC = w.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
            } else {
                e("https://ofloc.map.baidu.com/offline_loc");
            }
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            String str;
            this.f = false;
            if (z && (str = this.dA) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("error") && jSONObject.getInt("error") == 161) {
                        this.f = true;
                    }
                } catch (Exception unused) {
                }
            }
            if (!this.f) {
                this.f4263b++;
                this.f4264c = System.currentTimeMillis();
            }
            this.g.a(this.f);
            this.e = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dB.clear();
            this.dB.put("qt", "ofbh");
            this.dB.put(HiAnalyticsConstant.Direction.REQUEST, this.d);
            this.dy = d.f4241a;
        }
    }

    static {
        Locale locale = Locale.US;
        d = String.format(locale, "DELETE FROM LOG WHERE timestamp NOT IN (SELECT timestamp FROM LOG ORDER BY timestamp DESC LIMIT %d);", 3000);
        e = String.format(locale, "SELECT * FROM LOG ORDER BY timestamp DESC LIMIT %d;", 3);
    }

    f(SQLiteDatabase sQLiteDatabase) {
        this.f4260b = sQLiteDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        String str;
        if (z && (str = this.f4259a) != null) {
            String str2 = String.format("DELETE FROM LOG WHERE timestamp in (%s);", str);
            try {
                if (this.f4259a.length() > 0) {
                    this.f4260b.execSQL(str2);
                }
            } catch (Exception unused) {
            }
        }
        this.f4259a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() throws Throwable {
        String str;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = this.f4260b.rawQuery(e, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        StringBuffer stringBuffer = new StringBuffer();
                        cursorRawQuery.moveToFirst();
                        while (!cursorRawQuery.isAfterLast()) {
                            jSONArray.put(cursorRawQuery.getString(1));
                            if (stringBuffer.length() != 0) {
                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            stringBuffer.append(cursorRawQuery.getLong(0));
                            cursorRawQuery.moveToNext();
                        }
                        try {
                            jSONObject.put("ofloc", jSONArray);
                            string = jSONObject.toString();
                        } catch (JSONException unused) {
                        }
                        this.f4259a = stringBuffer.toString();
                    }
                } catch (Exception unused2) {
                    str = string;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return str;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery == null) {
                return string;
            }
            try {
                cursorRawQuery.close();
                return string;
            } catch (Exception unused5) {
                return string;
            }
        } catch (Exception unused6) {
            str = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    void a() {
        this.f4261c.a();
    }

    void a(String str) {
        try {
            this.f4260b.execSQL(String.format(Locale.US, "INSERT OR IGNORE INTO LOG VALUES (%d,\"%s\");", Long.valueOf(System.currentTimeMillis()), Jni.encodeOfflineLocationUpdateRequest(str)));
            this.f4260b.execSQL(d);
        } catch (Exception unused) {
        }
    }
}
