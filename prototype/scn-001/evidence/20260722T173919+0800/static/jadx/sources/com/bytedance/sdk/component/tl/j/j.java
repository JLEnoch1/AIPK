package com.bytedance.sdk.component.tl.j;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class j implements up {
    private com.bytedance.sdk.component.tl.xt.r.xt.j ae;
    private String cw;
    private com.bytedance.sdk.component.tl.xt.r.xt.j g;
    private m j;
    private int jy;
    private com.bytedance.sdk.component.tl.xt.r.xt.j m;
    private boolean oq;
    private r qv;
    private Context r;
    private com.bytedance.sdk.component.tl.xt.r.xt.j tl;
    private com.bytedance.sdk.component.tl.xt.r.xt.j up;
    private AtomicBoolean vl;
    private int ws;
    private qv xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.tl.j.j$j, reason: collision with other inner class name */
    public static class C0294j {
        private r ae;
        private com.bytedance.sdk.component.tl.xt.r.xt.j cw;
        private qv j;
        private Context jy;
        private boolean m;
        private com.bytedance.sdk.component.tl.xt.r.xt.j r;
        private m tl;
        private com.bytedance.sdk.component.tl.xt.r.xt.j up;
        private String vl;
        private com.bytedance.sdk.component.tl.xt.r.xt.j xt;
        private final AtomicBoolean g = new AtomicBoolean(false);
        private int oq = 5000;
        private int qv = 10;

        public C0294j cw(com.bytedance.sdk.component.tl.xt.r.xt.j jVar) {
            this.r = jVar;
            return this;
        }

        public C0294j j(Context context) {
            this.jy = context;
            return this;
        }

        public C0294j xt(boolean z) {
            this.m = z;
            return this;
        }

        public C0294j j(String str) {
            this.vl = str;
            return this;
        }

        public C0294j xt(com.bytedance.sdk.component.tl.xt.r.xt.j jVar) {
            this.cw = jVar;
            return this;
        }

        public C0294j j(boolean z) {
            this.g.set(z);
            return this;
        }

        public C0294j j(m mVar) {
            this.tl = mVar;
            return this;
        }

        public C0294j j(r rVar) {
            this.ae = rVar;
            return this;
        }

        public C0294j j(com.bytedance.sdk.component.tl.xt.r.xt.j jVar) {
            this.xt = jVar;
            return this;
        }

        public C0294j j(qv qvVar) {
            this.j = qvVar;
            return this;
        }

        public j j() {
            j jVar = new j();
            jVar.xt = this.j;
            jVar.up = this.xt;
            jVar.m = this.cw;
            jVar.ae = this.r;
            jVar.tl = this.up;
            jVar.oq = this.m;
            jVar.qv = this.ae;
            jVar.j = this.tl;
            jVar.vl = this.g;
            jVar.cw = this.vl;
            jVar.r = this.jy;
            jVar.ws = this.qv;
            jVar.jy = this.oq;
            return jVar;
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public com.bytedance.sdk.component.tl.xt.r.xt.j ae() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public com.bytedance.sdk.component.tl.xt.r.xt.j g() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public Context getContext() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public com.bytedance.sdk.component.tl.xt.r.xt.j m() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public qv oq() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public boolean qv() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public com.bytedance.sdk.component.tl.xt.r.xt.j tl() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public String up() {
        return this.cw;
    }

    private j() {
        this.vl = new AtomicBoolean(false);
        this.jy = 200;
        this.ws = 10;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public boolean cw() {
        return this.vl.get();
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public r r() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public m xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public com.bytedance.sdk.component.tl.xt.r.xt.j j() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public void j(m mVar) {
        this.j = mVar;
    }

    @Override // com.bytedance.sdk.component.tl.j.up
    public void j(boolean z) {
        this.vl.set(z);
    }
}
