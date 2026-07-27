package defpackage;

import com.icinfo.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;

/* JADX INFO: loaded from: classes4.dex */
public class xn4 implements mt4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadLocal f27819a = new ThreadLocal();

    static {
        new ProviderConfigurationPermission("BC", "threadLocalEcImplicitlyCa");
        new ProviderConfigurationPermission("BC", "ecImplicitlyCa");
        new ProviderConfigurationPermission("BC", "threadLocalDhDefaultParams");
        new ProviderConfigurationPermission("BC", "DhDefaultParams");
    }

    public xn4() {
        new ThreadLocal();
    }
}
