package com.baidu.location.c;

import android.net.wifi.WifiConfiguration;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f4199a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f4200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4201c = null;
    private String d = null;
    private int e = 24;
    private a f = null;
    private long g = 0;

    private class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4204b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4205c = 0;
        private JSONArray d = null;
        private JSONArray e = null;

        a() {
            this.dB = new HashMap();
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            JSONObject jSONObject;
            boolean z2;
            if (z && this.dA != null) {
                try {
                    jSONObject = new JSONObject(this.dA);
                    z2 = true;
                } catch (Exception unused) {
                    jSONObject = null;
                    z2 = false;
                }
                if (z2 && jSONObject != null) {
                    try {
                        jSONObject.put("tt", System.currentTimeMillis());
                        jSONObject.put("data", this.e);
                        try {
                            File file = new File(f.this.d, "wcnf.dat");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            bufferedWriter.write(new String(Base64.encode(jSONObject.toString().getBytes(), 0), "UTF-8"));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            this.f4204b = false;
        }

        public void a(boolean z, JSONArray jSONArray, JSONArray jSONArray2) {
            if (this.f4204b) {
                return;
            }
            this.f4204b = true;
            if (z) {
                this.f4205c = 1;
            } else {
                this.f4205c = 0;
            }
            this.d = jSONArray;
            this.e = jSONArray2;
            ExecutorService executorServiceC = w.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, i.d());
            } else {
                e(i.d());
            }
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dy = i.d();
            this.dB.clear();
            this.dB.put("qt", "cltrw");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", this.d);
                jSONObject.put("frt", this.f4205c);
            } catch (Exception e) {
                e.printStackTrace();
            }
            String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            this.dB.put("cltr[0]", "" + strEncodeOfflineLocationUpdateRequest);
            this.dB.put(com.umeng.ccg.a.o, 1);
            this.dB.put("info", Jni.encode(com.baidu.location.h.b.a().d()));
            this.dB.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4207b;

        b(String str, int i) {
            this.f4206a = str;
            this.f4207b = i;
        }
    }

    public static f a() {
        f fVar;
        synchronized (f4199a) {
            if (f4200b == null) {
                f4200b = new f();
            }
            fVar = f4200b;
        }
        return fVar;
    }

    private List<b> a(List<WifiConfiguration> list) {
        int iIntValue;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : list) {
            String str = wifiConfiguration.SSID;
            try {
                iIntValue = ((Integer) i.b(wifiConfiguration, "numAssociation")).intValue();
            } catch (Throwable unused) {
                iIntValue = 0;
            }
            if (iIntValue > 0 && str != null) {
                arrayList.add(new b(str, iIntValue));
            }
        }
        return arrayList;
    }

    private void a(boolean z, JSONArray jSONArray, JSONArray jSONArray2) {
        if (this.f == null) {
            this.f = new a();
        }
        if (i.b()) {
            return;
        }
        this.f.a(z, jSONArray, jSONArray2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df A[Catch: Exception -> 0x01c5, TryCatch #2 {Exception -> 0x01c5, blocks: (B:4:0x0010, B:49:0x00df, B:50:0x00e5, B:52:0x00f7, B:55:0x0109, B:57:0x010f, B:58:0x011d, B:60:0x0123, B:90:0x01c1, B:63:0x0145, B:65:0x014b, B:67:0x0152, B:69:0x0158, B:70:0x015e, B:72:0x0164, B:74:0x0184, B:81:0x019a, B:83:0x01a2, B:45:0x00d6), top: B:99:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7 A[Catch: Exception -> 0x01c5, TryCatch #2 {Exception -> 0x01c5, blocks: (B:4:0x0010, B:49:0x00df, B:50:0x00e5, B:52:0x00f7, B:55:0x0109, B:57:0x010f, B:58:0x011d, B:60:0x0123, B:90:0x01c1, B:63:0x0145, B:65:0x014b, B:67:0x0152, B:69:0x0158, B:70:0x015e, B:72:0x0164, B:74:0x0184, B:81:0x019a, B:83:0x01a2, B:45:0x00d6), top: B:99:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bf A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        HashMap map;
        boolean z;
        BufferedReader bufferedReader;
        StringBuffer stringBuffer;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        boolean z2;
        if (this.d == null) {
            return;
        }
        try {
            File file = new File(this.d, "wcnf.dat");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.exists()) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    stringBuffer = new StringBuffer();
                } catch (Exception e) {
                    e = e;
                    map = null;
                    z = true;
                }
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        stringBuffer.append(line);
                    }
                    e.printStackTrace();
                    if (!z) {
                        this.e *= 4;
                    }
                    if (System.currentTimeMillis() - jCurrentTimeMillis <= this.e * 60 * 60 * 1000) {
                        return;
                    }
                    List<b> listA = a(com.baidu.location.f.f.a().o());
                    if (jCurrentTimeMillis != 0) {
                        if (listA != null && listA.size() > 0) {
                            jSONArray = new JSONArray();
                            if (map != null && map.size() > 0) {
                                JSONArray jSONArray3 = null;
                                for (b bVar : listA) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("ssid", bVar.f4206a);
                                    jSONObject.put("num", bVar.f4207b);
                                    jSONArray.put(jSONObject);
                                    if ((map.containsKey(bVar.f4206a) && bVar.f4207b == ((b) map.get(bVar.f4206a)).f4207b) ? false : true) {
                                        JSONArray jSONArray4 = jSONArray3 == null ? new JSONArray() : jSONArray3;
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("ssid", bVar.f4206a);
                                        jSONObject2.put("num", bVar.f4207b);
                                        jSONArray4.put(jSONObject2);
                                        jSONArray3 = jSONArray4;
                                    }
                                }
                                jSONArray2 = jSONArray3;
                            }
                            z2 = false;
                            if (jSONArray2 != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        jSONArray2 = null;
                        z2 = false;
                        if (jSONArray2 != null) {
                        }
                    } else if (listA != null && listA.size() > 0) {
                        JSONArray jSONArray5 = new JSONArray();
                        jSONArray = new JSONArray();
                        for (b bVar2 : listA) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ssid", bVar2.f4206a);
                            jSONObject3.put("num", bVar2.f4207b);
                            jSONArray5.put(jSONObject3);
                            jSONArray.put(jSONObject3);
                        }
                        jSONArray2 = jSONArray5;
                        z2 = true;
                        if (jSONArray2 != null || jSONArray == null) {
                            return;
                        }
                        a(z2, jSONArray2, jSONArray);
                        return;
                    }
                    jSONArray = null;
                    jSONArray2 = null;
                    z2 = false;
                    if (jSONArray2 != null) {
                    }
                }
                bufferedReader.close();
                String string = stringBuffer.toString();
                if (string != null) {
                    JSONObject jSONObject4 = new JSONObject(new String(Base64.decode(string.getBytes(), 0)));
                    if (jSONObject4.has("ison")) {
                        z = jSONObject4.getInt("ison") != 0;
                        try {
                            if (jSONObject4.has(com.umeng.ccg.a.o)) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject(com.umeng.ccg.a.o);
                                if (jSONObject5.has("frq")) {
                                    this.e = jSONObject5.getInt("frq");
                                }
                            }
                            if (jSONObject4.has("tt")) {
                                jCurrentTimeMillis = jSONObject4.getLong("tt");
                            }
                            if (jSONObject4.has("data")) {
                                JSONArray jSONArray6 = jSONObject4.getJSONArray("data");
                                map = new HashMap();
                                try {
                                    int length = jSONArray6.length();
                                    for (int i = 0; i < length; i++) {
                                        JSONObject jSONObject6 = jSONArray6.getJSONObject(i);
                                        if (jSONObject6.has("ssid") && jSONObject6.has("num")) {
                                            map.put(jSONObject6.getString("ssid"), new b(jSONObject6.getString("ssid"), jSONObject6.getInt("num")));
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                }
                            } else {
                                map = null;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            map = null;
                        }
                    }
                }
                if (!z) {
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis <= this.e * 60 * 60 * 1000) {
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            map = null;
            z = true;
            if (!z) {
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis <= this.e * 60 * 60 * 1000) {
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void b() {
        if (this.f4201c == null) {
            this.f4201c = new Handler() { // from class: com.baidu.location.c.f.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what != 1) {
                        return;
                    }
                    f.this.d();
                }
            };
        }
        this.d = i.f();
    }

    public void c() {
        Handler handler;
        if (System.currentTimeMillis() - this.g <= 3600000 || (handler = this.f4201c) == null) {
            return;
        }
        handler.sendEmptyMessage(1);
        this.g = System.currentTimeMillis();
    }
}
