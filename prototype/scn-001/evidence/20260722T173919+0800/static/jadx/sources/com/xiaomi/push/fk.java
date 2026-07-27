package com.xiaomi.push;

import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class fk implements fo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fj f19482a;

    fk(fj fjVar) {
        this.f19482a = fjVar;
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f19482a.f531a.format(new Date()) + " Connection started (" + this.f19482a.f528a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, int i, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f19482a.f531a.format(new Date()) + " Connection closed (" + this.f19482a.f528a.hashCode() + ")");
    }

    @Override // com.xiaomi.push.fo
    public void a(fl flVar, Exception exc) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f19482a.f531a.format(new Date()) + " Reconnection failed due to an exception (" + this.f19482a.f528a.hashCode() + ")");
        exc.printStackTrace();
    }

    @Override // com.xiaomi.push.fo
    public void b(fl flVar) {
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + this.f19482a.f531a.format(new Date()) + " Connection reconnected (" + this.f19482a.f528a.hashCode() + ")");
    }
}
