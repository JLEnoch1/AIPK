package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class kc extends ya {
    public String av;
    public String az;
    public String i;
    public String jy;
    public String kt;
    public int mi;
    public long vl;
    public String w;
    public String ws;

    private JSONObject vl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_key", this.ws);
        jSONObject.put("refer_page_key", this.jy);
        jSONObject.put("is_back", this.mi);
        jSONObject.put("duration", this.vl);
        jSONObject.put("page_title", this.az);
        jSONObject.put("refer_page_title", this.av);
        jSONObject.put("page_path", this.i);
        jSONObject.put("referrer_page_path", this.w);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    protected List<String> j() {
        List<String> listJ = super.j();
        ArrayList arrayList = new ArrayList(listJ.size());
        arrayList.addAll(listJ);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer", "last_session", "varchar", "page_title", "varchar", "refer_page_title", "varchar", "page_path", "varchar", "referrer_page_path", "varchar"));
        return arrayList;
    }

    public boolean oq() {
        return this.vl == -1;
    }

    public boolean qv() {
        return this.ws.contains(Constants.COLON_SEPARATOR);
    }

    @Override // com.bytedance.embedapplog.ya
    @NonNull
    String r() {
        return "page";
    }

    @Override // com.bytedance.embedapplog.ya
    protected String tl() {
        return this.ws + ", " + this.vl;
    }

    @Override // com.bytedance.embedapplog.ya
    protected ya xt(@NonNull JSONObject jSONObject) {
        super.xt(jSONObject);
        this.ws = jSONObject.optString("page_key", null);
        this.jy = jSONObject.optString("refer_page_key", null);
        this.vl = jSONObject.optLong("duration", 0L);
        this.mi = jSONObject.optInt("is_back", 0);
        this.az = jSONObject.optString("page_title", null);
        this.av = jSONObject.optString("refer_page_title", null);
        this.i = jSONObject.optString("page_path", null);
        this.w = jSONObject.optString("referrer_page_path", null);
        return this;
    }

    @Override // com.bytedance.embedapplog.ya
    public int j(@NonNull Cursor cursor) {
        int iJ = super.j(cursor);
        int i = iJ + 1;
        this.ws = cursor.getString(iJ);
        int i2 = i + 1;
        this.jy = cursor.getString(i);
        int i3 = i2 + 1;
        this.vl = cursor.getLong(i2);
        int i4 = i3 + 1;
        this.mi = cursor.getInt(i3);
        int i5 = i4 + 1;
        this.kt = cursor.getString(i4);
        int i6 = i5 + 1;
        this.az = cursor.getString(i5);
        int i7 = i6 + 1;
        this.av = cursor.getString(i6);
        int i8 = i7 + 1;
        this.i = cursor.getString(i7);
        int i9 = i8 + 1;
        this.w = cursor.getString(i8);
        return i9;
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
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "bav2b_page");
        jSONObject.put("is_bav", 1);
        jSONObject.put("params", vl());
        jSONObject.put("datetime", this.qv);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull ContentValues contentValues) {
        super.j(contentValues);
        contentValues.put("page_key", this.ws);
        contentValues.put("refer_page_key", this.jy);
        contentValues.put("duration", Long.valueOf(this.vl));
        contentValues.put("is_back", Integer.valueOf(this.mi));
        contentValues.put("last_session", this.kt);
        contentValues.put("page_title", this.az);
        contentValues.put("refer_page_title", this.av);
        contentValues.put("page_path", this.i);
        contentValues.put("referrer_page_path", this.w);
    }

    @Override // com.bytedance.embedapplog.ya
    protected void j(@NonNull JSONObject jSONObject) throws JSONException {
        super.j(jSONObject);
        jSONObject.put("page_key", this.ws);
        jSONObject.put("refer_page_key", this.jy);
        jSONObject.put("duration", this.vl);
        jSONObject.put("is_back", this.mi);
        jSONObject.put("page_title", this.az);
        jSONObject.put("refer_page_title", this.av);
        jSONObject.put("page_path", this.i);
        jSONObject.put("referrer_page_path", this.w);
    }
}
