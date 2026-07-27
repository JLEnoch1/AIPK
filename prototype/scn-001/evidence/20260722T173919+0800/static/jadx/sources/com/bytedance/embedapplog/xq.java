package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xq extends ya {
    public long av;
    public String az;
    long i;
    public String jy;
    public String vl;
    public String ws;

    xq() {
    }

    @Override // com.bytedance.embedapplog.ya
    protected String g() {
        return this.az;
    }

    @Override // com.bytedance.embedapplog.ya
    protected List<String> j() {
        List<String> listJ = super.j();
        ArrayList arrayList = new ArrayList(listJ.size());
        arrayList.addAll(listJ);
        arrayList.addAll(Arrays.asList("category", "varchar", RemoteMessageConst.Notification.TAG, "varchar", "value", "integer", "ext_value", "integer", "params", "varchar", "label", "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.embedapplog.ya
    @NonNull
    String r() {
        return NotificationCompat.CATEGORY_EVENT;
    }

    @Override // com.bytedance.embedapplog.ya
    protected String tl() {
        return this.jy + ", " + this.ws;
    }

    @Override // com.bytedance.embedapplog.ya
    protected ya xt(@NonNull JSONObject jSONObject) {
        super.xt(jSONObject);
        this.cw = jSONObject.optLong("tea_event_index", 0L);
        this.vl = jSONObject.optString("category", null);
        this.jy = jSONObject.optString(RemoteMessageConst.Notification.TAG, null);
        this.av = jSONObject.optLong("value", 0L);
        this.i = jSONObject.optLong("ext_value", 0L);
        this.az = jSONObject.optString("params", null);
        this.ws = jSONObject.optString("label", null);
        return this;
    }

    @Override // com.bytedance.embedapplog.ya
    public int j(@NonNull Cursor cursor) {
        int iJ = super.j(cursor);
        int i = iJ + 1;
        this.vl = cursor.getString(iJ);
        int i2 = i + 1;
        this.jy = cursor.getString(i);
        int i3 = i2 + 1;
        this.av = cursor.getLong(i2);
        int i4 = i3 + 1;
        this.i = cursor.getLong(i3);
        int i5 = i4 + 1;
        this.az = cursor.getString(i4);
        int i6 = i5 + 1;
        this.ws = cursor.getString(i5);
        return i6;
    }

    @Override // com.bytedance.embedapplog.ya
    protected JSONObject xt() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(this.az) ? new JSONObject(this.az) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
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
        jSONObject.put("category", this.vl);
        jSONObject.put(RemoteMessageConst.Notification.TAG, this.jy);
        jSONObject.put("value", this.av);
        jSONObject.put("ext_value", this.i);
        jSONObject.put("label", this.ws);
        jSONObject.put("datetime", this.qv);
        if (!TextUtils.isEmpty(this.tl)) {
            jSONObject.put("ab_sdk_version", this.tl);
        }
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull ContentValues contentValues) {
        super.j(contentValues);
        contentValues.put("category", this.vl);
        contentValues.put(RemoteMessageConst.Notification.TAG, this.jy);
        contentValues.put("value", Long.valueOf(this.av));
        contentValues.put("ext_value", Long.valueOf(this.i));
        contentValues.put("params", this.az);
        contentValues.put("label", this.ws);
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull JSONObject jSONObject) throws JSONException {
        super.j(jSONObject);
        jSONObject.put("tea_event_index", this.cw);
        jSONObject.put("category", this.vl);
        jSONObject.put(RemoteMessageConst.Notification.TAG, this.jy);
        jSONObject.put("value", this.av);
        jSONObject.put("ext_value", this.i);
        jSONObject.put("params", this.az);
        jSONObject.put("label", this.ws);
    }
}
