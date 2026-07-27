package com.ss.android.socialbase.downloader.g.j;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.g.g;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r implements g {
    private g cw;
    protected final Object j;
    private InputStream m;
    private boolean r;
    private long up;
    private final List<up> xt;

    public boolean ae() {
        try {
            g gVar = this.cw;
            if (gVar != null) {
                return j(gVar.xt());
            }
            return false;
        } catch (IOException e) {
            vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public void cw() {
        g gVar = this.cw;
        if (gVar != null) {
            gVar.cw();
        }
    }

    @Override // com.ss.android.socialbase.downloader.g.g
    public InputStream j() throws IOException {
        InputStream inputStream = this.m;
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }

    public boolean j(int i) {
        return i >= 200 && i < 300;
    }

    public List<up> m() {
        return this.xt;
    }

    @Override // com.ss.android.socialbase.downloader.g.g
    public void r() {
        g gVar = this.cw;
        if (gVar != null) {
            gVar.r();
        }
    }

    public boolean tl() {
        return System.currentTimeMillis() - this.up < xt.j;
    }

    public void up() throws InterruptedException {
        synchronized (this.j) {
            if (this.r && this.cw == null) {
                this.j.wait();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public int xt() throws IOException {
        g gVar = this.cw;
        if (gVar != null) {
            return gVar.xt();
        }
        return 0;
    }

    @Override // com.ss.android.socialbase.downloader.g.ae
    public String j(String str) {
        g gVar = this.cw;
        if (gVar != null) {
            return gVar.j(str);
        }
        return null;
    }
}
