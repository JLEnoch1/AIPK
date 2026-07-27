package androidx.activity.contextaware;

import android.content.Context;
import com.umeng.analytics.pro.f;
import defpackage.e31;
import defpackage.lu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    final /* synthetic */ lu<R> $co;
    final /* synthetic */ e31<Context, R> $onContextAvailable;

    public ContextAwareKt$withContextAvailable$2$listener$1(lu<R> luVar, e31<Context, R> e31Var) {
        this.$co = luVar;
        this.$onContextAvailable = e31Var;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objM788constructorimpl;
        pn1.f(context, f.X);
        o40 o40Var = this.$co;
        e31<Context, R> e31Var = this.$onContextAvailable;
        try {
            Result.a aVar = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(e31Var.invoke(context));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        o40Var.resumeWith(objM788constructorimpl);
    }
}
