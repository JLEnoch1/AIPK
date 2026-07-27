package defpackage;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class zf5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static zf5 f28703b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<xq4> f28704a;

    private zf5() {
        ArrayList arrayList = new ArrayList();
        this.f28704a = arrayList;
        arrayList.add(new si5());
        this.f28704a.add(new sk5());
        this.f28704a.add(new ty4());
    }

    public static zf5 a() {
        if (f28703b == null) {
            synchronized (af5.class) {
                if (f28703b == null) {
                    f28703b = new zf5();
                }
            }
        }
        return f28703b;
    }

    public void b(ml5 ml5Var, int i, mh5 mh5Var, lz4 lz4Var) {
        List<xq4> list = this.f28704a;
        if (list == null || list.size() == 0 || ml5Var == null) {
            mh5Var.a(ml5Var);
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(ml5Var.h(), null, true) : ze5.f(ij5.getContext()).t(ml5Var.j());
        if (cwVarC == null) {
            cwVarC = ae.xt(ij5.getContext()).tl(ml5Var.mi());
        }
        if (cwVarC == null || !"application/vnd.android.package-archive".equals(cwVarC.xw())) {
            mh5Var.a(ml5Var);
            return;
        }
        if (new ae5().a(ml5Var, i, mh5Var)) {
            return;
        }
        Iterator<xq4> it = this.f28704a.iterator();
        while (it.hasNext()) {
            if (it.next().a(ml5Var, i, mh5Var, lz4Var)) {
                return;
            }
        }
        mh5Var.a(ml5Var);
    }
}
