package com.bytedance.msdk.api.r.j.ae;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class oq {
    public final int ae;
    public final int cw;
    public final int g;
    public final int j;
    public final int jy;
    public final int m;
    public final int oq;
    public final int qv;
    public final int r;
    public final int tl;
    public final int up;
    public final int vl;

    @NonNull
    public final Map<String, Integer> ws;
    public final int xt;

    public static class j {
        protected int ae;
        protected int cw;
        protected int g;
        protected int j;
        protected int jy;
        protected int m;
        protected int oq;
        protected int qv;
        protected int r;
        protected int tl;
        protected int up;
        protected int vl;

        @NonNull
        protected Map<String, Integer> ws;
        protected int xt;

        public j(int i) {
            this.ws = Collections.emptyMap();
            this.j = i;
            this.ws = new HashMap();
        }

        @NonNull
        public j ae(int i) {
            this.tl = i;
            return this;
        }

        @NonNull
        public j cw(int i) {
            this.oq = i;
            return this;
        }

        @NonNull
        public j g(int i) {
            this.cw = i;
            return this;
        }

        @NonNull
        public j j(int i) {
            this.xt = i;
            return this;
        }

        @NonNull
        public j m(int i) {
            this.m = i;
            return this;
        }

        @NonNull
        public j oq(int i) {
            this.r = i;
            return this;
        }

        @NonNull
        public j qv(int i) {
            this.up = i;
            return this;
        }

        @NonNull
        public j r(int i) {
            this.qv = i;
            return this;
        }

        @NonNull
        public j tl(int i) {
            this.ae = i;
            return this;
        }

        @NonNull
        public j up(int i) {
            this.vl = i;
            return this;
        }

        @NonNull
        public j xt(int i) {
            this.g = i;
            return this;
        }

        @NonNull
        public j j(Map<String, Integer> map) {
            this.ws = new HashMap(map);
            return this;
        }

        @NonNull
        public oq j() {
            return new oq(this);
        }
    }

    protected oq(@NonNull j jVar) {
        this.j = jVar.j;
        this.xt = jVar.xt;
        this.cw = jVar.cw;
        this.r = jVar.r;
        this.up = jVar.up;
        this.m = jVar.m;
        this.ae = jVar.ae;
        this.tl = jVar.tl;
        this.ws = jVar.ws;
        this.g = jVar.oq;
        this.oq = jVar.qv;
        this.qv = jVar.vl;
        this.vl = jVar.g;
        this.jy = jVar.jy;
    }

    public static oq j(com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar) {
        if (rVar == null) {
            return null;
        }
        j jVar = new j(rVar.j());
        jVar.j(rVar.xt()).oq(rVar.r()).g(rVar.cw()).cw(rVar.g()).r(rVar.oq()).up(rVar.qv()).m(rVar.m()).tl(rVar.ae()).qv(rVar.up()).xt(rVar.vl()).ae(rVar.tl()).j(rVar.jy());
        return jVar.j();
    }

    public static com.bytedance.msdk.j.r.xt.j j(oq oqVar) {
        if (oqVar != null) {
            return new com.bytedance.msdk.j.r.xt.j(oqVar);
        }
        return null;
    }
}
