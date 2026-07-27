package com.netease.yunxin.artemis.ArtemisTask;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.MessageQueue;
import androidx.annotation.Keep;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import com.netease.yunxin.artemis.Artemis.a;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Artemis.c;
import com.netease.yunxin.artemis.a.d;
import com.netease.yunxin.artemis.a.f;
import com.netease.yunxin.artemis.a.g;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import defpackage.ln4;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemisPullTask extends b {
    private static final String TAG = "YXArtemisPullTask";
    private static YXArtemisPullTask instance;
    public static final MessageQueue.IdleHandler mIdlePullTask = new MessageQueue.IdleHandler() { // from class: com.netease.yunxin.artemis.ArtemisTask.YXArtemisPullTask.2
        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            if (!(c.a().d != null ? a.a((Runnable) YXArtemisPullTask.getInstance()) : false)) {
                c.a().a(YXArtemisPullTask.getInstance());
            }
            return false;
        }
    };
    private Random random = new Random();
    com.netease.yunxin.artemis.Network.a handlePullTask = new com.netease.yunxin.artemis.Network.a() { // from class: com.netease.yunxin.artemis.ArtemisTask.YXArtemisPullTask.1
        @Override // com.netease.yunxin.artemis.Network.a
        public /* synthetic */ void a(HttpURLConnection httpURLConnection) throws IOException {
            ln4.a(this, httpURLConnection);
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public /* synthetic */ byte[] a(InputStream inputStream, long j) {
            return ln4.b(this, inputStream, j);
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onException(Throwable th) {
            f.a("artemis pull task onException, throwable:" + th.getMessage());
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onFailure(int i, Map<String, List<String>> map, byte[] bArr) {
            f.a("artemis pull task onFailure, statusCode:".concat(String.valueOf(i)));
            try {
                Thread.sleep(TTAdConstant.AD_MAX_EVENT_TIME);
            } catch (InterruptedException unused) {
            }
            c.a().a(YXArtemisPullTask.mIdlePullTask);
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onFinish() {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onProgressChanged(long j, long j2) {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onStart(HttpURLConnection httpURLConnection) {
        }

        @Override // com.netease.yunxin.artemis.Network.a
        public void onSuccess(int i, URL url, Map<String, List<String>> map, byte[] bArr) {
            f.a("artemis pull task onSuccess");
            c cVarA = c.a();
            try {
                String strA = d.a("4r7yr457rfn57fntyfh8756ty675t43yfh64", new JSONObject(new String(bArr)).optString("data"));
                if (strA == null || strA.isEmpty()) {
                    c.b();
                } else {
                    JSONObject jSONObject = new JSONObject(strA);
                    String strOptString = jSONObject.optString("client_ipv4");
                    String strOptString2 = jSONObject.optString("client_ipv6");
                    String strOptString3 = jSONObject.optString("requestId");
                    long jMax = Math.max(System.currentTimeMillis() + 1800000, Math.min(System.currentTimeMillis() + 2592000000L, Long.parseLong(jSONObject.optString("next_fetch_time"))));
                    g.a().a(String.valueOf(jMax));
                    YXArtemisPullTask.getInstance().setNextFetchTime(new Date(jMax));
                    JSONArray jSONArray = jSONObject.getJSONArray("task");
                    int i2 = 0;
                    while (i2 < jSONArray.length()) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        String strOptString4 = jSONObject2.optString("id");
                        int i3 = jSONObject2.getInt("task_type");
                        JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("params"));
                        String strOptString5 = jSONObject2.optString("task_start");
                        String strOptString6 = jSONObject2.optString("task_end");
                        int i4 = jSONObject2.getInt("timeout");
                        String strOptString7 = jSONObject2.optString("report_addr");
                        Date date = new Date();
                        JSONArray jSONArray2 = jSONArray;
                        int i5 = i2;
                        String str = new SimpleDateFormat("yyyy-MM-dd").format(date);
                        String strConcat = str.concat(" ").concat(strOptString5);
                        String strConcat2 = str.concat(" ").concat(strOptString6);
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                        Date date2 = simpleDateFormat.parse(strConcat);
                        Date date3 = simpleDateFormat.parse(strConcat2);
                        if (date3 != null && date2 != null && (date.compareTo(date2) < 0 || date3.compareTo(date) < 0)) {
                            cVarA.f17578a.size();
                            cVarA.a(YXArtemisPullTask.mIdlePullTask);
                            break;
                        }
                        Class<?> cls = Class.forName(c.f17577b.get(Integer.valueOf(i3)));
                        Class<?> cls2 = Integer.TYPE;
                        cVarA.f17578a.add((b) cls.getConstructor(String.class, String.class, String.class, cls2, JSONObject.class, String.class, String.class, cls2, String.class, Context.class, String.class, YXArtemisRunTaskCallback.class).newInstance(strOptString, strOptString2, strOptString4, Integer.valueOf(i3), jSONObject3, strConcat, strConcat2, Integer.valueOf(i4), strOptString7, cVarA.f17579c, strOptString3, null));
                        i2 = i5 + 1;
                        jSONArray = jSONArray2;
                    }
                    cVarA.f17578a.size();
                    cVarA.a(cVarA.f);
                }
            } catch (Throwable unused) {
                c.b();
            }
            c.a().a(YXArtemisPullTask.mIdlePullTask);
        }
    };

    private YXArtemisPullTask() {
        g gVarA = g.a();
        new HashMap();
        String string = gVarA.f17599a.getSharedPreferences("probe_rec", 0).getString("next_fetch_time", "null");
        if (com.netease.yunxin.artemis.a.c.g) {
            setDate(new Date());
        } else if (string.equals("null")) {
            setDate(new Date());
        } else {
            setDate(new Date(Long.parseLong(string)));
        }
    }

    public static YXArtemisPullTask getInstance() {
        if (instance == null) {
            instance = new YXArtemisPullTask();
        }
        return instance;
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void aggregateResult() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void finishTask() {
    }

    public void setNextFetchTime(Date date) {
        instance.setDate(date);
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void taskRun() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.netease.yunxin.artemis.Network.b.a().f17585a.getSystemService("connectivity");
        if (!(connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED)) {
            try {
                Thread.sleep(20000L);
                c.a().a(mIdlePullTask);
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        getDelay();
        com.netease.yunxin.artemis.Network.c cVar = new com.netease.yunxin.artemis.Network.c();
        String str = com.netease.yunxin.artemis.a.c.f17594a;
        if (str == null) {
            str = "";
        }
        cVar.a("app_key", str);
        String str2 = com.netease.yunxin.artemis.a.c.e;
        if (str2 == null) {
            str2 = "";
        }
        cVar.a("device_id", str2);
        cVar.a("eid", com.netease.yunxin.artemis.a.c.f);
        String str3 = com.netease.yunxin.artemis.a.c.f17595b;
        if (str3 == null) {
            str3 = "";
        }
        cVar.a(bt.T, str3);
        cVar.a(bt.y, AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK_INT);
        cVar.a(DispatchConstants.PLATFORM, AnalyticsConstants.SDK_TYPE);
        String str4 = com.netease.yunxin.artemis.a.c.d;
        if (str4 == null) {
            str4 = "";
        }
        cVar.a("sdk_type", str4);
        String str5 = com.netease.yunxin.artemis.a.c.f17596c;
        cVar.a(HiAnalyticsConstant.BI_KEY_SDK_VER, str5 != null ? str5 : "");
        HashMap<String, String> map = new HashMap<>();
        String strValueOf = String.valueOf(this.random.nextInt(1000));
        String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
        String strA = com.netease.yunxin.artemis.a.b.a("2ebae1de6a438", strValueOf, strValueOf2);
        map.put("AuthKey", "b167f75a566c403d8e9ac33d311a6b7c");
        map.put("Nonce", strValueOf);
        map.put("CurTime", strValueOf2);
        map.put("CheckSum", strA);
        com.netease.yunxin.artemis.Network.b.a().a("https://change-api.netease.im/change-api/sdk/task/action/batch", cVar, this.handlePullTask, map);
    }
}
