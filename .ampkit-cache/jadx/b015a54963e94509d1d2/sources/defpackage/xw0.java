package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xw0 {
    public static /* synthetic */ String c(xw0 xw0Var, int i, ArrayList arrayList, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeWhere");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        return xw0Var.b(i, arrayList, z);
    }

    public abstract boolean a();

    public abstract String b(int i, ArrayList<String> arrayList, boolean z);

    public abstract String d();
}
