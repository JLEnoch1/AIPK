package com.xiaomi.push.service;

import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.utl.BaseMonitor;
import com.xiaomi.push.co;
import com.xiaomi.push.cs;
import com.xiaomi.push.db;
import com.xiaomi.push.du;
import com.xiaomi.push.ew;
import com.xiaomi.push.fa;
import com.xiaomi.push.fm;
import com.xiaomi.push.fz;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gq;
import com.xiaomi.push.gz;
import com.xiaomi.push.service.av;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XMPushService f19754a;

    au(XMPushService xMPushService) {
        this.f19754a = xMPushService;
    }

    private void a(fz fzVar) {
        String strC = fzVar.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        String[] strArrSplit = strC.split(";");
        co coVarA = cs.a().a(fm.a(), false);
        if (coVarA == null || strArrSplit.length <= 0) {
            return;
        }
        coVarA.a(strArrSplit);
        this.f19754a.a(20, (Exception) null);
        this.f19754a.a(true);
    }

    private void b(gc gcVar) {
        av.b bVarA;
        String strL = gcVar.l();
        String strK = gcVar.k();
        if (TextUtils.isEmpty(strL) || TextUtils.isEmpty(strK) || (bVarA = av.a().a(strK, strL)) == null) {
            return;
        }
        gq.a(this.f19754a, bVarA.f1054a, gq.a(gcVar.mo481a()), true, true, System.currentTimeMillis());
    }

    private void c(fa faVar) {
        av.b bVarA;
        String strG = faVar.g();
        String string = Integer.toString(faVar.a());
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(string) || (bVarA = av.a().a(string, strG)) == null) {
            return;
        }
        gq.a(this.f19754a, bVarA.f1054a, faVar.c(), true, true, System.currentTimeMillis());
    }

    public void a(fa faVar) {
        if (5 != faVar.a()) {
            c(faVar);
        }
        try {
            b(faVar);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + faVar.a() + " cmd = " + faVar.m435a() + " packetid = " + faVar.e() + " failure ", e);
        }
    }

    public void a(gc gcVar) {
        if (!"5".equals(gcVar.k())) {
            b(gcVar);
        }
        String strK = gcVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = "1";
            gcVar.l("1");
        }
        if (strK.equals("0")) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Received wrong packet with chid = 0 : " + gcVar.mo481a());
        }
        if (gcVar instanceof ga) {
            fz fzVarA = gcVar.a("kick");
            if (fzVarA != null) {
                String strL = gcVar.l();
                String strA = fzVarA.a("type");
                String strA2 = fzVarA.a(MediationConstant.KEY_REASON);
                com.xiaomi.channel.commonutils.logger.b.m148a("kicked by server, chid=" + strK + " res=" + av.b.a(strL) + " type=" + strA + " reason=" + strA2);
                if (!"wait".equals(strA)) {
                    this.f19754a.a(strK, strL, 3, strA2, strA);
                    av.a().m743a(strK, strL);
                    return;
                }
                av.b bVarA = av.a().a(strK, strL);
                if (bVarA != null) {
                    this.f19754a.a(bVarA);
                    bVarA.a(av.c.unbind, 3, 0, strA2, strA);
                    return;
                }
                return;
            }
        } else if (gcVar instanceof gb) {
            gb gbVar = (gb) gcVar;
            if ("redir".equals(gbVar.b())) {
                fz fzVarA2 = gbVar.a(DispatchConstants.HOSTS);
                if (fzVarA2 != null) {
                    a(fzVarA2);
                    return;
                }
                return;
            }
        }
        this.f19754a.b().a(this.f19754a, strK, gcVar);
    }

    public void b(fa faVar) {
        StringBuilder sb;
        String strM392a;
        String string;
        av.c cVar;
        int i;
        int i2;
        String strM435a = faVar.m435a();
        if (faVar.a() != 0) {
            String string2 = Integer.toString(faVar.a());
            if (!"SECMSG".equals(faVar.m435a())) {
                if (!"BIND".equals(strM435a)) {
                    if ("KICK".equals(strM435a)) {
                        du.g gVarA = du.g.a(faVar.m439a());
                        String strG = faVar.g();
                        String strM387a = gVarA.m387a();
                        String strM389b = gVarA.m389b();
                        com.xiaomi.channel.commonutils.logger.b.m148a("kicked by server, chid=" + string2 + " res= " + av.b.a(strG) + " type=" + strM387a + " reason=" + strM389b);
                        if (!"wait".equals(strM387a)) {
                            this.f19754a.a(string2, strG, 3, strM389b, strM387a);
                            av.a().m743a(string2, strG);
                            return;
                        }
                        av.b bVarA = av.a().a(string2, strG);
                        if (bVarA != null) {
                            this.f19754a.a(bVarA);
                            bVarA.a(av.c.unbind, 3, 0, strM389b, strM387a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                du.d dVarA = du.d.a(faVar.m439a());
                String strG2 = faVar.g();
                av.b bVarA2 = av.a().a(string2, strG2);
                if (bVarA2 == null) {
                    return;
                }
                if (dVarA.m366a()) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("SMACK: channel bind succeeded, chid=" + faVar.a());
                    bVarA2.a(av.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM365a = dVarA.m365a();
                if (BaseMonitor.ALARM_POINT_AUTH.equals(strM365a)) {
                    if ("invalid-sig".equals(dVarA.m367b())) {
                        com.xiaomi.channel.commonutils.logger.b.m148a("SMACK: bind error invalid-sig token = " + bVarA2.f19758c + " sec = " + bVarA2.h);
                        gz.a(0, ew.BIND_INVALID_SIG.a(), 1, null, 0);
                    }
                    cVar = av.c.unbind;
                    i = 1;
                    i2 = 5;
                } else {
                    if (!"cancel".equals(strM365a)) {
                        if ("wait".equals(strM365a)) {
                            this.f19754a.a(bVarA2);
                            bVarA2.a(av.c.unbind, 1, 7, dVarA.m367b(), strM365a);
                        }
                        string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m367b();
                        com.xiaomi.channel.commonutils.logger.b.m148a(string);
                    }
                    cVar = av.c.unbind;
                    i = 1;
                    i2 = 7;
                }
                bVarA2.a(cVar, i, i2, dVarA.m367b(), strM365a);
                av.a().m743a(string2, strG2);
                string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m367b();
                com.xiaomi.channel.commonutils.logger.b.m148a(string);
            }
            if (!faVar.m438a()) {
                this.f19754a.b().a(this.f19754a, string2, faVar);
                return;
            }
            sb = new StringBuilder();
            sb.append("Recv SECMSG errCode = ");
            sb.append(faVar.b());
            sb.append(" errStr = ");
            strM392a = faVar.m442c();
        } else {
            if ("PING".equals(strM435a)) {
                byte[] bArrM439a = faVar.m439a();
                if (bArrM439a != null && bArrM439a.length > 0) {
                    du.j jVarA = du.j.a(bArrM439a);
                    if (jVarA.m400b()) {
                        bi.a().a(jVarA.m398a());
                    }
                }
                if (!"com.xiaomi.xmsf".equals(this.f19754a.getPackageName())) {
                    this.f19754a.m701a();
                }
                if ("1".equals(faVar.e())) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("received a server ping");
                } else {
                    gz.b();
                }
                this.f19754a.m704b();
                return;
            }
            if ("SYNC".equals(strM435a)) {
                if ("CONF".equals(faVar.m441b())) {
                    bi.a().a(du.b.a(faVar.m439a()));
                    return;
                }
                if (TextUtils.equals("U", faVar.m441b())) {
                    du.k kVarA = du.k.a(faVar.m439a());
                    db.a(this.f19754a).a(kVarA.m402a(), kVarA.m405b(), new Date(kVarA.m401a()), new Date(kVarA.m404b()), kVarA.c() * 1024, kVarA.e());
                    fa faVar2 = new fa();
                    faVar2.a(0);
                    faVar2.a(faVar.m435a(), "UCA");
                    faVar2.a(faVar.e());
                    XMPushService xMPushService = this.f19754a;
                    xMPushService.a(new bg(xMPushService, faVar2));
                    return;
                }
                if (!TextUtils.equals("P", faVar.m441b())) {
                    return;
                }
                du.i iVarA = du.i.a(faVar.m439a());
                fa faVar3 = new fa();
                faVar3.a(0);
                faVar3.a(faVar.m435a(), "PCA");
                faVar3.a(faVar.e());
                du.i iVar = new du.i();
                if (iVarA.m396a()) {
                    iVar.a(iVarA.m395a());
                }
                faVar3.a(iVar.m410a(), (String) null);
                XMPushService xMPushService2 = this.f19754a;
                xMPushService2.a(new bg(xMPushService2, faVar3));
                sb = new StringBuilder();
                sb.append("ACK msgP: id = ");
                strM392a = faVar.e();
            } else {
                if (!"NOTIFY".equals(faVar.m435a())) {
                    return;
                }
                du.h hVarA = du.h.a(faVar.m439a());
                sb = new StringBuilder();
                sb.append("notify by server err = ");
                sb.append(hVarA.c());
                sb.append(" desc = ");
                strM392a = hVarA.m392a();
            }
        }
        sb.append(strM392a);
        string = sb.toString();
        com.xiaomi.channel.commonutils.logger.b.m148a(string);
    }
}
