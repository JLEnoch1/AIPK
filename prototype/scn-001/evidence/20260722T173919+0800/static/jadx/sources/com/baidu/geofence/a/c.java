package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceListener;
import com.baidu.geofence.PoiItem;
import com.baidu.geofence.model.DPoint;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.platform.comapi.map.MapController;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends g implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3801c;
    private String d;
    private boolean e;
    private DPoint f;
    private float g;
    private int h;
    private String i;
    private GeoFenceListener k;
    private String l;
    private ArrayList<GeoFence> m;
    private Context n;
    private a o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3799a = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search";
    private boolean j = false;

    public interface a {
        void a(int i, ArrayList<PoiItem> arrayList);
    }

    public c(Context context, boolean z, GeoFenceListener geoFenceListener, ArrayList<GeoFence> arrayList) {
        this.dB = new HashMap();
        this.e = z;
        this.m = arrayList;
        this.k = geoFenceListener;
        this.n = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
    }

    private void a() {
        if (this.j) {
            return;
        }
        this.j = true;
        ExecutorService executorServiceC = w.a().c();
        if (executorServiceC != null) {
            a(executorServiceC);
        } else {
            c(true);
        }
    }

    public void a(float f) {
        this.g = f;
    }

    public void a(int i) {
        this.h = i;
    }

    public void a(a aVar) {
        this.o = aVar;
    }

    public void a(DPoint dPoint) {
        this.f = dPoint;
    }

    public void a(String str) {
        this.l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01ad A[Catch: JSONException -> 0x01da, LOOP:0: B:24:0x006c->B:58:0x01ad, LOOP_END, TryCatch #1 {JSONException -> 0x01da, blocks: (B:50:0x012c, B:55:0x01a8, B:60:0x01bd, B:58:0x01ad, B:52:0x014c, B:61:0x01cc, B:63:0x01d1), top: B:78:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ac A[SYNTHETIC] */
    @Override // com.baidu.location.h.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r27) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.geofence.a.c.a(boolean):void");
    }

    @Override // com.baidu.location.h.g
    public void b() {
        StringBuffer stringBuffer = new StringBuffer(128);
        HashMap map = new HashMap();
        map.put("query", this.f3800b);
        map.put("token", this.f3801c);
        map.put(RemoteMessageConst.Notification.TAG, this.d);
        map.put("output", BodyData.TYPE_JSON);
        map.put("page_size", "20");
        map.put("ret_coordtype", "gcj02ll");
        try {
            stringBuffer.append("query=");
            stringBuffer.append(URLEncoder.encode(this.f3800b, "UTF-8"));
            stringBuffer.append("&output=");
            stringBuffer.append(URLEncoder.encode(BodyData.TYPE_JSON, "UTF-8"));
            stringBuffer.append("&ret_coordtype=");
            stringBuffer.append(URLEncoder.encode("gcj02ll", "UTF-8"));
            stringBuffer.append("&token=");
            stringBuffer.append(URLEncoder.encode(this.f3801c, "UTF-8"));
            stringBuffer.append("&tag=");
            stringBuffer.append(URLEncoder.encode(this.d, "UTF-8"));
            stringBuffer.append("&page_size=");
            stringBuffer.append(URLEncoder.encode("20", "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (this.e) {
            try {
                stringBuffer.append("&location=");
                stringBuffer.append(URLEncoder.encode(this.f.getLatitude() + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f.getLongitude(), "UTF-8"));
                stringBuffer.append("&coord_type=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(2), "UTF-8"));
                stringBuffer.append("&radius=");
                stringBuffer.append(URLEncoder.encode(String.valueOf(this.g), "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
            map.put(MapController.LOCATION_LAYER_TAG, this.f.getLatitude() + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f.getLongitude());
            map.put("coord_type", String.valueOf(2));
            map.put("radius", String.valueOf(this.g));
        } else {
            stringBuffer.append("&region=");
            try {
                stringBuffer.append(URLEncoder.encode(this.i, "UTF-8"));
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
            map.put("region", this.i);
        }
        String strA = com.baidu.geofence.a.a.a(map, "&");
        stringBuffer.append("&sign=");
        stringBuffer.append(strA);
        this.dy = "https://api.map.baidu.com/sdkproxy/v2/lbs_locsdk/place/v2/search?" + stringBuffer.toString();
    }

    public void b(String str) {
        this.f3800b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.i = str;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i, String str) {
        GeoFenceListener geoFenceListener;
        if (i != 0 && (geoFenceListener = this.k) != null) {
            geoFenceListener.onGeoFenceCreateFinished(null, 11, this.l);
        }
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token")) {
                    this.f3801c = jSONObject.optString("token");
                    if (i.b() || TextUtils.isEmpty(this.f3801c)) {
                        return;
                    }
                    a();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
