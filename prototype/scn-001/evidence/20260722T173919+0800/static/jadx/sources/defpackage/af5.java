package defpackage;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.jy.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class af5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static af5 f1262b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<s65> f1263a;

    private af5() {
        ArrayList arrayList = new ArrayList();
        this.f1263a = arrayList;
        arrayList.add(new ae5());
        this.f1263a.add(new jj5());
        this.f1263a.add(new kc5());
        this.f1263a.add(new e95());
    }

    public static af5 a() {
        if (f1262b == null) {
            synchronized (af5.class) {
                if (f1262b == null) {
                    f1262b = new af5();
                }
            }
        }
        return f1262b;
    }

    public void b(ml5 ml5Var, int i, mh5 mh5Var) {
        List<s65> list = this.f1263a;
        if (list == null || list.size() == 0 || ml5Var == null) {
            mh5Var.a(ml5Var);
            return;
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(null).c(ml5Var.h(), null, true) : ze5.f(null).t(ml5Var.j());
        if (cwVarC == null || !"application/vnd.android.package-archive".equals(cwVarC.xw())) {
            mh5Var.a(ml5Var);
            return;
        }
        boolean z = j.j(ml5Var.mi()).j("pause_optimise_switch", 0) == 1;
        for (s65 s65Var : this.f1263a) {
            if (z || (s65Var instanceof jj5)) {
                if (s65Var.a(ml5Var, i, mh5Var)) {
                    return;
                }
            }
        }
        mh5Var.a(ml5Var);
    }
}
