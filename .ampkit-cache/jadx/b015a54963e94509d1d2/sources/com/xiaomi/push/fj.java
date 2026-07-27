package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.du;
import com.xiaomi.push.fl;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class fj implements fx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19479a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fl f528a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f531a = new SimpleDateFormat("hh:mm:ss aaa");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f527a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f19480b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fo f529a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f530a = "[Slim] ";

    class a implements fq, fy {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f532a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f533a;

        a(boolean z) {
            this.f533a = z;
            this.f532a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.fq
        public void a(fa faVar) {
            StringBuilder sb;
            String string;
            if (fj.f19479a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(fj.this.f531a.format(new Date()));
                sb.append(this.f532a);
                string = faVar.toString();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(fj.this.f531a.format(new Date()));
                sb.append(this.f532a);
                sb.append(" Blob [");
                sb.append(faVar.m435a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(faVar.a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(faVar.e());
                string = "]";
            }
            sb.append(string);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
            if (faVar == null || faVar.a() != 99999) {
                return;
            }
            String strM435a = faVar.m435a();
            fa faVar2 = null;
            if (!this.f533a) {
                if ("BIND".equals(strM435a)) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("build binded result for loopback.");
                    du.d dVar = new du.d();
                    dVar.a(true);
                    dVar.c("login success.");
                    dVar.b(com.taobao.agoo.a.a.b.JSON_SUCCESS);
                    dVar.a(com.taobao.agoo.a.a.b.JSON_SUCCESS);
                    fa faVar3 = new fa();
                    faVar3.a(dVar.m410a(), (String) null);
                    faVar3.a((short) 2);
                    faVar3.a(99999);
                    faVar3.a("BIND", (String) null);
                    faVar3.a(faVar.e());
                    faVar3.b(null);
                    faVar3.c(faVar.g());
                    faVar2 = faVar3;
                } else if (!"UBND".equals(strM435a) && "SECMSG".equals(strM435a)) {
                    fa faVar4 = new fa();
                    faVar4.a(99999);
                    faVar4.a("SECMSG", (String) null);
                    faVar4.c(faVar.g());
                    faVar4.a(faVar.e());
                    faVar4.a(faVar.m437a());
                    faVar4.b(faVar.f());
                    faVar4.a(faVar.m440a(com.xiaomi.push.service.av.a().a(String.valueOf(99999), faVar.g()).h), (String) null);
                    faVar2 = faVar4;
                }
            }
            if (faVar2 != null) {
                for (Map.Entry<fq, fl.a> entry : fj.this.f528a.m458a().entrySet()) {
                    if (fj.this.f527a != entry.getKey()) {
                        entry.getValue().a(faVar2);
                    }
                }
            }
        }

        @Override // com.xiaomi.push.fq
        public void a(gc gcVar) {
            StringBuilder sb;
            String strMo481a;
            if (fj.f19479a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(fj.this.f531a.format(new Date()));
                sb.append(this.f532a);
                sb.append(" PKT ");
                strMo481a = gcVar.mo481a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(fj.this.f531a.format(new Date()));
                sb.append(this.f532a);
                sb.append(" PKT [");
                sb.append(gcVar.k());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(gcVar.j());
                strMo481a = "]";
            }
            sb.append(strMo481a);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.fy
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean mo453a(gc gcVar) {
            return true;
        }
    }

    public fj(fl flVar) {
        this.f528a = flVar;
        a();
    }

    private void a() {
        this.f527a = new a(true);
        this.f19480b = new a(false);
        fl flVar = this.f528a;
        a aVar = this.f527a;
        flVar.a(aVar, aVar);
        fl flVar2 = this.f528a;
        a aVar2 = this.f19480b;
        flVar2.b(aVar2, aVar2);
        this.f529a = new fk(this);
    }
}
