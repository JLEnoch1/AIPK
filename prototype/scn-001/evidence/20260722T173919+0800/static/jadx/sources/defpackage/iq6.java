package defpackage;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class iq6 implements vp6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final List f22840a;

    public iq6(Context context, gq6 gq6Var) {
        ArrayList arrayList = new ArrayList();
        this.f22840a = arrayList;
        if (gq6Var.c()) {
            arrayList.add(new dr6(context, gq6Var));
        }
    }
}
