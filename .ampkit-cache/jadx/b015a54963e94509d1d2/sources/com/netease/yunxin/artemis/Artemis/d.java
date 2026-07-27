package com.netease.yunxin.artemis.Artemis;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import defpackage.ln4;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f17581a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d f17582c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.netease.yunxin.artemis.Network.a f17583b = new com.netease.yunxin.artemis.Network.a() { // from class: com.netease.yunxin.artemis.Artemis.d.1
        @Override // com.netease.yunxin.artemis.Network.a
        public /* synthetic */ void a(HttpURLConnection httpURLConnection) throws IOException {
            ln4.a(this, httpURLConnection);
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public /* synthetic */ byte[] a(InputStream inputStream, long j) {
            return ln4.b(this, inputStream, j);
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onException(Throwable th) {
            th.toString();
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onFailure(int i, Map<String, List<String>> map, byte[] bArr) {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onFinish() {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onProgressChanged(long j, long j2) {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onStart(HttpURLConnection httpURLConnection) {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public final void onSuccess(int i, URL url, Map<String, List<String>> map, byte[] bArr) {
            d.f17581a = url.toString();
            new String(bArr);
        }
    };

    private d() {
    }

    public static d a() {
        if (f17582c == null) {
            f17582c = new d();
        }
        return f17582c;
    }

    public final void a(b bVar, String str, String str2, String str3) {
        String strConcat;
        com.netease.yunxin.artemis.Network.c cVar = new com.netease.yunxin.artemis.Network.c();
        cVar.a("task_id", bVar.getId());
        cVar.a("task_type", String.valueOf(bVar.getTaskType()));
        cVar.a("app_key", com.netease.yunxin.artemis.a.c.f17594a);
        cVar.a("eid", com.netease.yunxin.artemis.a.c.f);
        cVar.a("device_id", com.netease.yunxin.artemis.a.c.e);
        cVar.a(HiAnalyticsConstant.BI_KEY_SDK_VER, com.netease.yunxin.artemis.a.c.f17596c);
        cVar.a("sdk_type", com.netease.yunxin.artemis.a.c.d);
        cVar.a(bt.y, "Android " + Build.VERSION.SDK_INT);
        cVar.a(DispatchConstants.PLATFORM, AnalyticsConstants.SDK_TYPE);
        cVar.a(bt.T, com.netease.yunxin.artemis.a.c.f17595b);
        cVar.a("client_ipv4", bVar.getClient_ipv4());
        cVar.a("client_ipv6", bVar.getClient_ipv6());
        cVar.a("requestId", bVar.getRequestId() == null ? "" : bVar.getRequestId());
        if (str == null) {
            str = "";
        }
        cVar.a("raw_data", str);
        if (str2 == null) {
            str2 = "";
        }
        cVar.a("summary_data", str2);
        cVar.a("report_time", String.valueOf(System.currentTimeMillis()));
        try {
            if (bVar.mCallback != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("task_id", cVar.a("task_id"));
                jSONObject.put("task_type", cVar.a("task_type"));
                jSONObject.put("raw_data", cVar.a("raw_data"));
                jSONObject.put("summary_data", cVar.a("summary_data"));
                bVar.mCallback.onCompleted(jSONObject.toString());
            }
        } catch (Throwable unused) {
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("sdktype", "detect");
        map.put("ver", com.netease.yunxin.artemis.a.c.f17596c);
        map.put("appkey", com.netease.yunxin.artemis.a.c.f17594a);
        if (!TextUtils.isEmpty(f17581a) && TextUtils.isEmpty(str3)) {
            strConcat = f17581a;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = new String(com.netease.yunxin.artemis.a.a.a("ZGV0ZWN0LXN0YXRpc3RpYy5saXZlLjEyNi5uZXQ="));
            }
            strConcat = !str3.startsWith("http") ? "https://".concat(str3).concat("/statics/report/detect/log") : str3;
        }
        com.netease.yunxin.artemis.Network.b.a().b(strConcat, cVar, this.f17583b, map);
    }
}
