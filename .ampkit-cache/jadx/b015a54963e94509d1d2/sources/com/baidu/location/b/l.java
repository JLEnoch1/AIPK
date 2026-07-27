package com.baidu.location.b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static String d;
    public a e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.baidu.location.f.k f4100a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.location.f.a f4101b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashSet<String> f4102c = null;
    private boolean g = true;
    private boolean h = true;
    private boolean i = false;
    private long j = 0;
    final Handler f = new b();
    private String k = null;
    private String l = null;
    private boolean m = false;
    private long n = 0;
    private int o = 0;

    static class a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f4103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4104b;

        public a() {
            this.dB = new HashMap();
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.h.g
        public void b() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(com.baidu.location.h.b.e);
            stringBuffer.append("&resid=");
            stringBuffer.append(AgooConstants.ACK_PACK_NULL);
            String str = com.baidu.location.h.b.i;
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&mapver=");
            stringBuffer.append(str);
            stringBuffer.append(com.baidu.location.h.i.f(com.baidu.location.f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(com.baidu.location.h.b.a().b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.f4104b);
            if (this.f4103a > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.f4103a);
            }
            this.dB.put("info", Jni.encodeTp4(stringBuffer.toString()));
            this.dB.put("qt", Constants.KEY_MONIROT);
        }
    }

    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                int i = message.what;
                if (i == 21) {
                    l.this.a(message);
                } else if (i == 62 || i == 63) {
                    l.this.a();
                }
            }
        }
    }

    class c extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4106a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f4107b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f4108c = 0;
        long d = 0;
        long e = 0;

        public c() {
            this.dB = new HashMap();
        }

        public void a(String str, long j) {
            this.f4107b = str;
            this.d = System.currentTimeMillis();
            this.f4108c = j;
            ExecutorService executorServiceB = w.a().b();
            if (com.baidu.location.h.i.b()) {
                a(executorServiceB, false, null);
            } else if (executorServiceB != null) {
                a(executorServiceB, com.baidu.location.h.d.f4373c);
            } else {
                e(com.baidu.location.h.d.f4373c);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r12 = r11.dA;
         */
        @Override // com.baidu.location.h.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z) {
            String strB;
            BDLocation bDLocation;
            Message messageObtainMessage;
            if (!z || strB == null) {
                Message messageObtainMessage2 = l.this.f.obtainMessage(63);
                messageObtainMessage2.obj = "HttpStatus error";
                messageObtainMessage2.sendToTarget();
            } else {
                try {
                    l.d = strB;
                    if (strB.contains("enc") && m.a().b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = m.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    int iOptInt = 1;
                    if (strB.contains("net_loc_save")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strB);
                            JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                            if (jSONObject3 != null && jSONObject3.has("net_loc_save")) {
                                iOptInt = jSONObject3.optInt("net_loc_save", 1);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strB);
                        bDLocation.getLocType();
                        if (com.baidu.location.h.i.l() && bDLocation.getLocType() == 161) {
                            bDLocation.setLocType(160);
                            bDLocation.setRadius(2000.0f);
                        }
                        if (bDLocation.getLocType() == 161) {
                            k.a().a(strB);
                        }
                        if (t.a().d()) {
                            bDLocation.setDirection(t.a().e());
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(0);
                    }
                    this.f4106a = null;
                    if (bDLocation.getLocType() == 0 && bDLocation.getLatitude() == Double.MIN_VALUE && bDLocation.getLongitude() == Double.MIN_VALUE) {
                        messageObtainMessage = l.this.f.obtainMessage(63);
                        messageObtainMessage.obj = "HttpStatus error";
                    } else {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - this.d) / 1000;
                        if (jCurrentTimeMillis < 0) {
                            jCurrentTimeMillis = 0;
                        }
                        if (this.f4108c < 0) {
                            this.f4108c = 0L;
                        }
                        bDLocation.setDelayTime(this.f4108c + jCurrentTimeMillis);
                        messageObtainMessage = l.this.f.obtainMessage(21);
                        messageObtainMessage.obj = bDLocation;
                        messageObtainMessage.arg1 = iOptInt;
                    }
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused2) {
                    Message messageObtainMessage22 = l.this.f.obtainMessage(63);
                    messageObtainMessage22.obj = "HttpStatus error";
                    messageObtainMessage22.sendToTarget();
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.h.g
        public void b() {
            if ((com.baidu.location.h.i.g || com.baidu.location.h.i.i) && l.this.k != null && l.this.l != null) {
                this.f4107b += String.format(Locale.CHINA, "&ki=%s&sn=%s", l.this.k, l.this.l);
            }
            if (m.a().b()) {
                this.f4107b += "&enc=2";
            }
            String strT = com.baidu.location.f.f.a().t();
            if (strT != null) {
                this.dH = Jni.encodeTp4(strT);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f4107b);
            this.f4107b = null;
            if (this.f4106a == null) {
                this.f4106a = y.b();
            }
            this.dB.put("bloc", strEncodeTp4);
            String str = this.f4106a;
            if (str != null) {
                this.dB.put("up", str);
            }
            this.dB.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
            this.dI = 0L;
        }
    }

    public String a(String str) {
        com.baidu.location.f.k kVar;
        String strQ;
        if (this.k == null) {
            this.k = com.baidu.location.a.a.b(com.baidu.location.f.getServiceContext());
        }
        if (this.l == null) {
            this.l = com.baidu.location.a.a.c(com.baidu.location.f.getServiceContext());
        }
        com.baidu.location.f.a aVar = this.f4101b;
        if (aVar == null || !aVar.a()) {
            this.f4101b = com.baidu.location.f.f.a().f();
        }
        com.baidu.location.f.k kVar2 = this.f4100a;
        if (kVar2 == null || !kVar2.b()) {
            this.f4100a = com.baidu.location.f.f.a().u();
        }
        Location locationH = com.baidu.location.f.d.a().k() ? com.baidu.location.f.d.a().h() : null;
        com.baidu.location.f.a aVar2 = this.f4101b;
        if ((aVar2 == null || aVar2.d() || this.f4101b.c()) && (((kVar = this.f4100a) == null || kVar.a() == 0) && locationH == null)) {
            return null;
        }
        String strB = b();
        if (k.a().d() == -2) {
            strB = strB + "&imo=1";
        }
        int iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
        if (iC >= 0) {
            strB = strB + "&lmd=" + iC;
            if (Build.VERSION.SDK_INT >= 28 && !this.m) {
                this.m = true;
                try {
                    if (com.baidu.location.f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strB = strB + "&rtt=1";
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        com.baidu.location.f.k kVar3 = this.f4100a;
        if ((kVar3 == null || kVar3.a() == 0) && (strQ = com.baidu.location.f.f.a().q()) != null) {
            strB = strQ + strB;
        }
        if (com.baidu.location.f.f.a().n()) {
            strB = strB + "&wf_freq=1";
        }
        String str2 = strB;
        if (!this.h) {
            return com.baidu.location.h.i.a(this.f4101b, this.f4100a, locationH, str2, 0);
        }
        this.h = false;
        return com.baidu.location.h.i.a(this.f4101b, this.f4100a, locationH, str2, 0, true);
    }

    public abstract void a();

    public abstract void a(Message message);

    public String b() {
        String strD = com.baidu.location.b.b.a().d();
        String str = com.baidu.location.f.f.a().m() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(com.baidu.location.f.f.a().g()));
        if (System.currentTimeMillis() - this.n > 60000) {
            this.n = System.currentTimeMillis();
            String strC = com.baidu.location.h.i.c();
            if (!TextUtils.isEmpty(strC)) {
                str = str + "&qcip6c=" + strC;
            }
        }
        if (this.g) {
            this.g = false;
        } else if (!this.i) {
            String strE = y.e();
            if (strE != null) {
                str = str + strE;
            }
            this.i = true;
        }
        return str + strD;
    }
}
