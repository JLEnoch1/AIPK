package com.alibaba.sdk.android.push.huawei;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.push.register.ThirdPushManager;
import com.huawei.hms.push.RemoteMessage;
import com.netease.nimlib.sdk.mixpush.HWPushMessageService;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class HuaweiPushService extends HWPushMessageService {
    private static final String HUAWEI_TOKEN = "HW_TOKEN";
    private static final String TAG = "MPS:HuaweiPushReceiver";

    @Override // com.netease.nimlib.sdk.mixpush.HWPushMessageService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        try {
            if (HuaWeiRegister.isChannelRegister) {
                Intent intent = new Intent();
                intent.setAction("org.agoo.android.intent.action.PING_V4");
                intent.setClassName(AgooConstants.TAOBAO_PACKAGE, "com.taobao.accs.ChannelService");
                intent.putExtra("source", "huawei-bundle");
            }
            String data = remoteMessage.getData();
            Log.e(TAG, "onPushMsg content:" + data + new Object[0]);
            ThirdPushManager.onPushMsg(this, ThirdPushManager.ThirdPushReportKeyword.HUAWEI.thirdMsgKeyword, data);
        } catch (Throwable th) {
            Log.e(TAG, "onPushMsg" + th + new Object[0]);
        }
    }

    @Override // com.netease.nimlib.sdk.mixpush.HWPushMessageService
    public void onNewToken(String str) {
        Log.e(TAG, "onNewToken");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Log.i(TAG, "onToken token:" + str + " " + new Object[0]);
            ThirdPushManager.reportToken(this, ThirdPushManager.ThirdPushReportKeyword.HUAWEI.thirdTokenKeyword, str, "5.3.0.304");
        } catch (Throwable th) {
            Log.e(TAG, "onToken " + th + " " + new Object[0]);
        }
    }

    public void onPushState(Context context, boolean z) {
    }
}
