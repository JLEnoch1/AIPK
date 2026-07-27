package com.bytedance.sdk.component.j;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class f {
    private final qv cw;
    private final Collection<String> j;
    private final Set<j> r;
    private final Map<String, tj> xt;

    interface j {
    }

    tj j(String str) {
        if (this.j.contains(str) || TextUtils.equals(str, Constants.KEY_HOST)) {
            return j(str, null);
        }
        throw new IllegalArgumentException("Namespace: " + str + " not registered.");
    }

    void xt(j jVar) {
        this.r.remove(jVar);
    }

    void j(j jVar) {
        this.r.add(jVar);
    }

    private tj j(String str, JSONObject jSONObject) {
        tj tjVar = this.xt.get(str);
        if (tjVar == null) {
            tj tjVar2 = new tj(str, this.cw.cw(), this.cw.j(), this.cw.xt(), jSONObject);
            this.xt.put(str, tjVar2);
            return tjVar2;
        }
        if (jSONObject == null) {
            return tjVar;
        }
        tjVar.update(jSONObject);
        return tjVar;
    }
}
