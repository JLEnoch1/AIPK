package com.netease.yunxin.artemis.ArtemisTask;

import android.content.Context;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Artemis.d;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemisDig extends b {
    private String hostname;
    private Context mContext;
    private String mResult;

    public YXArtemisDig(String str, String str2, String str3, int i, JSONObject jSONObject, String str4, String str5, int i2, String str6, Context context, String str7, YXArtemisRunTaskCallback yXArtemisRunTaskCallback) {
        super(str, str2, str3, i, jSONObject, str4, str5, i2, str6, str7, yXArtemisRunTaskCallback);
        this.hostname = "";
        this.mContext = context;
        try {
            this.hostname = jSONObject.getString("hostname");
        } catch (Throwable unused) {
        }
    }

    public static boolean initialize(Context context) {
        initialize_native(context);
        return true;
    }

    private static native int initialize_native(Context context);

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void aggregateResult() {
        if (this.mResult != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("hostname", this.hostname);
            } catch (Throwable unused) {
            }
            if (this.mResult.equals("task_failed")) {
                d.a().a(this, this.mResult, jSONObject.toString(), this.mReportAddr);
                return;
            }
            String strReplace = this.mResult.replace("\n", "");
            this.mResult = strReplace;
            for (String str : strReplace.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                try {
                    if (strArrSplit[0].equals("name")) {
                        jSONObject.put("name", strArrSplit.length > 1 ? strArrSplit[1] : "");
                    } else if (strArrSplit[0].equals(RemoteMessageConst.TTL)) {
                        jSONObject.put(RemoteMessageConst.TTL, Integer.parseInt(strArrSplit.length > 1 ? strArrSplit[1] : "0"));
                    } else if (strArrSplit[0].equals("type")) {
                        jSONObject.put("type", strArrSplit.length > 1 ? strArrSplit[1] : "");
                    } else if (strArrSplit[0].equals("rr_data")) {
                        jSONObject.put("rr_data", strArrSplit.length > 1 ? strArrSplit[1] : "");
                    }
                } catch (Throwable unused2) {
                }
            }
            d.a().a(this, this.mResult, jSONObject.toString(), this.mReportAddr);
        }
    }

    public native String dig(String str);

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void finishTask() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void taskRun() {
        initialize(this.mContext);
        this.mResult = dig(this.hostname);
    }
}
