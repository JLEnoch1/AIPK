package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class x35 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f27643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakReference<Future<?>> f27644b;

    public static String a(NetworkInfo networkInfo) {
        int subtype;
        try {
            subtype = networkInfo.getSubtype();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
        if (subtype == 20) {
            return "5G";
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                String subtypeName = networkInfo.getSubtypeName();
                if (TextUtils.isEmpty(subtypeName)) {
                    return "";
                }
                if (!"TD-SCDMA".equalsIgnoreCase(subtypeName) && !"WCDMA".equalsIgnoreCase(subtypeName)) {
                    if (!"CDMA2000".equalsIgnoreCase(subtypeName)) {
                        return subtypeName;
                    }
                }
                return "3G";
        }
        th.printStackTrace();
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2 A[Catch: all -> 0x0263, TRY_LEAVE, TryCatch #0 {all -> 0x0263, blocks: (B:24:0x0084, B:25:0x00a6, B:27:0x00aa, B:28:0x00e2, B:31:0x00ea, B:33:0x00ff, B:35:0x0131, B:34:0x0108, B:36:0x014e, B:38:0x0152, B:40:0x0167, B:42:0x0199, B:41:0x0170, B:43:0x01b6, B:45:0x01ba, B:46:0x01fa, B:48:0x01fe, B:50:0x0213, B:52:0x0245, B:51:0x021c), top: B:59:0x0084 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray b(Context context) {
        String strSubstring;
        String strValueOf;
        String strSubstring2;
        String strValueOf2;
        String strSubstring3;
        String strValueOf3;
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = null;
        if (context == null) {
            return null;
        }
        try {
            if (g(context, "android.permission.ACCESS_FINE_LOCATION")) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator)) {
                    try {
                        networkOperator.substring(0, 3);
                        networkOperator.substring(3);
                    } catch (Throwable unused) {
                    }
                }
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                if (allCellInfo != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        if (cellInfo.isRegistered()) {
                            int i = Build.VERSION.SDK_INT;
                            if (i < 29) {
                                if (cellInfo instanceof CellInfoLte) {
                                    JSONObject jSONObject = new JSONObject();
                                    CellIdentityLte cellIdentity = ((CellInfoLte) cellInfo).getCellIdentity();
                                    int pci = cellIdentity.getPci();
                                    int tac = cellIdentity.getTac();
                                    if (i >= 28) {
                                        strSubstring3 = cellIdentity.getMncString();
                                        strValueOf3 = cellIdentity.getMccString();
                                    } else {
                                        strSubstring3 = (RobotMsgType.WELCOME + String.valueOf(cellIdentity.getMnc())).substring(r4.length() - 2);
                                        strValueOf3 = String.valueOf(cellIdentity.getMcc());
                                    }
                                    jSONObject.put("nt", "Lte");
                                    jSONObject.put("pci", pci);
                                    jSONObject.put("tac", tac);
                                    jSONObject.put(DispatchConstants.MNC, strSubstring3);
                                    jSONObject.put("mcc", strValueOf3);
                                    jSONObject.put("ts", System.currentTimeMillis());
                                    jSONArray.put(jSONObject);
                                } else if (cellInfo instanceof CellInfoWcdma) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                                    int cid = cellIdentity2.getCid();
                                    int lac = cellIdentity2.getLac();
                                    if (i >= 28) {
                                        strSubstring2 = cellIdentity2.getMncString();
                                        strValueOf2 = cellIdentity2.getMccString();
                                    } else {
                                        strSubstring2 = (RobotMsgType.WELCOME + String.valueOf(cellIdentity2.getMnc())).substring(r4.length() - 2);
                                        strValueOf2 = String.valueOf(cellIdentity2.getMcc());
                                    }
                                    jSONObject2.put("nt", "Wcdma");
                                    jSONObject2.put("cid", cid);
                                    jSONObject2.put("lac", lac);
                                    jSONObject2.put(DispatchConstants.MNC, strSubstring2);
                                    jSONObject2.put("mcc", strValueOf2);
                                    jSONObject2.put("ts", System.currentTimeMillis());
                                    jSONArray.put(jSONObject2);
                                } else if (cellInfo instanceof CellInfoCdma) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    CellIdentityCdma cellIdentity3 = ((CellInfoCdma) cellInfo).getCellIdentity();
                                    int basestationId = cellIdentity3.getBasestationId();
                                    int networkId = cellIdentity3.getNetworkId();
                                    int systemId = cellIdentity3.getSystemId();
                                    jSONObject3.put("nt", "Cdma");
                                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_BID, basestationId);
                                    jSONObject3.put("nid", networkId);
                                    jSONObject3.put("sid", systemId);
                                    jSONObject3.put(DispatchConstants.MNC, RobotMsgType.LINK);
                                    jSONObject3.put("mcc", "460");
                                    jSONObject3.put("ts", System.currentTimeMillis());
                                    jSONArray.put(jSONObject3);
                                } else if (cellInfo instanceof CellInfoGsm) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    CellIdentityGsm cellIdentity4 = ((CellInfoGsm) cellInfo).getCellIdentity();
                                    int cid2 = cellIdentity4.getCid();
                                    int lac2 = cellIdentity4.getLac();
                                    if (i >= 28) {
                                        strSubstring = cellIdentity4.getMncString();
                                        strValueOf = cellIdentity4.getMccString();
                                    } else {
                                        strSubstring = (RobotMsgType.WELCOME + String.valueOf(cellIdentity4.getMnc())).substring(r4.length() - 2);
                                        strValueOf = String.valueOf(cellIdentity4.getMcc());
                                    }
                                    jSONObject4.put("nt", "Gsm");
                                    jSONObject4.put("cid", cid2);
                                    jSONObject4.put("lac", lac2);
                                    jSONObject4.put(DispatchConstants.MNC, strSubstring);
                                    jSONObject4.put("mcc", strValueOf);
                                    jSONObject4.put("ts", System.currentTimeMillis());
                                    jSONArray.put(jSONObject4);
                                }
                                jSONArray2 = null;
                            } else {
                                if (cellInfo instanceof CellInfoNr) {
                                    JSONObject jSONObject5 = new JSONObject();
                                    CellIdentityNr cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                                    int pci2 = cellIdentityNr.getPci();
                                    long nci = cellIdentityNr.getNci();
                                    int tac2 = cellIdentityNr.getTac();
                                    String mncString = cellIdentityNr.getMncString();
                                    String mccString = cellIdentityNr.getMccString();
                                    try {
                                        jSONObject5.put("nt", "Nr");
                                        jSONObject5.put("pci", pci2);
                                        jSONObject5.put("nci", nci);
                                        jSONObject5.put("tac", tac2);
                                        jSONObject5.put(DispatchConstants.MNC, mncString);
                                        jSONObject5.put("mcc", mccString);
                                        jSONObject5.put("ts", System.currentTimeMillis());
                                        jSONArray.put(jSONObject5);
                                    } catch (Throwable unused2) {
                                        return null;
                                    }
                                } else if (cellInfo instanceof CellInfoTdscdma) {
                                    JSONObject jSONObject6 = new JSONObject();
                                    CellIdentityTdscdma cellIdentity5 = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                                    int cid3 = cellIdentity5.getCid();
                                    int lac3 = cellIdentity5.getLac();
                                    String mncString2 = cellIdentity5.getMncString();
                                    String mccString2 = cellIdentity5.getMccString();
                                    jSONObject6.put("nt", "Tdscdma");
                                    jSONObject6.put("cid", cid3);
                                    jSONObject6.put("lac", lac3);
                                    jSONObject6.put(DispatchConstants.MNC, mncString2);
                                    jSONObject6.put("mcc", mccString2);
                                    jSONObject6.put("ts", System.currentTimeMillis());
                                    jSONArray.put(jSONObject6);
                                }
                                jSONArray2 = null;
                            }
                        }
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused3) {
            return jSONArray2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.json.JSONArray] */
    public static JSONArray c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            try {
                if (jSONObject != 0 && jSONObject2 != null) {
                    JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
                    if (jSONObject2.length() > 0) {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject3.put(next, jSONObject2.get(next));
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject3);
                    jSONObject = jSONArray;
                } else {
                    if (jSONObject != 0) {
                        JSONArray jSONArray2 = new JSONArray();
                        try {
                            jSONArray2.put((Object) jSONObject);
                            return jSONArray2;
                        } catch (Throwable unused) {
                            return jSONArray2;
                        }
                    }
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(jSONObject2);
                    jSONObject = jSONArray3;
                }
            } catch (Throwable unused2) {
            }
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.e("efs.util.file", "safe close error", th);
            }
        }
    }

    public static void e(JSONObject jSONObject, String str, String str2) throws Exception {
        GZIPOutputStream gZIPOutputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        boolean z;
        String string = jSONObject.toString();
        byte[] bytes = str2.getBytes();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bytes2 = string.getBytes();
        InputStream inputStream = null;
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bytes2);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            gZIPOutputStream = null;
        }
        qd5.c(gZIPOutputStream);
        byte[] bArrI = i(byteArrayOutputStream.toByteArray(), bytes);
        SystemClock.elapsedRealtime();
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
                httpURLConnection.addRequestProperty("appkey", str2);
                if (TextUtils.isEmpty(jSONObject.optString("uuid"))) {
                    z = true;
                } else {
                    httpURLConnection.addRequestProperty("Rich-Resp-Code", "1");
                    z = false;
                }
                httpURLConnection.setFixedLengthStreamingMode(bArrI.length);
                httpURLConnection.setDoOutput(true);
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArrI);
                    int responseCode = httpURLConnection.getResponseCode();
                    inputStream = responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byteArrayOutputStream.reset();
                    if (inputStream != null) {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                    }
                    qd5.c(outputStream);
                    qd5.c(inputStream);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused3) {
                    }
                    if (responseCode == 200) {
                        byte[] bArrI2 = i(byteArrayOutputStream.toByteArray(), bytes);
                        byteArrayOutputStream.reset();
                        if (z) {
                            f(bArrI2, byteArrayOutputStream);
                            byteArrayOutputStream.toString();
                        } else {
                            new String(bArrI2);
                        }
                    }
                    if (responseCode == 200) {
                        return;
                    }
                    throw new Exception("response code " + responseCode);
                } catch (Throwable th) {
                    th = th;
                    qd5.c(outputStream);
                    qd5.c(inputStream);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            outputStream = null;
        }
    }

    public static void f(byte[] bArr, OutputStream outputStream) {
        GZIPInputStream gZIPInputStream;
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i == -1) {
                        break;
                    } else {
                        outputStream.write(bArr2, 0, i);
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            gZIPInputStream = null;
        }
        qd5.c(gZIPInputStream);
    }

    public static boolean g(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    public static boolean h(File file, byte[] bArr, boolean z) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file, z);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                d(fileOutputStream);
                return true;
            } catch (Throwable th) {
                th = th;
                try {
                    Log.e("efs.util.file", "write file error, filename is " + file.getName(), th);
                    d(fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    d(fileOutputStream);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static byte[] i(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) ((bArr[i] ^ bArr2[i % bArr2.length]) ^ (i & 255));
            }
        }
        return bArr;
    }

    public static Boolean j() {
        Boolean bool = Boolean.FALSE;
        try {
            UMLog uMLog = UMConfigure.umDebugLog;
            Method declaredMethod = UMConfigure.class.getDeclaredMethod("isInForeground", new Class[0]);
            if (declaredMethod == null) {
                return bool;
            }
            declaredMethod.setAccessible(true);
            return (Boolean) declaredMethod.invoke(UMConfigure.class, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            return bool;
        }
    }

    public static JSONObject k(Context context) {
        LocationManager locationManager;
        String str = "network";
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!g(context, "android.permission.ACCESS_FINE_LOCATION") || !g(context, "android.permission.ACCESS_COARSE_LOCATION") || (locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG)) == null) {
                return null;
            }
            List<String> providers = locationManager.getProviders(true);
            if (providers.contains("gps")) {
                str = "gps";
            } else if (providers.contains("network")) {
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(str);
            if (lastKnownLocation != null) {
                lastKnownLocation.getLatitude();
                lastKnownLocation.getLongitude();
                double latitude = lastKnownLocation.getLatitude();
                double longitude = lastKnownLocation.getLongitude();
                double altitude = lastKnownLocation.hasAltitude() ? lastKnownLocation.getAltitude() : 0.0d;
                double speed = lastKnownLocation.hasSpeed() ? lastKnownLocation.getSpeed() : 0.0d;
                long time = lastKnownLocation.getTime();
                jSONObject.put("c_lat", latitude);
                jSONObject.put("c_lng", longitude);
                jSONObject.put("c_alt", altitude);
                jSONObject.put("c_acc", speed);
                jSONObject.put("c_lts", time);
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String l(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static JSONArray m(Context context) {
        WifiManager wifiManager;
        if (context == null || !p(context)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            WifiInfo connectionInfo = (!g(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) ? null : wifiManager.getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            String bssid = connectionInfo.getBSSID();
            String strReplace = connectionInfo.getSSID().replace("\"", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put(DispatchConstants.BSSID, bssid);
            jSONObject.put("ssid", strReplace);
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static JSONArray n(Context context) {
        List<ScanResult> scanResults;
        if (!p(context)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager != null && g(context, "android.permission.ACCESS_WIFI_STATE") && g(context, "android.permission.ACCESS_FINE_LOCATION") && (scanResults = wifiManager.getScanResults()) != null) {
                int size = scanResults.size();
                if (size > 100) {
                    size = 100;
                }
                for (int i = 0; i < size; i++) {
                    ScanResult scanResult = scanResults.get(i);
                    if (scanResult != null) {
                        String str = scanResult.BSSID;
                        String str2 = scanResult.SSID;
                        String strValueOf = String.valueOf(scanResult.level);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(DispatchConstants.BSSID, str);
                        jSONObject.put("ssid", str2);
                        jSONObject.put("rssi", strValueOf);
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String[] o(Context context) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        String[] strArr = {"", ""};
        try {
            if (g(context, "android.permission.ACCESS_WIFI_STATE") && g(context, "android.permission.ACCESS_COARSE_LOCATION") && g(context, "android.permission.ACCESS_FINE_LOCATION") && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                String ssid = connectionInfo.getSSID();
                String bssid = connectionInfo.getBSSID();
                if (ssid.length() > 2 && ssid.charAt(0) == '\"' && ssid.charAt(ssid.length() - 1) == '\"') {
                    strArr[0] = ssid.substring(1, ssid.length() - 1);
                }
                if (bssid != null) {
                    strArr[1] = bssid;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return strArr;
    }

    public static boolean p(Context context) {
        WifiManager wifiManager;
        if (context == null) {
            return false;
        }
        return 3 == ((!g(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) ? -1 : wifiManager.getWifiState());
    }
}
