package com.xiaomi.push;

import android.os.SystemClock;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes5.dex */
public abstract class fs extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Exception f19493a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Socket f554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected XMPushService f19494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19495c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    String f555c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;

    public fs(XMPushService xMPushService, fm fmVar) {
        super(xMPushService, fmVar);
        this.f19493a = null;
        this.f555c = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.f19494b = xMPushService;
    }

    private void a(fm fmVar) throws Throwable {
        a(fmVar.c(), fmVar.m463a());
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0309  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r29, int r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.fs.a(java.lang.String, int):void");
    }

    co a(String str) {
        co coVarA = cs.a().a(str, false);
        if (!coVarA.b()) {
            go.a(new fv(this, str));
        }
        return coVarA;
    }

    @Override // com.xiaomi.push.fl
    /* JADX INFO: renamed from: a */
    public String mo457a() {
        return this.d;
    }

    public Socket a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected synchronized void mo468a() {
    }

    protected synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        ((fl) this).f540a = "";
        try {
            this.f554a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            if (!bg.b(this.f19494b)) {
                return;
            }
            int i = this.f19495c + 1;
            this.f19495c = i;
            if (i < 2) {
                return;
            }
            String strMo457a = mo457a();
            com.xiaomi.channel.commonutils.logger.b.m148a("max short conn time reached, sink down current host:" + strMo457a);
            a(strMo457a, 0L, exc);
        }
        this.f19495c = 0;
    }

    protected void a(String str, long j, Exception exc) {
        co coVarA = cs.a().a(fm.a(), false);
        if (coVarA != null) {
            coVarA.b(str, j, 0L, exc);
            cs.a().m315c();
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo448a(boolean z);

    @Override // com.xiaomi.push.fl
    public void a(fa[] faVarArr) throws fw {
        throw new fw("Don't support send Blob");
    }

    @Override // com.xiaomi.push.fl
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    @Override // com.xiaomi.push.fl
    public void b(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        mo448a(z);
        if (z) {
            return;
        }
        this.f19494b.a(new ft(this, 13, jCurrentTimeMillis), ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    public String c() {
        return ((fl) this).f540a;
    }

    public void c(int i, Exception exc) {
        this.f19494b.a(new fu(this, 2, i, exc));
    }

    public synchronized void e() {
        try {
            if (!m462c() && !m461b()) {
                a(0, 0, (Exception) null);
                a(((fl) this).f537a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new fw(e);
        }
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}
