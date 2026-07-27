package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k extends ya {

    @NonNull
    private String jy;

    @NonNull
    private String vl;

    public k(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.jy = str;
        this.vl = jSONObject.toString();
        this.oq = 0;
    }

    @Override // com.bytedance.embedapplog.ya
    protected String g() {
        return this.vl;
    }

    @Override // com.bytedance.embedapplog.ya
    protected List<String> j() {
        List<String> listJ = super.j();
        ArrayList arrayList = new ArrayList(listJ.size());
        arrayList.addAll(listJ);
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.embedapplog.ya
    @NonNull
    String r() {
        return "event_misc";
    }

    @Override // com.bytedance.embedapplog.ya
    protected String tl() {
        return "param:" + this.vl + " logType:" + this.jy;
    }

    @Override // com.bytedance.embedapplog.ya
    protected JSONObject xt() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.xt);
        jSONObject.put("tea_event_index", this.cw);
        jSONObject.put("session_id", this.r);
        long j = this.up;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.m) ? JSONObject.NULL : this.m);
        if (!TextUtils.isEmpty(this.ae)) {
            jSONObject.put("ssid", this.ae);
        }
        jSONObject.put("log_type", this.jy);
        try {
            JSONObject jSONObject2 = new JSONObject(this.vl);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    uc.xt("misc事件存在重复的key", null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e) {
            uc.cw("解析 event misc 失败", e);
        }
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    public int j(@NonNull Cursor cursor) {
        int iJ = super.j(cursor);
        int i = iJ + 1;
        this.vl = cursor.getString(iJ);
        int i2 = i + 1;
        this.jy = cursor.getString(i);
        return i2;
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull ContentValues contentValues) {
        super.j(contentValues);
        contentValues.put("params", this.vl);
        contentValues.put("log_type", this.jy);
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull JSONObject jSONObject) throws JSONException {
        super.j(jSONObject);
        jSONObject.put("params", this.vl);
        jSONObject.put("log_type", this.jy);
    }

    @Override // com.bytedance.embedapplog.ya
    protected ya xt(@NonNull JSONObject jSONObject) {
        super.xt(jSONObject);
        this.vl = jSONObject.optString("params", null);
        this.jy = jSONObject.optString("log_type", null);
        return this;
    }
}
