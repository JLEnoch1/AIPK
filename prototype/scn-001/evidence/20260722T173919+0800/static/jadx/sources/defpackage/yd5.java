package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class yd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f28385a = "yd5";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28386b = false;

    class a implements jr4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f28387a;

        a(ml5 ml5Var) {
            this.f28387a = ml5Var;
        }

        @Override // defpackage.jr4
        public void j() {
            kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEvent", "注册广播监听成功,注册耗时" + (System.currentTimeMillis() - this.f28387a.v0()));
            this.f28387a.f0(true);
            lc5.e().m(this.f28387a);
        }

        @Override // defpackage.jr4
        public void xt() {
            kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEvent", "广播监听时间结束,主动解除了广播监听");
            if (!wa5.M(this.f28387a)) {
                kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEvent", "监听结束依然没有完成安装");
            }
            this.f28387a.f0(false);
            lc5.e().m(this.f28387a);
        }
    }

    class b implements jr4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f28389a;

        b(ml5 ml5Var) {
            this.f28389a = ml5Var;
        }

        @Override // defpackage.jr4
        public void j() {
            kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEventForReboot", "进程被杀,重新注册广播监听成功,正式执行冷启兜底逻辑");
            this.f28389a.P.compareAndSet(false, true);
            a65.c().f(this.f28389a);
        }

        @Override // defpackage.jr4
        public void xt() {
            kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEventForReboot", "兜底监听执行完毕,解除广播监听");
            if (!wa5.M(this.f28389a)) {
                kj5.a().b(yd5.f28385a, "checkMarketInstallFinishEventForReboot", "监听结束依然没有完成安装");
            }
            this.f28389a.P.compareAndSet(true, false);
            this.f28389a.f0(false);
            a65.c().f(this.f28389a);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static yd5 f28391a = new yd5(null);
    }

    /* synthetic */ yd5(a aVar) {
        this();
    }

    public static yd5 a() {
        return c.f28391a;
    }

    public void b(int i, jr4 jr4Var) {
        kj5.a().b(f28385a, "registerMarketInstallFinishBroadcast", "动态广播监听的持续时间为:".concat(String.valueOf(i)));
        if (!f28386b) {
            com.ss.android.socialbase.appdownloader.a.L().u(jr4Var);
            f28386b = true;
        }
        com.ss.android.socialbase.appdownloader.a.L().q(i);
    }

    public void c(ti5 ti5Var, ml5 ml5Var) {
        if (!ui5.g(ml5Var)) {
            kj5.a().b(f28385a, "checkMarketInstallFinishEvent", "开关未开启, 不使用动态广播监听能力");
            return;
        }
        if (ml5Var == null) {
            kj5.a().c(f28385a, "checkMarketInstallFinishEvent", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (ml5Var.y0()) {
            kj5.a().c(f28385a, "checkMarketInstallFinishEvent", "正在监听中,不重复监听");
            return;
        }
        try {
            kj5 kj5VarA = kj5.a();
            String str = f28385a;
            kj5VarA.b(str, "checkMarketInstallFinishEvent", "针对商店直投广告,开始检测安装完成事件");
            if (ui5.r(ml5Var)) {
                kj5.a().b(str, "checkMarketInstallFinishEvent", "开始进行动态广播监听");
                int iOptInt = ij5.f().optInt("market_install_finish_check_time", 600);
                if (ml5Var.v0() == 0 || System.currentTimeMillis() - ml5Var.v0() > ((long) iOptInt) * 1000) {
                    ml5Var.d0(System.currentTimeMillis());
                    b(iOptInt, new a(ml5Var));
                } else {
                    kj5.a().b(str, "checkMarketInstallFinishEvent", "目前仍在广播监听的生效期内,不进行重复注册");
                }
            }
            if (ui5.u(ml5Var)) {
                kj5.a().b(str, "checkMarketInstallFinishEvent", "开启轮询线程能力,作为容灾手段");
                va5.a().c(ml5Var);
            }
            a65.c().f(ml5Var);
        } catch (Exception unused) {
            cz4.a().d(false, "监听商店场景安装完成事件发生异常");
        }
    }

    public void d(ml5 ml5Var) {
        if (!ui5.g(ml5Var)) {
            kj5.a().b(f28385a, "checkMarketInstallFinishEventForReboot", "线程轮询总开关未开启,因此不执行兜底逻辑");
            return;
        }
        if (ml5Var == null) {
            kj5.a().c(f28385a, "checkMarketInstallFinishEventForReboot", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (ml5Var.P.get() && System.currentTimeMillis() - ml5Var.v0() > 30000) {
            kj5.a().b(f28385a, "checkMarketInstallFinishEventForReboot", "兜底过一次了,不进行重复兜底");
            return;
        }
        if (ui5.r(ml5Var)) {
            long jOptInt = ((long) ij5.f().optInt("market_install_finish_check_time", 600)) * 1000;
            if (System.currentTimeMillis() - ml5Var.v0() >= jOptInt) {
                kj5.a().b(f28385a, "checkMarketInstallFinishEventForReboot", "当前时间距离首次检测时间超出了广播生效期,不再执行兜底策略");
            } else {
                b((int) (((ml5Var.v0() + jOptInt) - System.currentTimeMillis()) / 1000), new b(ml5Var));
            }
        }
    }

    private yd5() {
    }
}
