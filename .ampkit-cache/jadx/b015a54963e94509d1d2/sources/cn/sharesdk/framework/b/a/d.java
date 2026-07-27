package cn.sharesdk.framework.b.a;

import android.content.ContentValues;
import android.database.Cursor;
import cn.sharesdk.framework.utils.SSDKLog;
import com.umeng.analytics.pro.bx;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static synchronized long a(String str, long j) {
        if (str != null) {
            if (str.trim() != "") {
                b bVarA = b.a();
                ContentValues contentValues = new ContentValues();
                contentValues.put("post_time", Long.valueOf(j));
                contentValues.put("message_data", str);
                return bVarA.a("message", contentValues);
            }
        }
        return -1L;
    }

    public static synchronized long a(ArrayList<String> arrayList) {
        if (arrayList == null) {
            return 0L;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("'");
            sb.append(arrayList.get(i));
            sb.append("'");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String strSubstring = sb.toString().substring(0, sb.length() - 1);
        int iA = b.a().a("message", "_id in ( " + strSubstring + " )", null);
        SSDKLog.b().i("delete COUNT == %s", Integer.valueOf(iA));
        return iA;
    }

    private static synchronized ArrayList<c> a(String str, String[] strArr) {
        ArrayList<c> arrayList;
        arrayList = new ArrayList<>();
        c cVar = new c();
        StringBuilder sb = new StringBuilder();
        Cursor cursorA = b.a().a("message", new String[]{bx.d, "post_time", "message_data"}, str, strArr, null);
        while (cursorA != null && cursorA.moveToNext()) {
            cVar.f2691b.add(cursorA.getString(0));
            if (cVar.f2691b.size() == 100) {
                sb.append(cursorA.getString(2));
                cVar.f2690a = sb.toString();
                arrayList.add(cVar);
                cVar = new c();
                sb = new StringBuilder();
            } else {
                sb.append(cursorA.getString(2) + "\n");
            }
        }
        cursorA.close();
        if (cVar.f2691b.size() != 0) {
            cVar.f2690a = sb.toString().substring(0, sb.length() - 1);
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public static synchronized ArrayList<c> a() {
        if (b.a().a("message") > 0) {
            return a((String) null, (String[]) null);
        }
        return new ArrayList<>();
    }
}
