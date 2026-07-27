package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class bz4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile bz4 f2334b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SQLiteDatabase f2335a;

    private bz4() {
        try {
            this.f2335a = new zk5(ij5.getContext()).getWritableDatabase();
        } catch (Throwable th) {
            cz4.a().j(th, "ClickEventHelper");
        }
    }

    private void a(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f2335a;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("req_id");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.f2335a.delete("click_event", "time < ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString});
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static bz4 c() {
        if (f2334b == null) {
            synchronized (bz4.class) {
                if (f2334b == null) {
                    f2334b = new bz4();
                }
            }
        }
        return f2334b;
    }

    public boolean b() {
        return j.cw().j("click_event_switch", 0) == 2;
    }

    public void d(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f2335a;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("req_id");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediationConstant.EXTRA_ADID, Long.valueOf(j));
            contentValues.put("req_id", strOptString);
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            this.f2335a.insert("click_event", null, contentValues);
        } catch (Exception e) {
            vl.j(e);
        }
        a(j, str);
    }

    public boolean e() {
        return j.cw().j("click_event_switch", 0) == 1;
    }

    public boolean f(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f2335a;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                String strOptString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                cursorQuery = this.f2335a.query("click_event", zk5.f28732a, "time > ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString}, null, null, null, null);
                boolean z = cursorQuery.getCount() > 0;
                cursorQuery.close();
                return z;
            } catch (Exception e) {
                vl.j(e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
