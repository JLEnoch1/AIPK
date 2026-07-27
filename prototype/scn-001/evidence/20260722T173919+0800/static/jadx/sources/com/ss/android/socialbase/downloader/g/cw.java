package com.ss.android.socialbase.downloader.g;

import android.net.Uri;
import android.os.Handler;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class cw {
    private final Handler cw;
    private final com.ss.android.socialbase.downloader.az.tl<String, xt> j;
    private final Handler xt;

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.g.cw$cw, reason: collision with other inner class name */
    private static class C0614cw {
        private static final cw j = new cw();
    }

    public interface j {
        void j(String str, List<InetAddress> list);
    }

    private static class xt {
        List<InetAddress> j;
        long xt;

        private xt() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(final String str, final j jVar, long j2) {
        final xt xtVar;
        List<InetAddress> listJ;
        m mVarTj;
        try {
            String host = Uri.parse(str).getHost();
            synchronized (this.j) {
                xtVar = this.j.get(host);
            }
            if (xtVar != null) {
                if (System.currentTimeMillis() - xtVar.xt < com.ss.android.socialbase.downloader.jy.j.cw().j("dns_expire_min", 10) * 60 * 1000) {
                    if (jVar != null) {
                        jVar.j(str, xtVar.j);
                        return;
                    }
                    return;
                }
            }
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.g.cw.2
                @Override // java.lang.Runnable
                public void run() {
                    j jVar2 = jVar;
                    if (jVar2 != null) {
                        String str2 = str;
                        xt xtVar2 = xtVar;
                        jVar2.j(str2, xtVar2 == null ? null : xtVar2.j);
                    }
                }
            };
            this.cw.postDelayed(runnable, j2);
            if (com.ss.android.socialbase.downloader.jy.j.cw().j("use_host_dns", 1) != 1 || (mVarTj = com.ss.android.socialbase.downloader.downloader.cw.tj()) == null) {
                listJ = null;
            } else {
                try {
                    listJ = mVarTj.j(host);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                    listJ = null;
                }
            }
            if (listJ == null || listJ.isEmpty()) {
                try {
                    listJ = com.ss.android.socialbase.downloader.downloader.cw.f().j(host);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.vl.j(th2);
                }
            }
            if (listJ != null && !listJ.isEmpty()) {
                j(host, listJ);
            } else if (xtVar != null) {
                listJ = xtVar.j;
            }
            this.cw.removeCallbacks(runnable);
            if (jVar != null) {
                jVar.j(str, listJ);
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.component.utils.vl.j(th3);
        }
    }

    private cw() {
        this.j = new com.ss.android.socialbase.downloader.az.tl<>(4, 16, false);
        this.xt = new Handler(com.ss.android.socialbase.downloader.g.j.xt.j());
        this.cw = new Handler(com.ss.android.socialbase.downloader.ws.up.j());
    }

    public static cw j() {
        return C0614cw.j;
    }

    public void j(final String str, final j jVar, final long j2) {
        this.xt.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.g.cw.1
            @Override // java.lang.Runnable
            public void run() {
                cw.this.xt(str, jVar, j2);
            }
        });
    }

    private void j(String str, List<InetAddress> list) {
        synchronized (this.j) {
            xt xtVar = this.j.get(str);
            if (xtVar == null) {
                xtVar = new xt();
                this.j.put(str, xtVar);
            }
            xtVar.j = list;
            xtVar.xt = System.currentTimeMillis();
        }
    }
}
