package com.taobao.accs.net;

import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f17987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f17988c;
    final /* synthetic */ b d;

    c(b bVar, String str, long j, boolean z) {
        this.d = bVar;
        this.f17986a = str;
        this.f17987b = j;
        this.f17988c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Message messageA = this.d.e.a(this.f17986a);
        if (messageA != null) {
            this.d.e.a(messageA, AccsErrorCode.REQ_TIME_OUT.copy().msg("发送超过" + this.f17987b + "未收到回执").detail(AccsErrorCode.getAllDetails(null)).build());
            this.d.a(this.f17986a, this.f17988c, "receive data time out");
            ALog.e(this.d.d(), this.f17986a + "-> receive data time out!", new Object[0]);
        }
    }
}
