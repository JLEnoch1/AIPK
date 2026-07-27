package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
abstract class m extends Fragment {
    protected final LinkedHashSet Z = new LinkedHashSet();

    m() {
    }

    boolean m1(l lVar) {
        return this.Z.add(lVar);
    }

    void n1() {
        this.Z.clear();
    }
}
