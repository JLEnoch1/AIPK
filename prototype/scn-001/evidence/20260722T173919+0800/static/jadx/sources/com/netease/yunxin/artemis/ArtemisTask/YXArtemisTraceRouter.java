package com.netease.yunxin.artemis.ArtemisTask;

import android.content.Context;
import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Artemis.d;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemisTraceRouter extends b {
    private int datalen;
    private String hostname;
    private String mResult;
    private int maxttl;
    private int nFlag;
    private int nprobes;
    private int port;
    private String route;
    private int tos;
    private int waittime;

    public YXArtemisTraceRouter(String str, String str2, String str3, int i, JSONObject jSONObject, String str4, String str5, int i2, String str6, Context context, String str7, YXArtemisRunTaskCallback yXArtemisRunTaskCallback) {
        super(str, str2, str3, i, jSONObject, str4, str5, i2, str6, str7, yXArtemisRunTaskCallback);
        try {
            this.hostname = jSONObject.getString("hostname");
            this.maxttl = jSONObject.getInt("max_ttl");
            this.nFlag = jSONObject.getInt("nflag");
            this.port = jSONObject.getInt("port");
            this.nprobes = jSONObject.getInt("nprobes");
            this.route = jSONObject.getString("route");
            this.tos = jSONObject.getInt("tos");
            this.waittime = jSONObject.getInt("waittime");
            this.datalen = jSONObject.getInt("datalen");
        } catch (Throwable unused) {
        }
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void aggregateResult() {
        if (this.mResult != null) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(new JSONObject().put("hostname", this.hostname));
                jSONArray.put(new JSONObject().put("port", this.port));
            } catch (Throwable unused) {
            }
            if (this.mResult.equals("task_failed")) {
                d.a().a(this, this.mResult, jSONArray.toString(), this.mReportAddr);
                return;
            }
            String[] strArrSplit = this.mResult.split(RemoteMessageConst.TTL);
            int length = strArrSplit.length;
            char c2 = 0;
            int i = 0;
            while (i < length) {
                String str = strArrSplit[i];
                if (!str.equals("")) {
                    JSONObject jSONObject = new JSONObject();
                    String[] strArrSplit2 = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    int length2 = strArrSplit2.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        String[] strArrSplit3 = strArrSplit2[i2].split(Constants.COLON_SEPARATOR);
                        try {
                            if (strArrSplit3[c2].equals("")) {
                                jSONObject.put(RemoteMessageConst.TTL, Integer.parseInt(strArrSplit3.length > 1 ? strArrSplit3[1] : "0"));
                            } else if (strArrSplit3[0].equals("addr")) {
                                jSONObject.put("addr", strArrSplit3.length > 1 ? strArrSplit3[1] : "");
                            } else if (strArrSplit3[0].equals("time")) {
                                jSONObject.put("time", Double.parseDouble(strArrSplit3.length > 1 ? strArrSplit3[1] : "0"));
                            }
                        } catch (Throwable unused2) {
                        }
                        i2++;
                        c2 = 0;
                    }
                    jSONArray.put(jSONObject.toString());
                }
                i++;
                c2 = 0;
            }
            d.a().a(this, this.mResult, jSONArray.toString(), this.mReportAddr);
        }
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void finishTask() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void taskRun() {
        this.mResult = traceroute(this.hostname, this.maxttl, this.nFlag, this.port, this.nprobes, this.route, this.tos, this.waittime, this.datalen);
    }

    public native String traceroute(String str, int i, int i2, int i3, int i4, String str2, int i5, int i6, int i7);
}
