package com.ss.android.socialbase.downloader.ws;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes5.dex */
public final class up implements Handler.Callback {
    private volatile Handler j = new Handler(j.j, this);

    private static class j {
        private static final Looper j;

        static {
            HandlerThread handlerThread = new HandlerThread("DownloadWatchDog");
            handlerThread.start();
            j = handlerThread.getLooper();
        }
    }

    public interface xt {
        long j();
    }

    public static Looper j() {
        return j.j;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what != 0) {
            return true;
        }
        try {
            xt xtVar = (xt) message.obj;
            long j2 = xtVar.j();
            if (j2 <= 0) {
                return true;
            }
            j(xtVar, j2);
            return true;
        } catch (Throwable th) {
            vl.j(th);
            return true;
        }
    }

    public void xt() {
        Handler handler = this.j;
        if (handler == null) {
            return;
        }
        this.j = null;
        handler.removeCallbacksAndMessages(null);
    }

    public void j(xt xtVar, long j2) {
        Handler handler = this.j;
        if (handler == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = xtVar;
        handler.sendMessageDelayed(messageObtain, j2);
    }
}
