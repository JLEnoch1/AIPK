package com.taobao.accs.net;

import anet.channel.session.TnetSpdySession;
import com.taobao.accs.AccsState;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes5.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f18009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f18010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ byte[] f18011c;
    final /* synthetic */ TnetSpdySession d;
    final /* synthetic */ j e;

    o(j jVar, int i, int i2, byte[] bArr, TnetSpdySession tnetSpdySession) {
        this.e = jVar;
        this.f18009a = i;
        this.f18010b = i2;
        this.f18011c = bArr;
        this.d = tnetSpdySession;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.t.i("onDataReceive", "type", Integer.valueOf(this.f18009a), Constants.KEY_DATA_ID, Integer.valueOf(this.f18010b));
        AccsState.getInstance().a(this.e.m, AccsState.LAST_MSG_RECEIVE_TIME, Integer.valueOf(this.f18010b));
        if (this.f18009a != 200) {
            this.e.t.e("drop frame len:" + this.f18011c.length + " frameType" + this.f18009a);
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e.e.a(this.f18011c, this.d.getHost());
            com.taobao.accs.ut.a.d dVarG = this.e.e.g();
            if (dVarG != null) {
                dVarG.f18041c = String.valueOf(jCurrentTimeMillis);
                dVarG.g = this.e.f17985c == 0 ? "service" : "inapp";
                dVarG.a();
            }
        } catch (Throwable th) {
            this.e.t.e("onDataReceive", th);
            UTMini.getInstance().commitEvent(66001, "DATA_RECEIVE", UtilityImpl.a(th));
        }
    }
}
