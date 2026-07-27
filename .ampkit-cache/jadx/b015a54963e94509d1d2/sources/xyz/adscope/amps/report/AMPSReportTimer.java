package xyz.adscope.amps.report;

import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSReportTimer {
    private AMPSReportTimerListener reportTimerListener;
    private long time;
    private TimerTask timeTask;
    private Timer timer;

    public interface AMPSReportTimerListener {
        void onTrigger();
    }

    public AMPSReportTimer(AMPSReportTimerListener aMPSReportTimerListener, String str) {
        this.time = PushUIConfig.dismissTime;
        this.reportTimerListener = aMPSReportTimerListener;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.time = Long.parseLong(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buildReportTimerTask() {
        if (this.timer == null) {
            this.timer = new Timer();
        }
        if (this.timeTask == null) {
            this.timeTask = new TimerTask() { // from class: xyz.adscope.amps.report.AMPSReportTimer.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        if (AMPSReportTimer.this.reportTimerListener != null) {
                            AMPSReportTimer.this.reportTimerListener.onTrigger();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            };
        }
        this.timer.schedule(this.timeTask, this.time);
    }

    public void cancelTimerTask() {
        TimerTask timerTask = this.timeTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.timeTask = null;
        }
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        this.reportTimerListener = null;
    }
}
