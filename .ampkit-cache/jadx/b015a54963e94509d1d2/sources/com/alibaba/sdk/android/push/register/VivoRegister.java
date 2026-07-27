package com.alibaba.sdk.android.push.register;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.sdk.android.push.VivoBadgeReceiver;
import com.alibaba.sdk.android.push.impl.VivoMsgParseImpl;
import com.alibaba.sdk.android.push.utils.SysUtils;
import com.taobao.agoo.a.a.c;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes.dex */
public class VivoRegister {
    public static final String TAG = "MPS:vivo";
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static Context mContext;
    private static VivoBadgeReceiver vivoBadgeReceiver;

    static class logger {
        logger() {
        }

        public static void d(String str) {
            Log.e("VivoRegister", str);
        }

        public static void e(String str) {
            Log.e("VivoRegister", str);
        }

        public static void i(String str) {
            Log.e("VivoRegister", str);
        }

        public static void w(String str) {
            Log.e("VivoRegister", str);
        }
    }

    public static void register(final Context context) {
        if (context == null) {
            return;
        }
        try {
            mContext = context.getApplicationContext();
            if (!SysUtils.isMainProcess(context)) {
                logger.i("not in main process, return");
                return;
            }
            if (!PushClient.getInstance(context).isSupport()) {
                logger.e("this device is not support vivo push");
                return;
            }
            PushClient.getInstance(context).checkManifest();
            logger.d("register start");
            ThirdPushManager.registerImpl(new VivoMsgParseImpl());
            PushClient.getInstance(context).initialize();
            PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: com.alibaba.sdk.android.push.register.VivoRegister.1
                @Override // com.vivo.push.IPushActionListener
                public void onStateChanged(int i) {
                    logger.d("turnOnPush state:" + i);
                    if (i == 0) {
                        String regId = PushClient.getInstance(context).getRegId();
                        logger.d("getRegId  regId:" + regId);
                        if (TextUtils.isEmpty(regId)) {
                            return;
                        }
                        NotifManager notifManager = new NotifManager();
                        notifManager.init(context.getApplicationContext());
                        notifManager.reportThirdPushToken(regId, "VIVO_TOKEN", "1.0.4", true);
                    }
                }
            });
            vivoBadgeReceiver = new VivoBadgeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(VivoBadgeReceiver.ACTION_MPM_MESSAGE_BOX_UNREAD);
            LocalBroadcastManager.getInstance(context).registerReceiver(vivoBadgeReceiver, intentFilter);
        } catch (Throwable th) {
            logger.e(c.JSON_CMD_REGISTER + th);
        }
    }

    public static void unregister() {
        logger.i(MiPushClient.COMMAND_UNREGISTER);
        if (vivoBadgeReceiver != null) {
            LocalBroadcastManager.getInstance(mContext).unregisterReceiver(vivoBadgeReceiver);
        }
        PushClient.getInstance(mContext).turnOffPush(new IPushActionListener() { // from class: com.alibaba.sdk.android.push.register.VivoRegister.2
            @Override // com.vivo.push.IPushActionListener
            public void onStateChanged(int i) {
                logger.d("turnOffPush state:" + i);
            }
        });
    }
}
