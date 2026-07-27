package com.bytedance.j.xt.j;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.bytedance.j.xt.tl.ws;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static JSONObject j(boolean z) throws JSONException {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thread_number", 1);
        jSONObject.put("mainStackFromTrace", ws.j(stackTrace));
        return jSONObject;
    }

    static String j(Context context, int i) {
        ActivityManager.ProcessErrorStateInfo processErrorStateInfoJ = com.bytedance.j.xt.tl.j.j(context, i);
        if (processErrorStateInfoJ == null || Process.myPid() != processErrorStateInfoJ.pid) {
            return null;
        }
        return xt.j(processErrorStateInfoJ);
    }
}
