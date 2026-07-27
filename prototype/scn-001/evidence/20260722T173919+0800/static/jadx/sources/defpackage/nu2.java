package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class nu2 extends ContextWrapper {
    public nu2(Context context) {
        super(context);
    }

    public static ContextWrapper a(Context context, int i) {
        hv2.d(context, i);
        return new nu2(context);
    }
}
