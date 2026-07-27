package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import anetwork.channel.util.RequestConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ry extends ya {
    public int av;
    public String az;
    public String i;
    public String jy;
    public boolean kt;
    public boolean mi;
    public int vl;
    public String w;
    public boolean ws;

    public ry(boolean z) {
        this.kt = z;
    }

    @Override // com.bytedance.embedapplog.ya
    protected List<String> j() {
        List<String> listJ = super.j();
        ArrayList arrayList = new ArrayList(listJ.size());
        arrayList.addAll(listJ);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", "integer", "last_session", "varchar", "is_first_time", "integer", "page_title", "varchar", "page_key", "varchar", "resume_from_background", "integer"));
        return arrayList;
    }

    @Override // com.bytedance.embedapplog.ya
    @NonNull
    String r() {
        return "launch";
    }

    @Override // com.bytedance.embedapplog.ya
    protected String tl() {
        return this.ws ? "bg" : "fg";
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
        boolean z = this.ws;
        if (z) {
            jSONObject.put("is_background", z);
        }
        jSONObject.put("datetime", this.qv);
        if (!TextUtils.isEmpty(this.tl)) {
            jSONObject.put("ab_sdk_version", this.tl);
        }
        if (!TextUtils.isEmpty(this.az)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.az);
        }
        if (this.av == 1) {
            jSONObject.put("$is_first_time", RequestConstant.TRUE);
        }
        jSONObject.put("$resume_from_background", !this.kt);
        jSONObject.put("is_background", !this.kt);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    public int j(@NonNull Cursor cursor) {
        int iJ = super.j(cursor);
        int i = iJ + 1;
        this.jy = cursor.getString(iJ);
        int i2 = i + 1;
        this.vl = cursor.getInt(i);
        int i3 = i2 + 1;
        this.az = cursor.getString(i2);
        int i4 = i3 + 1;
        this.av = cursor.getInt(i3);
        int i5 = i4 + 1;
        this.i = cursor.getString(i4);
        int i6 = i5 + 1;
        this.w = cursor.getString(i5);
        int i7 = i6 + 1;
        this.mi = cursor.getInt(i6) == 0;
        return i7;
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull ContentValues contentValues) {
        super.j(contentValues);
        contentValues.put("ver_name", this.jy);
        contentValues.put("ver_code", Integer.valueOf(this.vl));
        contentValues.put("last_session", this.az);
        contentValues.put("is_first_time", Integer.valueOf(this.av));
        contentValues.put("page_title", this.i);
        contentValues.put("page_key", this.w);
        contentValues.put("resume_from_background", Integer.valueOf(this.mi ? 1 : 0));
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
