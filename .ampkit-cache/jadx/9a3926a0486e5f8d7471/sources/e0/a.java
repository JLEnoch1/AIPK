package e0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import f0.y;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f9527c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f9528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f9529b;

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    static final class C0155a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f9530a;

        C0155a(a aVar) {
            this.f9530a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f9530a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            f0.z zVarB = this.f9530a.b(view);
            if (zVarB != null) {
                return (AccessibilityNodeProvider) zVarB.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f9530a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            f0.y yVarW0 = f0.y.w0(accessibilityNodeInfo);
            yVarW0.n0(b0.U(view));
            yVarW0.g0(b0.P(view));
            yVarW0.k0(b0.p(view));
            yVarW0.r0(b0.I(view));
            this.f9530a.g(view, yVarW0);
            yVarW0.e(accessibilityNodeInfo.getText(), view);
            List listC = a.c(view);
            for (int i6 = 0; i6 < listC.size(); i6++) {
                yVarW0.b((y.a) listC.get(i6));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f9530a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f9530a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i6, Bundle bundle) {
            return this.f9530a.j(view, i6, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i6) {
            this.f9530a.l(view, i6);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f9530a.m(view, accessibilityEvent);
        }
    }

    public a() {
        this(f9527c);
    }

    static List c(View view) {
        List list = (List) view.getTag(s.b.H);
        return list == null ? Collections.emptyList() : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrP = f0.y.p(view.createAccessibilityNodeInfo().getText());
            for (int i6 = 0; clickableSpanArrP != null && i6 < clickableSpanArrP.length; i6++) {
                if (clickableSpan.equals(clickableSpanArrP[i6])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i6, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(s.b.I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i6)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f9528a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public f0.z b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f9528a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new f0.z(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f9529b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f9528a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, f0.y yVar) {
        this.f9528a.onInitializeAccessibilityNodeInfo(view, yVar.v0());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f9528a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f9528a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i6, Bundle bundle) {
        List listC = c(view);
        boolean zPerformAccessibilityAction = false;
        int i7 = 0;
        while (true) {
            if (i7 >= listC.size()) {
                break;
            }
            y.a aVar = (y.a) listC.get(i7);
            if (aVar.b() == i6) {
                zPerformAccessibilityAction = aVar.d(view, bundle);
                break;
            }
            i7++;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f9528a.performAccessibilityAction(view, i6, bundle);
        }
        return (zPerformAccessibilityAction || i6 != s.b.f13294a) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i6) {
        this.f9528a.sendAccessibilityEvent(view, i6);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f9528a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f9528a = accessibilityDelegate;
        this.f9529b = new C0155a(this);
    }
}
