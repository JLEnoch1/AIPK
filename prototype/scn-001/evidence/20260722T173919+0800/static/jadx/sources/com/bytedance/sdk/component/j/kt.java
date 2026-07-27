package com.bytedance.sdk.component.j;

import android.net.Uri;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.sdk.component.j.f;
import com.bytedance.sdk.component.j.qv;
import com.bytedance.sdk.component.j.tj;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class kt {
    private final f cw = i.j;
    private final Set<String> j;
    private final tj r;
    private qv.xt up;
    private final Set<String> xt;

    kt(tj tjVar, Set<String> set, Set<String> set2) {
        this.r = tjVar;
        if (set == null || set.isEmpty()) {
            this.j = new LinkedHashSet();
        } else {
            this.j = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.xt = new LinkedHashSet();
        } else {
            this.xt = new LinkedHashSet(set2);
        }
    }

    @MainThread
    final synchronized v j(boolean z, String str, xt xtVar) throws tj.j {
        qv.xt xtVar2;
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (host == null) {
            return null;
        }
        v vVar = this.xt.contains(xtVar.j()) ? v.PUBLIC : null;
        for (String str2 : this.j) {
            if (uri.getHost().equals(str2) || host.endsWith(".".concat(String.valueOf(str2)))) {
                vVar = v.PRIVATE;
                break;
            }
        }
        if (vVar == null && (xtVar2 = this.up) != null && xtVar2.j(str)) {
            if (this.up.j(str, xtVar.j())) {
                return null;
            }
            vVar = v.PRIVATE;
        }
        v vVarJ = z ? j(str, xtVar) : xt(str, xtVar);
        return vVarJ != null ? vVarJ : vVar;
    }

    final synchronized v xt(String str, xt xtVar) {
        return j(str, xtVar, false);
    }

    void xt(f.j jVar) {
        f fVar = this.cw;
        if (fVar != null) {
            fVar.xt(jVar);
        }
    }

    @MainThread
    final synchronized v j(String str, xt xtVar) throws tj.j {
        return j(str, xtVar, true);
    }

    void j(qv.xt xtVar) {
        this.up = xtVar;
    }

    void j(f.j jVar) {
        f fVar = this.cw;
        if (fVar != null) {
            fVar.j(jVar);
        }
    }

    private v j(String str, xt xtVar, boolean z) {
        tj tjVar;
        if (!z || (tjVar = this.r) == null) {
            return null;
        }
        tj.cw cwVarJ = tjVar.j(str, this.j);
        if (cwVarJ.cw.contains(xtVar.j())) {
            return null;
        }
        if (cwVarJ.xt.contains(xtVar.j())) {
            return v.PRIVATE;
        }
        if (cwVarJ.j.compareTo(xtVar.xt()) < 0) {
            return null;
        }
        return cwVarJ.j;
    }
}
