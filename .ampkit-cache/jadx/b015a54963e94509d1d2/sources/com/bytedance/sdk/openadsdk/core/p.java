package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import android.os.Environment;
import android.os.FileObserver;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class p {
    private static xt m;
    public static String j = Environment.DIRECTORY_DCIM;
    private static String xt = Environment.DIRECTORY_PICTURES;
    private static String cw = "Screenshots";
    private static volatile boolean r = false;
    private static volatile boolean up = false;
    private static long ae = 0;

    private interface j {
        void j(String str);
    }

    public static long cw() {
        return ae;
    }

    private static File m() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void up() {
        File fileM;
        if (r || (fileM = m()) == null) {
            return;
        }
        m = xt.j(fileM, new j() { // from class: com.bytedance.sdk.openadsdk.core.p.2
            @Override // com.bytedance.sdk.openadsdk.core.p.j
            public void j(String str) {
                long unused = p.ae = System.currentTimeMillis();
            }
        });
        r = true;
        fileM.exists();
        xt xtVar = m;
        if (xtVar != null) {
            xtVar.startWatching();
        }
    }

    public static void xt() {
        up = true;
        if (r) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23 || v.getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            com.bytedance.sdk.component.oq.ae.r(new com.bytedance.sdk.component.oq.g("sso") { // from class: com.bytedance.sdk.openadsdk.core.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.up();
                }
            });
        }
    }

    private static final class xt extends FileObserver {
        private j j;

        private xt(String str, int i, j jVar) {
            super(str, i);
            this.j = jVar;
        }

        static xt j(File file, j jVar) {
            if (file == null || jVar == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 29 ? new xt(file, 256, jVar) : new xt(file.getAbsolutePath(), 256, jVar);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            j jVar = this.j;
            if (jVar != null) {
                jVar.j(str);
            }
        }

        private xt(File file, int i, j jVar) {
            super(file, i);
            this.j = jVar;
        }
    }

    public static void j() {
        if (!up || r) {
            return;
        }
        try {
            xt();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("ScreenShotObserver", "权限检查出错时,异常代码：" + e);
        }
    }
}
