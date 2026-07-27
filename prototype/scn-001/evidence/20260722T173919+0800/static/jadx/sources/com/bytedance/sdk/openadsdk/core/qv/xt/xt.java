package com.bytedance.sdk.openadsdk.core.qv.xt;

import android.os.Looper;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.tj;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends g {
    private long cw;
    private String j;
    private String m;
    private long r;
    private String up;
    private com.bytedance.sdk.openadsdk.core.qv.xt.j xt;

    static class j {
        private long cw;
        private String j;
        private com.bytedance.sdk.openadsdk.core.qv.xt.j m;
        private String r;
        private String up;
        private long xt;

        j() {
        }

        public j cw(String str) {
            this.up = str;
            return this;
        }

        public j j(String str) {
            this.j = str;
            return this;
        }

        public j xt(long j) {
            this.cw = j;
            return this;
        }

        public j j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
            this.m = jVar;
            return this;
        }

        public j xt(String str) {
            this.r = str;
            return this;
        }

        public j j(long j) {
            this.xt = j;
            return this;
        }

        public void j() {
            xt xtVar = new xt("tt_csj_download_thread");
            xtVar.m = this.up;
            xtVar.up = this.r;
            xtVar.r = this.cw;
            xtVar.cw = this.xt;
            xtVar.j = this.j;
            xtVar.xt = this.m;
            xt.xt(xtVar);
        }
    }

    public xt(String str) {
        super(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.xt == null) {
        }
        String str = this.j;
        str.hashCode();
        switch (str) {
            case "onIdle":
                this.xt.j();
                break;
            case "onInstalled":
                this.xt.j(this.up, this.m);
                break;
            case "onDownloadActive":
                this.xt.j(this.cw, this.r, this.up, this.m);
                break;
            case "onDownloadFailed":
                this.xt.cw(this.cw, this.r, this.up, this.m);
                break;
            case "onDownloadPaused":
                this.xt.xt(this.cw, this.r, this.up, this.m);
                break;
            case "onDownloadFinished":
                this.xt.j(this.cw, this.up, this.m);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            tj.m().post(runnable);
        } else {
            runnable.run();
        }
    }
}
