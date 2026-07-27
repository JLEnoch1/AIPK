package anet.channel;

import anet.channel.security.ISecurity;
import anet.channel.strategy.dispatch.IAmdcSign;

/* JADX INFO: loaded from: classes.dex */
class d implements IAmdcSign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ISecurity f1525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ SessionCenter f1526c;

    d(SessionCenter sessionCenter, String str, ISecurity iSecurity) {
        this.f1526c = sessionCenter;
        this.f1524a = str;
        this.f1525b = iSecurity;
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public String getAppkey() {
        return this.f1524a;
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public String sign(String str) {
        return this.f1525b.sign(this.f1526c.f1487b, ISecurity.SIGN_ALGORITHM_HMAC_SHA1, getAppkey(), str);
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public boolean useSecurityGuard() {
        return !this.f1525b.isSecOff();
    }
}
