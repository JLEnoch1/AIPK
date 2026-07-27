package com.taobao.accs.net;

import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.AccsState;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f18012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f18013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f18014c;
    final /* synthetic */ boolean d;
    final /* synthetic */ j e;

    p(j jVar, int i, String str, int i2, boolean z) {
        this.e = jVar;
        this.f18012a = i;
        this.f18013b = str;
        this.f18014c = i2;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Message.a next;
        Message messageB;
        AccsState.getInstance().b(this.e.m, AccsState.RECENT_ERRORS, "oe " + this.f18012a + " " + this.f18013b);
        int i = this.f18014c;
        if (i > 0) {
            Message.a aVar = new Message.a(i, "");
            Iterator<Message.a> it = this.e.e.f().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next.equals(aVar)) {
                        break;
                    }
                }
            }
            if (next != null && (messageB = this.e.e.b(next.b())) != null) {
                if (this.d) {
                    if (!this.e.a(messageB, 2000)) {
                        this.e.e.a(messageB, AccsErrorCode.convertNetworkSdkError(this.f18012a, this.f18013b).detail(AccsErrorCode.getAllDetails(null)).build());
                    }
                    if (messageB.e() != null) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_tnet", 0.0d);
                    }
                } else {
                    this.e.e.a(messageB, AccsErrorCode.convertNetworkSdkError(this.f18012a, this.f18013b).detail(AccsErrorCode.getAllDetails(null)).build());
                }
            }
        }
        int i2 = this.f18014c;
        if (i2 >= 0 || !this.d) {
            return;
        }
        this.e.b(i2);
    }
}
