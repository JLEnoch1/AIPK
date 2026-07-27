package com.bytedance.sdk.component.widget.recycler;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends qv {
    private static TimeInterpolator g;
    private ArrayList<RecyclerView.v> oq = new ArrayList<>();
    private ArrayList<RecyclerView.v> qv = new ArrayList<>();
    private ArrayList<xt> vl = new ArrayList<>();
    private ArrayList<j> jy = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.v>> j = new ArrayList<>();
    ArrayList<ArrayList<xt>> xt = new ArrayList<>();
    ArrayList<ArrayList<j>> cw = new ArrayList<>();
    ArrayList<RecyclerView.v> r = new ArrayList<>();
    ArrayList<RecyclerView.v> up = new ArrayList<>();
    ArrayList<RecyclerView.v> m = new ArrayList<>();
    ArrayList<RecyclerView.v> ae = new ArrayList<>();

    private static class xt {
        public int cw;
        public RecyclerView.v j;
        public int r;
        public int up;
        public int xt;

        xt(RecyclerView.v vVar, int i, int i2, int i3, int i4) {
            this.j = vVar;
            this.xt = i;
            this.cw = i2;
            this.r = i3;
            this.up = i4;
        }
    }

    private void qv(final RecyclerView.v vVar) {
        final View view = vVar.j;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.m.add(vVar);
        viewPropertyAnimatorAnimate.setDuration(ae()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.widget.recycler.cw.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                cw.this.tl(vVar);
                cw.this.m.remove(vVar);
                cw.this.cw();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    private void vl(RecyclerView.v vVar) {
        if (g == null) {
            g = new ValueAnimator().getInterpolator();
        }
        vVar.j.animate().setInterpolator(g);
        r(vVar);
    }

    void cw(final RecyclerView.v vVar) {
        final View view = vVar.j;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.r.add(vVar);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.widget.recycler.cw.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                cw.this.oq(vVar);
                cw.this.r.remove(vVar);
                cw.this.cw();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public void j() {
        boolean z = !this.oq.isEmpty();
        boolean z2 = !this.vl.isEmpty();
        boolean z3 = !this.jy.isEmpty();
        boolean z4 = !this.qv.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.v> it = this.oq.iterator();
            while (it.hasNext()) {
                qv(it.next());
            }
            this.oq.clear();
            if (z2) {
                final ArrayList<xt> arrayList = new ArrayList<>();
                arrayList.addAll(this.vl);
                this.xt.add(arrayList);
                this.vl.clear();
                Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.widget.recycler.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (xt xtVar : arrayList) {
                            cw.this.xt(xtVar.j, xtVar.xt, xtVar.cw, xtVar.r, xtVar.up);
                        }
                        arrayList.clear();
                        cw.this.xt.remove(arrayList);
                    }
                };
                if (z) {
                    com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(arrayList.get(0).j.j, runnable, ae());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<j> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.jy);
                this.cw.add(arrayList2);
                this.jy.clear();
                Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.widget.recycler.cw.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            cw.this.j((j) it2.next());
                        }
                        arrayList2.clear();
                        cw.this.cw.remove(arrayList2);
                    }
                };
                if (z) {
                    com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(arrayList2.get(0).j.j, runnable2, ae());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.v> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.qv);
                this.j.add(arrayList3);
                this.qv.clear();
                Runnable runnable3 = new Runnable() { // from class: com.bytedance.sdk.component.widget.recycler.cw.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            cw.this.cw((RecyclerView.v) it2.next());
                        }
                        arrayList3.clear();
                        cw.this.j.remove(arrayList3);
                    }
                };
                if (z || z2 || z3) {
                    com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(arrayList3.get(0).j, runnable3, (z ? ae() : 0L) + Math.max(z2 ? up() : 0L, z3 ? tl() : 0L));
                } else {
                    runnable3.run();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public void r(RecyclerView.v vVar) {
        View view = vVar.j;
        view.animate().cancel();
        int size = this.vl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.vl.get(size).j == vVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                g(vVar);
                this.vl.remove(size);
            }
        }
        j(this.jy, vVar);
        if (this.oq.remove(vVar)) {
            view.setAlpha(1.0f);
            tl(vVar);
        }
        if (this.qv.remove(vVar)) {
            view.setAlpha(1.0f);
            oq(vVar);
        }
        for (int size2 = this.cw.size() - 1; size2 >= 0; size2--) {
            ArrayList<j> arrayList = this.cw.get(size2);
            j(arrayList, vVar);
            if (arrayList.isEmpty()) {
                this.cw.remove(size2);
            }
        }
        for (int size3 = this.xt.size() - 1; size3 >= 0; size3--) {
            ArrayList<xt> arrayList2 = this.xt.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).j == vVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    g(vVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.xt.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.j.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.v> arrayList3 = this.j.get(size5);
            if (arrayList3.remove(vVar)) {
                view.setAlpha(1.0f);
                oq(vVar);
                if (arrayList3.isEmpty()) {
                    this.j.remove(size5);
                }
            }
        }
        this.m.remove(vVar);
        this.r.remove(vVar);
        this.ae.remove(vVar);
        this.up.remove(vVar);
        cw();
    }

    @Override // com.bytedance.sdk.component.widget.recycler.qv
    public boolean xt(RecyclerView.v vVar) {
        vl(vVar);
        vVar.j.setAlpha(0.0f);
        this.qv.add(vVar);
        return true;
    }

    private static class j {
        public int cw;
        public RecyclerView.v j;
        public int m;
        public int r;
        public int up;
        public RecyclerView.v xt;

        private j(RecyclerView.v vVar, RecyclerView.v vVar2) {
            this.j = vVar;
            this.xt = vVar2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.j + ", newHolder=" + this.xt + ", fromX=" + this.cw + ", fromY=" + this.r + ", toX=" + this.up + ", toY=" + this.m + '}';
        }

        j(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4) {
            this(vVar, vVar2);
            this.cw = i;
            this.r = i2;
            this.up = i3;
            this.m = i4;
        }
    }

    void xt(final RecyclerView.v vVar, int i, int i2, int i3, int i4) {
        final View view = vVar.j;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.up.add(vVar);
        viewPropertyAnimatorAnimate.setDuration(up()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.widget.recycler.cw.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                cw.this.g(vVar);
                cw.this.up.remove(vVar);
                cw.this.cw();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    void cw() {
        if (xt()) {
            return;
        }
        g();
    }

    private void xt(j jVar) {
        RecyclerView.v vVar = jVar.j;
        if (vVar != null) {
            j(jVar, vVar);
        }
        RecyclerView.v vVar2 = jVar.xt;
        if (vVar2 != null) {
            j(jVar, vVar2);
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean xt() {
        return (this.qv.isEmpty() && this.jy.isEmpty() && this.vl.isEmpty() && this.oq.isEmpty() && this.up.isEmpty() && this.m.isEmpty() && this.r.isEmpty() && this.ae.isEmpty() && this.xt.isEmpty() && this.j.isEmpty() && this.cw.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.qv
    public boolean j(RecyclerView.v vVar) {
        vl(vVar);
        this.oq.add(vVar);
        return true;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.qv
    public boolean j(RecyclerView.v vVar, int i, int i2, int i3, int i4) {
        View view = vVar.j;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) vVar.j.getTranslationY());
        vl(vVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            g(vVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.vl.add(new xt(vVar, translationX, translationY, i3, i4));
        return true;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public void r() {
        int size = this.vl.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            xt xtVar = this.vl.get(size);
            View view = xtVar.j.j;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            g(xtVar.j);
            this.vl.remove(size);
        }
        for (int size2 = this.oq.size() - 1; size2 >= 0; size2--) {
            tl(this.oq.get(size2));
            this.oq.remove(size2);
        }
        int size3 = this.qv.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.v vVar = this.qv.get(size3);
            vVar.j.setAlpha(1.0f);
            oq(vVar);
            this.qv.remove(size3);
        }
        for (int size4 = this.jy.size() - 1; size4 >= 0; size4--) {
            xt(this.jy.get(size4));
        }
        this.jy.clear();
        if (xt()) {
            for (int size5 = this.xt.size() - 1; size5 >= 0; size5--) {
                ArrayList<xt> arrayList = this.xt.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    xt xtVar2 = arrayList.get(size6);
                    View view2 = xtVar2.j.j;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    g(xtVar2.j);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.xt.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.j.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.v> arrayList2 = this.j.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.v vVar2 = arrayList2.get(size8);
                    vVar2.j.setAlpha(1.0f);
                    oq(vVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.j.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.cw.size() - 1; size9 >= 0; size9--) {
                ArrayList<j> arrayList3 = this.cw.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    xt(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.cw.remove(arrayList3);
                    }
                }
            }
            j(this.m);
            j(this.up);
            j(this.r);
            j(this.ae);
            g();
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.qv
    public boolean j(RecyclerView.v vVar, RecyclerView.v vVar2, int i, int i2, int i3, int i4) {
        if (vVar == vVar2) {
            return j(vVar, i, i2, i3, i4);
        }
        float translationX = vVar.j.getTranslationX();
        float translationY = vVar.j.getTranslationY();
        float alpha = vVar.j.getAlpha();
        vl(vVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        vVar.j.setTranslationX(translationX);
        vVar.j.setTranslationY(translationY);
        vVar.j.setAlpha(alpha);
        if (vVar2 != null) {
            vl(vVar2);
            vVar2.j.setTranslationX(-i5);
            vVar2.j.setTranslationY(-i6);
            vVar2.j.setAlpha(0.0f);
        }
        this.jy.add(new j(vVar, vVar2, i, i2, i3, i4));
        return true;
    }

    void j(final j jVar) {
        RecyclerView.v vVar = jVar.j;
        final View view = vVar == null ? null : vVar.j;
        RecyclerView.v vVar2 = jVar.xt;
        final View view2 = vVar2 != null ? vVar2.j : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(tl());
            this.ae.add(jVar.j);
            duration.translationX(jVar.up - jVar.cw);
            duration.translationY(jVar.m - jVar.r);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.widget.recycler.cw.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    cw.this.j(jVar.j, true);
                    cw.this.ae.remove(jVar.j);
                    cw.this.cw();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.ae.add(jVar.xt);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(tl()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.widget.recycler.cw.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    cw.this.j(jVar.xt, false);
                    cw.this.ae.remove(jVar.xt);
                    cw.this.cw();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            }).start();
        }
    }

    private void j(List<j> list, RecyclerView.v vVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            j jVar = list.get(size);
            if (j(jVar, vVar) && jVar.j == null && jVar.xt == null) {
                list.remove(jVar);
            }
        }
    }

    private boolean j(j jVar, RecyclerView.v vVar) {
        boolean z = false;
        if (jVar.xt == vVar) {
            jVar.xt = null;
        } else {
            if (jVar.j != vVar) {
                return false;
            }
            jVar.j = null;
            z = true;
        }
        vVar.j.setAlpha(1.0f);
        vVar.j.setTranslationX(0.0f);
        vVar.j.setTranslationY(0.0f);
        j(vVar, z);
        return true;
    }

    void j(List<RecyclerView.v> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).j.animate().cancel();
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m
    public boolean j(RecyclerView.v vVar, List<Object> list) {
        return !list.isEmpty() || super.j(vVar, list);
    }
}
