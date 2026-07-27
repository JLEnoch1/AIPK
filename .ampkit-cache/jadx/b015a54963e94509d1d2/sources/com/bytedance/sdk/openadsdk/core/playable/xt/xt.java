package com.bytedance.sdk.openadsdk.core.playable.xt;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private boolean j;
    private boolean r;
    private long xt = 0;
    private long cw = 0;

    public xt(String str) {
        this.r = "rewarded_video".equalsIgnoreCase(str) || "fullscreen_interstitial_ad".equalsIgnoreCase(str);
    }

    public void j(final Activity activity, n nVar) {
        if (activity == null || nVar == null || !nVar.qv()) {
            return;
        }
        ed.cw(activity);
        try {
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.playable.xt.xt.1
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        xt.this.j();
                        try {
                            if (activity.isFinishing()) {
                                return;
                            }
                            decorView.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.playable.xt.xt.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ed.cw(activity);
                                }
                            }, PushUIConfig.dismissTime);
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public boolean xt(Activity activity, n nVar) {
        boolean zJ = false;
        if (activity != null && nVar != null) {
            boolean z = this.j;
            this.j = false;
            if (!nVar.qv() || !z) {
                return false;
            }
            if (j.j(activity) || xt()) {
                return true;
            }
            try {
                if (!this.r || !j.j()) {
                    zJ = j(activity);
                }
            } catch (Throwable unused) {
            }
        }
        return zJ;
    }

    public void j(int i) {
        boolean z = i == 4;
        this.j = z;
        if (z) {
            this.xt = System.currentTimeMillis();
        }
    }

    public void j() {
        this.cw = System.currentTimeMillis();
    }

    private boolean j(Activity activity) {
        return (activity.getWindow().getDecorView().getSystemUiVisibility() & 2) == 2;
    }

    private boolean xt() {
        long j = this.xt;
        long jAbs = j > 0 ? Math.abs(j - this.cw) : -1L;
        return jAbs >= 0 && jAbs < 300;
    }
}
