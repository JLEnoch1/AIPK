package com.bytedance.sdk.component.xt.j;

import android.os.Bundle;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends tl implements Cloneable {
    static final List<jy> tl = com.bytedance.sdk.component.xt.j.xt.oq.j(jy.HTTP_2, jy.HTTP_1_1);
    public TimeUnit ae;
    public TimeUnit cw;
    public List<jy> g;
    public List<g> j;
    public long m;
    public Set<String> oq;
    public v.j qv;
    public long r;
    public TimeUnit up;
    public Bundle vl;
    public long xt;

    public vl() {
        this(new j());
    }

    public r j() {
        return null;
    }

    public xt j(ws wsVar) {
        return null;
    }

    public j xt() {
        return new j(this);
    }

    public vl(j jVar) {
        this.xt = jVar.cw;
        this.r = jVar.up;
        this.m = jVar.ae;
        this.cw = jVar.r;
        this.up = jVar.m;
        this.ae = jVar.tl;
        this.j = jVar.j;
        this.g = jVar.g;
        this.oq = jVar.oq;
    }

    public static final class j {
        public long ae;
        public long cw;
        List<jy> g;
        public final List<g> j;
        public TimeUnit m;
        public Set<String> oq;
        public Bundle qv;
        public TimeUnit r;
        public TimeUnit tl;
        public long up;
        private v.j vl;
        public com.bytedance.sdk.component.xt.j.j.j.j xt;

        public j() {
            this.j = new ArrayList();
            this.cw = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.r = timeUnit;
            this.up = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.m = timeUnit;
            this.ae = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.tl = timeUnit;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt()) {
                this.vl = new v.j();
            }
        }

        public j cw(long j, TimeUnit timeUnit) {
            v.j jVar;
            this.ae = j;
            this.tl = timeUnit;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt() && (jVar = this.vl) != null) {
                jVar.cw(this.ae, timeUnit);
            }
            return this;
        }

        public j j(long j, TimeUnit timeUnit) {
            v.j jVar;
            this.cw = j;
            this.r = timeUnit;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt() && (jVar = this.vl) != null) {
                jVar.j(this.cw, timeUnit);
            }
            return this;
        }

        public j xt(long j, TimeUnit timeUnit) {
            v.j jVar;
            this.up = j;
            this.m = timeUnit;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt() && (jVar = this.vl) != null) {
                jVar.xt(this.up, timeUnit);
            }
            return this;
        }

        public j j(com.bytedance.sdk.component.xt.j.j.j.j jVar) {
            v.j jVar2;
            this.xt = jVar;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt() && (jVar2 = this.vl) != null) {
                jVar2.j(new com.bytedance.sdk.component.xt.j.j.j.cw(jVar));
            }
            return this;
        }

        public j j(final g gVar) {
            v.j jVar;
            this.j.add(gVar);
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt() && (jVar = this.vl) != null) {
                jVar.j(new kt() { // from class: com.bytedance.sdk.component.xt.j.vl.j.1
                    @Override // com.bytedance.sdk.component.cw.xt.kt
                    public p j(kt.j jVar2) throws IOException {
                        return ((com.bytedance.sdk.component.xt.j.j.j.g) gVar.j(new com.bytedance.sdk.component.xt.j.j.j.up(jVar2))).j;
                    }
                });
            }
            return this;
        }

        public j(String str) {
            this.j = new ArrayList();
            this.cw = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.r = timeUnit;
            this.up = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.m = timeUnit;
            this.ae = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.tl = timeUnit;
            this.g = vl.tl;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt()) {
                this.vl = new v.j();
            }
        }

        public j j(Set<String> set) {
            this.oq = set;
            v.j jVar = this.vl;
            if (jVar != null) {
                jVar.j(set);
            }
            return this;
        }

        public j j(List<jy> list) {
            ArrayList arrayList = new ArrayList(list);
            if (arrayList.contains(jy.HTTP_1_1)) {
                if (!arrayList.contains(jy.HTTP_1_0)) {
                    if (!arrayList.contains(null)) {
                        arrayList.remove(jy.SPDY_3);
                        this.g = Collections.unmodifiableList(arrayList);
                        return this;
                    }
                    throw new IllegalArgumentException("protocols must not contain null");
                }
                throw new IllegalArgumentException("protocols must not contain http/1.0: ".concat(String.valueOf(arrayList)));
            }
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: ".concat(String.valueOf(arrayList)));
        }

        public j(vl vlVar) {
            this.j = new ArrayList();
            this.cw = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.r = timeUnit;
            this.up = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.m = timeUnit;
            this.ae = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.tl = timeUnit;
            this.cw = vlVar.xt;
            this.r = vlVar.cw;
            this.up = vlVar.r;
            this.m = vlVar.up;
            this.ae = vlVar.m;
            this.tl = vlVar.ae;
            this.g = vlVar.g;
            this.oq = vlVar.oq;
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt()) {
                this.vl = vlVar.qv;
            }
            v.j jVar = this.vl;
            if (jVar != null) {
                jVar.x = (int) vlVar.xt;
                jVar.h = vlVar.cw;
                jVar.ch = (int) vlVar.r;
                jVar.la = vlVar.up;
                jVar.s = (int) vlVar.m;
                jVar.gq = vlVar.ae;
                jVar.p = vlVar.oq;
                jVar.l = vlVar.vl;
            }
        }

        public j j(Bundle bundle) {
            this.qv = bundle;
            v.j jVar = this.vl;
            if (jVar != null) {
                jVar.l = bundle;
            }
            return this;
        }

        public vl j() {
            if (com.bytedance.sdk.component.xt.j.j.j.j().xt()) {
                return com.bytedance.sdk.component.xt.j.j.j.j(this.vl);
            }
            return com.bytedance.sdk.component.xt.j.j.j.j(this);
        }
    }

    public vl(v.j jVar) {
        this.xt = jVar.x;
        this.r = jVar.ch;
        this.m = jVar.s;
        this.cw = jVar.h;
        this.up = jVar.la;
        this.ae = jVar.gq;
        this.oq = jVar.p;
        this.qv = jVar;
    }
}
