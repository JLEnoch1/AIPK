package com.baidu.liantian.ac;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.liantian.LiantianReceiver;
import com.baidu.liantian.a.a;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.core.c;
import com.baidu.liantian.e;
import com.baidu.liantian.g.b;
import com.baidu.liantian.g.o;
import com.baidu.liantian.g.q;
import com.baidu.liantian.jni.Asc;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class U extends Thread {
    public static final int FROM_DAILY_ALARM = 6;
    public static final int FROM_DEFAULT = 0;
    public static final int FROM_HANDLE_REMOVE = 4;
    public static final int FROM_INIT = 1;
    public static final int FROM_INIT_ALARM = 2;
    public static final int FROM_NET_CHANGE = 3;
    public static final int FROM_OUT_FLASH = 5;
    public static final int NETWORK_TYPE_2G = 1;
    public static final int NETWORK_TYPE_3G = 2;
    public static final int NETWORK_TYPE_4G = 3;
    public static final int NETWORK_TYPE_MOBILE = 5;
    public static final int NETWORK_TYPE_UNCONNECTED = -1;
    public static final int NETWORK_TYPE_UNKNOWN = -2;
    public static final int NETWORK_TYPE_WIFI = 4;
    public static final int OUT_AES_FAIL = 8;
    public static final int OUT_FINISH = 1;
    public static final int OUT_NO_INTERNET = 3;
    public static final int OUT_NULL_APPKEY = 5;
    public static final int OUT_NULL_HOST_PKGINFO = 6;
    public static final int OUT_NULL_PLUGIN_JSON = 10;
    public static final int OUT_NULL_RESPONSE_JSON = 9;
    public static final int OUT_OTHER_THROWABLE = 11;
    public static final int OUT_PING_FAIL = 4;
    public static final int OUT_RESPONSE_EMPTY = 7;
    public static final int OUT_TIME_TOO_CLOSE = 2;
    public static final int OUT_UNSET = 0;
    public static final int TYPE_END = 1;
    public static final int TYPE_START = 0;
    public static final int UPGRADE_DECRYPT_FAIL = 7;
    public static final int UPGRADE_DOWNLOAD_FAIL = 4;
    public static final int UPGRADE_ERROR_CRASH_TIMES = 6;
    public static final int UPGRADE_LOAD_FAIL = 5;
    public static final int UPGRADE_MD5_FAIL = 8;
    public static final int UPGRADE_NETWORK_CHECK_FAIL = 3;
    public static final int UPGRADE_RESULT_EXCEPTION = 2;
    public static final int UPGRADE_RESULT_SUCCESS = 1;
    private static long sLastCheckTime = 0;
    public static boolean sMonitorNetworkWhenUpgradeNoNet = false;
    private static volatile boolean sOutGoing = false;
    private static boolean sPidRegister = false;
    public static Map<String, String> sRealtimeMd5Map = null;
    private static int sRetryDownoadHostCareApksTimesCount = 0;
    private static int sRetryPingTimesCount = 0;
    private static boolean sSetRetrmAlarm = false;
    private Context context;
    private c forHostAPP;
    private a loadedPluginDB;
    private Map<Integer, String> mCloudKeyMap;
    List<Integer> mDownloadPluginsList;
    private int mEndReason;
    private int mFrom;
    private boolean mOut;
    private Map<Integer, String> mStartKeyMap;
    private int mStartNetwork;
    List<Integer> mUnloadPluginsList;
    private Map<Integer, UpgradeResult> mUpgradeResultMap;
    private JSONObject mWholeJson;
    private e preference;
    private File tmpDir;

    private class UpgradeResult {
        int networkId;
        int resultId;

        public UpgradeResult(int i, int i2) {
            this.networkId = i;
            this.resultId = i2;
        }
    }

    public U(Context context, int i, boolean z) {
        this.mFrom = 0;
        this.mEndReason = 0;
        this.mOut = false;
        this.mCloudKeyMap = new HashMap();
        this.mUnloadPluginsList = new ArrayList();
        this.mDownloadPluginsList = new ArrayList();
        this.mUpgradeResultMap = new HashMap();
        this.mStartNetwork = -2;
        this.context = context;
        this.loadedPluginDB = a.a(context);
        this.preference = new e(context);
        this.forHostAPP = c.a(context);
        this.tmpDir = new File(context.getFilesDir(), ".tmp_liantian");
        this.mFrom = i;
        this.mOut = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePluginDownError(ApkInfo apkInfo, File file, int i, List<Integer> list) {
        Map<Integer, UpgradeResult> map = this.mUpgradeResultMap;
        if (map != null && !map.keySet().contains(Integer.valueOf(apkInfo.key))) {
            this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(i, 8));
        }
        int i2 = this.mFrom;
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            if (list != null && list.contains(Integer.valueOf(apkInfo.key)) && !sSetRetrmAlarm) {
                sSetRetrmAlarm = true;
                b.a(this.context, sRetryDownoadHostCareApksTimesCount, false);
                sRetryDownoadHostCareApksTimesCount++;
            }
            if (!sMonitorNetworkWhenUpgradeNoNet) {
                IntentFilter intentFilter = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
                LiantianReceiver liantianReceiver = com.baidu.liantian.g.e.g;
                if (liantianReceiver == null) {
                    com.baidu.liantian.g.e.g = new LiantianReceiver().a();
                } else {
                    liantianReceiver.a();
                }
                com.baidu.liantian.g.e.a(this.context, com.baidu.liantian.g.e.g, intentFilter);
                sMonitorNetworkWhenUpgradeNoNet = true;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = this.preference;
        long jCurrentTimeMillis2 = eVar.f3934a.getLong("pu_ap_fd", 0L);
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            eVar.d();
        }
        if (jCurrentTimeMillis - jCurrentTimeMillis2 > 86400000) {
            HashMap map2 = new HashMap();
            if (com.baidu.liantian.g.e.e(this.context)) {
                map2.put("0", Integer.valueOf(this.preference.e() + 1));
                map2.put("1", Integer.valueOf(this.preference.f()));
            } else {
                map2.put("0", Integer.valueOf(this.preference.e()));
                map2.put("1", Integer.valueOf(this.preference.f() + 1));
            }
            this.preference.a(0);
            this.preference.b(0);
            this.preference.d();
            com.baidu.liantian.g.e.a(this.context, "1003116", map2);
        } else if (com.baidu.liantian.g.e.e(this.context)) {
            e eVar2 = this.preference;
            eVar2.a(eVar2.e() + 1);
        } else {
            e eVar3 = this.preference;
            eVar3.b(eVar3.f() + 1);
        }
        com.baidu.liantian.b.a();
        file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handlePluginDownload(ApkInfo apkInfo, File file, File file2, int i) {
        try {
            if (file.exists()) {
                file.delete();
            }
            if ("com.baidu.input_huawei".equals(this.context.getPackageName()) && !this.preference.A()) {
                return false;
            }
            boolean zA = new o(this.context).a(apkInfo.downloadURL, file);
            com.baidu.liantian.b.a();
            if (zA) {
                if (file2.exists()) {
                    com.baidu.liantian.b.a();
                    file2.delete();
                }
                Asc asc = new Asc();
                byte[] bytes = apkInfo.signMD5.substring(0, apkInfo.signMD5.length() / 2).getBytes("utf-8");
                com.baidu.liantian.g.e.e(AgooConstants.ACK_PACK_NULL);
                if (com.baidu.liantian.g.a.a(file, file2, bytes) != 0) {
                    com.baidu.liantian.b.a();
                    if (file2.exists()) {
                        file2.delete();
                    }
                    com.baidu.liantian.g.e.e(AgooConstants.ACK_FLAG_NULL);
                    if (asc.df(file.getAbsolutePath(), file2.getAbsolutePath(), bytes) != 0) {
                        com.baidu.liantian.g.e.e(AgooConstants.ACK_PACK_NOBIND);
                        com.baidu.liantian.b.a();
                        Map<Integer, UpgradeResult> map = this.mUpgradeResultMap;
                        if (map != null && !map.keySet().contains(Integer.valueOf(apkInfo.key))) {
                            this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(i, 7));
                        }
                        zA = false;
                    }
                }
            } else {
                Map<Integer, UpgradeResult> map2 = this.mUpgradeResultMap;
                if (map2 != null && !map2.keySet().contains(Integer.valueOf(apkInfo.key))) {
                    this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(i, 4));
                }
            }
            com.baidu.liantian.b.a();
            String strA = q.a(file2);
            com.baidu.liantian.b.a();
            file.delete();
            if (zA) {
                if (apkInfo.apkMD5.equals(strA)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011b A[Catch: all -> 0x01e5, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c A[Catch: all -> 0x01e5, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016c A[Catch: all -> 0x01e5, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0177 A[Catch: all -> 0x01e5, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c1 A[Catch: all -> 0x01e5, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e1 A[Catch: all -> 0x01e5, TRY_LEAVE, TryCatch #1 {all -> 0x01e5, blocks: (B:3:0x0008, B:5:0x0026, B:7:0x0030, B:9:0x0034, B:11:0x0044, B:13:0x0055, B:15:0x005d, B:16:0x0062, B:18:0x00b8, B:20:0x00c4, B:24:0x00d3, B:26:0x00d7, B:37:0x011b, B:73:0x01e1, B:40:0x0126, B:42:0x0133, B:44:0x013d, B:47:0x0144, B:49:0x014c, B:51:0x0156, B:52:0x0164, B:54:0x016c, B:57:0x0177, B:60:0x017f, B:62:0x018b, B:64:0x0198, B:65:0x01a9, B:69:0x01c1, B:71:0x01d6, B:66:0x01b1, B:27:0x00ea, B:29:0x00f6, B:31:0x0106, B:33:0x0113, B:21:0x00cb), top: B:104:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handlePluginUpgrade(final com.baidu.liantian.core.ApkInfo r19) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.ac.U.handlePluginUpgrade(com.baidu.liantian.core.ApkInfo):void");
    }

    private void handleThreadEnd(String str) {
        try {
            e eVar = this.preference;
            eVar.g(eVar.w() + 1);
            int i = this.mEndReason;
            if (i != 0) {
                e eVar2 = this.preference;
                eVar2.a(1, i, eVar2.a(1, i) + 1);
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        try {
            HashMap map = new HashMap();
            Map<Integer, String> map2 = this.mStartKeyMap;
            if (map2 != null) {
                map.put("1", map2.keySet());
                map.put("2", this.mStartKeyMap.values());
            }
            map.put("3", Integer.valueOf(this.mFrom));
            Map<Integer, String> map3 = this.mCloudKeyMap;
            if (map3 != null) {
                map.put("4", map3.keySet());
                map.put("5", this.mCloudKeyMap.values());
            }
            List<Integer> list = this.mUnloadPluginsList;
            if (list != null) {
                map.put(GlobalSetting.NATIVE_UNIFIED_AD, list);
            }
            List<Integer> list2 = this.mDownloadPluginsList;
            if (list2 != null) {
                map.put(GlobalSetting.UNIFIED_BANNER_AD, list2);
            }
            if (this.mUpgradeResultMap != null) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<Integer, UpgradeResult> entry : this.mUpgradeResultMap.entrySet()) {
                    JSONObject jSONObject2 = new JSONObject();
                    int iIntValue = entry.getKey().intValue();
                    UpgradeResult value = entry.getValue();
                    if (value != null) {
                        jSONObject2.put("1", value.networkId);
                        jSONObject2.put("0", value.resultId);
                    }
                    jSONObject.put(String.valueOf(iIntValue), jSONObject2);
                }
                map.put("8", jSONObject);
            }
            Map<Integer, String> mapB = this.loadedPluginDB.b();
            map.put("9", mapB.keySet());
            map.put(AgooConstants.ACK_REMOVE_PACKAGE, mapB.values());
            map.put(AgooConstants.ACK_BODY_NULL, Integer.valueOf(this.mEndReason));
            if (!TextUtils.isEmpty(str)) {
                map.put(AgooConstants.ACK_PACK_NULL, str.replace("\n", "").replace("\t", "").replace("\r", ""));
            }
            map.put(AgooConstants.ACK_FLAG_NULL, Integer.valueOf(this.mStartNetwork));
            map.put(AgooConstants.ACK_PACK_NOBIND, Integer.valueOf(com.baidu.liantian.g.e.k(this.context)));
            com.baidu.liantian.g.e.a(this.context, "1003129", map);
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e4 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:26:0x00ce, B:28:0x00e4, B:29:0x00ee), top: B:33:0x00ce }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleThreadStart() {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.ac.U.handleThreadStart():void");
    }

    private void pluginUpdate(File file, ApkInfo apkInfo, int i) {
        com.baidu.liantian.g.e.a(file.getAbsolutePath(), true);
        if (this.preference.c()) {
            File file2 = new File(this.context.getFilesDir(), ".b_liantian");
            if (!file2.exists()) {
                file2.mkdir();
            }
            File file3 = new File(file2, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName);
            com.baidu.liantian.g.e.a(file, file3);
            com.baidu.liantian.c.a(this.context, apkInfo.key, file, file3);
        }
        apkInfo.pkgPath = file.getAbsolutePath();
        String str = "before update, time=" + System.currentTimeMillis() + ", downloadAPK path:" + file.getAbsolutePath() + ", exists=" + file.exists() + ", canRead=" + file.canRead() + ", isFile=" + file.isFile() + ",length" + file.length();
        new StringBuilder("before update, time=" + System.currentTimeMillis() + ", ");
        ApkInfo apkInfoA = this.loadedPluginDB.a(apkInfo.key);
        if (apkInfoA != null) {
            File file4 = new File(apkInfoA.pkgPath);
            StringBuilder sb = new StringBuilder("origAPK path:");
            sb.append(file4.getAbsolutePath());
            sb.append(", exists=");
            sb.append(file4.exists());
            sb.append(", canRead=");
            sb.append(file4.canRead());
            sb.append(", isFile=");
            sb.append(file4.isFile());
            sb.append(",length");
            sb.append(file4.length());
        }
        boolean zA = this.forHostAPP.a(apkInfo, str);
        com.baidu.liantian.b.a();
        this.loadedPluginDB.a(apkInfo.key + ExceptionCode.CRASH_EXCEPTION, apkInfo.versionName);
        if (!zA) {
            Map<Integer, UpgradeResult> map = this.mUpgradeResultMap;
            if (map == null || map.keySet().contains(Integer.valueOf(apkInfo.key))) {
                return;
            }
            this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(i, 5));
            return;
        }
        int iG = this.loadedPluginDB.g(apkInfo.key);
        com.baidu.liantian.b.a();
        if (iG < 3 && iG != -1) {
            this.loadedPluginDB.b(apkInfo.key, iG + 1);
        }
        Map<Integer, UpgradeResult> map2 = this.mUpgradeResultMap;
        if (map2 != null) {
            map2.put(Integer.valueOf(apkInfo.key), new UpgradeResult(i, 1));
        }
    }

    public void handleWork(Context context, Intent intent) {
        this.context = context;
        this.loadedPluginDB = a.a(context);
        this.preference = new e(context);
        this.tmpDir = new File(context.getFilesDir(), ".tmp_liantian");
        this.forHostAPP = c.a(context);
        this.mFrom = intent.getIntExtra(RemoteMessageConst.FROM, 0);
        com.baidu.liantian.b.a();
        start();
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04b6 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04c0 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04d8 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0550 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0567 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x056c A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05e3 A[Catch: all -> 0x07da, TryCatch #17 {, blocks: (B:17:0x0018, B:21:0x002c, B:23:0x0030, B:25:0x003b, B:27:0x003f, B:28:0x0044, B:39:0x0056, B:41:0x005e, B:42:0x0064, B:56:0x010a, B:60:0x0120, B:62:0x0124, B:63:0x0126, B:65:0x0134, B:67:0x0142, B:71:0x014e, B:73:0x0158, B:75:0x015c, B:79:0x016c, B:80:0x016f, B:82:0x0177, B:83:0x017f, B:85:0x0183, B:89:0x018b, B:94:0x01a9, B:96:0x01b4, B:98:0x01c3, B:100:0x01d0, B:102:0x01d4, B:103:0x01d7, B:104:0x01da, B:105:0x01e1, B:97:0x01c0, B:91:0x018f, B:93:0x019b, B:106:0x01e2, B:108:0x01f2, B:122:0x0270, B:121:0x026d, B:123:0x0272, B:125:0x02ae, B:127:0x02b2, B:128:0x02b6, B:129:0x02bd, B:130:0x02be, B:131:0x02c2, B:133:0x02c8, B:135:0x02e3, B:136:0x02ea, B:138:0x02fe, B:139:0x0302, B:141:0x0315, B:142:0x031c, B:144:0x0322, B:146:0x0328, B:148:0x032f, B:149:0x0333, B:153:0x033f, B:157:0x034d, B:159:0x0355, B:161:0x036a, B:165:0x0383, B:207:0x0480, B:208:0x0484, B:212:0x0498, B:217:0x04a6, B:221:0x04b2, B:223:0x04b6, B:224:0x04b8, B:226:0x04c0, B:227:0x04d0, B:229:0x04d8, B:233:0x04e5, B:235:0x04f4, B:237:0x04fc, B:239:0x0506, B:240:0x0514, B:242:0x051a, B:243:0x0529, B:246:0x0534, B:248:0x0550, B:249:0x0561, B:251:0x0567, B:253:0x056c, B:255:0x057c, B:258:0x0582, B:261:0x0590, B:263:0x0596, B:264:0x059d, B:267:0x05a9, B:268:0x05af, B:270:0x05b8, B:277:0x05df, B:273:0x05c7, B:275:0x05cf, B:276:0x05da, B:278:0x05e3, B:280:0x05ee, B:216:0x04a4, B:282:0x0601, B:284:0x0609, B:285:0x060c, B:286:0x0616, B:288:0x061c, B:290:0x062c, B:292:0x0630, B:293:0x0639, B:295:0x0643, B:296:0x0665, B:298:0x066b, B:300:0x0675, B:301:0x067c, B:302:0x067f, B:303:0x0693, B:305:0x0699, B:307:0x06a5, B:309:0x06ad, B:311:0x06b8, B:313:0x06be, B:316:0x06c8, B:318:0x06db, B:319:0x06de, B:321:0x0708, B:322:0x070b, B:328:0x0755, B:323:0x0713, B:325:0x0726, B:327:0x0749, B:334:0x0773, B:329:0x0760, B:331:0x0766, B:333:0x0770, B:335:0x0777, B:350:0x0795, B:359:0x07c1, B:361:0x07c5, B:363:0x07ca, B:364:0x07d1, B:365:0x07d2, B:366:0x07d9, B:355:0x079f, B:357:0x07af, B:358:0x07ba, B:59:0x0115, B:55:0x0107, B:213:0x049a, B:43:0x0066, B:53:0x0100, B:48:0x00f4, B:44:0x00ee, B:49:0x00fa, B:77:0x0160, B:111:0x0215, B:112:0x0224, B:114:0x0234, B:119:0x025d, B:115:0x0239, B:118:0x0245), top: B:451:0x0018, outer: #19, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void run() {
        /*
            Method dump skipped, instruction units count: 2142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.ac.U.run():void");
    }

    public U(Context context, int i, boolean z, JSONObject jSONObject) {
        this.mFrom = 0;
        this.mEndReason = 0;
        this.mOut = false;
        this.mCloudKeyMap = new HashMap();
        this.mUnloadPluginsList = new ArrayList();
        this.mDownloadPluginsList = new ArrayList();
        this.mUpgradeResultMap = new HashMap();
        this.mStartNetwork = -2;
        this.context = context;
        this.loadedPluginDB = a.a(context);
        this.preference = new e(context);
        this.forHostAPP = c.a(context);
        this.tmpDir = new File(context.getFilesDir(), ".tmp_liantian");
        this.mFrom = i;
        this.mOut = z;
        this.mWholeJson = jSONObject;
    }

    public U() {
        this.mFrom = 0;
        this.mEndReason = 0;
        this.mOut = false;
        this.mCloudKeyMap = new HashMap();
        this.mUnloadPluginsList = new ArrayList();
        this.mDownloadPluginsList = new ArrayList();
        this.mUpgradeResultMap = new HashMap();
        this.mStartNetwork = -2;
    }
}
