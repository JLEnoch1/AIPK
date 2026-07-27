package defpackage;

import android.os.Build;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.downloader.j.j;

/* JADX INFO: loaded from: classes5.dex */
public class vy4 {

    static class a implements j.InterfaceC0618j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f27249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s95 f27250b;

        a(ml5 ml5Var, s95 s95Var) {
            this.f27249a = ml5Var;
            this.f27250b = s95Var;
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void cw() {
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void xt() {
            com.ss.android.socialbase.downloader.m.j.xt("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->onAppForeground");
            j.j().xt(this);
            if (wa5.M(this.f27249a)) {
                return;
            }
            this.f27249a.O(true);
            u95.a().l("install_delay_invoke", this.f27249a);
            this.f27250b.j();
        }
    }

    public static void a(ml5 ml5Var, @NonNull s95 s95Var) {
        boolean zXt = j.j().xt();
        if (!zXt && Build.VERSION.SDK_INT >= 29) {
            wa5.c();
        }
        boolean zXt2 = j.j().xt();
        if (!zXt && zXt2 && ml5Var != null) {
            ml5Var.N0(true);
        }
        s95Var.j();
        com.ss.android.socialbase.downloader.m.j.xt("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->isAppForegroundSecond:::".concat(String.valueOf(zXt2)));
        if (zXt2) {
            return;
        }
        j.j().j(new a(ml5Var, s95Var));
    }
}
