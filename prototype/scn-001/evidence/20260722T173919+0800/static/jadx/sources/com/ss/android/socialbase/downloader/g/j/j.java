package com.ss.android.socialbase.downloader.g.j;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.az.m;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private final Map<String, r> cw;
    protected int j;
    private final Map<String, cw> xt;

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.g.j.j$j, reason: collision with other inner class name */
    private static final class C0615j {
        private static final j j = new j();
    }

    void j(String str, cw cwVar) {
        synchronized (this.xt) {
            this.xt.put(str, cwVar);
        }
    }

    public r xt(String str, List<up> list) {
        r rVarRemove;
        synchronized (this.cw) {
            rVarRemove = this.cw.remove(str);
        }
        if (rVarRemove == null) {
            return null;
        }
        if (m.j(rVarRemove.m(), list)) {
            try {
                rVarRemove.up();
            } catch (InterruptedException e) {
                vl.j(e);
            }
            if (rVarRemove.tl() && rVarRemove.ae()) {
                return rVarRemove;
            }
        }
        try {
            rVarRemove.r();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private j() {
        this.xt = new HashMap();
        this.cw = new LinkedHashMap(3);
        this.j = 3;
    }

    void j(int i) {
        this.j = i;
    }

    public cw j(String str, List<up> list) {
        cw cwVarRemove;
        synchronized (this.xt) {
            cwVarRemove = this.xt.remove(str);
        }
        if (cwVarRemove == null) {
            return null;
        }
        if (m.j(cwVarRemove.tl(), list)) {
            try {
                cwVarRemove.r();
            } catch (InterruptedException e) {
                vl.j(e);
            }
            if (cwVarRemove.m() && cwVarRemove.up()) {
                return cwVarRemove;
            }
        }
        try {
            cwVarRemove.cw();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean j(String str) {
        cw cwVar = this.xt.get(str);
        if (cwVar != null) {
            if (cwVar.ae()) {
                return true;
            }
            if (cwVar.m() && cwVar.up()) {
                return true;
            }
        }
        return false;
    }

    public static j j() {
        return C0615j.j;
    }
}
