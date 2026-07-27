package defpackage;

import android.os.SystemClock;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class va5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f27030a = "va5";

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ml5 f27031a;

        b(ml5 ml5Var) {
            this.f27031a = ml5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.f27031a.f0(true);
                    va5.this.e(this.f27031a);
                } catch (Exception e) {
                    vl.j(e);
                }
            } finally {
                this.f27031a.f0(false);
            }
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static va5 f27033a = new va5();
    }

    public static va5 a() {
        return c.f27033a;
    }

    private void d(ml5 ml5Var, int i, int i2, JSONObject jSONObject) {
        int iOptInt = ml5Var.l() == 4 ? ij5.f().optInt("market_install_finish_check_time", 600) : ui5.n(ml5Var);
        int i3 = ((iOptInt * 1000) / AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH) + 1;
        kj5 kj5VarA = kj5.a();
        String str = f27030a;
        kj5VarA.b(str, "realListenInstallFinishEventOpt", "一级轮询次数，即广播生效期内的轮询次数为:".concat(String.valueOf(i3)));
        if (f(ml5Var, i3, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, jSONObject)) {
            return;
        }
        if (((long) iOptInt) * 1000 >= ui5.a(ml5Var)) {
            kj5.a().b(str, "tryListenInstallFinishEventOpt", "一级轮询时间小于广播监听时间,且未监听到安装完成事件");
            return;
        }
        kj5.a().b(str, "tryListenInstallFinishEventOpt", "广播生效时间外，一级轮询完成且没有检测到安装完成事件，开始二级检测");
        if (f(ml5Var, i, i2, jSONObject)) {
            return;
        }
        kj5.a().b(str, "tryListenInstallFinishEventOpt", "监听时间结束,依然没有监听到安装完成事件");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(ml5 ml5Var) {
        JSONObject jSONObject = new JSONObject();
        int iJ = ui5.j(ml5Var);
        int iV = ui5.v(ml5Var);
        if (ui5.u(ml5Var) && ui5.r(ml5Var)) {
            kj5.a().b(f27030a, "tryListenInstallFinishEvent", "上层库开启二级线程轮询检测策略");
            d(ml5Var, iJ, iV, jSONObject);
        } else {
            kj5.a().b(f27030a, "tryListenInstallFinishEvent", "采用原有默认轮询策略");
            f(ml5Var, 15, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, jSONObject);
        }
    }

    private boolean f(ml5 ml5Var, int i, int i2, JSONObject jSONObject) {
        kj5.a().b(f27030a, "realListenInstallFinishEvent", "开始轮询检测,轮询时间间隔为" + i2 + ",轮询次数为" + i);
        long j = (long) i2;
        SystemClock.sleep(j);
        while (i > 0) {
            if (wa5.M(ml5Var)) {
                k95.e().o(ml5Var.up());
                kj5.a().b(f27030a, "realListenInstallFinishEvent", "检测到安装成功，当前剩余的轮询次数为".concat(String.valueOf(i)));
                return true;
            }
            i--;
            if (i == 0) {
                return false;
            }
            SystemClock.sleep(j);
        }
        return false;
    }

    public void c(ml5 ml5Var) {
        kj5.a().b(f27030a, "tryListenInstallFinish", "开始通过轮询线程监听安装完成事件");
        mc5.c().b(new b(ml5Var));
    }

    private va5() {
    }
}
