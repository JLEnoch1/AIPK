package defpackage;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.az.oq;
import com.ss.android.socialbase.downloader.up.j;
import defpackage.wj5;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class sa5 implements wj5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static sa5 f26123c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private wj5 f26124a = new wj5(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f26125b;

    private sa5() {
    }

    public static sa5 a() {
        if (f26123c == null) {
            synchronized (sa5.class) {
                if (f26123c == null) {
                    f26123c = new sa5();
                }
            }
        }
        return f26123c;
    }

    private void c(p95 p95Var, int i) {
        int i2;
        if (ij5.G() == null || ij5.G().j() || p95Var == null) {
            return;
        }
        if (2 == i) {
            ml5 ml5VarQ = lc5.e().q(p95Var.f25173b);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                if (wa5.F(ij5.getContext(), p95Var.d)) {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_succeed");
                    i2 = 4;
                } else {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has started service");
                    i2 = 5;
                }
            } catch (Exception unused) {
                i2 = -1;
            }
            ij5.x().j(null, new j(i2, jSONObject.toString()), i2);
            u95.a().o("embeded_ad", "ah_result", jSONObject, ml5VarQ);
        }
        if (wa5.F(ij5.getContext(), p95Var.d)) {
            u95.a().v("delayinstall_installed", p95Var.f25173b);
            return;
        }
        if (!wa5.z(p95Var.g)) {
            u95.a().v("delayinstall_file_lost", p95Var.f25173b);
        } else if (d95.b().i(p95Var.d)) {
            u95.a().v("delayinstall_conflict_with_back_dialog", p95Var.f25173b);
        } else {
            u95.a().v("delayinstall_install_start", p95Var.f25173b);
            a.F(ij5.getContext(), (int) p95Var.f25172a);
        }
    }

    public void b(@NonNull cw cwVar, long j, long j2, String str, String str2, String str3, String str4) {
        int i;
        p95 p95Var = new p95(cwVar.ae(), j, j2, str, str2, str3, str4);
        if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("back_miui_silent_install", 1) == 0 && ((oi5.j() || oi5.u()) && oq.j(ij5.getContext(), "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"))) {
            if (m.j(cwVar.vm().get("extra_silent_install_succeed"), false)) {
                Message messageObtainMessage = this.f26124a.obtainMessage(200, p95Var);
                messageObtainMessage.arg1 = 2;
                this.f26124a.sendMessageDelayed(messageObtainMessage, r1.j("check_silent_install_interval", 60000));
                return;
            }
            ml5 ml5VarQ = lc5.e().q(p95Var.f25173b);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has not started service");
                i = 5;
            } catch (Exception unused) {
                i = -1;
            }
            ij5.x().j(null, new j(i, jSONObject.toString()), i);
            u95.a().o("embeded_ad", "ah_result", jSONObject, ml5VarQ);
        }
        if (ui5.e()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f26125b;
            long jP = ui5.p();
            if (jCurrentTimeMillis < ui5.s()) {
                long jS = ui5.s() - jCurrentTimeMillis;
                jP += jS;
                this.f26125b = System.currentTimeMillis() + jS;
            } else {
                this.f26125b = System.currentTimeMillis();
            }
            wj5 wj5Var = this.f26124a;
            wj5Var.sendMessageDelayed(wj5Var.obtainMessage(200, p95Var), jP);
        }
    }

    @Override // wj5.a
    public void j(Message message) {
        if (message.what != 200) {
            return;
        }
        c((p95) message.obj, message.arg1);
    }
}
