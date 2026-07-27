package androidx.activity.contextaware;

import android.content.Context;
import defpackage.cl1;
import defpackage.e31;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt {
    public static final <R> Object withContextAvailable(ContextAware contextAware, e31<Context, R> e31Var, o40<R> o40Var) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return e31Var.invoke(contextPeekAvailableContext);
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(muVar, e31Var);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        muVar.l(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        Object objX = muVar.x();
        if (objX == b.d()) {
            m90.c(o40Var);
        }
        return objX;
    }

    private static final <R> Object withContextAvailable$$forInline(ContextAware contextAware, e31<Context, R> e31Var, o40<R> o40Var) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return e31Var.invoke(contextPeekAvailableContext);
        }
        cl1.c(0);
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(muVar, e31Var);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        muVar.l(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        k34 k34Var = k34.f23233a;
        Object objX = muVar.x();
        if (objX == b.d()) {
            m90.c(o40Var);
        }
        cl1.c(1);
        return objX;
    }
}
