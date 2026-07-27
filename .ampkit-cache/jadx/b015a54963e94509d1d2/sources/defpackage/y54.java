package defpackage;

import com.example.config.APPConfig;
import defpackage.ke;

/* JADX INFO: loaded from: classes.dex */
public final class y54 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28303a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final String a() {
            ke.a aVar = ke.f23322a;
            if (aVar.h()) {
                return "a0200.0.0.0." + System.currentTimeMillis();
            }
            if (aVar.g()) {
                return "a0201.0.0.0." + System.currentTimeMillis();
            }
            if (aVar.c()) {
                return "a0202.0.0.0." + System.currentTimeMillis();
            }
            if (aVar.d()) {
                return "a0203.0.0.0." + System.currentTimeMillis();
            }
            if (aVar.f()) {
                return "a0204.0.0.0." + System.currentTimeMillis();
            }
            return APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getUtm() + System.currentTimeMillis();
        }

        public final String b() {
            ke.a aVar = ke.f23322a;
            return aVar.h() ? "a0200" : aVar.g() ? "a0201" : aVar.c() ? "a0202" : aVar.d() ? "a0203" : aVar.f() ? "a0204" : APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getUtm_a();
        }
    }
}
