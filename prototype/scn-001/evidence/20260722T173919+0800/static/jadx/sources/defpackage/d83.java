package defpackage;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import cn.gov.zcy.gpcclient.module.result.RetainFragment;

/* JADX INFO: loaded from: classes.dex */
public final class d83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20054a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void a(FragmentActivity fragmentActivity, Intent intent, int i, t31<? super Integer, ? super Integer, ? super Intent, k34> t31Var) {
            pn1.f(fragmentActivity, "activity");
            pn1.f(intent, "intent");
            RetainFragment retainFragment = (RetainFragment) fragmentActivity.getSupportFragmentManager().findFragmentByTag("Result:RetainFragment1");
            if (retainFragment == null) {
                retainFragment = new RetainFragment();
                fragmentActivity.getSupportFragmentManager().beginTransaction().add(retainFragment, "Result:RetainFragment1").commitAllowingStateLoss();
                fragmentActivity.getSupportFragmentManager().executePendingTransactions();
            }
            retainFragment.f(intent, i, t31Var);
        }
    }
}
