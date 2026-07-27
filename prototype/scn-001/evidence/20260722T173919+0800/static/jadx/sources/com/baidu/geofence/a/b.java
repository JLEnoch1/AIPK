package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFenceClient;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends g implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3794c;
    private GeoFenceListener e;
    private a f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3792a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/";
    private boolean d = false;

    public interface a {
        void a(int i);
    }

    public b(String str, Context context) {
        this.f3794c = str;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        ExecutorService executorServiceC = w.a().c();
        if (executorServiceC != null) {
            a(executorServiceC);
        } else {
            c(false);
        }
    }

    public void a(GeoFenceListener geoFenceListener) {
        this.e = geoFenceListener;
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    @Override // com.baidu.location.h.g
    public void a(boolean z) {
        if (z && TextUtils.isEmpty(this.dA)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.e != null) {
                        b.this.e.onGeoFenceCreateFinished(null, 10, null);
                    }
                }
            });
            return;
        }
        if (!z) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.e != null) {
                        b.this.e.onGeoFenceCreateFinished(null, 9, null);
                    }
                }
            });
            return;
        }
        if (z && this.dA != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.dA);
                if (jSONObject.has("status")) {
                    final int iOptInt = jSONObject.optInt("status");
                    GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.b.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (b.this.f != null) {
                                b.this.f.a(iOptInt);
                            }
                        }
                    });
                }
            } catch (JSONException unused) {
                GeoFenceListener geoFenceListener = this.e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished(null, 10, null);
                }
            }
        }
        this.d = false;
    }

    @Override // com.baidu.location.h.g
    public void b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        try {
            stringBuffer.append("address=");
            stringBuffer.append(URLEncoder.encode(this.f3794c, "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f3793b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode(BodyData.TYPE_JSON, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("address", this.f3794c);
        map.put("token", this.f3793b);
        map.put("output", BodyData.TYPE_JSON);
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.dy = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/geocoding/v3/?" + stringBuffer.toString();
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i, String str) {
        GeoFenceListener geoFenceListener;
        if (i != 0 && (geoFenceListener = this.e) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, null);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f3793b = jSONObject.optString("token");
                    if (i.b() || TextUtils.isEmpty(this.f3793b)) {
                        return;
                    }
                    a();
                }
            } catch (Exception unused) {
            }
        }
    }
}
