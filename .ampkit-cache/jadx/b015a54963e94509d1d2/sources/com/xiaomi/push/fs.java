package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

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
    */
    private void a(String str, int i) throws Throwable {
        StringBuilder sb;
        boolean z;
        Iterator<String> it;
        co coVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        co coVar2;
        String str7;
        String str8;
        String string;
        String str9;
        String str10;
        co coVar3;
        String str11;
        String str12;
        String str13;
        StringBuilder sb2;
        String str14 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        this.f19493a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        int iIntValue = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + str).intValue();
        co coVarA = a(str);
        com.xiaomi.channel.commonutils.logger.b.a(Integer.valueOf(iIntValue));
        if (coVarA != null) {
            arrayList = coVarA.a(true);
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        this.g = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM251a = bg.m251a((Context) this.f19494b);
        StringBuilder sb3 = new StringBuilder();
        Iterator<String> it2 = arrayList.iterator();
        String str15 = "";
        int i2 = 0;
        while (it2.hasNext()) {
            String next = it2.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((fl) this).f535a++;
            int i3 = i2 + 1;
            try {
                try {
                    try {
                        com.xiaomi.channel.commonutils.logger.b.m148a("begin to connect to " + next);
                        this.f554a = a();
                        it = it2;
                    } catch (Exception e) {
                        e = e;
                        str4 = str14;
                        it = it2;
                    }
                } catch (Throwable th) {
                    th = th;
                    str4 = str14;
                    it = it2;
                }
            } catch (Exception e2) {
                e = e2;
                it = it2;
                coVar = coVarA;
                str2 = strM251a;
                str3 = str14;
                sb = sb3;
            }
            try {
                this.f554a.connect(cq.m305a(next, i), 8000);
                com.xiaomi.channel.commonutils.logger.b.m148a("tcp connected");
                this.f554a.setTcpNoDelay(true);
                this.d = next;
                mo468a();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    ((fl) this).f536a = jCurrentTimeMillis2;
                    ((fl) this).f545b = strM251a;
                    if (coVarA != null) {
                        str5 = str15;
                        str4 = str14;
                        str6 = strM251a;
                        sb = sb3;
                        coVar = coVarA;
                        try {
                            coVarA.b(next, jCurrentTimeMillis2, 0L);
                        } catch (Exception e3) {
                            e = e3;
                            next = next;
                            str15 = str5;
                            str2 = str6;
                            str3 = str4;
                            try {
                                this.f19493a = e;
                                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f19493a.getClass().getSimpleName());
                                sb.append("\n");
                                if (TextUtils.isEmpty(str15)) {
                                }
                                gz.a(next, this.f19493a);
                                if (coVar == null) {
                                }
                                if (TextUtils.equals(str12, bg.m251a((Context) this.f19494b))) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                coVar2 = coVar;
                                str4 = str3;
                                str7 = str2;
                                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f19493a.getClass().getSimpleName());
                                sb.append("\n");
                                if (TextUtils.isEmpty(str15)) {
                                }
                                gz.a(next, this.f19493a);
                                if (coVar2 != null) {
                                }
                                if (!TextUtils.equals(str7, bg.m251a((Context) this.f19494b))) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            next = next;
                            try {
                                this.f19493a = new Exception("abnormal exception", th);
                                com.xiaomi.channel.commonutils.logger.b.a(th);
                                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f19493a.getClass().getSimpleName());
                                sb.append("\n");
                                if (TextUtils.isEmpty(str5)) {
                                }
                                gz.a(next, this.f19493a);
                                if (coVar != null) {
                                }
                                str10 = str6;
                                if (TextUtils.equals(str10, bg.m251a((Context) this.f19494b))) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                str15 = str5;
                                coVar2 = coVar;
                                str7 = str6;
                                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                sb.append("SMACK: Could not connect to ");
                                sb.append(next);
                                sb.append(" port:");
                                sb.append(i);
                                sb.append(" err:");
                                sb.append(this.f19493a.getClass().getSimpleName());
                                sb.append("\n");
                                if (TextUtils.isEmpty(str15)) {
                                    str13 = str15 + str4 + next;
                                } else {
                                    str13 = next;
                                }
                                gz.a(next, this.f19493a);
                                if (coVar2 != null) {
                                    coVar2.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f19493a);
                                }
                                if (!TextUtils.equals(str7, bg.m251a((Context) this.f19494b))) {
                                    throw th;
                                }
                                str15 = str13;
                                i2 = i3;
                                z = false;
                                cs.a().m315c();
                                int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (z) {
                                }
                            }
                        }
                    } else {
                        str4 = str14;
                        str5 = str15;
                        str6 = strM251a;
                        sb = sb3;
                        coVar = coVarA;
                    }
                    this.g = SystemClock.elapsedRealtime();
                    sb2 = new StringBuilder();
                    sb2.append("connected to ");
                    next = next;
                } catch (Exception e4) {
                    e = e4;
                    str4 = str14;
                    sb = sb3;
                    coVar = coVarA;
                    next = next;
                    str2 = strM251a;
                    str3 = str4;
                    this.f19493a = e;
                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                    sb.append("SMACK: Could not connect to ");
                    sb.append(next);
                    sb.append(" port:");
                    sb.append(i);
                    sb.append(" err:");
                    sb.append(this.f19493a.getClass().getSimpleName());
                    sb.append("\n");
                    if (TextUtils.isEmpty(str15)) {
                        string = str15 + str3 + next;
                    } else {
                        string = next;
                    }
                    gz.a(next, this.f19493a);
                    if (coVar == null) {
                        coVar3 = coVar;
                        str11 = str3;
                        str12 = str2;
                        coVar.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f19493a);
                    } else {
                        coVar3 = coVar;
                        str11 = str3;
                        str12 = str2;
                    }
                    if (TextUtils.equals(str12, bg.m251a((Context) this.f19494b))) {
                        str15 = string;
                        i2 = i3;
                        z = false;
                        cs.a().m315c();
                        int iElapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                        if (z) {
                        }
                    } else {
                        str15 = string;
                        coVarA = coVar3;
                        sb3 = sb;
                        strM251a = str12;
                        i2 = i3;
                        it2 = it;
                        str14 = str11;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str4 = str14;
                    str5 = str15;
                    str6 = strM251a;
                    sb = sb3;
                    coVar = coVarA;
                }
                try {
                    sb2.append(next);
                    sb2.append(" in ");
                    sb2.append(((fl) this).f536a);
                    com.xiaomi.channel.commonutils.logger.b.m148a(sb2.toString());
                    i2 = i3;
                    str15 = str5;
                    z = true;
                    break;
                } catch (Exception e5) {
                    e = e5;
                    str15 = str5;
                    str2 = str6;
                    str3 = str4;
                    this.f19493a = e;
                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                    sb.append("SMACK: Could not connect to ");
                    sb.append(next);
                    sb.append(" port:");
                    sb.append(i);
                    sb.append(" err:");
                    sb.append(this.f19493a.getClass().getSimpleName());
                    sb.append("\n");
                    if (TextUtils.isEmpty(str15)) {
                    }
                    gz.a(next, this.f19493a);
                    if (coVar == null) {
                    }
                    if (TextUtils.equals(str12, bg.m251a((Context) this.f19494b))) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    this.f19493a = new Exception("abnormal exception", th);
                    com.xiaomi.channel.commonutils.logger.b.a(th);
                    com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                    sb.append("SMACK: Could not connect to ");
                    sb.append(next);
                    sb.append(" port:");
                    sb.append(i);
                    sb.append(" err:");
                    sb.append(this.f19493a.getClass().getSimpleName());
                    sb.append("\n");
                    if (TextUtils.isEmpty(str5)) {
                        string = next;
                        str8 = str4;
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str5);
                        str8 = str4;
                        sb4.append(str8);
                        sb4.append(next);
                        string = sb4.toString();
                    }
                    gz.a(next, this.f19493a);
                    if (coVar != null) {
                        String str16 = next;
                        str9 = str8;
                        coVar.b(str16, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.f19493a);
                    } else {
                        str9 = str8;
                    }
                    str10 = str6;
                    if (TextUtils.equals(str10, bg.m251a((Context) this.f19494b))) {
                        str15 = string;
                        coVar3 = coVar;
                        str11 = str9;
                        str12 = str10;
                        coVarA = coVar3;
                        sb3 = sb;
                        strM251a = str12;
                        i2 = i3;
                        it2 = it;
                        str14 = str11;
                    } else {
                        str15 = string;
                        i2 = i3;
                        z = false;
                    }
                }
            } catch (Exception e6) {
                e = e6;
                str4 = str14;
                sb = sb3;
                coVar = coVarA;
                str2 = strM251a;
                str3 = str4;
                this.f19493a = e;
                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                sb.append("SMACK: Could not connect to ");
                sb.append(next);
                sb.append(" port:");
                sb.append(i);
                sb.append(" err:");
                sb.append(this.f19493a.getClass().getSimpleName());
                sb.append("\n");
                if (TextUtils.isEmpty(str15)) {
                }
                gz.a(next, this.f19493a);
                if (coVar == null) {
                }
                if (TextUtils.equals(str12, bg.m251a((Context) this.f19494b))) {
                }
            } catch (Throwable th7) {
                th = th7;
                str4 = str14;
                str5 = str15;
                str6 = strM251a;
                sb = sb3;
                coVar = coVarA;
                this.f19493a = new Exception("abnormal exception", th);
                com.xiaomi.channel.commonutils.logger.b.a(th);
                com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                sb.append("SMACK: Could not connect to ");
                sb.append(next);
                sb.append(" port:");
                sb.append(i);
                sb.append(" err:");
                sb.append(this.f19493a.getClass().getSimpleName());
                sb.append("\n");
                if (TextUtils.isEmpty(str5)) {
                }
                gz.a(next, this.f19493a);
                if (coVar != null) {
                }
                str10 = str6;
                if (TextUtils.equals(str10, bg.m251a((Context) this.f19494b))) {
                }
            }
        }
        sb = sb3;
        z = false;
        cs.a().m315c();
        int iElapsedRealtime22 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
        if (z) {
            gz.a(0, ew.BATCH_TCP_CONN_SUCCESS.a(), iElapsedRealtime22, str15, i2);
        } else {
            gz.a(0, ew.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime22, str15, bg.c(this.f19494b.getApplicationContext()) ? 1 : 0);
            throw new fw(sb.toString());
        }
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
