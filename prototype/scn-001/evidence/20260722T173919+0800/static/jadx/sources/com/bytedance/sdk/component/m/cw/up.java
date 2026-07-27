package com.bytedance.sdk.component.m.cw;

import android.content.Context;
import com.bytedance.sdk.component.m.i;
import com.bytedance.sdk.component.m.jy;
import com.bytedance.sdk.component.m.mi;
import com.bytedance.sdk.component.m.tj;
import com.bytedance.sdk.component.m.vl;
import com.bytedance.sdk.component.m.w;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class up implements jy {
    private i ae;
    private com.bytedance.sdk.component.m.r cw;
    private tj g;
    private vl j;
    private com.bytedance.sdk.component.m.cw m;
    private w r;
    private com.bytedance.sdk.component.m.xt tl;
    private mi up;
    private ExecutorService xt;

    public static class j {
        private i ae;
        private com.bytedance.sdk.component.m.r cw;
        private tj g;
        private vl j;
        private com.bytedance.sdk.component.m.cw m;
        private w r;
        private com.bytedance.sdk.component.m.xt tl;
        private mi up;
        private ExecutorService xt;

        public j j(com.bytedance.sdk.component.m.xt xtVar) {
            this.tl = xtVar;
            return this;
        }

        public j j(ExecutorService executorService) {
            this.xt = executorService;
            return this;
        }

        public j j(com.bytedance.sdk.component.m.r rVar) {
            this.cw = rVar;
            return this;
        }

        public up j() {
            return new up(this);
        }
    }

    @Override // com.bytedance.sdk.component.m.jy
    public com.bytedance.sdk.component.m.cw ae() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public tj cw() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public com.bytedance.sdk.component.m.xt g() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public vl j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public mi m() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public com.bytedance.sdk.component.m.r r() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public i tl() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public w up() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.m.jy
    public ExecutorService xt() {
        return this.xt;
    }

    private up(j jVar) {
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw;
        this.r = jVar.r;
        this.up = jVar.up;
        this.m = jVar.m;
        this.tl = jVar.tl;
        this.ae = jVar.ae;
        this.g = jVar.g;
    }

    public static up j(Context context) {
        return new j().j();
    }
}
