package com.baidu.geofence.a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.geofence.GeoFenceClient;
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
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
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
    */
    public void a(boolean z) {
        c cVar;
        String strDecodeAESMessage;
        GeoFenceListener geoFenceListener;
        JSONObject jSONObject;
        int i;
        final ArrayList arrayList;
        String str;
        JSONArray jSONArray;
        int i2;
        int i3;
        boolean z2;
        c cVar2 = this;
        String str2 = "lng";
        if (z && TextUtils.isEmpty(cVar2.dA)) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.k != null) {
                        c.this.k.onGeoFenceCreateFinished(null, 10, c.this.l);
                    }
                }
            });
        }
        if (!z) {
            GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.k != null) {
                        c.this.k.onGeoFenceCreateFinished(null, 9, c.this.l);
                    }
                }
            });
        }
        if (!z || (strDecodeAESMessage = cVar2.dA) == null) {
            cVar = cVar2;
        } else {
            if (cVar2.dG) {
                strDecodeAESMessage = LBSAuthManager.getInstance(cVar2.n).decodeAESMessage(cVar2.dA);
            }
            try {
                jSONObject = new JSONObject(strDecodeAESMessage);
            } catch (JSONException e) {
                e = e;
                cVar = cVar2;
            }
            if (jSONObject.has("status")) {
                int iOptInt = jSONObject.optInt("status");
                if (jSONObject.has("results")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                            GeoFenceListener geoFenceListener2 = cVar2.k;
                            if (geoFenceListener2 != null) {
                                geoFenceListener2.onGeoFenceCreateFinished(null, 10, cVar2.l);
                                return;
                            }
                            return;
                        }
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            if (i4 >= jSONArrayOptJSONArray.length()) {
                                cVar = cVar2;
                                i = iOptInt;
                                arrayList = arrayList2;
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MapController.LOCATION_LAYER_TAG);
                            if (jSONObjectOptJSONObject2 != null) {
                                double dOptDouble = jSONObjectOptJSONObject2.optDouble("lat");
                                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble(str2);
                                ArrayList<GeoFence> arrayList3 = cVar2.m;
                                jSONArray = jSONArrayOptJSONArray;
                                i = iOptInt;
                                i2 = i4;
                                i3 = i5;
                                ArrayList arrayList4 = arrayList2;
                                if (arrayList3 == null || arrayList3.isEmpty()) {
                                    cVar = cVar2;
                                    arrayList = arrayList4;
                                    str = str2;
                                    PoiItem poiItem = new PoiItem();
                                    poiItem.setLatitude(dOptDouble);
                                    poiItem.setLongitude(dOptDouble2);
                                    poiItem.setCity(jSONObjectOptJSONObject.optString("city"));
                                    poiItem.setProvince(jSONObjectOptJSONObject.optString("province"));
                                    poiItem.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                    poiItem.setAdName(jSONObjectOptJSONObject.optString("area"));
                                    poiItem.setAddress(jSONObjectOptJSONObject.optString("address"));
                                    poiItem.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                    poiItem.setPoiType(cVar.d);
                                    poiItem.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                    arrayList.add(poiItem);
                                    i5 = i3 + 1;
                                } else {
                                    Iterator<GeoFence> it = cVar2.m.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        try {
                                            GeoFence next = it.next();
                                            Iterator<GeoFence> it2 = it;
                                            if (next.getType() == 22 && next.getPoiItem().getLatitude() == dOptDouble && next.getPoiItem().getLongitude() == dOptDouble2) {
                                                z2 = true;
                                                break;
                                            }
                                            it = it2;
                                        } catch (JSONException e2) {
                                            e = e2;
                                            cVar = this;
                                            geoFenceListener = cVar.k;
                                            if (geoFenceListener != null) {
                                            }
                                            e.printStackTrace();
                                        }
                                    }
                                    if (z2) {
                                        cVar = this;
                                        arrayList = arrayList4;
                                        str = str2;
                                    } else {
                                        PoiItem poiItem2 = new PoiItem();
                                        poiItem2.setLatitude(jSONObjectOptJSONObject2.optDouble("lat"));
                                        poiItem2.setLongitude(jSONObjectOptJSONObject2.optDouble(str2));
                                        poiItem2.setCity(jSONObjectOptJSONObject.optString("city"));
                                        poiItem2.setProvince(jSONObjectOptJSONObject.optString("province"));
                                        poiItem2.setPoiName(jSONObjectOptJSONObject.optString("name"));
                                        poiItem2.setAdName(jSONObjectOptJSONObject.optString("area"));
                                        poiItem2.setAddress(jSONObjectOptJSONObject.optString("address"));
                                        poiItem2.setPoiId(jSONObjectOptJSONObject.optString("uid"));
                                        cVar = this;
                                        poiItem2.setPoiType(cVar.d);
                                        poiItem2.setTel(jSONObjectOptJSONObject.optString("telephone"));
                                        arrayList4.add(poiItem2);
                                        i5 = i3 + 1;
                                        str = str2;
                                        arrayList = arrayList4;
                                    }
                                }
                                if (i5 != cVar.h) {
                                    break;
                                }
                                i4 = i2 + 1;
                                arrayList2 = arrayList;
                                cVar2 = cVar;
                                jSONArrayOptJSONArray = jSONArray;
                                iOptInt = i;
                                str2 = str;
                            } else {
                                str = str2;
                                cVar = cVar2;
                                jSONArray = jSONArrayOptJSONArray;
                                i = iOptInt;
                                arrayList = arrayList2;
                                i2 = i4;
                                i3 = i5;
                            }
                            i5 = i3;
                            if (i5 != cVar.h) {
                            }
                        }
                        final int i6 = i;
                        GeoFenceClient.getHandlerInstance().post(new Runnable() { // from class: com.baidu.geofence.a.c.3
                            @Override // java.lang.Runnable
                            public void run() {
                                if (c.this.o != null) {
                                    c.this.o.a(i6, arrayList);
                                }
                            }
                        });
                    } catch (JSONException e3) {
                        e = e3;
                    }
                    geoFenceListener = cVar.k;
                    if (geoFenceListener != null) {
                        geoFenceListener.onGeoFenceCreateFinished(null, 10, cVar.l);
                    }
                    e.printStackTrace();
                }
            }
        }
        cVar.j = false;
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
