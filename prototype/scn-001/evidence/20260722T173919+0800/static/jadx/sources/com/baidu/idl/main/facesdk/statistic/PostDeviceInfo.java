package com.baidu.idl.main.facesdk.statistic;

import android.content.Context;
import android.util.Log;
import com.baidu.idl.main.facesdk.BuildConfig;
import com.baidu.idl.main.facesdk.callback.Callback;
import com.baidu.vis.unified.license.AndroidLicenser;
import com.baidu.vis.unified.license.HttpStatus;
import com.baidu.vis.unified.license.HttpUtils;
import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PostDeviceInfo {
    public static void uploadDeviceInfo(final Context context, final Callback callback) {
        new Thread(new Runnable() { // from class: com.baidu.idl.main.facesdk.statistic.PostDeviceInfo.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String deviceId = AndroidLicenser.getDeviceId(context.getApplicationContext());
                String systemVersion = DeviceInfoUtil.getSystemVersion();
                float fLongValue = (Long.valueOf(DeviceInfoUtil.getRamInfo(context)).longValue() / 1024) / 1024;
                float deviceBasicFrequency = DeviceInfoUtil.getDeviceBasicFrequency() / 1000;
                int numberOfCPUCores = DeviceInfoUtil.getNumberOfCPUCores();
                int iIntValue = DeviceInfoUtil.getCPUBit().intValue();
                Integer networkState = NetWorkUtil.getNetworkState(context);
                String string = null;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("analysisType", "offline_Sdk");
                    jSONObject.put("deviceId", deviceId);
                    jSONObject.put("cpuCore", numberOfCPUCores);
                    jSONObject.put("cpuBit", iIntValue);
                    jSONObject.put("ghz", Math.round(deviceBasicFrequency));
                    jSONObject.put("ram", Math.round(fLongValue));
                    jSONObject.put("networkType", networkState);
                    jSONObject.put("networkDesc", networkState.intValue() == 1 ? "WIFI网络" : networkState.intValue() == 2 ? "2G网络" : networkState.intValue() == 3 ? "3G网络" : networkState.intValue() == 4 ? "4G网络" : networkState.intValue() == 5 ? "有线网卡" : "其他网络模块");
                    jSONObject.put("os", 1);
                    jSONObject.put("osVersion", systemVersion);
                    jSONObject.put("sdk", 1);
                    jSONObject.put(Constants.KEY_SDK_VERSION, BuildConfig.VERSION_NAME);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mh", "offlineSdkStatistic");
                    jSONObject2.put("dt", jSONObject);
                    string = jSONObject2.toString();
                    Log.i("bdface", "参数是：" + string);
                } catch (JSONException e) {
                    e.getStackTrace();
                }
                HttpStatus httpStatusRequestPost = HttpUtils.requestPost("http://brain.baidu.com/record/api", string, "application/json", "zxq");
                if (httpStatusRequestPost == null) {
                    callback.onResponse(-1, "请求失败");
                    return;
                }
                String str = httpStatusRequestPost.responseStr;
                Log.i("bdface", "response结果：" + str);
                try {
                    JSONObject jSONObject3 = new JSONObject(str);
                    callback.onResponse(jSONObject3.optInt("code"), jSONObject3.optString("msg"));
                } catch (JSONException e2) {
                    e2.getStackTrace();
                }
            }
        }).start();
    }
}
