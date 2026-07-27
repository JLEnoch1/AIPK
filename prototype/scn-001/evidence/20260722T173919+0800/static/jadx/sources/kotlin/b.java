package kotlin;

import com.taobao.accs.common.Constants;
import defpackage.c31;
import defpackage.pn1;
import defpackage.ut1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23429a;

        static {
            int[] iArr = new int[LazyThreadSafetyMode.values().length];
            try {
                iArr[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LazyThreadSafetyMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23429a = iArr;
        }
    }

    public static <T> ut1<T> a(c31<? extends T> c31Var) {
        pn1.f(c31Var, "initializer");
        return new SynchronizedLazyImpl(c31Var, null, 2, null);
    }

    public static <T> ut1<T> b(LazyThreadSafetyMode lazyThreadSafetyMode, c31<? extends T> c31Var) {
        pn1.f(lazyThreadSafetyMode, Constants.KEY_MODE);
        pn1.f(c31Var, "initializer");
        int i = a.f23429a[lazyThreadSafetyMode.ordinal()];
        if (i == 1) {
            return new SynchronizedLazyImpl(c31Var, null, 2, null);
        }
        if (i == 2) {
            return new SafePublicationLazyImpl(c31Var);
        }
        if (i == 3) {
            return new UnsafeLazyImpl(c31Var);
        }
        throw new NoWhenBranchMatchedException();
    }
}
