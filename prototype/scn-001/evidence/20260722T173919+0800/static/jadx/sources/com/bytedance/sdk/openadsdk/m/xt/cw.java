package com.bytedance.sdk.openadsdk.m.xt;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.tl;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Handler.Callback {
    private Handler j;

    private static class j {
        public static final cw j = new cw();
    }

    public static cw j() {
        return j.j;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        ((Runnable) message.obj).run();
        return false;
    }

    private cw() {
        this.j = new Handler(tl.j().getLooper(), this);
    }

    public void j(Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = runnable;
        this.j.sendMessage(messageObtain);
    }

    public void j(Runnable runnable, long j2) {
        this.j.postDelayed(runnable, j2);
    }
}
