package cn.gov.zcy.gpcclient.module.result;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RetainFragment extends Fragment {
    private t31<? super Integer, ? super Integer, ? super Intent, k34> d;
    public Map<Integer, View> e = new LinkedHashMap();

    public void d() {
        this.e.clear();
    }

    public final void f(Intent intent, int i, t31<? super Integer, ? super Integer, ? super Intent, k34> t31Var) {
        pn1.f(intent, "intent");
        this.d = t31Var;
        startActivityForResult(intent, i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        t31<? super Integer, ? super Integer, ? super Intent, k34> t31Var = this.d;
        if (t31Var != null) {
            t31Var.invoke(Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }
}
