package com.uyumao;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Log;
import defpackage.c25;
import defpackage.fc5;
import defpackage.x35;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18984a = 0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f18986b;

        public a(h hVar, Context context, JSONObject jSONObject) {
            this.f18985a = context;
            this.f18986b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file = new File(this.f18985a.getCacheDir().getPath() + File.separator + "net_change");
            StringBuilder sb = new StringBuilder();
            sb.append(this.f18986b.toString());
            sb.append("\n");
            x35.h(file, sb.toString().getBytes(), true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String strA;
        String str;
        String strL;
        String str2;
        JSONObject jSONObject;
        String str3;
        String str4;
        try {
            if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(intent.getAction()) && x35.g(context, "android.permission.ACCESS_NETWORK_STATE")) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                int i = 1;
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                JSONObject jSONObject2 = null;
                if (networkInfo.isConnected() && networkInfo2.isConnected()) {
                    if (this.f18984a >= 0 && System.currentTimeMillis() - this.f18984a <= 500) {
                        return;
                    }
                    this.f18984a = System.currentTimeMillis();
                    Log.i("NetChangeReceiver", "WIFI已连接,移动数据已连接");
                    if (c25.f2383c) {
                        String[] strArrO = x35.o(context);
                        str4 = strArrO[0];
                        str3 = strArrO[1];
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    strA = x35.a(networkInfo2);
                    str2 = str4;
                    strL = x35.l(context);
                    str = str3;
                    i = 3;
                } else if (!networkInfo.isConnected() && networkInfo2.isConnected()) {
                    Log.i("NetChangeReceiver", "WIFI已断开,移动数据已连接");
                    strA = x35.a(networkInfo2);
                    i = 2;
                    strL = x35.l(context);
                    str = null;
                    str2 = null;
                } else if (!networkInfo.isConnected() || networkInfo2.isConnected()) {
                    Log.i("NetChangeReceiver", "WIFI已断开,移动数据已断开");
                    strA = null;
                    str = null;
                    strL = null;
                    str2 = null;
                    i = 0;
                } else {
                    if (this.f18984a >= 0 && System.currentTimeMillis() - this.f18984a <= 500) {
                        return;
                    }
                    this.f18984a = System.currentTimeMillis();
                    Log.i("NetChangeReceiver", "WIFI已连接,移动数据已断开");
                    if (c25.f2383c) {
                        String[] strArrO2 = x35.o(context);
                        str2 = strArrO2[0];
                        str = strArrO2[1];
                        strA = null;
                        strL = null;
                    } else {
                        strA = null;
                        str = null;
                        strL = null;
                        str2 = null;
                    }
                }
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("type", i);
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                            jSONObject.put("wifi_ssid", str2);
                            jSONObject.put("wifi_bssid", str);
                        }
                        if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strL)) {
                            jSONObject.put("mobile_type", strA);
                            jSONObject.put("mobile_carrier", strL);
                        }
                        jSONObject.put("systemtime", System.currentTimeMillis());
                    } catch (Throwable th) {
                        th = th;
                        jSONObject2 = jSONObject;
                        th.printStackTrace();
                        jSONObject = jSONObject2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (jSONObject != null) {
                    Log.d("NetChangeReceiver", jSONObject.toString());
                    try {
                        fc5.a().b().execute(new a(this, context, jSONObject));
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
