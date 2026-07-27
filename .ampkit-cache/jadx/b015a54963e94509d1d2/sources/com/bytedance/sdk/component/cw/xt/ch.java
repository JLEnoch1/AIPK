package com.bytedance.sdk.component.cw.xt;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class ch implements up {
    final s cw;
    final v j;
    private boolean m;
    final boolean r;
    private av up;
    final com.bytedance.sdk.component.cw.xt.j.cw.oq xt;

    final class j extends com.bytedance.sdk.component.cw.xt.j.xt {
        private final m cw;

        j(m mVar) {
            super("OkHttp %s", ch.this.tl());
            this.cw = mVar;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.xt
        protected void cw() {
            p pVarG;
            l lVar;
            boolean z = false;
            try {
                try {
                    try {
                        s sVar = ch.this.cw;
                        if (sVar != null && (lVar = sVar.m) != null) {
                            lVar.j();
                        }
                        pVarG = ch.this.g();
                    } finally {
                        ch.this.j.mi().xt(this);
                    }
                } catch (IOException e) {
                    e = e;
                }
                try {
                    if (ch.this.xt.xt()) {
                        this.cw.j(ch.this, new IOException("Canceled"));
                    } else {
                        this.cw.j(ch.this, pVarG);
                    }
                    if (pVarG.cw == 0) {
                        throw new IOException(pVarG.r);
                    }
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    if (z) {
                        com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(4, "Callback failure for " + ch.this.ae(), e);
                    } else {
                        ch.this.up.j(ch.this, e);
                        this.cw.j(ch.this, e);
                    }
                }
            } catch (Exception e3) {
                ch.this.up.j(ch.this, new IOException(e3));
                this.cw.j(ch.this, new IOException(e3));
            }
        }

        String j() {
            return ch.this.cw.j().ae();
        }

        public void xt() {
            l lVar;
            s sVar = ch.this.cw;
            if (sVar == null || (lVar = sVar.m) == null) {
                return;
            }
            lVar.qv();
        }
    }

    private ch(v vVar, s sVar, boolean z) {
        this.j = vVar;
        this.cw = sVar;
        this.r = z;
        this.xt = new com.bytedance.sdk.component.cw.xt.j.cw.oq(vVar, z);
    }

    private void oq() {
        this.xt.j(com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j("response.body().close()"));
    }

    String ae() {
        StringBuilder sb = new StringBuilder();
        sb.append(r() ? "canceled " : "");
        sb.append(this.r ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(tl());
        return sb.toString();
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    public void cw() {
        this.xt.j();
    }

    p g() throws IOException {
        ArrayList arrayList = new ArrayList(this.j.f());
        arrayList.add(this.xt);
        arrayList.add(new com.bytedance.sdk.component.cw.xt.j.cw.j(this.j.m()));
        arrayList.add(new com.bytedance.sdk.component.cw.xt.j.j.j(this.j.ae()));
        arrayList.add(new com.bytedance.sdk.component.cw.xt.j.xt.j(this.j));
        if (!this.r) {
            arrayList.addAll(this.j.v());
        }
        arrayList.add(new com.bytedance.sdk.component.cw.xt.j.cw.xt(this.r));
        return new com.bytedance.sdk.component.cw.xt.j.cw.ae(arrayList, null, null, null, 0, this.cw, this, this.up, this.j.j(), this.j.xt(), this.j.cw()).j(this.cw);
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ch up() {
        return j(this.j, this.cw, this.r);
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    public boolean r() {
        return this.xt.xt();
    }

    String tl() {
        return this.cw.j().jy();
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    public p xt() throws IOException {
        synchronized (this) {
            if (this.m) {
                throw new IllegalStateException("Already Executed");
            }
            this.m = true;
        }
        oq();
        try {
            try {
                l lVar = this.cw.m;
                if (lVar != null) {
                    lVar.j();
                }
                this.j.mi().j(this);
                p pVarG = g();
                if (pVarG == null) {
                    throw new IOException("Canceled");
                }
                if (pVarG.cw != 0) {
                    return pVarG;
                }
                throw new IOException(pVarG.r);
            } catch (IOException e) {
                this.up.j(this, e);
                return null;
            } catch (Exception e2) {
                this.up.j(this, new IOException(e2));
                return null;
            }
        } finally {
            this.j.mi().xt(this);
        }
    }

    static ch j(v vVar, s sVar, boolean z) {
        ch chVar = new ch(vVar, sVar, z);
        chVar.up = vVar.x().j(chVar);
        return chVar;
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    public s j() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.cw.xt.up
    public void j(m mVar) {
        try {
            synchronized (this) {
                if (!this.m) {
                    this.m = true;
                } else {
                    throw new IllegalStateException("Already Executed");
                }
            }
            oq();
            this.j.mi().j(new j(mVar));
        } catch (Throwable th) {
            if (mVar != null) {
                mVar.j(this, new IOException(th.getMessage()));
            }
        }
    }
}
