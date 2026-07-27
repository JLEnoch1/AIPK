package q2;

import android.content.Context;
import com.google.android.exoplayer2.r0;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class t implements l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f13095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l.a f13096c;

    public t(Context context) {
        this(context, r0.f4160a, (i0) null);
    }

    @Override // q2.l.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s a() {
        s sVar = new s(this.f13094a, this.f13096c.a());
        i0 i0Var = this.f13095b;
        if (i0Var != null) {
            sVar.i(i0Var);
        }
        return sVar;
    }

    public t(Context context, String str, i0 i0Var) {
        this(context, i0Var, new v(str, i0Var));
    }

    public t(Context context, i0 i0Var, l.a aVar) {
        this.f13094a = context.getApplicationContext();
        this.f13095b = i0Var;
        this.f13096c = aVar;
    }
}
