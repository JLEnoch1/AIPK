package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.umeng.analytics.pro.bx;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ya implements Cloneable {
    private static final SimpleDateFormat vl = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public String ae;
    public long cw;
    public int g;
    long j;
    public String m;
    public int oq;
    String qv;
    public String r;
    public String tl;
    public long up;
    public long xt;

    public ya() {
        j(0L);
    }

    public static String xt(long j) {
        return vl.format(new Date(j));
    }

    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public ya clone() {
        try {
            return (ya) super.clone();
        } catch (CloneNotSupportedException e) {
            uc.xt(e);
            return null;
        }
    }

    final String cw() {
        List<String> listJ = j();
        if (listJ == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(r());
        sb.append("(");
        for (int i = 0; i < listJ.size(); i += 2) {
            sb.append(listJ.get(i));
            sb.append(" ");
            sb.append(listJ.get(i + 1));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    protected String g() {
        return null;
    }

    public void j(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.xt = j;
    }

    @NonNull
    public final JSONObject m() {
        try {
            this.qv = xt(this.xt);
            return xt();
        } catch (JSONException e) {
            uc.xt(e);
            return null;
        }
    }

    @NonNull
    abstract String r();

    protected String tl() {
        return "sid:" + this.r;
    }

    @NonNull
    public String toString() {
        String strR = r();
        if (!getClass().getSimpleName().equalsIgnoreCase(strR)) {
            strR = strR + ", " + getClass().getSimpleName();
        }
        String strSubstring = this.r;
        String str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            str = strSubstring;
        }
        return "{" + strR + ", " + tl() + ", " + str + ", " + this.xt + "}";
    }

    @NonNull
    public final JSONObject up() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", r());
            j(jSONObject);
        } catch (JSONException e) {
            uc.xt(e);
        }
        return jSONObject;
    }

    protected abstract JSONObject xt();

    protected ya xt(@NonNull JSONObject jSONObject) {
        this.xt = jSONObject.optLong("local_time_ms", 0L);
        this.j = 0L;
        this.cw = 0L;
        this.g = 0;
        this.up = 0L;
        this.r = null;
        this.m = null;
        this.ae = null;
        this.tl = null;
        return this;
    }

    protected List<String> j() {
        return Arrays.asList(bx.d, "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", "user_id", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar", "event_type", "integer");
    }

    public int j(@NonNull Cursor cursor) {
        this.j = cursor.getLong(0);
        this.xt = cursor.getLong(1);
        this.cw = cursor.getLong(2);
        this.g = cursor.getInt(3);
        this.up = cursor.getLong(4);
        this.r = cursor.getString(5);
        this.m = cursor.getString(6);
        this.ae = cursor.getString(7);
        this.tl = cursor.getString(8);
        this.oq = cursor.getInt(9);
        return 10;
    }

    final ContentValues xt(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        j(contentValues);
        return contentValues;
    }

    protected void j(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.xt));
        contentValues.put("tea_event_index", Long.valueOf(this.cw));
        contentValues.put("nt", Integer.valueOf(this.g));
        contentValues.put("user_id", Long.valueOf(this.up));
        contentValues.put("session_id", this.r);
        contentValues.put("user_unique_id", this.m);
        contentValues.put("ssid", this.ae);
        contentValues.put("ab_sdk_version", this.tl);
        contentValues.put("event_type", Integer.valueOf(this.oq));
    }

    protected void j(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.xt);
    }

    public static ya j(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return sm.xt.get(jSONObject.optString("k_cls", "")).clone().xt(jSONObject);
        } catch (Throwable th) {
            uc.xt(th);
            return null;
        }
    }
}
