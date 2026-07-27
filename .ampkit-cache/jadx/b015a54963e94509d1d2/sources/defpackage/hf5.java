package defpackage;

import androidx.annotation.WorkerThread;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.r.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class hf5 implements qh5, vl {

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            cw cwVarTl;
            int iJy;
            lc5.e().v();
            for (ml5 ml5Var : lc5.e().b().values()) {
                int iMi = ml5Var.mi();
                if (iMi != 0) {
                    j jVarJ = j.j(iMi);
                    if (jVarJ.xt("notification_opt_2") == 1 && (cwVarTl = ae.xt(ij5.getContext()).tl(iMi)) != null) {
                        if (wa5.M(ml5Var) && !wa5.d(ml5Var.up())) {
                            int iJy2 = cwVarTl.jy("restart_notify_open_app_count");
                            if (iJy2 < jVarJ.j("noti_open_restart_times", 1)) {
                                gh5.c().k(ml5Var);
                                cwVarTl.j("restart_notify_open_app_count", String.valueOf(iJy2 + 1));
                            }
                        } else if (cwVarTl.v() == -2) {
                            int iJy3 = cwVarTl.jy("restart_notify_continue_count");
                            if (iJy3 < jVarJ.j("noti_continue_restart_times", 1)) {
                                gh5.c().g(ml5Var);
                                cwVarTl.j("restart_notify_continue_count", String.valueOf(iJy3 + 1));
                            }
                        } else if (cwVarTl.v() == -3 && m.cw(cwVarTl) && !wa5.M(ml5Var) && (iJy = cwVarTl.jy("restart_notify_install_count")) < jVarJ.j("noti_install_restart_times", 1)) {
                            gh5.c().a(ml5Var);
                            cwVarTl.j("restart_notify_install_count", String.valueOf(iJy + 1));
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.qh5
    public void a(cw cwVar, boolean z) {
        if (cwVar == null) {
            return;
        }
        b(cwVar, cwVar.v(), z);
    }

    @WorkerThread
    public void b(cw cwVar, int i, boolean z) {
        lc5.e().v();
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            return;
        }
        try {
            if (z) {
                ml5VarG.o(cwVar.pm());
            } else if (ml5VarG.E() == -1) {
                return;
            } else {
                ml5VarG.o(-1);
            }
            a65.c().f(ml5VarG);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_id", cwVar.ae());
            jSONObject.put("name", cwVar.tl());
            jSONObject.put("url", cwVar.oq());
            jSONObject.put("download_time", cwVar.hu());
            jSONObject.put("download_status", i);
            jSONObject.put("cur_bytes", cwVar.uq());
            jSONObject.put("total_bytes", cwVar.ka());
            int i2 = 1;
            jSONObject.put("only_wifi", cwVar.x() ? 1 : 0);
            jSONObject.put("chunk_count", cwVar.kj());
            if (!z) {
                i2 = 2;
            }
            jSONObject.put("launch_resumed", i2);
            jSONObject.put("failed_resume_count", cwVar.pm());
            u95.a().o("embeded_ad", "download_uncompleted", jSONObject, ml5VarG);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.r.vl
    public void j() {
        mc5.c().e(new a(), PushUIConfig.dismissTime);
    }
}
