package cn.sharesdk.framework.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.b.a.e;
import cn.sharesdk.framework.b.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.ResHelper;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f2685a;
    private boolean e = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f2686b = new c();
    private e d = e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceHelper f2687c = DeviceHelper.getInstance(MobSDK.getContext());

    private a() {
    }

    public static a a() {
        if (f2685a == null) {
            f2685a = new a();
        }
        return f2685a;
    }

    private String d(String str) throws Throwable {
        HashMap<String, Object> mapC = this.f2686b.c(str);
        if (mapC != null && mapC.size() > 0 && mapC.containsKey("status") && ResHelper.parseInt(String.valueOf(mapC.get("status"))) == 200 && mapC.containsKey("url")) {
            return (String) mapC.get("url");
        }
        return null;
    }

    private String e(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int i = byteArrayInputStream.read(bArr, 0, 1024);
            if (i == -1) {
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byteArrayInputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
            gZIPOutputStream.write(bArr, 0, i);
        }
    }

    public void b() {
        try {
            String networkType = this.f2687c.getNetworkType();
            if (!"none".equals(networkType) && !TextUtils.isEmpty(networkType)) {
                long jLongValue = this.d.l().longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jLongValue);
                int i = calendar.get(5);
                calendar.setTimeInMillis(jCurrentTimeMillis);
                int i2 = calendar.get(5);
                if (jCurrentTimeMillis - jLongValue >= 86400000 || i != i2) {
                    HashMap<String, Object> mapA = this.f2686b.a();
                    this.d.c(mapA.containsKey(Constants.SEND_TYPE_RES) ? RequestConstant.TRUE.equals(String.valueOf(mapA.get(Constants.SEND_TYPE_RES))) : true);
                    if (mapA.size() > 0) {
                        this.d.b(System.currentTimeMillis());
                    }
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public void c() {
        HashMap map;
        HashMap map2;
        try {
            String networkType = this.f2687c.getNetworkType();
            if ("none".equals(networkType) || TextUtils.isEmpty(networkType) || !this.d.k()) {
                return;
            }
            this.d.a(System.currentTimeMillis());
            HashMap<String, Object> mapC = this.f2686b.c();
            if (mapC.containsKey("status") && ResHelper.parseInt(String.valueOf(mapC.get("status"))) == -200) {
                SSDKLog.b().d((String) mapC.get("error"), new Object[0]);
                return;
            }
            if (mapC.containsKey("timestamp")) {
                this.d.a("service_time", Long.valueOf(System.currentTimeMillis() - ResHelper.parseLong(String.valueOf(mapC.get("timestamp")))));
            }
            if (mapC.containsKey("switchs") && (map2 = (HashMap) mapC.get("switchs")) != null) {
                String strValueOf = String.valueOf(map2.get(ConstantHelper.LOG_DE));
                String strValueOf2 = String.valueOf(map2.get("share"));
                String strValueOf3 = String.valueOf(map2.get(BaseMonitor.ALARM_POINT_AUTH));
                String strValueOf4 = String.valueOf(map2.get("backflow"));
                String strValueOf5 = String.valueOf(map2.get("loginplus"));
                String strValueOf6 = String.valueOf(map2.get("linkcard"));
                this.d.b(strValueOf);
                this.d.d(strValueOf2);
                this.d.c(strValueOf3);
                this.d.a(strValueOf4);
                this.d.e(strValueOf5);
                this.d.f(strValueOf6);
            }
            if (!mapC.containsKey("serpaths") || (map = (HashMap) mapC.get("serpaths")) == null) {
                return;
            }
            String strValueOf7 = String.valueOf(map.get("defhost"));
            String strValueOf8 = String.valueOf(map.get("defport"));
            if (!TextUtils.isEmpty(strValueOf7) && !TextUtils.isEmpty(strValueOf8)) {
                if (LiveConfigKey.DEFAULT_TLS_PORT.equals(strValueOf8) || "80".equals(strValueOf8)) {
                    this.f2686b.b(MobSDK.checkRequestUrl(strValueOf7));
                } else {
                    this.f2686b.b(MobSDK.checkRequestUrl(strValueOf7) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + strValueOf8);
                }
            }
            HashMap<String, String> map3 = new HashMap<>();
            if (map.containsKey("assigns")) {
                HashMap map4 = (HashMap) map.get("assigns");
                if (map4 != null && map4.size() != 0) {
                    for (String str : map4.keySet()) {
                        HashMap map5 = (HashMap) map4.get(str);
                        String strValueOf9 = String.valueOf(map5.get(Constants.KEY_HOST));
                        String strValueOf10 = String.valueOf(map5.get("port"));
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strValueOf9) && !TextUtils.isEmpty(strValueOf10)) {
                            map3.put(str, "http://" + strValueOf9 + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + strValueOf10);
                        }
                    }
                    this.f2686b.a(map3);
                    return;
                }
                this.f2686b.a((HashMap<String, String>) null);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public HashMap<String, Object> f() {
        if (!this.d.k() && this.d.m()) {
            return new HashMap<>();
        }
        try {
            HashMap<String, Object> mapD = this.f2686b.d();
            this.d.d(true);
            return mapD;
        } catch (Throwable th) {
            this.d.d(false);
            SSDKLog.b().d(th);
            return new HashMap<>();
        }
    }

    public void a(String str) {
        if (this.f2686b == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f2686b.a(str);
    }

    public void a(cn.sharesdk.framework.b.b.c cVar) {
        try {
            if (this.d.k()) {
                if (cVar instanceof cn.sharesdk.framework.b.b.b) {
                    a((cn.sharesdk.framework.b.b.b) cVar);
                } else if (cVar instanceof f) {
                    a((f) cVar);
                }
                if (!this.d.c()) {
                    cVar.l = null;
                }
                long jB = this.d.b();
                if (jB == 0) {
                    jB = this.f2686b.b();
                }
                cVar.e = System.currentTimeMillis() - jB;
                this.f2686b.a(cVar);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public void d() {
        boolean zA;
        try {
            String networkType = this.f2687c.getNetworkType();
            if ("none".equals(networkType) || TextUtils.isEmpty(networkType) || !this.d.k()) {
                return;
            }
            ArrayList<cn.sharesdk.framework.b.a.c> arrayListE = this.f2686b.e();
            for (int i = 0; i < arrayListE.size(); i++) {
                cn.sharesdk.framework.b.a.c cVar = arrayListE.get(i);
                if (cVar.f2691b.size() == 1) {
                    zA = a(cVar.f2690a, false);
                } else {
                    zA = a(e(cVar.f2690a), true);
                }
                if (zA) {
                    this.f2686b.a(cVar.f2691b);
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public HashMap<String, Object> e() {
        try {
            return this.f2686b.f();
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return new HashMap<>();
        }
    }

    public String b(String str) {
        if (!this.d.k()) {
            return null;
        }
        try {
            return a(str, b.BEFORE_SHARE);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return null;
        }
    }

    private void a(cn.sharesdk.framework.b.b.b bVar) throws Throwable {
        boolean zD = this.d.d();
        String str = bVar.f2702c;
        if (zD && !TextUtils.isEmpty(str)) {
            bVar.f2702c = Data.Base64AES(str, bVar.f.substring(0, 16));
        } else {
            bVar.d = null;
            bVar.f2702c = null;
        }
    }

    private void a(f fVar) throws Throwable {
        ArrayList<Bitmap> arrayList;
        ArrayList<String> arrayList2;
        int iF = this.d.f();
        boolean zD = this.d.d();
        f.a aVar = fVar.d;
        if (iF == 1) {
            int size = (aVar == null || (arrayList2 = aVar.e) == null) ? 0 : arrayList2.size();
            for (int i = 0; i < size; i++) {
                String strA = a(aVar.e.get(i), b.FINISH_SHARE);
                if (!TextUtils.isEmpty(strA)) {
                    aVar.d.add(strA);
                }
            }
            int size2 = (aVar == null || (arrayList = aVar.f) == null) ? 0 : arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String strA2 = a(aVar.f.get(i2), b.FINISH_SHARE);
                if (!TextUtils.isEmpty(strA2)) {
                    aVar.d.add(strA2);
                }
            }
        } else {
            fVar.d = null;
        }
        if (zD) {
            return;
        }
        fVar.m = null;
    }

    private String a(String str, b bVar) throws Throwable {
        double dCeil;
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            String networkType = this.f2687c.getNetworkType();
            if (!"none".equals(networkType) && !TextUtils.isEmpty(networkType)) {
                Bitmap.CompressFormat bmpFormat = BitmapHelper.getBmpFormat(str);
                float f = bVar == b.BEFORE_SHARE ? 600.0f : 200.0f;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                options.inJustDecodeBounds = false;
                int i = options.outWidth;
                int i2 = options.outHeight;
                if (i >= i2 && i2 > f) {
                    dCeil = Math.ceil(i2 / f);
                } else if (i < i2 && i > f) {
                    dCeil = Math.ceil(i / f);
                } else {
                    return d(str);
                }
                int i3 = (int) dCeil;
                if (i3 <= 0) {
                    i3 = 1;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i3;
                options2.inPurgeable = true;
                options2.inInputShareable = true;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
                bitmapDecodeFile.getHeight();
                bitmapDecodeFile.getWidth();
                File fileCreateTempFile = File.createTempFile("bm_tmp2", "." + bmpFormat.name().toLowerCase());
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bitmapDecodeFile.compress(bmpFormat, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return d(fileCreateTempFile.getAbsolutePath());
            }
        }
        return null;
    }

    public HashMap<String, Object> c(String str) {
        try {
            return this.f2686b.d(str);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return null;
        }
    }

    private String a(Bitmap bitmap, b bVar) throws Throwable {
        File fileCreateTempFile = File.createTempFile("bm_tmp", ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        return a(fileCreateTempFile.getAbsolutePath(), bVar);
    }

    private boolean a(String str, boolean z) throws Throwable {
        return this.f2686b.a(str, z);
    }

    public String a(String str, int i, boolean z, String str2) {
        String strA;
        try {
            if (this.d.k() && this.d.e()) {
                String networkType = this.f2687c.getNetworkType();
                if (!"none".equals(networkType) && !TextUtils.isEmpty(networkType)) {
                    if (z && (strA = a(str, "<a[^>]*?href[\\s]*=[\\s]*[\"']?([^'\">]+?)['\"]?>", i, str2)) != null && !strA.equals(str)) {
                        return strA;
                    }
                    String strA2 = a(str, "(http://|https://){1}[\\w\\.\\-/:\\?&%=,;\\[\\]\\{\\}`~!@#\\$\\^\\*\\(\\)_\\+\\\\\\|]+", i, str2);
                    if (strA2 != null) {
                        if (!strA2.equals(str)) {
                            return strA2;
                        }
                    }
                }
            }
            return str;
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return str;
        }
    }

    private String a(String str, String str2, int i, String str3) throws Throwable {
        HashMap<String, Object> mapA;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Pattern patternCompile = Pattern.compile(str2);
        Matcher matcher = patternCompile.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group();
            if (strGroup != null && strGroup.length() > 0) {
                arrayList.add(strGroup);
            }
        }
        if (arrayList.size() == 0 || (mapA = this.f2686b.a(str, arrayList, i, str3)) == null || mapA.size() <= 0 || !mapA.containsKey("data")) {
            return str;
        }
        ArrayList<HashMap> arrayList2 = (ArrayList) mapA.get("data");
        HashMap map = new HashMap();
        for (HashMap map2 : arrayList2) {
            map.put(String.valueOf(map2.get("source")), String.valueOf(map2.get("surl")));
        }
        Matcher matcher2 = patternCompile.matcher(str);
        StringBuilder sb = new StringBuilder();
        int iEnd = 0;
        while (matcher2.find()) {
            sb.append(str.substring(iEnd, matcher2.start()));
            sb.append((String) map.get(matcher2.group()));
            iEnd = matcher2.end();
        }
        sb.append(str.substring(iEnd, str.length()));
        String string = sb.toString();
        SSDKLog.b().i("> SERVER_SHORT_LINK_URL content after replace link ===  %s", string);
        return string;
    }

    public String a(Bitmap bitmap) {
        if (!this.d.k()) {
            return null;
        }
        try {
            return a(bitmap, b.BEFORE_SHARE);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return null;
        }
    }

    public void a(HashMap<String, Object> map) {
        try {
            this.f2686b.b(map);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }
}
