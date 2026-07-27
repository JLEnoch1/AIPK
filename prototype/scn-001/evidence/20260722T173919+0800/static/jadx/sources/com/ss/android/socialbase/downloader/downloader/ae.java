package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ae extends xt {
    private static volatile ae j;

    static {
        cw.j(new v());
        j = null;
    }

    private ae() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ boolean ae(int i) {
        return super.ae(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ File cw() {
        return super.cw();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ h g(int i) {
        return super.g(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ int j(String str, String str2) {
        return super.j(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ boolean jy(int i) {
        return super.jy(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ int m(int i) {
        return super.m(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void oq(int i) {
        super.oq(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    @Deprecated
    public /* bridge */ /* synthetic */ void qv(int i) {
        super.qv(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ File r() {
        return super.r();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        return super.tl(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void up(int i) {
        super.up(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ com.ss.android.socialbase.downloader.r.tj vl(int i) {
        return super.vl(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ com.ss.android.socialbase.downloader.ae.cw xt(String str, String str2) {
        return super.xt(str, str2);
    }

    ae(tl tlVar) {
        cw.j(tlVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ List cw(String str) {
        return super.cw(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ List j(String str) {
        return super.j(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ List r(String str) {
        return super.r(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void up(String str) {
        super.up(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ mi xt() {
        return super.xt();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void cw(int i) {
        super.cw(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j() {
        super.j();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ boolean r(int i) {
        return super.r(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ List xt(String str) {
        return super.xt(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j(int i) {
        super.j(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void xt(int i) {
        super.xt(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    @Deprecated
    public /* bridge */ /* synthetic */ void j(int i, a aVar) {
        super.j(i, aVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void xt(List list) {
        super.xt((List<String>) list);
    }

    public static ae xt(Context context) {
        if (j == null) {
            synchronized (ae.class) {
                if (j == null) {
                    cw.j(context);
                    j = new ae();
                }
            }
        }
        return j;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    @Deprecated
    public /* bridge */ /* synthetic */ void j(int i, a aVar, boolean z) {
        super.j(i, aVar, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j(int i, boolean z) {
        super.j(i, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j(mi miVar) {
        super.j(miVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j(com.ss.android.socialbase.downloader.r.vl vlVar) {
        super.j(vlVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ void j(List list) {
        super.j((List<String>) list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.xt
    public /* bridge */ /* synthetic */ boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return super.j(cwVar);
    }

    public static synchronized void j(tl tlVar, boolean z) {
        if (tlVar == null) {
            return;
        }
        if (j == null) {
            j = tlVar.l();
        } else if (!cw.z()) {
            cw.j(tlVar);
        } else {
            if (z) {
                cw.xt(tlVar);
            }
        }
    }
}
