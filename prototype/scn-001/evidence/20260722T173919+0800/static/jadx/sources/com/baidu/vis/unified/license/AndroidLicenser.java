package com.baidu.vis.unified.license;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidLicenser {
    private static String deviceID = "";
    private static ReentrantLock lock_instance = new ReentrantLock();
    private static String mIdFlag = "1";
    private static AndroidLicenser mInstance = null;
    private static boolean mIsCollection = false;
    private ReentrantLock lock = new ReentrantLock();

    public enum ErrorCode {
        SUCCESS,
        LICENSE_NOT_INIT_ERROR,
        LICENSE_DECRYPT_ERROR,
        LICENSE_INFO_FORMAT_ERROR,
        LICENSE_KEY_CHECK_ERROR,
        LICENSE_ALGORITHM_CHECK_ERROR,
        LICENSE_MD5_CHECK_ERROR,
        LICENSE_DEVICE_ID_CHECK_ERROR,
        LICENSE_PACKAGE_NAME_CHECK_ERROR,
        LICENSE_EXPIRED_TIME_CHECK_ERROR,
        LICENSE_FUNCTION_CHECK_ERROR,
        LICENSE_TIME_EXPIRED,
        LICENSE_LOCAL_FILE_ERROR,
        LICENSE_REMOTE_DATA_ERROR,
        LICENSE_LOCAL_TIME_ERROR,
        OTHER_ERROR
    }

    private AndroidLicenser() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000b, B:12:0x0016, B:14:0x0028, B:16:0x002c, B:19:0x0036, B:20:0x0040), top: B:26:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String getDeviceId(android.content.Context r3) {
        /*
            java.lang.Class<com.baidu.vis.unified.license.AndroidLicenser> r0 = com.baidu.vis.unified.license.AndroidLicenser.class
            monitor-enter(r0)
            boolean r1 = com.baidu.vis.unified.license.AndroidLicenser.mIsCollection     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto Lb
            java.lang.String r3 = ""
            monitor-exit(r0)
            return r3
        Lb:
            java.lang.String r1 = ""
            java.lang.String r2 = com.baidu.vis.unified.license.AndroidLicenser.deviceID     // Catch: java.lang.Throwable -> L44
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L40
            r1 = 0
            com.baidu.liantian.ac.LH.init(r3, r1)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            java.lang.String r1 = "License-SDK"
            java.lang.String r2 = "Load liantian ac succeed"
            android.util.Log.e(r1, r2)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            java.lang.String r1 = com.baidu.vis.unified.license.AndroidLicenser.mIdFlag     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            android.util.Pair r3 = com.baidu.liantian.ac.LH.getId(r3, r1)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            if (r3 == 0) goto L40
            java.lang.Object r3 = r3.second     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            if (r3 == 0) goto L40
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            java.lang.String r3 = r3.toUpperCase()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            com.baidu.vis.unified.license.AndroidLicenser.deviceID = r3     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L44
            goto L40
        L35:
            r3 = move-exception
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = "License-SDK"
            java.lang.String r1 = "Load liantian ac failed"
            android.util.Log.e(r3, r1)     // Catch: java.lang.Throwable -> L44
        L40:
            java.lang.String r3 = com.baidu.vis.unified.license.AndroidLicenser.deviceID     // Catch: java.lang.Throwable -> L44
            monitor-exit(r0)
            return r3
        L44:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.vis.unified.license.AndroidLicenser.getDeviceId(android.content.Context):java.lang.String");
    }

    public static synchronized AndroidLicenser getInstance() {
        lock_instance.lock();
        if (mInstance == null) {
            mInstance = new AndroidLicenser();
        }
        lock_instance.unlock();
        return mInstance;
    }

    private native int nativeFaceAuthFromFile(Context context, String str, String str2, boolean z, int i);

    private native int nativeFaceAuthFromMemory(Context context, String str, String[] strArr, String str2, int i);

    private native BDLicenseAuthInfo nativeFaceAuthGetAuthInfo(Context context, int i);

    private native BDLicenseLocalInfo nativeFaceAuthGetLocalInfo(Context context, int i);

    private native int nativeFaceGetAuthStatus(int i);

    private native String nativeFaceGetErrorMsg(int i);

    private native int nativeFaceIsFunctionAvailable(String str, int i);

    private native String nativeGetEnvDeviceId(Context context);

    private native String nativeGetEnvPackageName(Context context);

    private native String nativeGetEnvSignatureMd5(Context context);

    private native String[] nativeReadFile(Context context, String str);

    private native int nativeWriteFile(Context context, String str, String[] strArr);

    public static void setIdFlag(String str) {
        mIdFlag = str;
    }

    public static void setIsCollection(boolean z) {
        mIsCollection = z;
    }

    public ErrorCode authFromFile(Context context, String str, String str2, boolean z, int i) {
        this.lock.lock();
        int iNativeFaceAuthFromFile = nativeFaceAuthFromFile(context, str, str2, z, i);
        this.lock.unlock();
        return ErrorCode.values()[iNativeFaceAuthFromFile];
    }

    public ErrorCode authFromMemory(Context context, String str, String[] strArr, String str2, int i) {
        this.lock.lock();
        int iNativeFaceAuthFromMemory = nativeFaceAuthFromMemory(context, str, strArr, str2, i);
        this.lock.unlock();
        return ErrorCode.values()[iNativeFaceAuthFromMemory];
    }

    public BDLicenseAuthInfo authGetAuthInfo(Context context, int i) {
        this.lock.lock();
        BDLicenseAuthInfo bDLicenseAuthInfoNativeFaceAuthGetAuthInfo = nativeFaceAuthGetAuthInfo(context, i);
        this.lock.unlock();
        return bDLicenseAuthInfoNativeFaceAuthGetAuthInfo;
    }

    public BDLicenseLocalInfo authGetLocalInfo(Context context, int i) {
        this.lock.lock();
        BDLicenseLocalInfo bDLicenseLocalInfoNativeFaceAuthGetLocalInfo = nativeFaceAuthGetLocalInfo(context, i);
        this.lock.unlock();
        return bDLicenseLocalInfoNativeFaceAuthGetLocalInfo;
    }

    public String getErrorMsg(int i) {
        return nativeFaceGetErrorMsg(i);
    }
}
