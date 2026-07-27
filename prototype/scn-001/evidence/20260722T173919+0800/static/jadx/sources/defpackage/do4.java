package defpackage;

import com.icinfo.jcajce.provider.config.ProviderConfigurationPermission;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class do4 implements mu4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadLocal f20227a = new ThreadLocal();

    static {
        new ProviderConfigurationPermission("BC", "threadLocalEcImplicitlyCa");
        new ProviderConfigurationPermission("BC", "ecImplicitlyCa");
        new ProviderConfigurationPermission("BC", "threadLocalDhDefaultParams");
        new ProviderConfigurationPermission("BC", "DhDefaultParams");
        new ProviderConfigurationPermission("BC", "acceptableEcCurves");
        new ProviderConfigurationPermission("BC", "additionalEcParameters");
    }

    public do4() {
        new ThreadLocal();
        new HashSet();
        new HashMap();
    }

    public iq4 a() {
        iq4 iq4Var = (iq4) this.f20227a.get();
        if (iq4Var != null) {
            return iq4Var;
        }
        return null;
    }
}
