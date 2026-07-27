package cn.gov.zcy.gpcclient.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import defpackage.w63;

/* JADX INFO: loaded from: classes.dex */
public class ResultDispatcherFragment extends Fragment {
    private SparseArray<w63> d = new SparseArray<>();

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        w63 w63Var = this.d.get(i);
        this.d.remove(i);
        if (w63Var != null) {
            w63Var.a(i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }
}
