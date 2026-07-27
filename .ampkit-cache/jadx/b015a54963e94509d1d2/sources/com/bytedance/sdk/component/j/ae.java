package com.bytedance.sdk.component.j;

import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.sdk.component.j.f;
import com.bytedance.sdk.component.j.mi;
import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.component.j.tj;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
class ae implements f.j {
    private final jy ae;
    private final boolean g;
    private final tl j;
    private final com.bytedance.sdk.component.j.j oq;
    private final boolean tl;
    private final kt xt;
    private final Map<String, xt> cw = new HashMap();
    private final Map<String, r.xt> r = new HashMap();
    private final List<av> up = new ArrayList();
    private final Set<r> m = new HashSet();

    static final class j {
        boolean j;
        String xt;

        private j(boolean z, String str) {
            this.j = z;
            this.xt = str;
        }
    }

    ae(oq oqVar, com.bytedance.sdk.component.j.j jVar, tj tjVar) {
        this.oq = jVar;
        this.j = oqVar.r;
        kt ktVar = new kt(tjVar, oqVar.vl, oqVar.jy);
        this.xt = ktVar;
        ktVar.j(this);
        ktVar.j(oqVar.av);
        this.ae = oqVar.g;
        this.tl = oqVar.tl;
        this.g = oqVar.az;
    }

    private v xt(String str, xt xtVar) {
        return this.g ? v.PRIVATE : this.xt.j(this.tl, str, xtVar);
    }

    @MainThread
    j j(av avVar, m mVar) throws Exception {
        xt xtVar = this.cw.get(avVar.r);
        if (xtVar != null) {
            try {
                v vVarXt = xt(mVar.xt, xtVar);
                mVar.r = vVarXt;
                if (vVarXt == null) {
                    g.j("Permission denied, call: ".concat(String.valueOf(avVar)));
                    throw new w(-1);
                }
                if (xtVar instanceof up) {
                    g.j("Processing stateless call: ".concat(String.valueOf(avVar)));
                    return j(avVar, (up) xtVar, mVar);
                }
                if (xtVar instanceof cw) {
                    g.j("Processing raw call: ".concat(String.valueOf(avVar)));
                    return j(avVar, (cw) xtVar, vVarXt);
                }
            } catch (tj.j e) {
                g.j("No remote permission config fetched, call pending: ".concat(String.valueOf(avVar)), e);
                this.up.add(avVar);
                return new j(false, x.j());
            }
        }
        r.xt xtVar2 = this.r.get(avVar.r);
        if (xtVar2 == null) {
            g.xt("Received call: " + avVar + ", but not registered.");
            return null;
        }
        r rVarJ = xtVar2.j();
        rVarJ.j(avVar.r);
        v vVarXt2 = xt(mVar.xt, rVarJ);
        mVar.r = vVarXt2;
        if (vVarXt2 != null) {
            g.j("Processing stateful call: ".concat(String.valueOf(avVar)));
            return j(avVar, rVarJ, mVar);
        }
        g.j("Permission denied, call: ".concat(String.valueOf(avVar)));
        rVarJ.up();
        throw new w(-1);
    }

    void j(String str, up<?, ?> upVar) {
        upVar.j(str);
        this.cw.put(str, upVar);
        g.j("JsBridge stateless method registered: ".concat(String.valueOf(str)));
    }

    void j(String str, r.xt xtVar) {
        this.r.put(str, xtVar);
        g.j("JsBridge stateful method registered: ".concat(String.valueOf(str)));
    }

    void j() {
        Iterator<r> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().m();
        }
        this.m.clear();
        this.cw.clear();
        this.r.clear();
        this.xt.xt(this);
    }

    @MainThread
    private j j(av avVar, up upVar, m mVar) throws Exception {
        return new j(true, x.j(this.j.j(upVar.j(j(avVar.up, (xt) upVar), mVar))));
    }

    @MainThread
    private j j(final av avVar, final r rVar, m mVar) throws Exception {
        this.m.add(rVar);
        rVar.j(j(avVar.up, rVar), mVar, new r.j() { // from class: com.bytedance.sdk.component.j.ae.1
            @Override // com.bytedance.sdk.component.j.r.j
            public void j(Object obj) {
                if (ae.this.oq == null) {
                    return;
                }
                ae.this.oq.xt(x.j(ae.this.j.j(obj)), avVar);
                ae.this.m.remove(rVar);
            }

            @Override // com.bytedance.sdk.component.j.r.j
            public void j(Throwable th) {
                if (ae.this.oq == null) {
                    return;
                }
                ae.this.oq.xt(x.j(th), avVar);
                ae.this.m.remove(rVar);
            }
        });
        return new j(false, x.j());
    }

    @MainThread
    private j j(final av avVar, cw cwVar, v vVar) throws Exception {
        new mi(avVar.r, vVar, new mi.j() { // from class: com.bytedance.sdk.component.j.ae.2
        });
        return new j(false, x.j());
    }

    private Object j(String str, xt xtVar) throws JSONException {
        return this.j.j(str, j(xtVar)[0]);
    }

    private static Type[] j(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
