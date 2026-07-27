package com.bytedance.sdk.component.g;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.g.cw.ae;
import com.bytedance.sdk.component.g.cw.m;
import com.bytedance.sdk.component.g.r.cw;
import com.bytedance.sdk.component.g.xt.cw;
import com.bytedance.sdk.component.g.xt.up;
import com.bytedance.sdk.component.utils.i;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.component.xt.j.vl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private int cw;
    private vl j;
    private m xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.g.j$j, reason: collision with other inner class name */
    public static final class C0286j {
        private Bundle ae;
        private Set<String> m;
        private com.bytedance.sdk.component.xt.j.j.j.j tl;
        boolean r = true;
        final List<g> up = new ArrayList();
        int j = 10000;
        int xt = 10000;
        int cw = 10000;

        public C0286j cw(long j, TimeUnit timeUnit) {
            this.cw = j("timeout", j, timeUnit);
            return this;
        }

        public C0286j j(long j, TimeUnit timeUnit) {
            this.j = j("timeout", j, timeUnit);
            return this;
        }

        public C0286j xt(long j, TimeUnit timeUnit) {
            this.xt = j("timeout", j, timeUnit);
            return this;
        }

        public C0286j j(boolean z) {
            this.r = z;
            return this;
        }

        public C0286j j(g gVar) {
            this.up.add(gVar);
            return this;
        }

        public C0286j j(Set<String> set) {
            this.m = set;
            return this;
        }

        private static int j(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public j j() {
            return new j(this);
        }
    }

    public cw cw() {
        return new cw(this.j);
    }

    public void j(Context context, boolean z, com.bytedance.sdk.component.g.cw.xt xtVar) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (xtVar == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int iJ = xtVar.j();
        this.cw = iJ;
        m mVar = this.xt;
        if (mVar != null) {
            mVar.j(iJ);
        }
        ae.j().j(this.cw).j(z);
        ae.j().j(this.cw).j(xtVar);
        ae.j().j(this.cw).j(context, i.j(context));
    }

    public vl m() {
        return this.j;
    }

    public com.bytedance.sdk.component.g.xt.xt r() {
        return new com.bytedance.sdk.component.g.xt.xt(this.j);
    }

    public com.bytedance.sdk.component.g.xt.j up() {
        return new com.bytedance.sdk.component.g.xt.j(this.j);
    }

    public up xt() {
        return new up(this.j);
    }

    private j(C0286j c0286j) {
        vl.j jVar = new vl.j();
        long j = c0286j.j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vl.j jVarXt = jVar.j(j, timeUnit).cw(c0286j.cw, timeUnit).xt(c0286j.xt, timeUnit);
        if (c0286j.r) {
            m mVar = new m();
            this.xt = mVar;
            jVarXt.j(mVar);
        }
        List<g> list = c0286j.up;
        if (list != null && list.size() > 0) {
            Iterator<g> it = c0286j.up.iterator();
            while (it.hasNext()) {
                jVarXt.j(it.next());
            }
        }
        if (c0286j.ae != null) {
            jVarXt.j(c0286j.ae);
        }
        jVarXt.j(c0286j.m);
        if (c0286j.tl == null) {
            jVarXt.j(new com.bytedance.sdk.component.xt.j.j.j.xt());
        } else {
            jVarXt.j(c0286j.tl);
        }
        this.j = jVarXt.j();
    }

    public void j(Context context, boolean z) {
        com.bytedance.sdk.component.g.cw.j.xt(true);
        if (j(context) || (!i.j(context) && z)) {
            ae.j().j(this.cw, context).r();
            ae.j().j(this.cw, context).j();
        }
        if (i.j(context)) {
            ae.j().j(this.cw, context).r();
            ae.j().j(this.cw, context).j();
        }
    }

    public static void j() {
        com.bytedance.sdk.component.g.r.cw.j(cw.j.DEBUG);
    }

    private static boolean j(Context context) {
        String strXt = i.xt(context);
        if (strXt != null) {
            return strXt.endsWith(":push") || strXt.endsWith(":pushservice");
        }
        return false;
    }
}
