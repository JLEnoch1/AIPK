package defpackage;

import android.content.Context;
import com.facebook.drawee.backends.pipeline.b;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class hw2 implements er3<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final tj1 f22016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final iw2 f22017c;
    private final Set<s40> d;

    public hw2(Context context, @Nullable vl0 vl0Var) {
        this(context, wj1.l(), vl0Var);
    }

    @Override // defpackage.er3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b get() {
        return new b(this.f22015a, this.f22017c, this.f22016b, this.d);
    }

    public hw2(Context context, wj1 wj1Var, @Nullable vl0 vl0Var) {
        this(context, wj1Var, null, vl0Var);
    }

    public hw2(Context context, wj1 wj1Var, Set<s40> set, @Nullable vl0 vl0Var) {
        this.f22015a = context;
        tj1 tj1VarJ = wj1Var.j();
        this.f22016b = tj1VarJ;
        iw2 iw2Var = new iw2();
        this.f22017c = iw2Var;
        iw2Var.a(context.getResources(), kh0.e(), wj1Var.c(context), e34.g(), tj1VarJ.c(), null, null);
        this.d = set;
    }
}
