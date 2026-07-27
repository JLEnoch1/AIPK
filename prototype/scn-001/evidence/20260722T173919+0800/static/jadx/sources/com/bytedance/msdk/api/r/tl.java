package com.bytedance.msdk.api.r;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private boolean cw;
    private boolean j;
    private boolean r;
    private String xt;

    public static class j {
        private boolean j = false;
        private String xt = null;
        private boolean cw = false;
        private boolean r = false;

        public j cw(boolean z) {
            this.r = z;
            return this;
        }

        public j j(boolean z) {
            this.j = z;
            return this;
        }

        public j xt(boolean z) {
            this.cw = z;
            return this;
        }

        public j j(String str) {
            this.xt = str;
            return this;
        }

        public tl j() {
            return new tl(this);
        }
    }

    public boolean cw() {
        return this.cw;
    }

    @Nullable
    public String j() {
        return this.xt;
    }

    public boolean r() {
        return this.r;
    }

    public boolean xt() {
        return this.j;
    }

    private tl(j jVar) {
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw;
        this.r = jVar.r;
    }
}
