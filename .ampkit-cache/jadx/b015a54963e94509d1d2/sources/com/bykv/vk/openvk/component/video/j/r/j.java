package com.bykv.vk.openvk.component.video.j.r;

import com.bykv.vk.openvk.component.video.j.r.cw;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements cw {
    private cw.InterfaceC0186cw ae;
    private cw.xt cw;
    protected boolean j = false;
    private cw.ae m;
    private cw.j r;
    private cw.r tl;
    private cw.m up;
    private cw.up xt;

    protected final void cw() {
        try {
            cw.xt xtVar = this.cw;
            if (xtVar != null) {
                xtVar.j(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.up upVar) {
        this.xt = upVar;
    }

    protected final void r() {
        try {
            cw.m mVar = this.up;
            if (mVar != null) {
                mVar.cw(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", th);
        }
    }

    protected final void xt() {
        try {
            cw.up upVar = this.xt;
            if (upVar != null) {
                upVar.xt(this);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.xt xtVar) {
        this.cw = xtVar;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.j jVar) {
        this.r = jVar;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.m mVar) {
        this.up = mVar;
    }

    protected final boolean xt(int i, int i2) {
        try {
            cw.r rVar = this.tl;
            if (rVar != null) {
                if (rVar.xt(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", th);
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.InterfaceC0186cw interfaceC0186cw) {
        this.ae = interfaceC0186cw;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.r rVar) {
        this.tl = rVar;
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public final void j(cw.ae aeVar) {
        this.m = aeVar;
    }

    public void j() {
        this.xt = null;
        this.r = null;
        this.cw = null;
        this.up = null;
        this.m = null;
        this.ae = null;
        this.tl = null;
    }

    protected final void j(int i) {
        try {
            cw.j jVar = this.r;
            if (jVar != null) {
                jVar.j(this, i);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", th);
        }
    }

    protected final void j(int i, int i2, int i3, int i4) {
        try {
            cw.ae aeVar = this.m;
            if (aeVar != null) {
                aeVar.j(this, i, i2, i3, i4);
            }
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", th);
        }
    }

    protected final boolean j(int i, int i2) {
        try {
            cw.InterfaceC0186cw interfaceC0186cw = this.ae;
            if (interfaceC0186cw != null) {
                if (interfaceC0186cw.j(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", th);
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw
    public void j(boolean z) {
        this.j = z;
    }
}
