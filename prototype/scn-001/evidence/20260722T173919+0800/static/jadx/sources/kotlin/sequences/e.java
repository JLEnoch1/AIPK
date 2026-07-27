package kotlin.sequences;

import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.pn1;
import defpackage.s31;
import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements nh3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s31 f23492a;

        public a(s31 s31Var) {
            this.f23492a = s31Var;
        }

        @Override // defpackage.nh3
        public Iterator<T> iterator() {
            return e.a(this.f23492a);
        }
    }

    public static <T> Iterator<T> a(s31<? super oh3<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        pn1.f(s31Var, "block");
        c cVar = new c();
        cVar.i(IntrinsicsKt__IntrinsicsJvmKt.b(s31Var, cVar, cVar));
        return cVar;
    }

    public static <T> nh3<T> b(s31<? super oh3<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        pn1.f(s31Var, "block");
        return new a(s31Var);
    }
}
