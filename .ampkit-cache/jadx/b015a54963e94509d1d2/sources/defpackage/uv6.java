package defpackage;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class uv6 implements rv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final List f26910a;

    public uv6(Context context, tv6 tv6Var) {
        ArrayList arrayList = new ArrayList();
        this.f26910a = arrayList;
        if (tv6Var.c()) {
            arrayList.add(new jw6(context, tv6Var));
        }
    }

    @Override // defpackage.rv6
    public final void a(qv6 qv6Var) {
        Iterator it = this.f26910a.iterator();
        while (it.hasNext()) {
            ((rv6) it.next()).a(qv6Var);
        }
    }
}
