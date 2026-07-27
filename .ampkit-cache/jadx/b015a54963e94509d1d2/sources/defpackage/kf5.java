package defpackage;

import android.content.Context;
import android.os.Build;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.facebook.stetho.dumpapp.Framer;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class kf5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f23343a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f23344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f23345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f23346c;
        public final /* synthetic */ String d;

        public a(Context context, int i, int i2, String str) {
            this.f23344a = context;
            this.f23345b = i;
            this.f23346c = i2;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                TreeSet treeSet = new TreeSet();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    int i = 0;
                    byte[] bArr = {18, -119, 31, 22, 8, Framer.STDIN_FRAME_PREFIX, 8, 26, 5, 10, 98, 78, -51, 47, -125, 34, 17, 108, -112, -104, Framer.STDIN_REQUEST_FRAME_PREFIX, 34, Framer.EXIT_FRAME_PREFIX, 61, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, -111, -20, 110, -108, -32, -28, 88, -5, 69, -26, Framer.EXIT_FRAME_PREFIX, -36, 5, -77, -46, 29, 24, -115, -118, -9, -108, -86, -17, 34, 115, -123, 93, 53, 118, 64, 48, -101, -83, -59, -99, 36, 69, -104, 51, -126, 8, -18, 79, -115, -16, 84, -49, 72, 66, Framer.STDOUT_FRAME_PREFIX, 93, -22, -127, -47, -59, -86, ei.l, -12, -100, -12, 53, 85, 37, -75, -30, 31, 44, -83, 99, -108, -92, -127, -32, 87, -61, -83, -90, 123, -98, -32, -60, 77, 113, -60, 101, 81, 57, -72, -86, 28, -74, 88, 35, -118, -22, -74, -29, -103, -86, -25, 19, -78, 62, 28, -100, -68, 1, 35, -68, 58, -100, 29, 5, -10, -95, 20, 98, 124, -40, 99, -100, 8, -126, -10, 79, -31, -42, -114, 12, 27, -102, 114, -107, -35, 82, 21, 97, -9, 39, -20, 123, -37, -68, -78, -89, ei.k, 3, 21, 21, 12, 40, ei.l, 29};
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 187);
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT);
                    x35.i(bArrCopyOf, bArrCopyOfRange);
                    x35.f(bArrCopyOf, byteArrayOutputStream2);
                    JSONObject jSONObject = new JSONObject(byteArrayOutputStream2.toString());
                    Object objB = ah5.b(jSONObject.optString(bt.aD), jSONObject.optString("p"), null, this.f23344a, null);
                    if (1 == this.f23345b) {
                        Object objB2 = ah5.b(jSONObject.optString("m"), jSONObject.optString("q"), new Class[]{ah5.a(jSONObject.optString(bt.aA)), Integer.TYPE}, objB, new Object[]{ah5.c(jSONObject.optString(bt.aA), new Class[]{String.class}, new Object[]{jSONObject.optString(bt.at)}), 0});
                        if (objB2 instanceof List) {
                            Field fieldF = ah5.f(jSONObject.optString("r"), jSONObject.optString("s"));
                            Field fieldF2 = ah5.f(jSONObject.optString("t"), jSONObject.optString("n"));
                            Iterator it = ((List) objB2).iterator();
                            while (it.hasNext()) {
                                Object objD = ah5.d(fieldF2, ah5.d(fieldF, it.next()));
                                if (objD != null) {
                                    treeSet.add((String) objD);
                                }
                            }
                        }
                    } else {
                        Object objB3 = ah5.b(jSONObject.optString("m"), jSONObject.optString(bt.aF), new Class[]{Integer.TYPE}, objB, new Object[]{0});
                        if (objB3 instanceof List) {
                            Field fieldF3 = ah5.f(jSONObject.optString("v"), jSONObject.optString("n"));
                            Iterator it2 = ((List) objB3).iterator();
                            while (it2.hasNext()) {
                                Object objD2 = ah5.d(fieldF3, it2.next());
                                if (objD2 != null) {
                                    treeSet.add((String) objD2);
                                }
                            }
                        }
                    }
                    if (treeSet.isEmpty()) {
                        qd5.c(byteArrayOutputStream2);
                        return;
                    }
                    if (objB == null) {
                        qd5.c(byteArrayOutputStream2);
                        return;
                    }
                    ArrayList<JSONArray> arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it3 = treeSet.iterator();
                    int i2 = 0;
                    while (it3.hasNext()) {
                        Object objA = qd5.a(objB, (String) it3.next(), 0);
                        if (objA != null) {
                            qe5 qe5Var = new qe5(objB, objA);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(bt.at, qe5Var.f25535b);
                            jSONObject2.put("p", qe5Var.f25534a);
                            jSONObject2.put("v", qe5Var.f25536c);
                            jSONObject2.put("t", qe5Var.f);
                            jSONObject2.put(bt.aA, qe5Var.d);
                            jSONObject2.put(bt.aF, qe5Var.e);
                            jSONArray.put(jSONObject2);
                            i2++;
                            if (jSONArray.length() == this.f23346c) {
                                arrayList.add(jSONArray);
                                jSONArray = new JSONArray();
                            }
                        }
                    }
                    if (jSONArray.length() > 0) {
                        arrayList.add(jSONArray);
                    }
                    if (arrayList.isEmpty()) {
                        qd5.c(byteArrayOutputStream2);
                        return;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(bt.af, UMUtils.getZid(this.f23344a));
                    jSONObject3.put("appkey", this.d);
                    jSONObject3.put(bt.g, UMUtils.getUMId(this.f23344a));
                    jSONObject3.put("v", "3.0");
                    jSONObject3.put("sdk_v", "1.1.4");
                    jSONObject3.put("os_v", Build.VERSION.RELEASE);
                    jSONObject3.put("brand", qd5.e());
                    jSONObject3.put(Constants.KEY_MODEL, qd5.f());
                    Object string = UUID.randomUUID().toString();
                    jSONObject3.put("uuid", string);
                    jSONObject3.put("smart_id", string);
                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SRC, "risk");
                    jSONObject3.put(Constants.KEY_IMEI, DeviceConfig.getImeiNew(this.f23344a));
                    try {
                        jSONObject3.put("oaid", DeviceConfig.getOaid(this.f23344a));
                    } catch (Throwable unused) {
                    }
                    try {
                        jSONObject3.put("idfa", DeviceConfig.getIdfa(this.f23344a));
                    } catch (Throwable unused2) {
                    }
                    jSONObject3.put("android_id", DeviceConfig.getAndroidId(this.f23344a));
                    jSONObject3.put("pkg", this.f23344a.getPackageName());
                    jSONObject3.put("app_v", UMUtils.getAppVersionName(this.f23344a));
                    jSONObject3.put("board", qd5.b());
                    try {
                        Locale locale = UMUtils.getLocale(this.f23344a);
                        if (locale != null) {
                            jSONObject3.put("os_lang", locale.getLanguage());
                        }
                    } catch (Throwable unused3) {
                    }
                    jSONObject3.put("c_ts", System.currentTimeMillis());
                    jSONObject3.put("total", i2);
                    try {
                        jSONObject3.put("os_i", Build.VERSION.SDK_INT);
                        jSONObject3.put("os_t", this.f23344a.getApplicationInfo().targetSdkVersion);
                        jSONObject3.put("grant", qd5.d(this.f23344a) ? 1 : 0);
                    } catch (Throwable unused4) {
                    }
                    try {
                        jSONObject3.put("os", AnalyticsConstants.SDK_TYPE);
                        Object[] networkAccessMode = DeviceConfig.getNetworkAccessMode(this.f23344a);
                        if ("Wi-Fi".equals(networkAccessMode[0])) {
                            jSONObject3.put(bt.Q, "wifi");
                        } else if ("2G/3G".equals(networkAccessMode[0])) {
                            jSONObject3.put(bt.Q, "2G/3G");
                        } else {
                            jSONObject3.put(bt.Q, "unknown");
                        }
                        if (!"".equals(networkAccessMode[1])) {
                            jSONObject3.put("sub_access", networkAccessMode[1]);
                        }
                        jSONObject3.put(bt.s, DeviceConfig.getAppName(this.f23344a));
                    } catch (Throwable unused5) {
                    }
                    try {
                        String[] strArrSplit = kf5.this.f23343a.optString("sdk").split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                        JSONArray jSONArray2 = new JSONArray();
                        for (String str : strArrSplit) {
                            jSONArray2.put(str);
                        }
                        jSONObject3.put("sdk", jSONArray2);
                        jSONObject3.put(com.umeng.ccg.a.u, kf5.this.f23343a.optString(com.umeng.ccg.a.u));
                        jSONObject3.put(com.umeng.ccg.a.v, kf5.this.f23343a.optString(com.umeng.ccg.a.v));
                        String strOptString = kf5.this.f23343a.optString("actionName");
                        JSONArray jSONArray3 = new JSONArray(kf5.this.f23343a.optString(com.umeng.ccg.a.w));
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put(strOptString, jSONArray3);
                        jSONObject3.put(com.umeng.ccg.a.w, jSONObject4);
                    } catch (Throwable unused6) {
                    }
                    int size = arrayList.size();
                    for (JSONArray jSONArray4 : arrayList) {
                        i++;
                        jSONObject3.put(com.umeng.ccg.a.y, i);
                        jSONObject3.put("batch_num", size);
                        jSONObject3.put("batch_pkg_num", jSONArray4.length());
                        jSONObject3.put("apl", jSONArray4);
                        try {
                            x35.e(jSONObject3, "https://yumao.puata.info/cc_info", this.d);
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    qd5.c(byteArrayOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.getMessage();
                    } finally {
                        qd5.c(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public kf5(JSONObject jSONObject) {
        this.f23343a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f23343a == null) {
            return;
        }
        try {
            Context context = x35.f27643a;
            String appkey = UMUtils.getAppkey(context);
            int iMax = Math.max(this.f23343a.optInt(com.umeng.ccg.a.y, 300), 100);
            int iOptInt = this.f23343a.optInt(com.umeng.ccg.a.z, 1);
            if (iOptInt == 1 || iOptInt == 2) {
                rg5.c(new a(context, iOptInt, iMax, appkey), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }
}
