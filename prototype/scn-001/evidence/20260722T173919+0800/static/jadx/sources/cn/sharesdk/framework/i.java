package cn.sharesdk.framework;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.loopshare.LoopSharePasswordListener;
import cn.sharesdk.framework.loopshare.LoopShareResultListener;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.loopshare.watermark.ReadQrImageListener;
import cn.sharesdk.framework.loopshare.watermark.WaterMarkListener;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.MobSDK;
import com.mob.commons.eventrecoder.EventRecorder;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import com.taobao.accs.common.Constants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public class i extends cn.sharesdk.framework.utils.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2768b;
    private boolean k;
    private boolean j = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, HashMap<String, String>> f2769c = new HashMap<>();
    private ArrayList<Platform> d = new ArrayList<>();
    private HashMap<String, Integer> e = new HashMap<>();
    private HashMap<Integer, String> f = new HashMap<>();
    private HashMap<Integer, CustomPlatform> g = new HashMap<>();
    private HashMap<Integer, HashMap<String, Object>> h = new HashMap<>();
    private HashMap<Integer, Service> i = new HashMap<>();

    private enum a {
        INITIALIZING,
        READY
    }

    private void k() {
        InputStream inputStreamOpen;
        synchronized (this.f2769c) {
            this.f2769c.clear();
            try {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                try {
                    inputStreamOpen = MobSDK.getContext().getAssets().open("ShareSDK.xml");
                } catch (Throwable th) {
                    SSDKLog.b().d(th);
                    inputStreamOpen = null;
                }
                xmlPullParserNewPullParser.setInput(inputStreamOpen, "utf-8");
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        HashMap<String, String> map = new HashMap<>();
                        int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                        for (int i = 0; i < attributeCount; i++) {
                            map.put(xmlPullParserNewPullParser.getAttributeName(i), xmlPullParserNewPullParser.getAttributeValue(i).trim());
                        }
                        this.f2769c.put(name, map);
                    }
                }
                inputStreamOpen.close();
            } catch (Throwable th2) {
                SSDKLog.b().d(th2);
            }
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void b(Message message) {
    }

    public boolean b() {
        return h.c();
    }

    public boolean c() {
        return h.d();
    }

    public HashMap<String, Object> d() {
        return h.e();
    }

    @Override // cn.sharesdk.framework.utils.f
    public void e() {
        this.f2768b = a.INITIALIZING;
        SSDKLog.a();
        EventRecorder.prepare();
        k();
        super.e();
    }

    public Platform[] f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.d) {
            if (this.f2768b == a.INITIALIZING) {
                try {
                    this.d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().w(th);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Platform platform : this.d) {
            if (platform != null && platform.b()) {
                platform.a();
                arrayList.add(platform);
            }
        }
        h.a((ArrayList<Platform>) arrayList);
        Iterator<Map.Entry<Integer, CustomPlatform>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            CustomPlatform value = it.next().getValue();
            if (value != null && value.b()) {
                arrayList.add(value);
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        Platform[] platformArr = new Platform[size];
        for (int i = 0; i < size; i++) {
            platformArr[i] = (Platform) arrayList.get(i);
        }
        SSDKLog.b().i("sort list use time: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return platformArr;
    }

    public boolean g() {
        return this.k;
    }

    public boolean h() {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> map = this.h;
            return map != null && map.size() > 0;
        }
    }

    public boolean i() {
        boolean zA = false;
        if (a.READY != this.f2768b) {
            SSDKLog.b().d("Statistics module unopened", new Object[0]);
            return false;
        }
        final cn.sharesdk.framework.b.a aVarA = cn.sharesdk.framework.b.a.a();
        HashMap<String, Object> mapA = a(aVarA, aVarA.e());
        if (mapA != null && mapA.size() > 0) {
            zA = a(mapA);
        }
        if (zA) {
            new Thread() { // from class: cn.sharesdk.framework.i.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        HashMap<String, Object> mapF = aVarA.f();
                        HashMap mapA2 = i.this.a(aVarA, mapF);
                        if (mapA2 == null || mapA2.size() <= 0 || !i.this.a((HashMap<String, Object>) mapA2)) {
                            return;
                        }
                        aVarA.a(mapF);
                    } catch (Throwable th) {
                        SSDKLog.b().w(th);
                    }
                }
            }.start();
        } else {
            try {
                HashMap<String, Object> mapF = aVarA.f();
                HashMap<String, Object> mapA2 = a(aVarA, mapF);
                if (mapA2 != null && mapA2.size() > 0 && (zA = a(mapA2))) {
                    aVarA.a(mapF);
                }
            } catch (Throwable th) {
                SSDKLog.b().w(th);
            }
        }
        return zA;
    }

    public void j() {
        try {
            ResHelper.clearCache(MobSDK.getContext());
        } catch (Throwable th) {
            SSDKLog.b().w(th);
        }
    }

    public void b(boolean z) {
        h.b(z);
    }

    public <T extends Service> T c(Class<T> cls) {
        T tCast;
        synchronized (this.i) {
            if (this.f2768b == a.INITIALIZING) {
                try {
                    this.i.wait();
                } catch (Throwable th) {
                    SSDKLog.b().w(th);
                }
                try {
                    tCast = cls.cast(this.i.get(Integer.valueOf(cls.hashCode())));
                } catch (Throwable th2) {
                    SSDKLog.b().w(th2);
                    return null;
                }
            } else {
                tCast = cls.cast(this.i.get(Integer.valueOf(cls.hashCode())));
            }
        }
        return tCast;
    }

    public void d(Class<? extends CustomPlatform> cls) {
        synchronized (this.g) {
            if (this.g.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            try {
                CustomPlatform customPlatformNewInstance = cls.newInstance();
                this.g.put(Integer.valueOf(cls.hashCode()), customPlatformNewInstance);
                if (customPlatformNewInstance != null && customPlatformNewInstance.b()) {
                    this.f.put(Integer.valueOf(customPlatformNewInstance.getPlatformId()), customPlatformNewInstance.getName());
                    this.e.put(customPlatformNewInstance.getName(), Integer.valueOf(customPlatformNewInstance.getPlatformId()));
                }
            } catch (Throwable th) {
                SSDKLog.b().w(th);
            }
        }
    }

    public void a(Activity activity) {
        h.a(activity);
    }

    public void b(Class<? extends Service> cls) {
        synchronized (this.i) {
            int iHashCode = cls.hashCode();
            if (this.i.containsKey(Integer.valueOf(iHashCode))) {
                this.i.get(Integer.valueOf(iHashCode)).onUnbind();
                this.i.remove(Integer.valueOf(iHashCode));
            }
        }
    }

    public Activity a() {
        return h.b();
    }

    public void a(boolean z) {
        h.a(z);
    }

    public void a(Context context, ReadQrImageListener readQrImageListener) {
        h.a(context, readQrImageListener);
    }

    public void e(Class<? extends CustomPlatform> cls) {
        int iHashCode = cls.hashCode();
        synchronized (this.g) {
            this.g.remove(Integer.valueOf(iHashCode));
        }
    }

    public void a(String str, String str2, String str3, String str4, WaterMarkListener waterMarkListener) {
        h.a(str, str2, str3, str4, waterMarkListener);
    }

    public Bitmap a(String str, int i, int i2) {
        return h.a(str, i, i2);
    }

    public void a(HashMap<String, Object> map, MoblinkActionListener moblinkActionListener) {
        try {
            h.a(map, moblinkActionListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCoreThread mobLinkGetMobID " + th, new Object[0]);
        }
    }

    public void b(int i) {
        NetworkHelper.readTimout = i;
    }

    public void c(boolean z) {
        this.k = z;
    }

    public void a(HashMap<String, Object> map, String str, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            h.a(map, str, loopSharePasswordListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCoreThrad preparePassWord catch: " + th, new Object[0]);
        }
    }

    public int b(String str) {
        synchronized (this.d) {
            synchronized (this.g) {
                if (!this.e.containsKey(str)) {
                    return 0;
                }
                return this.e.get(str).intValue();
            }
        }
    }

    public String c(int i) {
        String str;
        synchronized (this.d) {
            synchronized (this.g) {
                str = this.f.get(Integer.valueOf(i));
            }
        }
        return str;
    }

    public void a(boolean z, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            h.a(z, loopSharePasswordListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCoreThrad readPassWord catch: " + th, new Object[0]);
        }
    }

    public void a(LoopShareResultListener loopShareResultListener) {
        try {
            h.a(loopShareResultListener);
        } catch (Throwable th) {
            SSDKLog.b().e("ShareSDKCoreThrad prepareLoopShare " + th, new Object[0]);
        }
    }

    public String c(String str) {
        if (a.READY != this.f2768b) {
            return null;
        }
        return cn.sharesdk.framework.b.a.a().b(str);
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void a(Message message) {
        HashMap<Integer, Service> map;
        synchronized (this.i) {
            synchronized (this.d) {
                try {
                    try {
                        String strCheckRecord = EventRecorder.checkRecord(ShareSDK.SDK_TAG);
                        if (!TextUtils.isEmpty(strCheckRecord)) {
                            cn.sharesdk.framework.b.a.a().a((HashMap<String, Object>) null);
                            SSDKLog.b().w("EventRecorder checkRecord result ==" + strCheckRecord);
                            j();
                        }
                        EventRecorder.clear();
                    } catch (Throwable th) {
                        SSDKLog.b().w(th);
                    }
                    this.d.clear();
                    ArrayList<Platform> arrayListA = h.a();
                    if (arrayListA != null) {
                        this.d.addAll(arrayListA);
                    }
                    for (Platform platform : this.d) {
                        this.f.put(Integer.valueOf(platform.getPlatformId()), platform.getName());
                        this.e.put(platform.getName(), Integer.valueOf(platform.getPlatformId()));
                    }
                    h.a(this.f2888a);
                    a aVar = a.READY;
                    this.f2768b = aVar;
                    new Thread() { // from class: cn.sharesdk.framework.i.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            i.this.i();
                        }
                    }.start();
                    this.f2768b = aVar;
                    this.d.notify();
                    map = this.i;
                } catch (Throwable th2) {
                    try {
                        SSDKLog.b().w(th2);
                        this.f2768b = a.READY;
                        this.d.notify();
                        map = this.i;
                    } catch (Throwable th3) {
                        this.f2768b = a.READY;
                        this.d.notify();
                        this.i.notify();
                        throw th3;
                    }
                }
                map.notify();
            }
        }
    }

    public String b(String str, String str2) {
        synchronized (this.f2769c) {
            HashMap<String, String> map = this.f2769c.get(str);
            if (map == null) {
                return null;
            }
            return map.get(str2);
        }
    }

    public void a(Class<? extends Service> cls) {
        synchronized (this.i) {
            if (this.i.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            try {
                Service serviceNewInstance = cls.newInstance();
                this.i.put(Integer.valueOf(cls.hashCode()), serviceNewInstance);
                serviceNewInstance.onBind();
            } catch (Throwable th) {
                SSDKLog.b().w(th);
            }
        }
    }

    public Platform a(String str) {
        Platform[] platformArrF;
        if (str == null || (platformArrF = f()) == null) {
            return null;
        }
        for (Platform platform : platformArrF) {
            if (str.equals(platform.getName())) {
                return platform;
            }
        }
        return null;
    }

    public void a(int i) {
        NetworkHelper.connectionTimeout = i;
    }

    public void a(int i, Platform platform) {
        h.a(i, platform);
    }

    public void a(String str, int i) {
        h.a(str, i);
    }

    public void a(String str, HashMap<String, Object> map) {
        synchronized (this.f2769c) {
            HashMap<String, String> map2 = this.f2769c.get(str);
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            synchronized (map2) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        map2.put(key, String.valueOf(value));
                    }
                }
            }
            this.f2769c.put(str, map2);
        }
        synchronized (this.d) {
            if (this.f2768b == a.INITIALIZING) {
                try {
                    this.d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().w(th);
                }
            }
        }
        for (Platform platform : this.d) {
            if (platform != null && platform.getName().equals(str)) {
                platform.a();
                return;
            }
        }
    }

    public void a(List<HashMap<String, Object>> list) {
        synchronized (this.f2769c) {
            for (HashMap<String, Object> map : list) {
                HashMap<String, String> map2 = new HashMap<>();
                String strValueOf = null;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key.equals("platformName")) {
                        strValueOf = String.valueOf(entry.getValue());
                    }
                    if (value != null) {
                        map2.put(key, String.valueOf(value));
                    }
                }
                this.f2769c.put(strValueOf, map2);
            }
        }
        synchronized (this.d) {
            if (this.f2768b == a.INITIALIZING) {
                try {
                    this.d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().w(th);
                }
            }
        }
    }

    public void a(String str, String str2) {
        synchronized (this.f2769c) {
            this.f2769c.put(str2, this.f2769c.get(str));
        }
    }

    public void a(int i, int i2) {
        synchronized (this.h) {
            this.h.put(Integer.valueOf(i2), this.h.get(Integer.valueOf(i)));
        }
    }

    public String a(int i, String str) {
        synchronized (this.h) {
            HashMap<String, Object> map = this.h.get(Integer.valueOf(i));
            String strValueOf = null;
            if (map == null) {
                return null;
            }
            Object obj = map.get(str);
            if (obj != null) {
                strValueOf = String.valueOf(obj);
            }
            return strValueOf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(cn.sharesdk.framework.b.a aVar, HashMap<String, Object> map) {
        try {
            if (map.containsKey("error")) {
                SSDKLog.b().i("ShareSDK parse sns config ==>>", new Hashon().fromHashMap(map));
                return null;
            }
            if (!map.containsKey(Constants.SEND_TYPE_RES)) {
                SSDKLog.b().d("ShareSDK platform config result ==>>", "SNS configuration is empty");
                return null;
            }
            String str = (String) map.get(Constants.SEND_TYPE_RES);
            if (str == null) {
                return null;
            }
            return aVar.c(str);
        } catch (Throwable th) {
            SSDKLog.b().w(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> map) {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> mapA = h.a(map);
            if (mapA == null || mapA.size() <= 0) {
                return false;
            }
            this.h.clear();
            this.h = mapA;
            return true;
        }
    }

    public String a(String str, boolean z, int i, String str2) {
        return a.READY != this.f2768b ? str : cn.sharesdk.framework.b.a.a().a(str, i, z, str2);
    }

    public String a(Bitmap bitmap) {
        if (a.READY != this.f2768b) {
            return null;
        }
        return cn.sharesdk.framework.b.a.a().a(bitmap);
    }
}
