package com.taobao.accs.data;

import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.common.Constants;
import com.taobao.accs.ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f17933a;

    c(a aVar) {
        this.f17933a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f17933a) {
            if (this.f17933a.f == 0) {
                ALog.e("AssembleMessage", "timeout", Constants.KEY_DATA_ID, this.f17933a.f17930b);
                this.f17933a.f = 1;
                this.f17933a.h.clear();
                AppMonitor.getInstance().commitStat(new AssembleMonitor(this.f17933a.f17930b, String.valueOf(this.f17933a.f)));
            }
        }
    }
}
