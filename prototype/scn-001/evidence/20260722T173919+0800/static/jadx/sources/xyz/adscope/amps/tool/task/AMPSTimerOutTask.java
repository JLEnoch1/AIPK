package xyz.adscope.amps.tool.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.Timer;
import java.util.TimerTask;
import xyz.adscope.amps.common.AMPSError;
import xyz.adscope.amps.common.AMPSErrorCode;
import xyz.adscope.amps.init.inter.IAMPSInitCallback;
import xyz.adscope.amps.model.AMPSGlobalModel;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSTimerOutTask {
    private static final int AD_REQUEST_TIME_OUT_MESSAGE = 100010;
    private static final int CONFIG_TIME_OUT = 10000;
    private static final int CONFIG_TIME_OUT_MESSAGE = 100012;
    private static final int INIT_ASYNC_TIME_OUT = 5000;
    private static final int INIT_SYNC_TIME_OUT = 3000;
    private static final int INIT_TIME_OUT_MESSAGE = 100011;
    private static final String TAG = "TimerOutTask";
    private AMPSGlobalModel adScopeCycleModel;
    private long configTimeOut;
    private TimerTask configTimeOutTask;
    private Timer configTimer;
    private IAMPSInitCallback initCallback;
    private long initTimeOut;
    private TimerTask initTimeTask;
    private Timer initTimer;
    private boolean isExecuteConfig;
    private boolean isExecuteInit;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: xyz.adscope.amps.tool.task.AMPSTimerOutTask.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case AMPSTimerOutTask.INIT_TIME_OUT_MESSAGE /* 100011 */:
                    LogUtil.i(AMPSTimerOutTask.TAG, "init request time out isExecuteInit : " + AMPSTimerOutTask.this.isExecuteInit);
                    if (!AMPSTimerOutTask.this.isExecuteInit && AMPSTimerOutTask.this.initCallback != null) {
                        IAMPSInitCallback iAMPSInitCallback = AMPSTimerOutTask.this.initCallback;
                        AMPSErrorCode.ASMPLogicErrorEnum aSMPLogicErrorEnum = AMPSErrorCode.ASMPLogicErrorEnum.PLATFORM_ERROR_INIT_TIME_OUT;
                        iAMPSInitCallback.failCallback(new AMPSError(aSMPLogicErrorEnum.getErrorCode(), aSMPLogicErrorEnum.getErrorMsg()));
                    }
                    AMPSTimerOutTask.this.cancelTimerTask();
                    break;
                case AMPSTimerOutTask.CONFIG_TIME_OUT_MESSAGE /* 100012 */:
                    LogUtil.i(AMPSTimerOutTask.TAG, "config request time out isExecuteConfig : " + AMPSTimerOutTask.this.isExecuteConfig);
                    if (!AMPSTimerOutTask.this.isExecuteConfig && AMPSTimerOutTask.this.initCallback != null) {
                        IAMPSInitCallback iAMPSInitCallback2 = AMPSTimerOutTask.this.initCallback;
                        AMPSErrorCode.ASMPLogicErrorEnum aSMPLogicErrorEnum2 = AMPSErrorCode.ASMPLogicErrorEnum.PLATFORM_ERROR_CONFIG_REQUEST_TIME_OUT;
                        iAMPSInitCallback2.failCallback(new AMPSError(aSMPLogicErrorEnum2.getErrorCode(), aSMPLogicErrorEnum2.getErrorMsg()));
                    }
                    AMPSTimerOutTask.this.cancelTimerTask();
                    break;
            }
        }
    };

    public void buildConfigTimerTask() {
        if (this.configTimer == null) {
            this.configTimer = new Timer();
        }
        if (this.configTimeOutTask == null) {
            this.configTimeOutTask = new TimerTask() { // from class: xyz.adscope.amps.tool.task.AMPSTimerOutTask.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    AMPSTimerOutTask.this.mHandler.sendEmptyMessage(AMPSTimerOutTask.CONFIG_TIME_OUT_MESSAGE);
                }
            };
        }
        this.configTimeOut = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
        this.configTimer.schedule(this.configTimeOutTask, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    public void buildInitTimerTask(boolean z) {
        if (this.initTimer == null) {
            this.initTimer = new Timer();
        }
        if (this.initTimeTask == null) {
            this.initTimeTask = new TimerTask() { // from class: xyz.adscope.amps.tool.task.AMPSTimerOutTask.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    AMPSTimerOutTask.this.mHandler.sendEmptyMessage(AMPSTimerOutTask.INIT_TIME_OUT_MESSAGE);
                }
            };
        }
        if (z) {
            this.initTimeOut = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
        } else {
            this.initTimeOut = PushUIConfig.dismissTime;
        }
        this.initTimer.schedule(this.initTimeTask, this.initTimeOut);
    }

    public void cancelTimerTask() {
        TimerTask timerTask = this.initTimeTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.initTimeTask = null;
        }
        Timer timer = this.initTimer;
        if (timer != null) {
            timer.cancel();
            this.initTimer = null;
        }
        TimerTask timerTask2 = this.configTimeOutTask;
        if (timerTask2 != null) {
            timerTask2.cancel();
            this.configTimeOutTask = null;
        }
        Timer timer2 = this.configTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.configTimer = null;
        }
    }

    public void setIsExecuteConfig(boolean z) {
        this.isExecuteConfig = z;
    }
}
