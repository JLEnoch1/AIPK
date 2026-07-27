package com.baidu.vis.unified.license;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import com.baidu.liantian.ac.LH;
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
    */
    public static synchronized String getDeviceId(Context context) {
        Pair<String, String> id;
        Object obj;
        if (mIsCollection) {
            return "";
        }
        if ("".equals(deviceID)) {
            try {
                LH.init(context, false);
                Log.e("License-SDK", "Load liantian ac succeed");
                id = LH.getId(context, mIdFlag);
            } catch (Exception e) {
                e.printStackTrace();
                Log.e("License-SDK", "Load liantian ac failed");
            }
            if (id == null || (obj = id.second) == null) {
                return deviceID;
            }
            deviceID = ((String) obj).toUpperCase();
            return deviceID;
        }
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
