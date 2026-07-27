package f0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9969a;

    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z f9970a;

        a(z zVar) {
            this.f9970a = zVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
            y yVarB = this.f9970a.b(i6);
            if (yVarB == null) {
                return null;
            }
            return yVarB.v0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i6) {
            List listC = this.f9970a.c(str, i6);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add(((y) listC.get(i7)).v0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i6, int i7, Bundle bundle) {
            return this.f9970a.f(i6, i7, bundle);
        }
    }

    static class b extends a {
        b(z zVar) {
            super(zVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i6) {
            y yVarD = this.f9970a.d(i6);
            if (yVarD == null) {
                return null;
            }
            return yVarD.v0();
        }
    }

    static class c extends b {
        c(z zVar) {
            super(zVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i6, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f9970a.a(i6, y.w0(accessibilityNodeInfo), str, bundle);
        }
    }

    public z() {
        this.f9969a = Build.VERSION.SDK_INT >= 26 ? new c(this) : new b(this);
    }

    public void a(int i6, y yVar, String str, Bundle bundle) {
    }

    public y b(int i6) {
        return null;
    }

    public List c(String str, int i6) {
        return null;
    }

    public y d(int i6) {
        return null;
    }

    public Object e() {
        return this.f9969a;
    }

    public boolean f(int i6, int i7, Bundle bundle) {
        return false;
    }

    public z(Object obj) {
        this.f9969a = obj;
    }
}
