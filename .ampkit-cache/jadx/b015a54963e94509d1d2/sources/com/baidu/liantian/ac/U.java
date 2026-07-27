package com.baidu.liantian.ac;

import android.accounts.NetworkErrorException;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.liantian.LiantianReceiver;
import com.baidu.liantian.LiantianService;
import com.baidu.liantian.a.a;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.core.c;
import com.baidu.liantian.core.f;
import com.baidu.liantian.core.i;
import com.baidu.liantian.e;
import com.baidu.liantian.g.b;
import com.baidu.liantian.g.o;
import com.baidu.liantian.g.q;
import com.baidu.liantian.jni.Asc;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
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
    */
    private void handlePluginUpgrade(final ApkInfo apkInfo) {
        boolean z;
        boolean zHandlePluginDownload;
        File file;
        boolean z2;
        boolean z3;
        boolean z4;
        File file2;
        try {
            final int iK = com.baidu.liantian.g.e.k(this.context);
            Objects.toString(apkInfo);
            com.baidu.liantian.b.a();
            final List<Integer> listQ = this.preference.q();
            if (!listQ.contains(Integer.valueOf(apkInfo.key)) && !com.baidu.liantian.g.e.a(this.context, apkInfo.network)) {
                Map<Integer, UpgradeResult> map = this.mUpgradeResultMap;
                if (map == null || map.keySet().contains(Integer.valueOf(apkInfo.key))) {
                    return;
                }
                this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(iK, 3));
                return;
            }
            if (!this.tmpDir.exists()) {
                this.tmpDir.mkdir();
            }
            ApkInfo apkInfoA = this.loadedPluginDB.a(apkInfo.key + ExceptionCode.CRASH_EXCEPTION);
            final File file3 = new File(this.tmpDir, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName + ".tmp");
            final File file4 = new File(this.tmpDir, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName + ".zip");
            if (file4.exists()) {
                if (apkInfo.apkMD5.equals(q.a(file4))) {
                    com.baidu.liantian.b.a();
                    z = false;
                    zHandlePluginDownload = true;
                } else {
                    com.baidu.liantian.b.a();
                    z = true;
                    zHandlePluginDownload = false;
                }
            } else {
                z = true;
                zHandlePluginDownload = false;
            }
            if (!z) {
                file = file4;
            } else {
                if (!apkInfo.isNextLoad) {
                    file = file4;
                    zHandlePluginDownload = handlePluginDownload(apkInfo, file3, file, iK);
                    com.baidu.liantian.b.a();
                    z2 = !zHandlePluginDownload;
                    if (apkInfoA != null) {
                        this.loadedPluginDB.h(apkInfoA.key + ExceptionCode.CRASH_EXCEPTION);
                        if (!TextUtils.isEmpty(apkInfoA.pkgPath)) {
                            File file5 = new File(apkInfoA.pkgPath);
                            if (file5.exists()) {
                                file5.delete();
                            }
                        }
                    }
                    if (!zHandlePluginDownload) {
                        com.baidu.liantian.b.a();
                        pluginUpdate(file, apkInfo, iK);
                    } else if (apkInfoA != null) {
                        com.baidu.liantian.b.a();
                        ApkInfo apkInfoA2 = this.loadedPluginDB.a(apkInfo.key);
                        if (apkInfoA2 == null) {
                            z4 = true;
                            if (!TextUtils.isEmpty(apkInfoA.versionName) && apkInfoA.versionName.equals(apkInfo.versionName)) {
                                com.baidu.liantian.b.a();
                                this.loadedPluginDB.a(apkInfoA.key + ExceptionCode.CRASH_EXCEPTION, apkInfoA.versionName);
                                z4 = false;
                            }
                            file2 = !TextUtils.isEmpty(apkInfoA.pkgPath) ? new File(apkInfoA.pkgPath) : null;
                            if (file2 != null && file2.exists() && z4) {
                                if (apkInfoA.apkMD5.equals(q.a(file2))) {
                                    apkInfoA.key -= ExceptionCode.CRASH_EXCEPTION;
                                    if (!TextUtils.isEmpty(apkInfoA.packageName)) {
                                        apkInfoA.packageName = new StringBuilder(apkInfoA.packageName).reverse().toString();
                                    }
                                    com.baidu.liantian.b.a();
                                    pluginUpdate(file2, apkInfoA, iK);
                                    z3 = true;
                                    if (!z3) {
                                    }
                                } else {
                                    this.loadedPluginDB.a(apkInfoA.key + ExceptionCode.CRASH_EXCEPTION, apkInfoA.versionName);
                                    file2.delete();
                                    z3 = false;
                                    if (!z3) {
                                    }
                                }
                            } else {
                                z3 = false;
                                if (!z3) {
                                    com.baidu.liantian.b.a();
                                    if (f.a(this.context.getApplicationContext()).d(apkInfo.packageName) == null) {
                                        this.forHostAPP.a(apkInfo.key, apkInfo.versionName, null);
                                    }
                                }
                            }
                        } else if (com.baidu.liantian.g.e.b(apkInfoA.versionName, apkInfoA2.versionName)) {
                            com.baidu.liantian.b.a();
                            z4 = true;
                            if (!TextUtils.isEmpty(apkInfoA.versionName)) {
                                com.baidu.liantian.b.a();
                                this.loadedPluginDB.a(apkInfoA.key + ExceptionCode.CRASH_EXCEPTION, apkInfoA.versionName);
                                z4 = false;
                            }
                            if (!TextUtils.isEmpty(apkInfoA.pkgPath)) {
                            }
                            if (file2 != null) {
                                z3 = false;
                                if (!z3) {
                                }
                            }
                        } else {
                            z4 = false;
                            if (!TextUtils.isEmpty(apkInfoA.versionName)) {
                            }
                            if (!TextUtils.isEmpty(apkInfoA.pkgPath)) {
                            }
                            if (file2 != null) {
                            }
                        }
                    }
                    if (z2) {
                        return;
                    }
                    handlePluginDownError(apkInfo, file, iK, listQ);
                    return;
                }
                file = file4;
                new Thread() { // from class: com.baidu.liantian.ac.U.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            boolean zHandlePluginDownload2 = U.this.handlePluginDownload(apkInfo, file3, file4, iK);
                            com.baidu.liantian.b.a();
                            if (!zHandlePluginDownload2) {
                                U.this.handlePluginDownError(apkInfo, file4, iK, listQ);
                                return;
                            }
                            apkInfo.pkgPath = file4.getAbsolutePath();
                            ApkInfo apkInfo2 = new ApkInfo(apkInfo);
                            apkInfo2.key += ExceptionCode.CRASH_EXCEPTION;
                            if (!TextUtils.isEmpty(apkInfo2.packageName)) {
                                apkInfo2.packageName = new StringBuilder(apkInfo2.packageName).reverse().toString();
                            }
                            com.baidu.liantian.b.a();
                            U.this.loadedPluginDB.a(apkInfo2);
                        } catch (Throwable unused) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                }.start();
            }
            z2 = false;
            if (!zHandlePluginDownload) {
            }
            if (z2) {
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            try {
                Map<Integer, UpgradeResult> map2 = this.mUpgradeResultMap;
                if (map2 != null && !map2.keySet().contains(Integer.valueOf(apkInfo.key))) {
                    this.mUpgradeResultMap.put(Integer.valueOf(apkInfo.key), new UpgradeResult(com.baidu.liantian.g.e.k(this.context), 2));
                }
            } catch (Throwable unused2) {
                com.baidu.liantian.g.e.a();
            }
            try {
                List<Integer> listQ2 = this.preference.q();
                int i = this.mFrom;
                if (i == 1 || i == 2 || i == 3) {
                    if (listQ2.contains(Integer.valueOf(apkInfo.key)) && !sSetRetrmAlarm) {
                        sSetRetrmAlarm = true;
                        b.a(this.context, sRetryDownoadHostCareApksTimesCount, false);
                        sRetryDownoadHostCareApksTimesCount++;
                    }
                    if (sMonitorNetworkWhenUpgradeNoNet) {
                        return;
                    }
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
            } catch (Throwable unused3) {
                com.baidu.liantian.g.e.a();
            }
        }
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
    */
    private void handleThreadStart() {
        int i;
        try {
            try {
                try {
                    long j = this.preference.f3934a.getLong("slruct", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (j > 0 && jCurrentTimeMillis - j > 86400000) {
                        HashMap map = new HashMap();
                        map.put("1", Integer.valueOf(this.preference.v()));
                        this.preference.f(0);
                        JSONObject jSONObject = new JSONObject();
                        for (int i2 = 1; i2 <= 6; i2++) {
                            jSONObject.put(String.valueOf(i2), this.preference.a(0, i2));
                            this.preference.a(0, i2, 0);
                        }
                        map.put("2", jSONObject);
                        map.put("3", Integer.valueOf(this.preference.w()));
                        this.preference.g(0);
                        JSONObject jSONObject2 = new JSONObject();
                        for (int i3 = 1; i3 <= 11; i3++) {
                            jSONObject2.put(String.valueOf(i3), this.preference.a(1, i3));
                            this.preference.a(1, i3, 0);
                        }
                        map.put("4", jSONObject2);
                        com.baidu.liantian.g.e.a(this.context, "1003128", map);
                        this.preference.a(jCurrentTimeMillis);
                    } else if (j == 0) {
                        this.preference.a(jCurrentTimeMillis);
                    }
                } catch (Throwable unused) {
                    com.baidu.liantian.g.e.a();
                    com.baidu.liantian.g.e.a();
                    this.mStartKeyMap = this.loadedPluginDB.b();
                    e eVar = this.preference;
                    eVar.f(eVar.v() + 1);
                    i = this.mFrom;
                    if (i != 0) {
                    }
                    this.mStartNetwork = com.baidu.liantian.g.e.k(this.context);
                }
            } catch (Throwable unused2) {
                this.preference.f(0);
                this.preference.g(0);
                for (int i4 = 1; i4 <= 6; i4++) {
                    this.preference.a(0, i4, 0);
                }
                for (int i5 = 1; i5 <= 11; i5++) {
                    this.preference.a(1, i5, 0);
                }
                com.baidu.liantian.g.e.a();
                this.mStartKeyMap = this.loadedPluginDB.b();
                e eVar2 = this.preference;
                eVar2.f(eVar2.v() + 1);
                i = this.mFrom;
                if (i != 0) {
                }
                this.mStartNetwork = com.baidu.liantian.g.e.k(this.context);
            }
            this.mStartKeyMap = this.loadedPluginDB.b();
            e eVar22 = this.preference;
            eVar22.f(eVar22.v() + 1);
            i = this.mFrom;
            if (i != 0) {
                e eVar3 = this.preference;
                eVar3.a(0, i, eVar3.a(0, i) + 1);
            }
            this.mStartNetwork = com.baidu.liantian.g.e.k(this.context);
        } catch (Throwable unused3) {
            com.baidu.liantian.g.e.a();
        }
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
    */
    public synchronized void run() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator<String> it;
        String str;
        ArrayList arrayList3;
        PackageInfo packageInfo;
        ApkInfo apkInfo;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String str2;
        boolean z2;
        int iIndexOf;
        int iIndexOf2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        List<Integer> list;
        JSONArray jSONArray;
        String strValueOf;
        try {
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        if (!this.mOut) {
            try {
                synchronized (U.class) {
                    super.run();
                    handleThreadStart();
                    int i = this.mFrom;
                    if (i != 1 && i != 2 && i != 3 && !this.mOut && System.currentTimeMillis() - sLastCheckTime < TTAdConstant.AD_MAX_EVENT_TIME) {
                        if (this.mEndReason == 0) {
                            this.mEndReason = 2;
                            handleThreadEnd(null);
                        }
                        try {
                            if (this.mOut && sOutGoing) {
                                sOutGoing = false;
                            }
                            return;
                        } catch (Throwable unused2) {
                            com.baidu.liantian.g.e.a();
                            return;
                        }
                    }
                    if (com.baidu.liantian.g.e.f(this.context)) {
                        sLastCheckTime = System.currentTimeMillis();
                    }
                    Context context = this.context;
                    try {
                        e eVar = new e(context);
                        long jU = ((long) eVar.u()) * 3600000;
                        eVar.u();
                        com.baidu.liantian.b.a();
                        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                        Intent intent = new Intent("com.baidu.action.Liantian.VIEW");
                        intent.setClass(context, LiantianService.class);
                        intent.setPackage(context.getPackageName());
                        intent.addCategory("com.baidu.category.liantian");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.putExtra("from_plugin_package", context.getPackageName());
                        intent.putExtra("target_class", U.class.getCanonicalName());
                        intent.putExtra("target_method", "handleWork");
                        intent.putExtra(RemoteMessageConst.FROM, 6);
                        PendingIntent service = PendingIntent.getService(context, 1000, intent, 134217728);
                        long jCurrentTimeMillis = ((System.currentTimeMillis() + jU) - TTAdConstant.AD_MAX_EVENT_TIME) + ((long) (Math.random() * 1200000.0d));
                        eVar.f3936c.putLong("npuct", jCurrentTimeMillis);
                        eVar.f3936c.commit();
                        System.currentTimeMillis();
                        com.baidu.liantian.b.a();
                        try {
                            alarmManager.cancel(service);
                        } catch (Throwable th) {
                            th.getMessage();
                            com.baidu.liantian.b.c();
                        }
                        try {
                            alarmManager.set(0, jCurrentTimeMillis, service);
                        } catch (Throwable th2) {
                            th2.getMessage();
                            com.baidu.liantian.b.c();
                        }
                    } catch (Throwable unused3) {
                        com.baidu.liantian.g.e.a();
                    }
                    i.a(this.context);
                    int i2 = this.mFrom;
                    if (i2 == 1 || i2 == 3) {
                        sRetryPingTimesCount = 0;
                        sRetryDownoadHostCareApksTimesCount = 0;
                        b.a(this.context, 0, true);
                        sSetRetrmAlarm = false;
                    }
                    if (this.mFrom == 2) {
                        sSetRetrmAlarm = false;
                    }
                    boolean z3 = "com.baidu.input_huawei".equals(this.context.getPackageName()) ? !new e(this.context).A() : false;
                    if (com.baidu.liantian.g.e.f(this.context) && !z3) {
                        sLastCheckTime = System.currentTimeMillis();
                        if (com.baidu.liantian.g.e.g != null && (sMonitorNetworkWhenUpgradeNoNet || com.baidu.liantian.g.e.f3946a)) {
                            try {
                                this.context.getApplicationContext().unregisterReceiver(com.baidu.liantian.g.e.g);
                            } catch (Throwable unused4) {
                                com.baidu.liantian.g.e.a();
                            }
                        }
                        sMonitorNetworkWhenUpgradeNoNet = false;
                        com.baidu.liantian.g.e.f3946a = false;
                        if (this.mFrom != 1) {
                            this.mWholeJson = com.baidu.liantian.g.e.o(this.context);
                        }
                        JSONObject jSONObject = this.mWholeJson;
                        if (jSONObject == null) {
                            int i3 = this.mFrom;
                            if ((i3 == 1 || i3 == 2 || (i3 == 3 && !sSetRetrmAlarm)) && this.preference.q().size() > 0) {
                                sSetRetrmAlarm = true;
                                b.a(this.context, sRetryPingTimesCount, false);
                                sRetryPingTimesCount++;
                            }
                            IntentFilter intentFilter = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
                            LiantianReceiver liantianReceiver = com.baidu.liantian.g.e.g;
                            if (liantianReceiver == null) {
                                com.baidu.liantian.g.e.g = new LiantianReceiver().a();
                            } else {
                                liantianReceiver.a();
                            }
                            com.baidu.liantian.g.e.a(this.context, com.baidu.liantian.g.e.g, intentFilter);
                            sMonitorNetworkWhenUpgradeNoNet = true;
                            if (this.mEndReason == 0) {
                                int i4 = com.baidu.liantian.g.e.d;
                                if (i4 != 0) {
                                    this.mEndReason = i4;
                                } else {
                                    this.mEndReason = 4;
                                }
                            }
                            throw new NetworkErrorException("ping faild");
                        }
                        sRetryPingTimesCount = 0;
                        this.forHostAPP.a(jSONObject);
                        this.loadedPluginDB.d();
                        if (!sPidRegister) {
                            e eVar2 = this.preference;
                            eVar2.f3936c.putInt("pdcg", eVar2.f3934a.getInt("pdcg", 0) + 1);
                            eVar2.f3936c.commit();
                            e eVar3 = this.preference;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            try {
                                if (jCurrentTimeMillis2 == 0) {
                                    eVar3.f3936c.putString("pdcgts", "");
                                    eVar3.f3936c.commit();
                                } else {
                                    String string = eVar3.f3934a.getString("pdcgts", "");
                                    if (TextUtils.isEmpty(string)) {
                                        strValueOf = String.valueOf(jCurrentTimeMillis2);
                                    } else if (string.split(HXBridgeUtil.UNDERLINE_STR).length < 20) {
                                        strValueOf = string + HXBridgeUtil.UNDERLINE_STR + String.valueOf(jCurrentTimeMillis2);
                                    }
                                    com.baidu.liantian.b.a();
                                    eVar3.f3936c.putString("pdcgts", strValueOf);
                                    eVar3.f3936c.commit();
                                }
                            } catch (Throwable unused5) {
                                com.baidu.liantian.g.e.a();
                            }
                            sPidRegister = true;
                        }
                        e eVar4 = this.preference;
                        eVar4.f3936c.putInt("rtqe", eVar4.f3934a.getInt("rtqe", 0) + 1);
                        eVar4.f3936c.commit();
                        List<ApkInfo> listA = this.loadedPluginDB.a();
                        Objects.toString(listA);
                        com.baidu.liantian.b.a();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        JSONObject jSONObjectOptJSONObject3 = this.mWholeJson.optJSONObject("5");
                        if (jSONObjectOptJSONObject3 == null) {
                            if (this.mEndReason == 0) {
                                this.mEndReason = 10;
                            }
                            throw new NetworkErrorException("plugin json is null");
                        }
                        Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(next);
                            int iOptInt = jSONObjectOptJSONObject4.optInt("l");
                            String strOptString = jSONObjectOptJSONObject4.optString("v");
                            Map<Integer, String> map = this.mCloudKeyMap;
                            if (map != null) {
                                map.put(Integer.valueOf(iOptInt), strOptString);
                            }
                            String strOptString2 = jSONObjectOptJSONObject4.optString(bt.aF);
                            String strOptString3 = jSONObjectOptJSONObject4.optString("m");
                            String strOptString4 = jSONObjectOptJSONObject4.optString("sm");
                            if (strOptString3 != null) {
                                strOptString3 = strOptString3.toLowerCase();
                            }
                            String str3 = iOptInt + strOptString;
                            if (sRealtimeMd5Map == null) {
                                sRealtimeMd5Map = new HashMap();
                            }
                            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strOptString3)) {
                                sRealtimeMd5Map.put(str3, strOptString3);
                            }
                            if (strOptString4 != null) {
                                strOptString4 = strOptString4.toLowerCase();
                            }
                            boolean z4 = jSONObjectOptJSONObject4.optInt("o") == 1;
                            JSONObject jSONObject2 = jSONObjectOptJSONObject3;
                            boolean z5 = jSONObjectOptJSONObject4.optInt("d") == 1;
                            int iOptInt2 = jSONObjectOptJSONObject4.optInt("r");
                            if (z4) {
                                it = itKeys;
                                e eVar5 = this.preference;
                                arrayList = arrayList6;
                                arrayList2 = arrayList7;
                                str = strOptString4;
                                if (iOptInt2 > eVar5.f3934a.getInt("opi", 0)) {
                                    eVar5.f3936c.putInt("opi", iOptInt2);
                                    eVar5.f3936c.commit();
                                }
                            } else {
                                arrayList = arrayList6;
                                arrayList2 = arrayList7;
                                it = itKeys;
                                str = strOptString4;
                            }
                            if (z4 && z5) {
                                arrayList8.add(next);
                                jSONObjectOptJSONObject3 = jSONObject2;
                                itKeys = it;
                                arrayList6 = arrayList;
                                arrayList7 = arrayList2;
                            } else {
                                try {
                                    packageInfo = new PackageInfo();
                                    packageInfo.packageName = jSONObjectOptJSONObject4.optString("p");
                                    packageInfo.versionName = strOptString;
                                    ApplicationInfo applicationInfo = new ApplicationInfo();
                                    String strOptString5 = jSONObjectOptJSONObject4.optString("n");
                                    applicationInfo.className = strOptString5;
                                    if (!TextUtils.isEmpty(strOptString5) && applicationInfo.className.startsWith(".")) {
                                        applicationInfo.className = next + applicationInfo.className;
                                    }
                                    applicationInfo.theme = jSONObjectOptJSONObject4.optInt("t");
                                    packageInfo.applicationInfo = applicationInfo;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray(bt.at);
                                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                        arrayList3 = arrayList8;
                                    } else {
                                        ArrayList arrayList9 = new ArrayList();
                                        int i5 = 0;
                                        while (i5 < jSONArrayOptJSONArray.length()) {
                                            try {
                                                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i5);
                                                if (jSONObject3 != null) {
                                                    ActivityInfo activityInfo = new ActivityInfo();
                                                    jSONArray = jSONArrayOptJSONArray;
                                                    try {
                                                        String strOptString6 = jSONObject3.optString("n");
                                                        activityInfo.name = strOptString6;
                                                        if (TextUtils.isEmpty(strOptString6)) {
                                                            arrayList3 = arrayList8;
                                                        } else {
                                                            arrayList3 = arrayList8;
                                                            try {
                                                                if (activityInfo.name.startsWith(".")) {
                                                                    activityInfo.name = next + activityInfo.name;
                                                                }
                                                            } catch (Throwable unused6) {
                                                                try {
                                                                    com.baidu.liantian.g.e.a();
                                                                } catch (Throwable unused7) {
                                                                    com.baidu.liantian.g.e.a();
                                                                    packageInfo = null;
                                                                    apkInfo = new ApkInfo(iOptInt, next, strOptString, strOptString2, strOptString3);
                                                                    apkInfo.isOnce = !z4 ? 1 : 0;
                                                                    apkInfo.priority = jSONObjectOptJSONObject4.getInt("pr");
                                                                    apkInfo.isMem = jSONObjectOptJSONObject4.optInt("mem") != 1;
                                                                    if (packageInfo != null) {
                                                                    }
                                                                    jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("e");
                                                                    if (jSONObjectOptJSONObject != null) {
                                                                    }
                                                                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("ext");
                                                                    if (jSONObjectOptJSONObject2 == null) {
                                                                    }
                                                                    apkInfo.signMD5 = str2;
                                                                    apkInfo.startTime = System.currentTimeMillis();
                                                                    iIndexOf = listA.indexOf(apkInfo);
                                                                    com.baidu.liantian.b.a();
                                                                    ApkInfo apkInfo2 = new ApkInfo(apkInfo);
                                                                    if (!TextUtils.isEmpty(apkInfo.packageName)) {
                                                                    }
                                                                    iIndexOf2 = listA.indexOf(apkInfo2);
                                                                    if (iIndexOf2 >= 0) {
                                                                    }
                                                                    if (iIndexOf < 0) {
                                                                    }
                                                                    arrayList7 = arrayList5;
                                                                    arrayList6 = arrayList4;
                                                                    jSONObjectOptJSONObject3 = jSONObject2;
                                                                    itKeys = it;
                                                                    arrayList8 = arrayList3;
                                                                }
                                                            }
                                                        }
                                                        activityInfo.packageName = next;
                                                        activityInfo.theme = jSONObject3.optInt("t");
                                                        activityInfo.labelRes = jSONObject3.optInt("l");
                                                        if (!TextUtils.isEmpty(activityInfo.name)) {
                                                            arrayList9.add(activityInfo);
                                                        }
                                                    } catch (Throwable unused8) {
                                                        arrayList3 = arrayList8;
                                                        com.baidu.liantian.g.e.a();
                                                        i5++;
                                                        jSONArrayOptJSONArray = jSONArray;
                                                        arrayList8 = arrayList3;
                                                    }
                                                } else {
                                                    jSONArray = jSONArrayOptJSONArray;
                                                    arrayList3 = arrayList8;
                                                }
                                            } catch (Throwable unused9) {
                                                jSONArray = jSONArrayOptJSONArray;
                                            }
                                            i5++;
                                            jSONArrayOptJSONArray = jSONArray;
                                            arrayList8 = arrayList3;
                                        }
                                        arrayList3 = arrayList8;
                                        if (arrayList9.size() > 0) {
                                            packageInfo.activities = (ActivityInfo[]) arrayList9.toArray(new ActivityInfo[arrayList9.size()]);
                                        }
                                    }
                                } catch (Throwable unused10) {
                                    arrayList3 = arrayList8;
                                }
                                apkInfo = new ApkInfo(iOptInt, next, strOptString, strOptString2, strOptString3);
                                apkInfo.isOnce = !z4 ? 1 : 0;
                                try {
                                    apkInfo.priority = jSONObjectOptJSONObject4.getInt("pr");
                                } catch (Throwable unused11) {
                                    apkInfo.priority = -1;
                                }
                                apkInfo.isMem = jSONObjectOptJSONObject4.optInt("mem") != 1;
                                if (packageInfo != null) {
                                    apkInfo.cloudPkgInfo = packageInfo;
                                }
                                jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("e");
                                if (jSONObjectOptJSONObject != null) {
                                    int iOptInt3 = jSONObjectOptJSONObject.optInt("d");
                                    int iOptInt4 = jSONObjectOptJSONObject.optInt("n");
                                    apkInfo.duration = iOptInt3;
                                    apkInfo.network = iOptInt4;
                                }
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("ext");
                                if (jSONObjectOptJSONObject2 == null) {
                                    z2 = jSONObjectOptJSONObject2.optInt("nl", 0) == 1;
                                    Boolean.toString(z2);
                                    com.baidu.liantian.b.a();
                                    if (jSONObjectOptJSONObject2.optInt(bt.at) == 1) {
                                        List<Integer> listQ = this.preference.q();
                                        if (iOptInt > 0 && !listQ.contains(Integer.valueOf(iOptInt))) {
                                            listQ.add(Integer.valueOf(iOptInt));
                                            int[] iArr = new int[listQ.size()];
                                            for (int i6 = 0; i6 < listQ.size(); i6++) {
                                                iArr[i6] = listQ.get(i6).intValue();
                                            }
                                            this.preference.a(iArr);
                                        }
                                    }
                                    str2 = str;
                                } else {
                                    str2 = str;
                                    z2 = false;
                                }
                                apkInfo.signMD5 = str2;
                                apkInfo.startTime = System.currentTimeMillis();
                                iIndexOf = listA.indexOf(apkInfo);
                                com.baidu.liantian.b.a();
                                ApkInfo apkInfo22 = new ApkInfo(apkInfo);
                                if (!TextUtils.isEmpty(apkInfo.packageName)) {
                                    apkInfo22.packageName = new StringBuilder(apkInfo22.packageName).reverse().toString();
                                }
                                iIndexOf2 = listA.indexOf(apkInfo22);
                                if (iIndexOf2 >= 0) {
                                    listA.remove(iIndexOf2);
                                }
                                if (iIndexOf < 0) {
                                    ApkInfo apkInfo3 = listA.get(iIndexOf);
                                    if (!com.baidu.liantian.g.e.b(apkInfo.versionName, apkInfo3.versionName) || ((list = c.d) != null && ((list == null || list.contains(Integer.valueOf(apkInfo.key))) && !z2))) {
                                        arrayList5 = arrayList2;
                                        int i7 = apkInfo3.priority;
                                        int i8 = apkInfo.priority;
                                        if (i7 != i8) {
                                            apkInfo3.priority = i8;
                                            this.loadedPluginDB.c(apkInfo.key, apkInfo.priority);
                                        }
                                        arrayList4 = arrayList;
                                        arrayList4.add(apkInfo3);
                                    } else {
                                        int i9 = apkInfo3.priority;
                                        int i10 = apkInfo.priority;
                                        if (i9 != i10) {
                                            this.loadedPluginDB.c(apkInfo.key, i10);
                                        }
                                        if (this.loadedPluginDB.e(apkInfo3.key)) {
                                            arrayList5 = arrayList2;
                                        } else {
                                            if (z2) {
                                                com.baidu.liantian.b.a();
                                                apkInfo.isNextLoad = true;
                                            }
                                            arrayList5 = arrayList2;
                                            arrayList5.add(apkInfo);
                                            List<Integer> list2 = this.mDownloadPluginsList;
                                            if (list2 != null) {
                                                list2.add(Integer.valueOf(apkInfo.key));
                                            }
                                        }
                                        arrayList4 = arrayList;
                                    }
                                    listA.remove(iIndexOf);
                                } else {
                                    arrayList4 = arrayList;
                                    arrayList5 = arrayList2;
                                    arrayList5.add(apkInfo);
                                    List<Integer> list3 = this.mDownloadPluginsList;
                                    if (list3 != null) {
                                        list3.add(Integer.valueOf(apkInfo.key));
                                    }
                                }
                                arrayList7 = arrayList5;
                                arrayList6 = arrayList4;
                                jSONObjectOptJSONObject3 = jSONObject2;
                                itKeys = it;
                                arrayList8 = arrayList3;
                            }
                        }
                        ArrayList arrayList10 = arrayList7;
                        ArrayList arrayList11 = arrayList8;
                        ArrayList arrayList12 = arrayList6;
                        List<Integer> list4 = c.d;
                        if (list4 != null) {
                            list4.clear();
                        }
                        Objects.toString(listA);
                        com.baidu.liantian.b.a();
                        for (ApkInfo apkInfo4 : listA) {
                            ArrayList arrayList13 = arrayList11;
                            if (!arrayList13.contains(apkInfo4.packageName)) {
                                List<Integer> list5 = this.mUnloadPluginsList;
                                if (list5 != null) {
                                    list5.add(Integer.valueOf(apkInfo4.key));
                                }
                                this.forHostAPP.a(apkInfo4.packageName);
                            }
                            arrayList11 = arrayList13;
                        }
                        com.baidu.liantian.g.e.c(this.context);
                        arrayList12.toString();
                        com.baidu.liantian.b.a();
                        f fVarA = f.a(this.context.getApplicationContext());
                        final List<Integer> listR = this.preference.r();
                        List<Integer> listQ2 = this.preference.q();
                        for (int i11 = 0; i11 < listQ2.size(); i11++) {
                            if (!listR.contains(listQ2.get(i11))) {
                                listR.add(listQ2.get(i11));
                            }
                        }
                        ArrayList arrayList14 = new ArrayList();
                        arrayList14.addAll(arrayList12);
                        arrayList14.addAll(arrayList10);
                        Collections.sort(arrayList14, new Comparator<ApkInfo>() { // from class: com.baidu.liantian.ac.U.1
                            @Override // java.util.Comparator
                            public int compare(ApkInfo apkInfo5, ApkInfo apkInfo6) {
                                int i12;
                                int i13 = apkInfo5.priority;
                                if (i13 == -1 && apkInfo6.priority != -1) {
                                    return 1;
                                }
                                if ((i13 != -1 && apkInfo6.priority == -1) || i13 < (i12 = apkInfo6.priority)) {
                                    return -1;
                                }
                                if (i13 > i12) {
                                    return 1;
                                }
                                List list6 = listR;
                                int iIndexOf3 = (list6 == null || !list6.contains(Integer.valueOf(apkInfo5.key))) ? -1 : listR.indexOf(Integer.valueOf(apkInfo5.key));
                                List list7 = listR;
                                int iIndexOf4 = (list7 == null || !list7.contains(Integer.valueOf(apkInfo6.key))) ? -1 : listR.indexOf(Integer.valueOf(apkInfo6.key));
                                if (iIndexOf3 != -1 && iIndexOf4 == -1) {
                                    return -1;
                                }
                                if ((iIndexOf3 != -1 || iIndexOf4 == -1) && iIndexOf3 <= iIndexOf4) {
                                    return iIndexOf3 < iIndexOf4 ? -1 : 0;
                                }
                                return 1;
                            }
                        });
                        for (int i12 = 0; i12 < arrayList14.size(); i12++) {
                            ApkInfo apkInfo5 = (ApkInfo) arrayList14.get(i12);
                            if (arrayList12.contains(apkInfo5)) {
                                if (fVarA.d(apkInfo5.packageName) == null) {
                                    if (this.loadedPluginDB.g(apkInfo5.key) == 3) {
                                        com.baidu.liantian.b.a();
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (this.preference.c() && z) {
                                        File file = new File(this.context.getFilesDir(), ".b_liantian");
                                        if (!file.exists()) {
                                            file.mkdir();
                                        }
                                        File file2 = new File(apkInfo5.pkgPath);
                                        File file3 = new File(file, apkInfo5.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo5.versionName);
                                        if (!com.baidu.liantian.g.e.a(file3)) {
                                            com.baidu.liantian.g.e.a(file2, file3);
                                        }
                                        com.baidu.liantian.c.a(this.context, apkInfo5.key, file2, file3);
                                    } else {
                                        File file4 = new File(this.context.getFilesDir(), ".b_liantian");
                                        if (file4.exists()) {
                                            File file5 = new File(file4, apkInfo5.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo5.versionName);
                                            if (com.baidu.liantian.g.e.a(file5)) {
                                                com.baidu.liantian.c.a(file5);
                                                file5.delete();
                                                file5.getAbsolutePath();
                                                com.baidu.liantian.b.a();
                                            }
                                        }
                                    }
                                    this.forHostAPP.a(apkInfo5.key, apkInfo5.versionName, null);
                                }
                            } else if (arrayList10.contains(apkInfo5) && !this.loadedPluginDB.e(apkInfo5.key)) {
                                handlePluginUpgrade(apkInfo5);
                            }
                        }
                        if (this.mEndReason == 0) {
                            this.mEndReason = 1;
                        }
                        handleThreadEnd(null);
                        try {
                            return;
                        } catch (Throwable unused12) {
                            return;
                        }
                    }
                    int i13 = this.mFrom;
                    if (i13 == 1 || i13 == 2 || i13 == 3) {
                        com.baidu.liantian.b.a();
                        sMonitorNetworkWhenUpgradeNoNet = true;
                        IntentFilter intentFilter2 = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
                        if (com.baidu.liantian.g.e.g == null) {
                            com.baidu.liantian.g.e.g = new LiantianReceiver().a();
                        }
                        com.baidu.liantian.g.e.a(this.context, com.baidu.liantian.g.e.g, intentFilter2);
                    }
                    if (this.mEndReason == 0) {
                        this.mEndReason = 3;
                    }
                    if (!z3) {
                        throw new NetworkErrorException("no internet");
                    }
                    throw new NetworkErrorException("blocked by Huawei Input");
                }
            } catch (Throwable th3) {
                try {
                    if (com.baidu.liantian.g.e.i(this.context) && (th3 instanceof UnsupportedOperationException)) {
                        throw new UnsupportedOperationException(th3.getMessage());
                    }
                    com.baidu.liantian.b.a(th3);
                    com.baidu.liantian.b.b();
                    try {
                        this.forHostAPP.c();
                    } catch (Throwable unused13) {
                        com.baidu.liantian.g.e.a();
                    }
                    try {
                        if (this.mEndReason == 0) {
                            if (th3.getMessage().contains("response is empty")) {
                                this.mEndReason = 7;
                            } else if (th3.getMessage().contains("aes is fail")) {
                                this.mEndReason = 8;
                            } else {
                                this.mEndReason = 11;
                            }
                        }
                        handleThreadEnd(com.baidu.liantian.b.a(th3));
                    } catch (Throwable unused14) {
                        com.baidu.liantian.g.e.a();
                    }
                    try {
                        if (this.mOut && sOutGoing) {
                            sOutGoing = false;
                            return;
                        }
                        return;
                    } catch (Throwable unused15) {
                        com.baidu.liantian.g.e.a();
                        return;
                    }
                } finally {
                    try {
                        if (this.mOut && sOutGoing) {
                            sOutGoing = false;
                        }
                    } catch (Throwable unused16) {
                        com.baidu.liantian.g.e.a();
                    }
                }
            }
        }
        if (sOutGoing) {
            return;
        } else {
            sOutGoing = true;
        }
        synchronized (U.class) {
        }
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
