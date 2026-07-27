package org.android.agoo.control;

import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.umeng.analytics.pro.bt;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f24928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AgooFactory f24930c;

    a(AgooFactory agooFactory, byte[] bArr, String str) {
        this.f24930c = agooFactory;
        this.f24928a = bArr;
        this.f24929b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String str = new String(this.f24928a, "utf-8");
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length == 1) {
                String string = null;
                String string2 = null;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        string = jSONObject.getString(bt.aA);
                        string2 = jSONObject.getString("p");
                    }
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i("AgooFactory", "saveMsg msgId:" + string + ",message=" + str + ",currentPack=" + string2 + ",reportTimes=" + Config.g(AgooFactory.sContext), new Object[0]);
                }
                if (TextUtils.isEmpty(string2) || !TextUtils.equals(string2, AgooFactory.sContext.getPackageName())) {
                    return;
                }
                if (TextUtils.isEmpty(this.f24929b)) {
                    this.f24930c.messageService.a(string, str, "0");
                } else {
                    this.f24930c.messageService.a(string, str, this.f24929b);
                }
            }
        } catch (Throwable th) {
            ALog.e("AgooFactory", "saveMsg fail:" + th.toString(), new Object[0]);
        }
    }
}
