package com.beizi.ad.v2.d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.beizi.ad.h;
import com.beizi.ad.internal.e.e;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.lance.a.g;
import com.beizi.ad.lance.a.m;
import com.beizi.ad.lance.a.p;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.beizi.ad.v2.a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Pair<String, Integer>> f7151c;
    private View d;

    public a(Context context, String str, int i, h hVar) {
        b bVar = new b(context, str, i);
        this.f7078a = bVar;
        if (bVar instanceof b) {
            bVar.a(hVar);
        }
    }

    public void a(int i, View view, View view2, String str) {
        int iN = n();
        boolean zA = p.a(iN);
        m.c("BeiZisAd", "percent = " + iN + ",isPass = " + zA);
        if (zA) {
            this.d = g.a(i, view, view2, str);
        }
    }

    public void b(int i) {
        this.f7150b = i;
    }

    public int n() {
        int iIntValue;
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar == null || !(bVar instanceof b)) {
            return -1;
        }
        String strU = ((b) bVar).u();
        if (TextUtils.isEmpty(strU)) {
            return -1;
        }
        List<Pair<String, Integer>> list = this.f7151c;
        if (list != null) {
            iIntValue = -1;
            for (Pair<String, Integer> pair : list) {
                if (strU.contains((CharSequence) pair.first)) {
                    iIntValue = ((Integer) pair.second).intValue();
                }
            }
        } else {
            iIntValue = -1;
        }
        return iIntValue == -1 ? this.f7150b : iIntValue;
    }

    public void o() {
        View view = this.d;
        if (view != null) {
            u.a(view);
        }
    }

    public void a(List<Pair<String, Integer>> list) {
        this.f7151c = list;
    }

    public void a(View view, e eVar) {
        com.beizi.ad.v2.a.b bVar = this.f7078a;
        if (bVar == null || view == null || eVar == null || !(bVar instanceof b)) {
            return;
        }
        ((b) bVar).a(view, eVar);
    }
}
