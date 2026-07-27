package defpackage;

import cn.gov.zcy.gpcclient.utils.AppType;
import com.example.config.APPConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23322a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final int a() {
            return APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getAppClientType();
        }

        public final int b() {
            return APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getAppType();
        }

        public final boolean c() {
            return a() == AppType.DS.getValue();
        }

        public final boolean d() {
            return a() == AppType.INTEGRATION.getValue();
        }

        public final boolean e() {
            String baidu_app_baidu_app_key = APPConfig.INSTANCE.getBuildConfig().getAndroid().getThirdSdkInfo().getBaidu_app_baidu_app_key();
            return baidu_app_baidu_app_key == null || baidu_app_baidu_app_key.length() == 0;
        }

        public final boolean f() {
            return a() == AppType.REIMBURSE.getValue();
        }

        public final boolean g() {
            return a() == AppType.GYS.getValue();
        }

        public final boolean h() {
            return a() == AppType.ZCY.getValue();
        }
    }
}
