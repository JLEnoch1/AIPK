package com.xiaomi.push;

import com.xiaomi.push.gv;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
class gs implements av.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19544a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fl f593a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f594a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private av.b f595a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f597a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private av.c f596a = av.c.binding;

    gs(XMPushService xMPushService, av.b bVar) {
        this.f594a = xMPushService;
        this.f595a = bVar;
    }

    private void b() {
        this.f595a.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        ew ewVar;
        b();
        if (this.f597a && this.f19544a != 11) {
            ex exVarM503a = gx.m501a().m503a();
            int i = gu.f19546a[this.f596a.ordinal()];
            if (i == 1) {
                int i2 = this.f19544a;
                if (i2 == 17) {
                    ewVar = ew.BIND_TCP_READ_TIMEOUT;
                } else if (i2 == 21) {
                    ewVar = ew.BIND_TIMEOUT;
                } else {
                    try {
                        gv.a aVarC = gv.c(gx.a().a());
                        exVarM503a.f488a = aVarC.f19547a.a();
                        exVarM503a.c(aVarC.f598a);
                    } catch (NullPointerException unused) {
                        exVarM503a = null;
                    }
                }
                exVarM503a.f488a = ewVar.a();
            } else if (i == 3) {
                ewVar = ew.BIND_SUCCESS;
                exVarM503a.f488a = ewVar.a();
            }
            if (exVarM503a != null) {
                exVarM503a.b(this.f593a.mo457a());
                exVarM503a.d(this.f595a.f1057b);
                exVarM503a.f491b = 1;
                try {
                    exVarM503a.a((byte) Integer.parseInt(this.f595a.g));
                } catch (NumberFormatException unused2) {
                }
                gx.m501a().a(exVarM503a);
            }
        }
    }

    void a() {
        this.f595a.a(this);
        this.f593a = this.f594a.m699a();
    }

    @Override // com.xiaomi.push.service.av.b.a
    public void a(av.c cVar, av.c cVar2, int i) {
        if (!this.f597a && cVar == av.c.binding) {
            this.f596a = cVar2;
            this.f19544a = i;
            this.f597a = true;
        }
        this.f594a.a(new gt(this, 4));
    }
}
