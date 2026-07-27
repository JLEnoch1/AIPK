package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import n0.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 extends l {
    private static final String[] M = {"android:visibility:visibility", "android:visibility:parent"};
    private int L = 3;

    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f12363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12364c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f12362a = viewGroup;
            this.f12363b = view;
            this.f12364c = view2;
        }

        @Override // n0.m, n0.l.f
        public void a(l lVar) {
            if (this.f12363b.getParent() == null) {
                x.a(this.f12362a).a(this.f12363b);
            } else {
                n0.this.cancel();
            }
        }

        @Override // n0.l.f
        public void b(l lVar) {
            this.f12364c.setTag(i.f12314a, null);
            x.a(this.f12362a).c(this.f12363b);
            lVar.O(this);
        }

        @Override // n0.m, n0.l.f
        public void c(l lVar) {
            x.a(this.f12362a).c(this.f12363b);
        }
    }

    private static class b extends AnimatorListenerAdapter implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f12366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f12368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12371f = false;

        b(View view, int i6, boolean z5) {
            this.f12366a = view;
            this.f12367b = i6;
            this.f12368c = (ViewGroup) view.getParent();
            this.f12369d = z5;
            g(true);
        }

        private void f() {
            if (!this.f12371f) {
                a0.h(this.f12366a, this.f12367b);
                ViewGroup viewGroup = this.f12368c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z5) {
            ViewGroup viewGroup;
            if (!this.f12369d || this.f12370e == z5 || (viewGroup = this.f12368c) == null) {
                return;
            }
            this.f12370e = z5;
            x.c(viewGroup, z5);
        }

        @Override // n0.l.f
        public void a(l lVar) {
            g(true);
        }

        @Override // n0.l.f
        public void b(l lVar) {
            f();
            lVar.O(this);
        }

        @Override // n0.l.f
        public void c(l lVar) {
            g(false);
        }

        @Override // n0.l.f
        public void d(l lVar) {
        }

        @Override // n0.l.f
        public void e(l lVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12371f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f12371f) {
                return;
            }
            a0.h(this.f12366a, this.f12367b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f12371f) {
                return;
            }
            a0.h(this.f12366a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f12372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f12373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f12376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f12377f;

        c() {
        }
    }

    private void b0(s sVar) {
        sVar.f12385a.put("android:visibility:visibility", Integer.valueOf(sVar.f12386b.getVisibility()));
        sVar.f12385a.put("android:visibility:parent", sVar.f12386b.getParent());
        int[] iArr = new int[2];
        sVar.f12386b.getLocationOnScreen(iArr);
        sVar.f12385a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r0.f12376e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r0.f12374c == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c c0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f12372a = false;
        cVar.f12373b = false;
        if (sVar == null || !sVar.f12385a.containsKey("android:visibility:visibility")) {
            cVar.f12374c = -1;
            cVar.f12376e = null;
        } else {
            cVar.f12374c = ((Integer) sVar.f12385a.get("android:visibility:visibility")).intValue();
            cVar.f12376e = (ViewGroup) sVar.f12385a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f12385a.containsKey("android:visibility:visibility")) {
            cVar.f12375d = -1;
            cVar.f12377f = null;
        } else {
            cVar.f12375d = ((Integer) sVar2.f12385a.get("android:visibility:visibility")).intValue();
            cVar.f12377f = (ViewGroup) sVar2.f12385a.get("android:visibility:parent");
        }
        if (sVar == null || sVar2 == null) {
            if (sVar != null || cVar.f12375d != 0) {
                if (sVar2 == null) {
                }
                return cVar;
            }
            cVar.f12373b = true;
        } else {
            int i6 = cVar.f12374c;
            int i7 = cVar.f12375d;
            if (i6 == i7 && cVar.f12376e == cVar.f12377f) {
                return cVar;
            }
            if (i6 != i7) {
                if (i6 != 0) {
                }
                cVar.f12373b = false;
            } else {
                if (cVar.f12377f != null) {
                }
                cVar.f12373b = false;
            }
        }
        cVar.f12372a = true;
        return cVar;
    }

    @Override // n0.l
    public String[] C() {
        return M;
    }

    @Override // n0.l
    public boolean E(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f12385a.containsKey("android:visibility:visibility") != sVar.f12385a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarC0 = c0(sVar, sVar2);
        if (cVarC0.f12372a) {
            return cVarC0.f12374c == 0 || cVarC0.f12375d == 0;
        }
        return false;
    }

    public abstract Animator d0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public Animator e0(ViewGroup viewGroup, s sVar, int i6, s sVar2, int i7) {
        if ((this.L & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f12386b.getParent();
            if (c0(s(view, false), D(view, false)).f12372a) {
                return null;
            }
        }
        return d0(viewGroup, sVar2.f12386b, sVar, sVar2);
    }

    @Override // n0.l
    public void f(s sVar) {
        b0(sVar);
    }

    public abstract Animator f0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f A[PHI: r8
      0x008f: PHI (r8v3 android.view.View) = 
      (r8v2 android.view.View)
      (r8v2 android.view.View)
      (r8v2 android.view.View)
      (r8v2 android.view.View)
      (r8v2 android.view.View)
      (r8v2 android.view.View)
      (r8v6 android.view.View)
     binds: [B:26:0x0048, B:31:0x0057, B:36:0x007c, B:38:0x007f, B:40:0x0085, B:42:0x0089, B:34:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator g0(ViewGroup viewGroup, s sVar, int i6, s sVar2, int i7) {
        View view;
        boolean z5;
        boolean z6;
        View view2;
        if ((this.L & 2) != 2 || sVar == null) {
            return null;
        }
        View view3 = sVar.f12386b;
        View viewA = sVar2 != null ? sVar2.f12386b : null;
        int i8 = i.f12314a;
        View view4 = (View) view3.getTag(i8);
        if (view4 != null) {
            view2 = null;
            z6 = true;
        } else if (viewA == null || viewA.getParent() == null) {
            if (viewA != null) {
                view = null;
                z5 = false;
            } else {
                viewA = null;
                view = null;
                z5 = true;
            }
            if (z5) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (c0(D(view5, true), s(view5, true)).f12372a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f12341y) {
                            }
                        } else {
                            viewA = r.a(viewGroup, view3, view5);
                        }
                    }
                    z6 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z6 = false;
                view4 = view3;
            } else {
                z6 = false;
                View view62 = view;
                view4 = viewA;
                view2 = view62;
            }
        } else {
            if (i7 == 4 || view3 == viewA) {
                view = viewA;
                z5 = false;
                viewA = null;
            }
            if (z5) {
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            a0.h(view2, 0);
            Animator animatorF0 = f0(viewGroup, view2, sVar, sVar2);
            if (animatorF0 != null) {
                b bVar = new b(view2, i7, true);
                animatorF0.addListener(bVar);
                n0.a.a(animatorF0, bVar);
                a(bVar);
            } else {
                a0.h(view2, visibility);
            }
            return animatorF0;
        }
        if (!z6) {
            int[] iArr = (int[]) sVar.f12385a.get("android:visibility:screenLocation");
            int i9 = iArr[0];
            int i10 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i9 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i10 - iArr2[1]) - view4.getTop());
            x.a(viewGroup).a(view4);
        }
        Animator animatorF02 = f0(viewGroup, view4, sVar, sVar2);
        if (!z6) {
            if (animatorF02 == null) {
                x.a(viewGroup).c(view4);
            } else {
                view3.setTag(i8, view4);
                a(new a(viewGroup, view4, view3));
            }
        }
        return animatorF02;
    }

    public void h0(int i6) {
        if ((i6 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.L = i6;
    }

    @Override // n0.l
    public void i(s sVar) {
        b0(sVar);
    }

    @Override // n0.l
    public Animator m(ViewGroup viewGroup, s sVar, s sVar2) {
        c cVarC0 = c0(sVar, sVar2);
        if (!cVarC0.f12372a) {
            return null;
        }
        if (cVarC0.f12376e == null && cVarC0.f12377f == null) {
            return null;
        }
        return cVarC0.f12373b ? e0(viewGroup, sVar, cVarC0.f12374c, sVar2, cVarC0.f12375d) : g0(viewGroup, sVar, cVarC0.f12374c, sVar2, cVarC0.f12375d);
    }
}
