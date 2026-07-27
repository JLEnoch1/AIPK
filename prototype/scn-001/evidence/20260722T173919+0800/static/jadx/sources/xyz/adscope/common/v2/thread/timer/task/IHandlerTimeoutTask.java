package xyz.adscope.common.v2.thread.timer.task;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import xyz.adscope.common.v2.handle.WeakReferenceHandler;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IHandlerTimeoutTask extends ICommonTimeoutTask {
    public static final int SCHEDULE_TIMEOUT_MSG = 1001;
    public static final int TIMEOUT_INIT_CONFIG = 10000;
    public static final int TIMEOUT_REQUEST_AD_DEFAULT = 10000;
    private final Handler mTaskHandler;

    private static class TimeoutHandler extends WeakReferenceHandler {
        private final IHandlerTimeoutTask task;

        @Override // xyz.adscope.common.v2.handle.WeakReferenceHandler
        public void scopeHandleMessage(Message message) {
            IHandlerTimeoutTask iHandlerTimeoutTask;
            if (message == null || message.what != 1001 || (iHandlerTimeoutTask = this.task) == null) {
                return;
            }
            iHandlerTimeoutTask.handleMessageExecute();
            this.task.cancelCountDown();
        }

        private TimeoutHandler(Context context, IHandlerTimeoutTask iHandlerTimeoutTask) {
            super(context);
            this.task = iHandlerTimeoutTask;
        }
    }

    public IHandlerTimeoutTask(Context context, long j) {
        super(j);
        this.mTaskHandler = new TimeoutHandler(context, this);
    }

    @Override // xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask
    public void cancelCountDown() {
        Handler handler = this.mTaskHandler;
        if (handler != null && handler.hasMessages(1001)) {
            this.mTaskHandler.removeMessages(1001);
        }
        super.cancelCountDown();
    }

    protected abstract void handleMessageExecute();

    @Override // xyz.adscope.common.v2.thread.timer.task.ICommonTimeoutTask
    protected void onScheduleTimeout() {
        this.mTaskHandler.sendEmptyMessage(1001);
    }
}
