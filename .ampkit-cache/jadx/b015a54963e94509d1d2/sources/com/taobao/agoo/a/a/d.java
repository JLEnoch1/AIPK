package com.taobao.agoo.a.a;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;

/* JADX INFO: loaded from: classes5.dex */
public class d extends b {
    public static final String JSON_CMD_DISABLEPUSH = "disablePush";
    public static final String JSON_CMD_ENABLEPUSH = "enablePush";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18090c;

    public byte[] a() {
        try {
            JsonUtility.JsonObjectBuilder jsonObjectBuilder = new JsonUtility.JsonObjectBuilder();
            jsonObjectBuilder.put(b.JSON_CMD, this.e).put(Constants.KEY_APP_KEY, this.f18088a);
            if (TextUtils.isEmpty(this.f18089b)) {
                jsonObjectBuilder.put("utdid", this.f18090c);
            } else {
                jsonObjectBuilder.put("deviceId", this.f18089b);
            }
            String string = jsonObjectBuilder.build().toString();
            ALog.i("SwitchDO", "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th) {
            ALog.e("SwitchDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] a(String str, String str2, String str3, boolean z) {
        d dVar = new d();
        dVar.f18088a = str;
        dVar.f18089b = str2;
        dVar.f18090c = str3;
        if (z) {
            dVar.e = JSON_CMD_ENABLEPUSH;
        } else {
            dVar.e = JSON_CMD_DISABLEPUSH;
        }
        return dVar.a();
    }
}
