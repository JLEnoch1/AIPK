package com.ss.android.socialbase.downloader.ae;

import android.text.TextUtils;
import java.io.IOException;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    public final int cw;
    public final String j;
    private long r;
    private long up;
    public final com.ss.android.socialbase.downloader.g.ae xt;

    public m(String str, com.ss.android.socialbase.downloader.g.ae aeVar) throws IOException {
        this.j = str;
        this.cw = aeVar.xt();
        this.xt = aeVar;
    }

    public String ae() {
        return com.ss.android.socialbase.downloader.az.m.xt(this.xt, "Cache-Control");
    }

    public String cw() {
        return this.xt.j("Etag");
    }

    public boolean g() {
        return com.ss.android.socialbase.downloader.az.j.j(8) ? com.ss.android.socialbase.downloader.az.m.cw(this.xt) : com.ss.android.socialbase.downloader.az.m.xt(tl());
    }

    public boolean j() {
        return com.ss.android.socialbase.downloader.az.m.cw(this.cw);
    }

    public String m() {
        String strXt = com.ss.android.socialbase.downloader.az.m.xt(this.xt, "last-modified");
        return TextUtils.isEmpty(strXt) ? com.ss.android.socialbase.downloader.az.m.xt(this.xt, Headers.KEY_LAST_MODIFIED) : strXt;
    }

    public long oq() {
        if (this.up <= 0) {
            if (g()) {
                this.up = -1L;
            } else {
                String strUp = up();
                if (!TextUtils.isEmpty(strUp)) {
                    this.up = com.ss.android.socialbase.downloader.az.m.xt(strUp);
                }
            }
        }
        return this.up;
    }

    public long qv() {
        return com.ss.android.socialbase.downloader.az.m.g(ae());
    }

    public String r() {
        return this.xt.j("Content-Type");
    }

    public long tl() {
        if (this.r <= 0) {
            this.r = com.ss.android.socialbase.downloader.az.m.j(this.xt);
        }
        return this.r;
    }

    public String up() {
        return com.ss.android.socialbase.downloader.az.m.xt(this.xt, Headers.KEY_CONTENT_RANGE);
    }

    public boolean xt() {
        return com.ss.android.socialbase.downloader.az.m.j(this.cw, this.xt.j("Accept-Ranges"));
    }
}
