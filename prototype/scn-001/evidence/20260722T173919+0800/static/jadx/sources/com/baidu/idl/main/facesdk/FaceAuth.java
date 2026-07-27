package com.baidu.idl.main.facesdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.idl.main.facesdk.callback.Callback;
import com.baidu.idl.main.facesdk.license.BDFaceLicenseAuthInfo;
import com.baidu.idl.main.facesdk.license.BDFaceLicenseLocalInfo;
import com.baidu.idl.main.facesdk.model.BDFaceSDKCommon;
import com.baidu.idl.main.facesdk.statistic.PostDeviceInfo;
import com.baidu.idl.main.facesdk.utils.FileUitls;
import com.baidu.idl.main.facesdk.utils.PreferencesUtil;
import com.baidu.idl.main.facesdk.utils.ZipUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.vis.unified.license.AndroidLicenser;
import com.baidu.vis.unified.license.BDLicenseAuthInfo;
import com.baidu.vis.unified.license.BDLicenseLocalInfo;
import com.baidu.vis.unified.license.HttpStatus;
import com.baidu.vis.unified.license.HttpUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FaceAuth {
    private static int ALGORITHM_ID = 3;
    private static final String LICENSE_FILE_NAME = "idl-license.face-android";
    private static final String TAG = "FaceSDK";

    static {
        try {
            System.loadLibrary("bdface_sdk");
            System.loadLibrary("bd_unifylicense");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeCreatInstance();

    private native void nativeSetActiveLog(int i, int i2);

    private native void nativeSetCoreConfigure(int i, int i2);

    public BDFaceLicenseAuthInfo getAuthInfo(Context context) {
        BDLicenseAuthInfo bDLicenseAuthInfoAuthGetAuthInfo = AndroidLicenser.getInstance().authGetAuthInfo(context, ALGORITHM_ID);
        BDFaceLicenseAuthInfo bDFaceLicenseAuthInfo = new BDFaceLicenseAuthInfo();
        bDFaceLicenseAuthInfo.algorithmId = bDLicenseAuthInfoAuthGetAuthInfo.algorithmId;
        bDFaceLicenseAuthInfo.deviceId = bDLicenseAuthInfoAuthGetAuthInfo.deviceId;
        bDFaceLicenseAuthInfo.expireTime = bDLicenseAuthInfoAuthGetAuthInfo.expireTime;
        bDFaceLicenseAuthInfo.functionList = bDLicenseAuthInfoAuthGetAuthInfo.functionList;
        bDFaceLicenseAuthInfo.licenseKey = bDLicenseAuthInfoAuthGetAuthInfo.licenseKey;
        bDFaceLicenseAuthInfo.md5 = bDLicenseAuthInfoAuthGetAuthInfo.md5;
        bDFaceLicenseAuthInfo.packageName = bDLicenseAuthInfoAuthGetAuthInfo.packageName;
        return bDFaceLicenseAuthInfo;
    }

    public String getDeviceId(Context context) {
        return AndroidLicenser.getDeviceId(context.getApplicationContext());
    }

    public BDFaceLicenseLocalInfo getLocalInfo(Context context) {
        BDLicenseLocalInfo bDLicenseLocalInfoAuthGetLocalInfo = AndroidLicenser.getInstance().authGetLocalInfo(context, ALGORITHM_ID);
        BDFaceLicenseLocalInfo bDFaceLicenseLocalInfo = new BDFaceLicenseLocalInfo();
        bDFaceLicenseLocalInfo.algorithmId = bDLicenseLocalInfoAuthGetLocalInfo.algorithmId;
        bDFaceLicenseLocalInfo.deviceId = bDLicenseLocalInfoAuthGetLocalInfo.deviceId;
        bDFaceLicenseLocalInfo.fingerVersion = bDLicenseLocalInfoAuthGetLocalInfo.fingerVersion;
        bDFaceLicenseLocalInfo.licenseSdkVersion = bDLicenseLocalInfoAuthGetLocalInfo.licenseSdkVersion;
        bDFaceLicenseLocalInfo.licenseKey = bDLicenseLocalInfoAuthGetLocalInfo.licenseKey;
        bDFaceLicenseLocalInfo.md5 = bDLicenseLocalInfoAuthGetLocalInfo.md5;
        bDFaceLicenseLocalInfo.packageName = bDLicenseLocalInfoAuthGetLocalInfo.packageName;
        return bDFaceLicenseLocalInfo;
    }

    public void initLicense(final Context context, final String str, final String str2, final boolean z, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceAuth.1
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                PreferencesUtil.initPrefs(context2);
                if (TextUtils.isEmpty(PreferencesUtil.getString("statics", ""))) {
                    PostDeviceInfo.uploadDeviceInfo(context, new Callback() { // from class: com.baidu.idl.main.facesdk.FaceAuth.1.1
                        @Override // com.baidu.idl.main.facesdk.callback.Callback
                        public void onResponse(int i, String str3) {
                            if (i == 0) {
                                PreferencesUtil.putString("statics", "ok");
                            }
                        }
                    });
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    callback.onResponse(2, "license 关键字为空");
                    return;
                }
                AndroidLicenser androidLicenser = AndroidLicenser.getInstance();
                AndroidLicenser.ErrorCode errorCodeAuthFromFile = androidLicenser.authFromFile(context, str, str2, z, FaceAuth.ALGORITHM_ID);
                if (errorCodeAuthFromFile != AndroidLicenser.ErrorCode.SUCCESS) {
                    BDLicenseLocalInfo bDLicenseLocalInfoAuthGetLocalInfo = androidLicenser.authGetLocalInfo(context, FaceAuth.ALGORITHM_ID);
                    if (bDLicenseLocalInfoAuthGetLocalInfo != null) {
                        Log.i(FaceAuth.TAG, bDLicenseLocalInfoAuthGetLocalInfo.toString());
                    }
                } else {
                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                }
                callback.onResponse(errorCodeAuthFromFile.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
            }
        });
    }

    public void initLicenseBatchLine(final Context context, final String str, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceAuth.4
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                PreferencesUtil.initPrefs(context2);
                if (TextUtils.isEmpty(PreferencesUtil.getString("statics", ""))) {
                    PostDeviceInfo.uploadDeviceInfo(context, new Callback() { // from class: com.baidu.idl.main.facesdk.FaceAuth.4.1
                        @Override // com.baidu.idl.main.facesdk.callback.Callback
                        public void onResponse(int i, String str2) {
                            if (i == 0) {
                                PreferencesUtil.putString("statics", "ok");
                            }
                        }
                    });
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(FaceAuth.LICENSE_FILE_NAME)) {
                    callback.onResponse(2, "license 关键字为空");
                    return;
                }
                AndroidLicenser androidLicenser = AndroidLicenser.getInstance();
                AndroidLicenser.ErrorCode errorCodeAuthFromFile = androidLicenser.authFromFile(context, str, FaceAuth.LICENSE_FILE_NAME, true, FaceAuth.ALGORITHM_ID);
                if (errorCodeAuthFromFile != AndroidLicenser.ErrorCode.SUCCESS) {
                    BDLicenseLocalInfo bDLicenseLocalInfoAuthGetLocalInfo = androidLicenser.authGetLocalInfo(context, FaceAuth.ALGORITHM_ID);
                    if (bDLicenseLocalInfoAuthGetLocalInfo != null) {
                        Log.i(FaceAuth.TAG, bDLicenseLocalInfoAuthGetLocalInfo.toString());
                    }
                } else {
                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                }
                callback.onResponse(errorCodeAuthFromFile.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
            }
        });
    }

    public void initLicenseOffLine(final Context context, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceAuth.3
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                PreferencesUtil.initPrefs(context2);
                if (TextUtils.isEmpty(PreferencesUtil.getString("statics", ""))) {
                    PostDeviceInfo.uploadDeviceInfo(context, new Callback() { // from class: com.baidu.idl.main.facesdk.FaceAuth.3.1
                        @Override // com.baidu.idl.main.facesdk.callback.Callback
                        public void onResponse(int i, String str) {
                            if (i == 0) {
                                PreferencesUtil.putString("statics", "ok");
                            }
                        }
                    });
                }
                String sDPath = FileUitls.getSDPath();
                String str = sDPath + HXBridgeUtil.SPLIT_MARK + "License.zip";
                if (!FileUitls.fileIsExists(str)) {
                    callback.onResponse(-1, "license 文件不存在!");
                    Log.i(FaceAuth.TAG, "file_state->file not found");
                    return;
                }
                if (!ZipUtils.unzip(str)) {
                    callback.onResponse(-1, "license 文件解压失败");
                    Log.i(FaceAuth.TAG, "file_state->license zip failed");
                    return;
                }
                String file = FileUitls.readFile(sDPath + HXBridgeUtil.SPLIT_MARK + "license.key");
                PreferencesUtil.putString("activate_offline_key", file);
                AndroidLicenser androidLicenser = AndroidLicenser.getInstance();
                AndroidLicenser.ErrorCode errorCodeAuthFromFile = androidLicenser.authFromFile(context, file, FaceAuth.LICENSE_FILE_NAME, false, FaceAuth.ALGORITHM_ID);
                AndroidLicenser.ErrorCode errorCode = AndroidLicenser.ErrorCode.SUCCESS;
                if (errorCodeAuthFromFile == errorCode) {
                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                    callback.onResponse(errorCodeAuthFromFile.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
                    return;
                }
                ArrayList<String> license = FileUitls.readLicense(sDPath + HXBridgeUtil.SPLIT_MARK + "license.ini");
                String[] strArr = (String[]) license.toArray(new String[license.size()]);
                if (strArr == null || strArr.length != 2) {
                    return;
                }
                AndroidLicenser.ErrorCode errorCodeAuthFromMemory = androidLicenser.authFromMemory(context, file, strArr, FaceAuth.LICENSE_FILE_NAME, FaceAuth.ALGORITHM_ID);
                if (errorCodeAuthFromMemory != errorCode) {
                    BDLicenseLocalInfo bDLicenseLocalInfoAuthGetLocalInfo = androidLicenser.authGetLocalInfo(context, FaceAuth.ALGORITHM_ID);
                    if (bDLicenseLocalInfoAuthGetLocalInfo != null) {
                        Log.i(FaceAuth.TAG, bDLicenseLocalInfoAuthGetLocalInfo.toString());
                    }
                } else {
                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                }
                callback.onResponse(errorCodeAuthFromMemory.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
            }
        });
    }

    public void initLicenseOnLine(final Context context, final String str, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceAuth.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String string;
                String[] strArrSplit;
                Context context2 = context;
                if (context2 == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                PreferencesUtil.initPrefs(context2);
                if (TextUtils.isEmpty(PreferencesUtil.getString("statics", ""))) {
                    PostDeviceInfo.uploadDeviceInfo(context, new Callback() { // from class: com.baidu.idl.main.facesdk.FaceAuth.2.1
                        @Override // com.baidu.idl.main.facesdk.callback.Callback
                        public void onResponse(int i, String str2) {
                            if (i == 0) {
                                PreferencesUtil.putString("statics", "ok");
                            }
                        }
                    });
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(FaceAuth.LICENSE_FILE_NAME)) {
                    callback.onResponse(2, "license 关键字为空");
                    return;
                }
                AndroidLicenser androidLicenser = AndroidLicenser.getInstance();
                AndroidLicenser.ErrorCode errorCodeAuthFromFile = androidLicenser.authFromFile(context, str, FaceAuth.LICENSE_FILE_NAME, false, FaceAuth.ALGORITHM_ID);
                Log.e(FaceAuth.TAG, "errCode = " + errorCodeAuthFromFile);
                if (errorCodeAuthFromFile == AndroidLicenser.ErrorCode.SUCCESS) {
                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                    callback.onResponse(errorCodeAuthFromFile.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
                    return;
                }
                String deviceId = AndroidLicenser.getDeviceId(context.getApplicationContext());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("deviceId", deviceId);
                    jSONObject.put("key", str);
                    jSONObject.put("platformType", 2);
                    jSONObject.put("version", 5);
                    string = jSONObject.toString();
                } catch (JSONException e) {
                    e.printStackTrace();
                    string = null;
                }
                HttpStatus httpStatusRequestPost = HttpUtils.requestPost("https://ai.baidu.com/activation/key/activate", string, "application/json", FaceAuth.TAG);
                if (httpStatusRequestPost == null) {
                    callback.onResponse(-1, "在线激活失败");
                    return;
                }
                String str2 = httpStatusRequestPost.responseStr;
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    if (jSONObject2.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE) != 0) {
                        String strOptString = jSONObject2.optString("error_msg");
                        Log.i(FaceAuth.TAG, "error_msg->" + strOptString);
                        callback.onResponse(-1, strOptString);
                    } else {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("result");
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("license");
                            if (!TextUtils.isEmpty(strOptString2) && (strArrSplit = strOptString2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length == 2) {
                                PreferencesUtil.putString("activate_online_key", str);
                                AndroidLicenser.ErrorCode errorCodeAuthFromMemory = androidLicenser.authFromMemory(context, str, strArrSplit, FaceAuth.LICENSE_FILE_NAME, FaceAuth.ALGORITHM_ID);
                                if (errorCodeAuthFromMemory != AndroidLicenser.ErrorCode.SUCCESS) {
                                    BDLicenseLocalInfo bDLicenseLocalInfoAuthGetLocalInfo = androidLicenser.authGetLocalInfo(context, FaceAuth.ALGORITHM_ID);
                                    if (bDLicenseLocalInfoAuthGetLocalInfo != null) {
                                        Log.i(FaceAuth.TAG, bDLicenseLocalInfoAuthGetLocalInfo.toString());
                                    }
                                } else {
                                    Log.v(FaceAuth.TAG, "bdface_create_instance status " + FaceAuth.this.nativeCreatInstance());
                                }
                                callback.onResponse(errorCodeAuthFromMemory.ordinal(), androidLicenser.getErrorMsg(FaceAuth.ALGORITHM_ID));
                            }
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                Log.i(FaceAuth.TAG, "netRequest->" + str2);
            }
        });
    }

    public void setActiveLog(BDFaceSDKCommon.BDFaceLogInfo bDFaceLogInfo, int i) {
        nativeSetActiveLog(bDFaceLogInfo.ordinal(), i);
    }

    public void setCoreConfigure(BDFaceSDKCommon.BDFaceCoreRunMode bDFaceCoreRunMode, int i) {
        nativeSetCoreConfigure(bDFaceCoreRunMode.ordinal(), i);
    }

    public void setOnline(boolean z) {
    }
}
