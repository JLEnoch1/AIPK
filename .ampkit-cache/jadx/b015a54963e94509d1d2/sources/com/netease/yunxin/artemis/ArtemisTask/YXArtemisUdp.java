package com.netease.yunxin.artemis.ArtemisTask;

import android.content.Context;
import androidx.annotation.Keep;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Artemis.d;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemisUdp extends b {
    private int mCount;
    private String mHostname;
    private String mPort;
    private String mResult;

    public YXArtemisUdp(String str, String str2, String str3, int i, JSONObject jSONObject, String str4, String str5, int i2, String str6, Context context, String str7, YXArtemisRunTaskCallback yXArtemisRunTaskCallback) {
        super(str, str2, str3, i, jSONObject, str4, str5, i2, str6, str7, yXArtemisRunTaskCallback);
        try {
            this.mHostname = jSONObject.getString("hostname");
            int i3 = jSONObject.getInt("count");
            this.mCount = i3;
            int iMin = Math.min(i3, 10);
            this.mCount = iMin;
            this.mCount = Math.max(iMin, 3);
            this.mPort = jSONObject.getString("port");
        } catch (Throwable unused) {
        }
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void aggregateResult() {
        if (this.mResult != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("hostname", this.mHostname);
                jSONObject.put("port", this.mPort);
            } catch (Throwable unused) {
            }
            if (this.mResult.equals("task_failed")) {
                d.a().a(this, this.mResult, jSONObject.toString(), this.mReportAddr);
                return;
            }
            for (String str : this.mResult.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                try {
                    if (strArrSplit[0].equals("total_send")) {
                        jSONObject.put("total_send", Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("total_recv")) {
                        jSONObject.put("total_recv", Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("packet_loss")) {
                        jSONObject.put("packet_loss", Double.parseDouble(strArrSplit[1]));
                    } else if (strArrSplit[0].equals(HiAnalyticsConstant.BI_KEY_COST_TIME)) {
                        jSONObject.put(HiAnalyticsConstant.BI_KEY_COST_TIME, Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("rtt_min")) {
                        jSONObject.put("rtt_min", Double.parseDouble(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("rtt_avg")) {
                        jSONObject.put("rtt_avg", Double.parseDouble(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("rtt_max")) {
                        jSONObject.put("rtt_max", Double.parseDouble(strArrSplit[1]));
                    }
                } catch (Throwable unused2) {
                }
            }
            d.a().a(this, null, jSONObject.toString(), this.mReportAddr);
        }
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void finishTask() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void taskRun() {
        this.mResult = udpPing(this.mHostname, Integer.parseInt(this.mPort), this.mCount);
    }

    public native String udpPing(String str, int i, int i2);
}
