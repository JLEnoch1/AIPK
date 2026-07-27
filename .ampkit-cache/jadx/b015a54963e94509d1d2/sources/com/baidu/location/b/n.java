package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.sun.jna.Callback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n {
    private static long j = 12000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f4112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f4114c;
    private LocationClient d;
    private a e;
    private List<b> f;
    private boolean g;
    private long h;
    private BDLocation i;
    private f k;
    private boolean l;

    private class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        private String a(BDLocation bDLocation) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", bDLocation.getLatitude());
                jSONObject.put("longitude", bDLocation.getLongitude());
                jSONObject.put("radius", bDLocation.getRadius());
                jSONObject.put("errorcode", 1);
                if (bDLocation.hasAltitude()) {
                    jSONObject.put("altitude", bDLocation.getAltitude());
                }
                if (bDLocation.hasSpeed()) {
                    jSONObject.put("speed", bDLocation.getSpeed() / 3.6f);
                }
                if (bDLocation.getLocType() == 61) {
                    jSONObject.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, bDLocation.getDirection());
                }
                if (bDLocation.getBuildingName() != null) {
                    jSONObject.put("buildingname", bDLocation.getBuildingName());
                }
                if (bDLocation.getBuildingID() != null) {
                    jSONObject.put("buildingid", bDLocation.getBuildingID());
                }
                if (bDLocation.getFloor() != null) {
                    jSONObject.put("floor", bDLocation.getFloor());
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        private void a(String str) {
            if (n.this.l) {
                n.this.e.removeCallbacks(n.this.k);
                n.this.l = false;
            }
            if (n.this.f == null || n.this.f.size() <= 0) {
                return;
            }
            Iterator it = n.this.f.iterator();
            while (it.hasNext()) {
                try {
                    b bVar = (b) it.next();
                    if (bVar.b() != null) {
                        n.this.f4114c.loadUrl(HXBridgeUtil.JAVASCRIPT_STR + bVar.b() + "('" + str + "')");
                    }
                    it.remove();
                } catch (Exception unused) {
                    return;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0124  */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void handleMessage(Message message) {
            boolean z;
            String string = 0;
            string = 0;
            switch (message.what) {
                case 1:
                    b bVar = (b) message.obj;
                    if (n.this.f != null) {
                        n.this.f.add(bVar);
                    }
                    if (n.this.d != null) {
                        if (n.this.d.requestLocation() != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - n.this.h;
                            if (n.this.i == null || jCurrentTimeMillis > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                                z = true;
                            } else {
                                Message messageObtainMessage = n.this.e.obtainMessage(2);
                                messageObtainMessage.obj = n.this.i;
                                messageObtainMessage.sendToTarget();
                                z = false;
                            }
                        }
                        if (z) {
                            if (n.this.l) {
                                n.this.e.removeCallbacks(n.this.k);
                                n.this.l = false;
                            }
                            if (n.this.k == null) {
                                n nVar = n.this;
                                nVar.k = new f();
                            }
                            n.this.e.postDelayed(n.this.k, n.j);
                            n.this.l = true;
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    a(a((BDLocation) message.obj));
                    return;
                case 3:
                    if (n.this.f == null) {
                        n.this.f = new ArrayList();
                    } else {
                        n.this.f.clear();
                    }
                    n.this.d.registerLocationListener(n.this.f4112a);
                    return;
                case 4:
                    if (n.this.f != null) {
                        n.this.f.clear();
                        n.this.f = null;
                    }
                    n.this.d.unRegisterLocationListener(n.this.f4112a);
                    n.this.h = 0L;
                    n.this.i = null;
                    if (n.this.k != null && n.this.l) {
                        n.this.e.removeCallbacks(n.this.k);
                    }
                    n.this.l = false;
                    n.this.f4114c.removeJavascriptInterface("BaiduLocAssistant");
                    return;
                case 5:
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("errorcode", 0);
                        string = jSONObject.toString();
                        break;
                    } catch (Exception unused) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                case 6:
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorcode", 2);
                        string = jSONObject2.toString();
                        break;
                    } catch (Exception unused2) {
                    }
                    if (string == 0) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            a(string);
        }
    }

    private class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4118c;
        private long d;

        b(String str) {
            this.f4117b = null;
            this.f4118c = null;
            this.d = 0L;
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(com.umeng.ccg.a.z)) {
                    this.f4117b = jSONObject.getString(com.umeng.ccg.a.z);
                }
                if (jSONObject.has(Callback.METHOD_NAME)) {
                    this.f4118c = jSONObject.getString(Callback.METHOD_NAME);
                }
                if (jSONObject.has("timeout")) {
                    long j = jSONObject.getLong("timeout");
                    if (j >= 1000) {
                        long unused = n.j = j;
                    }
                }
                this.d = System.currentTimeMillis();
            } catch (Exception unused2) {
                this.f4117b = null;
                this.f4118c = null;
            }
        }

        public String a() {
            return this.f4117b;
        }

        public String b() {
            return this.f4118c;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n f4119a = new n();
    }

    private class d {
        private d() {
        }

        @JavascriptInterface
        public void sendMessage(String str) {
            if (str == null || !n.this.g) {
                return;
            }
            b bVar = n.this.new b(str);
            if (bVar.a() == null || !bVar.a().equals("requestLoc") || n.this.e == null) {
                return;
            }
            Message messageObtainMessage = n.this.e.obtainMessage(1);
            messageObtainMessage.obj = bVar;
            messageObtainMessage.sendToTarget();
        }

        @JavascriptInterface
        public void showLog(String str) {
        }
    }

    public class e extends BDAbstractLocationListener {
        public e() {
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            Message messageObtainMessage;
            String str;
            if (!n.this.g || bDLocation == null) {
                return;
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            int locType = bDLocation2.getLocType();
            String coorType = bDLocation2.getCoorType();
            if (locType == 61 || locType == 161 || locType == 66) {
                if (coorType != null) {
                    if (coorType.equals("gcj02")) {
                        bDLocation2 = LocationClient.getBDLocationInCoorType(bDLocation2, "gcj2wgs");
                    } else {
                        if (coorType.equals("bd09")) {
                            str = BDLocation.BDLOCATION_BD09_TO_GCJ02;
                        } else if (coorType.equals("bd09ll")) {
                            str = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
                        }
                        bDLocation2 = LocationClient.getBDLocationInCoorType(LocationClient.getBDLocationInCoorType(bDLocation2, str), "gcj2wgs");
                    }
                }
                n.this.h = System.currentTimeMillis();
                n.this.i = new BDLocation(bDLocation2);
                messageObtainMessage = n.this.e.obtainMessage(2);
                messageObtainMessage.obj = bDLocation2;
            } else {
                messageObtainMessage = n.this.e.obtainMessage(5);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    private class f implements Runnable {
        private f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.l = false;
            n.this.e.obtainMessage(6).sendToTarget();
        }
    }

    private n() {
        this.f4113b = null;
        this.d = null;
        this.f4112a = new e();
        this.e = null;
        this.f = null;
        this.g = false;
        this.h = 0L;
        this.i = null;
        this.k = null;
        this.l = false;
    }

    public static n a() {
        return c.f4119a;
    }

    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    private void a(WebView webView) {
        webView.addJavascriptInterface(new d(), "BaiduLocAssistant");
    }

    public void a(Context context, WebView webView, LocationClient locationClient) {
        if (!this.g && Integer.valueOf(Build.VERSION.SDK_INT).intValue() >= 17) {
            this.f4113b = context;
            this.f4114c = webView;
            this.d = locationClient;
            a aVar = new a(Looper.getMainLooper());
            this.e = aVar;
            aVar.obtainMessage(3).sendToTarget();
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setSavePassword(false);
            this.f4114c.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f4114c.removeJavascriptInterface("accessibility");
            this.f4114c.removeJavascriptInterface("accessibilityTraversal");
            a(this.f4114c);
            this.g = true;
        }
    }

    public void b() {
        if (this.g) {
            this.e.obtainMessage(4).sendToTarget();
            this.g = false;
        }
    }
}
