package defpackage;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.zcy.mobile.flutter_scan_code.RetainFragment;

/* JADX INFO: loaded from: classes5.dex */
public final class h83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21775a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void a(FragmentActivity fragmentActivity, Intent intent, int i, t31<? super Integer, ? super Integer, ? super Intent, k34> t31Var) {
            pn1.f(fragmentActivity, "activity");
            pn1.f(intent, "intent");
            RetainFragment retainFragment = (RetainFragment) fragmentActivity.getSupportFragmentManager().findFragmentByTag("Result:RetainFragment5");
            if (retainFragment == null) {
                retainFragment = new RetainFragment();
                fragmentActivity.getSupportFragmentManager().beginTransaction().add(retainFragment, "Result:RetainFragment5").commitAllowingStateLoss();
                fragmentActivity.getSupportFragmentManager().executePendingTransactions();
            }
            retainFragment.d(intent, i, t31Var);
        }
    }
}
