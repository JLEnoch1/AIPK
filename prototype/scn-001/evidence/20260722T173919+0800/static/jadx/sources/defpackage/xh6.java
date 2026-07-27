package defpackage;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class xh6 implements rh6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final List f27761a;

    public xh6(Context context, vh6 vh6Var) {
        ArrayList arrayList = new ArrayList();
        this.f27761a = arrayList;
        if (vh6Var.c()) {
            arrayList.add(new ri6(context, vh6Var));
        }
    }

    @Override // defpackage.rh6
    public final void a(ph6 ph6Var) {
        Iterator it = this.f27761a.iterator();
        while (it.hasNext()) {
            ((rh6) it.next()).a(ph6Var);
        }
    }
}
