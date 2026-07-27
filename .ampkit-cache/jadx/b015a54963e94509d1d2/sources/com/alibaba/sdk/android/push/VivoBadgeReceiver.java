package com.alibaba.sdk.android.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.taobao.accs.common.Constants;
import com.vivo.push.PushClientConstants;

/* JADX INFO: loaded from: classes.dex */
public class VivoBadgeReceiver extends BroadcastReceiver {
    public static final String ACTION_MPM_MESSAGE_BOX_UNREAD = "msg.action.ACTION_MPM_MESSAGE_BOX_UNREAD";
    public static final String EXTRA_KEY_TIP_NUMBER = "tipNumber";
    public static final String EXTRA_KEY_TIP_TYPE = "tipType";
    public static final int FLAG_RECEIVER_INCLUDE_BACKGROUND = 16777216;
    public static final String TAG = "MPS:VivoBadgeReceiver";
    private static AmsLogger logger = AmsLogger.getLogger(TAG);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            logger.d("onReceive badge broadcast");
            int intExtra = intent.getIntExtra(EXTRA_KEY_TIP_TYPE, -1);
            int intExtra2 = intent.getIntExtra(EXTRA_KEY_TIP_NUMBER, 0);
            Intent intent2 = new Intent();
            intent2.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent2.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
            intent2.putExtra(PushClientConstants.TAG_CLASS_NAME, "com.taobao.tao.welcome.Welcome");
            if (intExtra2 <= 0 || intExtra != 0) {
                logger.d("onReceive badge reset ");
                intent2.putExtra("notificationNum", 0);
            } else {
                logger.d("onReceive badge tipNum: " + intExtra2);
                intent2.putExtra("notificationNum", intExtra2);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                intent2.addFlags(16777216);
            }
            context.sendBroadcast(intent2);
        } catch (Exception e) {
            logger.e("onReceive badge error ", e);
            e.printStackTrace();
        }
    }
}
