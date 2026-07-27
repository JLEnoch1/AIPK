package f0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import f0.b0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f9937d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f9938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9939b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9940c = -1;

    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f9941e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f9942f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f9943g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f9944h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f9945i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f9946j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f9947k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f9948l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f9949m = new a(256, (CharSequence) null, b0.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f9950n = new a(512, (CharSequence) null, b0.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f9951o = new a(Segment.SHARE_MINIMUM, (CharSequence) null, b0.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f9952p = new a(2048, (CharSequence) null, b0.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f9953q = new a(_BufferKt.SEGMENTING_THRESHOLD, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f9954r = new a(Segment.SIZE, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f9955s = new a(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f9956t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f9957u = new a(DnsOverHttps.MAX_RESPONSE_SIZE, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f9958v = new a(131072, (CharSequence) null, b0.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f9959w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f9960x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f9961y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f9962z = new a(2097152, (CharSequence) null, b0.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f9963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class f9965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final b0 f9966d;

        static {
            int i6 = Build.VERSION.SDK_INT;
            A = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
            B = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, b0.e.class);
            C = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
            D = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
            E = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
            F = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
            G = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            H = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            I = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            J = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            K = new a(i6 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
            L = new a(i6 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, b0.f.class);
            M = new a(i6 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, b0.d.class);
            N = new a(i6 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            O = new a(i6 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            P = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            Q = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public a a(CharSequence charSequence, b0 b0Var) {
            return new a(null, this.f9964b, charSequence, b0Var, this.f9965c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f9963a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f9963a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f9966d == null) {
                return false;
            }
            Class cls = this.f9965c;
            if (cls != null) {
                try {
                    android.support.v4.media.a.a(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    throw null;
                } catch (Exception e6) {
                    Class cls2 = this.f9965c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e6);
                }
            }
            return this.f9966d.a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f9963a;
            Object obj3 = ((a) obj).f9963a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f9963a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i6, CharSequence charSequence, b0 b0Var) {
            this(null, i6, charSequence, b0Var, null);
        }

        private a(int i6, CharSequence charSequence, Class cls) {
            this(null, i6, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i6, CharSequence charSequence, b0 b0Var, Class cls) {
            this.f9964b = i6;
            this.f9966d = b0Var;
            this.f9963a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence) : obj;
            this.f9965c = cls;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f9967a;

        b(Object obj) {
            this.f9967a = obj;
        }

        public static b a(int i6, int i7, boolean z5, int i8) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z5, i8));
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f9968a;

        c(Object obj) {
            this.f9968a = obj;
        }

        public static c a(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z5, z6));
        }
    }

    private y(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f9938a = accessibilityNodeInfo;
    }

    public static y K() {
        return w0(AccessibilityNodeInfo.obtain());
    }

    public static y L(View view) {
        return w0(AccessibilityNodeInfo.obtain(view));
    }

    public static y M(y yVar) {
        return w0(AccessibilityNodeInfo.obtain(yVar.f9938a));
    }

    private void P(View view) {
        SparseArray sparseArrayU = u(view);
        if (sparseArrayU != null) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < sparseArrayU.size(); i6++) {
                if (((WeakReference) sparseArrayU.valueAt(i6)).get() == null) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                sparseArrayU.remove(((Integer) arrayList.get(i7)).intValue());
            }
        }
    }

    private void R(int i6, boolean z5) {
        Bundle bundleR = r();
        if (bundleR != null) {
            int i7 = bundleR.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z5) {
                i6 = 0;
            }
            bundleR.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
        }
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i6) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i6));
    }

    private void f() {
        this.f9938a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f9938a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f9938a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f9938a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List g(String str) {
        ArrayList<Integer> integerArrayList = this.f9938a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f9938a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String i(int i6) {
        if (i6 == 1) {
            return "ACTION_FOCUS";
        }
        if (i6 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i6) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case WebSocketProtocol.B0_FLAG_RSV1 /* 64 */:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case Segment.SHARE_MINIMUM /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case _BufferKt.SEGMENTING_THRESHOLD /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case Segment.SIZE /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case DnsOverHttps.MAX_RESPONSE_SIZE /* 65536 */:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionImeEnter:
                return "ACTION_IME_ENTER";
            default:
                switch (i6) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i6) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    private boolean k(int i6) {
        Bundle bundleR = r();
        return bundleR != null && (bundleR.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6;
    }

    public static ClickableSpan[] p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray s(View view) {
        SparseArray sparseArrayU = u(view);
        if (sparseArrayU != null) {
            return sparseArrayU;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(s.b.I, sparseArray);
        return sparseArray;
    }

    private SparseArray u(View view) {
        return (SparseArray) view.getTag(s.b.I);
    }

    public static y w0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new y(accessibilityNodeInfo);
    }

    private boolean x() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int y(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i6)).get())) {
                    return sparseArray.keyAt(i6);
                }
            }
        }
        int i7 = f9937d;
        f9937d = i7 + 1;
        return i7;
    }

    public boolean A() {
        return this.f9938a.isChecked();
    }

    public boolean B() {
        return this.f9938a.isClickable();
    }

    public boolean C() {
        return this.f9938a.isEnabled();
    }

    public boolean D() {
        return this.f9938a.isFocusable();
    }

    public boolean E() {
        return this.f9938a.isFocused();
    }

    public boolean F() {
        return this.f9938a.isLongClickable();
    }

    public boolean G() {
        return this.f9938a.isPassword();
    }

    public boolean H() {
        return this.f9938a.isScrollable();
    }

    public boolean I() {
        return this.f9938a.isSelected();
    }

    public boolean J() {
        return Build.VERSION.SDK_INT >= 26 ? this.f9938a.isShowingHintText() : k(4);
    }

    public boolean N(int i6, Bundle bundle) {
        return this.f9938a.performAction(i6, bundle);
    }

    public void O() {
        this.f9938a.recycle();
    }

    public void Q(boolean z5) {
        this.f9938a.setAccessibilityFocused(z5);
    }

    public void S(Rect rect) {
        this.f9938a.setBoundsInParent(rect);
    }

    public void T(Rect rect) {
        this.f9938a.setBoundsInScreen(rect);
    }

    public void U(boolean z5) {
        this.f9938a.setCheckable(z5);
    }

    public void V(boolean z5) {
        this.f9938a.setChecked(z5);
    }

    public void W(CharSequence charSequence) {
        this.f9938a.setClassName(charSequence);
    }

    public void X(boolean z5) {
        this.f9938a.setClickable(z5);
    }

    public void Y(Object obj) {
        this.f9938a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f9967a);
    }

    public void Z(Object obj) {
        this.f9938a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f9968a);
    }

    public void a(int i6) {
        this.f9938a.addAction(i6);
    }

    public void a0(CharSequence charSequence) {
        this.f9938a.setContentDescription(charSequence);
    }

    public void b(a aVar) {
        this.f9938a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f9963a);
    }

    public void b0(boolean z5) {
        this.f9938a.setDismissable(z5);
    }

    public void c(View view, int i6) {
        this.f9938a.addChild(view, i6);
    }

    public void c0(boolean z5) {
        this.f9938a.setEnabled(z5);
    }

    public void d0(CharSequence charSequence) {
        this.f9938a.setError(charSequence);
    }

    public void e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            f();
            P(view);
            ClickableSpan[] clickableSpanArrP = p(charSequence);
            if (clickableSpanArrP == null || clickableSpanArrP.length <= 0) {
                return;
            }
            r().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", s.b.f13294a);
            SparseArray sparseArrayS = s(view);
            for (int i6 = 0; i6 < clickableSpanArrP.length; i6++) {
                int iY = y(clickableSpanArrP[i6], sparseArrayS);
                sparseArrayS.put(iY, new WeakReference(clickableSpanArrP[i6]));
                d(clickableSpanArrP[i6], (Spanned) charSequence, iY);
            }
        }
    }

    public void e0(boolean z5) {
        this.f9938a.setFocusable(z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f9938a;
        if (accessibilityNodeInfo == null) {
            if (yVar.f9938a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(yVar.f9938a)) {
            return false;
        }
        return this.f9940c == yVar.f9940c && this.f9939b == yVar.f9939b;
    }

    public void f0(boolean z5) {
        this.f9938a.setFocused(z5);
    }

    public void g0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9938a.setHeading(z5);
        } else {
            R(2, z5);
        }
    }

    public List h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f9938a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new a(actionList.get(i6)));
        }
        return arrayList;
    }

    public void h0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9938a.setHintText(charSequence);
        } else {
            this.f9938a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f9938a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(int i6) {
        this.f9938a.setMaxTextLength(i6);
    }

    public int j() {
        return this.f9938a.getActions();
    }

    public void j0(CharSequence charSequence) {
        this.f9938a.setPackageName(charSequence);
    }

    public void k0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9938a.setPaneTitle(charSequence);
        } else {
            this.f9938a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void l(Rect rect) {
        this.f9938a.getBoundsInParent(rect);
    }

    public void l0(View view) {
        this.f9939b = -1;
        this.f9938a.setParent(view);
    }

    public void m(Rect rect) {
        this.f9938a.getBoundsInScreen(rect);
    }

    public void m0(View view, int i6) {
        this.f9939b = i6;
        this.f9938a.setParent(view, i6);
    }

    public int n() {
        return this.f9938a.getChildCount();
    }

    public void n0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9938a.setScreenReaderFocusable(z5);
        } else {
            R(1, z5);
        }
    }

    public CharSequence o() {
        return this.f9938a.getClassName();
    }

    public void o0(boolean z5) {
        this.f9938a.setScrollable(z5);
    }

    public void p0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9938a.setShowingHintText(z5);
        } else {
            R(4, z5);
        }
    }

    public CharSequence q() {
        return this.f9938a.getContentDescription();
    }

    public void q0(View view, int i6) {
        this.f9940c = i6;
        this.f9938a.setSource(view, i6);
    }

    public Bundle r() {
        return this.f9938a.getExtras();
    }

    public void r0(CharSequence charSequence) {
        if (a0.a.a()) {
            this.f9938a.setStateDescription(charSequence);
        } else {
            this.f9938a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void s0(CharSequence charSequence) {
        this.f9938a.setText(charSequence);
    }

    public CharSequence t() {
        return this.f9938a.getPackageName();
    }

    public void t0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f9938a.setTraversalAfter(view);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        l(rect);
        sb.append("; boundsInParent: " + rect);
        m(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(t());
        sb.append("; className: ");
        sb.append(o());
        sb.append("; text: ");
        sb.append(v());
        sb.append("; contentDescription: ");
        sb.append(q());
        sb.append("; viewId: ");
        sb.append(w());
        sb.append("; checkable: ");
        sb.append(z());
        sb.append("; checked: ");
        sb.append(A());
        sb.append("; focusable: ");
        sb.append(D());
        sb.append("; focused: ");
        sb.append(E());
        sb.append("; selected: ");
        sb.append(I());
        sb.append("; clickable: ");
        sb.append(B());
        sb.append("; longClickable: ");
        sb.append(F());
        sb.append("; enabled: ");
        sb.append(C());
        sb.append("; password: ");
        sb.append(G());
        sb.append("; scrollable: " + H());
        sb.append("; [");
        List listH = h();
        for (int i6 = 0; i6 < listH.size(); i6++) {
            a aVar = (a) listH.get(i6);
            String strI = i(aVar.b());
            if (strI.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strI = aVar.c().toString();
            }
            sb.append(strI);
            if (i6 != listH.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void u0(boolean z5) {
        this.f9938a.setVisibleToUser(z5);
    }

    public CharSequence v() {
        if (!x()) {
            return this.f9938a.getText();
        }
        List listG = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listG2 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listG3 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listG4 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f9938a.getText(), 0, this.f9938a.getText().length()));
        for (int i6 = 0; i6 < listG.size(); i6++) {
            spannableString.setSpan(new f0.a(((Integer) listG4.get(i6)).intValue(), this, r().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listG.get(i6)).intValue(), ((Integer) listG2.get(i6)).intValue(), ((Integer) listG3.get(i6)).intValue());
        }
        return spannableString;
    }

    public AccessibilityNodeInfo v0() {
        return this.f9938a;
    }

    public String w() {
        return this.f9938a.getViewIdResourceName();
    }

    public boolean z() {
        return this.f9938a.isCheckable();
    }
}
