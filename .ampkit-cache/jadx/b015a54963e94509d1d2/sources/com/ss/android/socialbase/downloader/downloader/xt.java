package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class xt {
    private String j;
    private String xt;

    xt() {
    }

    public static com.ss.android.socialbase.downloader.ae.r j(Context context) {
        ae.xt(context);
        return new com.ss.android.socialbase.downloader.ae.r();
    }

    public boolean ae(int i) {
        boolean zG;
        if (!com.ss.android.socialbase.downloader.az.j.j(4194304)) {
            return r.j().g(i);
        }
        synchronized (this) {
            zG = r.j().g(i);
        }
        return zG;
    }

    public void cw(int i) {
        r.j().m(i);
    }

    public h g(int i) {
        return r.j().qv(i);
    }

    public boolean jy(int i) {
        return r.j().cw(i).xt();
    }

    public int m(int i) {
        return r.j().tl(i);
    }

    public void oq(int i) {
        r.j().r(i, true);
    }

    @Deprecated
    public void qv(int i) {
        r.j().j(i, null, com.ss.android.socialbase.downloader.xt.tl.MAIN, true);
    }

    public boolean r(int i) {
        return r.j().up(i);
    }

    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        return r.j().oq(i);
    }

    public void up(int i) {
        r.j().ae(i);
    }

    public com.ss.android.socialbase.downloader.r.tj vl(int i) {
        return r.j().az(i);
    }

    public void xt(int i) {
        j(i, true);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        return r.j().cw(str);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        return r.j().r(str);
    }

    public void up(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j = str;
    }

    public void xt(List<String> list) {
        r.j().xt(list);
    }

    public File cw() {
        return j(this.j, true);
    }

    public void j(int i) {
        r.j().r(i);
    }

    public File r() {
        return j(this.xt, false);
    }

    public com.ss.android.socialbase.downloader.ae.cw xt(String str, String str2) {
        return r.j().xt(str, str2);
    }

    public int j(String str, String str2) {
        return r.j().j(str, str2);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        return r.j().xt(str);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        return r.j().j(str);
    }

    public mi xt() {
        return cw.hh();
    }

    public void j(int i, boolean z) {
        r.j().cw(i, z);
    }

    public void j() {
        r.j().cw();
    }

    public void j(List<String> list) {
        r.j().j(list);
    }

    @Deprecated
    public void j(int i, a aVar) {
        if (aVar == null) {
            return;
        }
        r.j().xt(i, aVar, com.ss.android.socialbase.downloader.xt.tl.MAIN, true);
    }

    @Deprecated
    public void j(int i, a aVar, boolean z) {
        if (aVar == null) {
            return;
        }
        r.j().j(i, aVar, com.ss.android.socialbase.downloader.xt.tl.MAIN, true, z);
    }

    public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return r.j().j(cwVar);
    }

    public void j(com.ss.android.socialbase.downloader.r.vl vlVar) {
        r.j().j(vlVar);
    }

    public void j(mi miVar) {
        cw.j(miVar);
    }

    private File j(String str, boolean z) {
        File file = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file2 = new File(str);
            try {
                if (!file2.exists()) {
                    file2.mkdirs();
                } else if (!file2.isDirectory()) {
                    if (!z) {
                        return null;
                    }
                    file2.delete();
                    file2.mkdirs();
                }
                return file2;
            } catch (Throwable unused) {
                file = file2;
                return file;
            }
        } catch (Throwable unused2) {
        }
    }
}
