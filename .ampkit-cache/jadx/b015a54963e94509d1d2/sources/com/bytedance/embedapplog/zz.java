package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.embedapplog.sm;
import com.umeng.analytics.pro.bx;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zz extends ya {
    long av;
    JSONArray az;
    private JSONArray f;
    JSONArray i;
    int jy;
    JSONArray kt;
    ry mi;
    long tj;
    private aq v;
    public byte[] vl;
    long w;
    public int ws;
    private JSONObject x;

    void j(JSONObject jSONObject, ry ryVar, aq aqVar, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, int i) {
        j(0L);
        this.x = jSONObject;
        this.mi = ryVar;
        this.v = aqVar;
        this.f = jSONArray;
        this.az = jSONArrayArr[0];
        this.av = jArr[0];
        this.i = jSONArrayArr[1];
        this.w = jArr[1];
        this.kt = jSONArrayArr[2];
        this.tj = jArr[2];
        this.oq = i;
    }

    public byte[] oq() {
        this.vl = null;
        try {
            byte[] bArrJ = pz.j(m().toString());
            this.vl = bArrJ;
            return bArrJ;
        } catch (OutOfMemoryError e) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                sm.xt[] xtVarArr = sm.cw;
                if (i >= xtVarArr.length) {
                    throw new RuntimeException(sb.toString(), e);
                }
                sm.xt xtVar = xtVarArr[i];
                if (xtVar != null) {
                    sb.append(xtVar.toString());
                    sb.append(";");
                }
                i++;
            }
        }
    }

    @Override // com.bytedance.embedapplog.ya
    @NonNull
    String r() {
        return "pack";
    }

    @Override // com.bytedance.embedapplog.ya
    protected String tl() {
        return String.valueOf(this.j);
    }

    @Override // com.bytedance.embedapplog.ya
    protected JSONObject xt() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", this.x);
        jSONObject.put("time_sync", q.j);
        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
        if (this.mi != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.mi.m());
            jSONObject.put("launch", jSONArray);
        }
        aq aqVar = this.v;
        int i = 0;
        if (aqVar != null) {
            JSONObject jSONObjectM = aqVar.m();
            JSONArray jSONArray2 = this.f;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            int i2 = 0;
            long j = 0;
            while (i2 < length) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(this.f.optString(i2));
                JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("params"));
                jSONArray4.put(i, jSONObject3.optString("page_key", ""));
                jSONArray4.put(1, (jSONObject3.optInt("duration", i) + 999) / 1000);
                jSONArray3.put(jSONArray4);
                int i3 = length;
                long jOptLong = jSONObject2.optLong("local_time_ms", 0L);
                if (jOptLong > j) {
                    jSONObjectM.put("$page_title", jSONObject3.optString("page_title", ""));
                    jSONObjectM.put("$page_key", jSONObject3.optString("page_key", ""));
                    j = jOptLong;
                }
                i2++;
                length = i3;
                i = 0;
            }
            if (length > 0) {
                jSONObjectM.put("activites", jSONArray3);
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(jSONObjectM);
            jSONObject.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.az;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.az);
        }
        JSONArray jSONArray7 = this.f;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        JSONArray jSONArray8 = this.i;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put("event_v3", this.i);
        }
        JSONArray jSONArray9 = this.kt;
        int length5 = jSONArray9 != null ? jSONArray9.length() : 0;
        if (length5 > 0) {
            jSONObject.put("log_data", this.kt);
        }
        StringBuilder sb = new StringBuilder("pack {");
        sb.append("ts:");
        sb.append(this.xt);
        sb.append(", la:");
        Object obj = this.mi;
        if (obj == null) {
            obj = "0";
        }
        sb.append(obj);
        sb.append(", te:");
        aq aqVar2 = this.v;
        sb.append(aqVar2 != null ? aqVar2 : "0");
        sb.append(", p:");
        sb.append(length3);
        sb.append(", v1:");
        sb.append(length2);
        sb.append(", v3:");
        sb.append(length4);
        sb.append(", m:");
        sb.append(length5);
        uc.j(sb.toString());
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    protected List<String> j() {
        return Arrays.asList(bx.d, "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "_fail", "integer", "event_type", "integer");
    }

    @Override // com.bytedance.embedapplog.ya
    public int j(@NonNull Cursor cursor) {
        this.j = cursor.getLong(0);
        this.xt = cursor.getLong(1);
        this.vl = cursor.getBlob(2);
        this.jy = cursor.getInt(3);
        this.oq = cursor.getInt(4);
        this.r = "";
        this.x = null;
        this.mi = null;
        this.v = null;
        this.f = null;
        this.az = null;
        this.i = null;
        this.kt = null;
        return 5;
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.xt));
        contentValues.put("_data", oq());
        contentValues.put("event_type", Integer.valueOf(this.oq));
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull JSONObject jSONObject) {
        uc.xt((Throwable) null);
    }

    @Override // com.bytedance.embedapplog.ya
    protected ya xt(@NonNull JSONObject jSONObject) {
        uc.xt((Throwable) null);
        return null;
    }
}
