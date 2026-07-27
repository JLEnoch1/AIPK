package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.ui.c;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class h extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.ui.a f4697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WebView f4698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f4699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e2.a f4700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f4701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f4703h;

    class a extends WebView {
        a(h hVar, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4704a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f4704a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4704a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4704a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public h(Context context) {
        this(context, null);
    }

    private static int b(int i6) {
        if (i6 != 1) {
            return i6 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i6 = b.f4704a[alignment.ordinal()];
        return i6 != 1 ? i6 != 2 ? "center" : "end" : "start";
    }

    private static String d(e2.a aVar) {
        int i6 = aVar.f9637d;
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? "unset" : s0.D("-0.05em -0.05em 0.15em %s", com.google.android.exoplayer2.ui.b.b(aVar.f9638e)) : s0.D("0.06em 0.08em 0.15em %s", com.google.android.exoplayer2.ui.b.b(aVar.f9638e)) : s0.D("0.1em 0.12em 0.15em %s", com.google.android.exoplayer2.ui.b.b(aVar.f9638e)) : s0.D("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", com.google.android.exoplayer2.ui.b.b(aVar.f9638e));
    }

    private String e(int i6, float f6) {
        float fA = g.a(i6, f6, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fA == -3.4028235E38f ? "unset" : s0.D("%.2fpx", Float.valueOf(fA / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i6) {
        return i6 != 1 ? i6 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h() {
        String strD;
        int iB;
        boolean z5;
        float f6;
        String strD2;
        int i6;
        int i7;
        int i8;
        String str;
        String str2;
        int i9;
        Iterator it;
        h hVar = this;
        StringBuilder sb = new StringBuilder();
        char c6 = 0;
        int i10 = 1;
        float f7 = 1.2f;
        sb.append(s0.D("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2fem;text-shadow:%s;'>", com.google.android.exoplayer2.ui.b.b(hVar.f4700e.f9634a), hVar.e(hVar.f4702g, hVar.f4701f), Float.valueOf(1.2f), d(hVar.f4700e)));
        HashMap map = new HashMap();
        map.put(com.google.android.exoplayer2.ui.b.a("default_bg"), s0.D("background-color:%s;", com.google.android.exoplayer2.ui.b.b(hVar.f4700e.f9635b)));
        int i11 = 0;
        while (i11 < hVar.f4699d.size()) {
            e2.b bVar = (e2.b) hVar.f4699d.get(i11);
            float f8 = bVar.f9647g;
            float f9 = f8 != -3.4028235E38f ? f8 * 100.0f : 50.0f;
            int iB2 = b(bVar.f9648h);
            float f10 = bVar.f9644d;
            if (f10 == -3.4028235E38f) {
                Object[] objArr = new Object[i10];
                objArr[c6] = Float.valueOf((1.0f - hVar.f4703h) * 100.0f);
                strD = s0.D("%.2f%%", objArr);
                iB = -100;
            } else if (bVar.f9645e != i10) {
                Object[] objArr2 = new Object[i10];
                objArr2[c6] = Float.valueOf(f10 * 100.0f);
                strD = s0.D("%.2f%%", objArr2);
                iB = bVar.f9655o == i10 ? -b(bVar.f9646f) : b(bVar.f9646f);
            } else if (f10 >= 0.0f) {
                Object[] objArr3 = new Object[i10];
                objArr3[c6] = Float.valueOf(f10 * f7);
                strD = s0.D("%.2fem", objArr3);
                iB = 0;
            } else {
                Object[] objArr4 = new Object[i10];
                objArr4[c6] = Float.valueOf(((-f10) - 1.0f) * f7);
                strD = s0.D("%.2fem", objArr4);
                iB = 0;
                z5 = true;
                f6 = bVar.f9649i;
                if (f6 == -3.4028235E38f) {
                    Object[] objArr5 = new Object[i10];
                    objArr5[0] = Float.valueOf(f6 * 100.0f);
                    strD2 = s0.D("%.2f%%", objArr5);
                } else {
                    strD2 = "fit-content";
                }
                String strC = c(bVar.f9642b);
                String strF = f(bVar.f9655o);
                String strE = hVar.e(bVar.f9653m, bVar.f9654n);
                String strB = com.google.android.exoplayer2.ui.b.b(!bVar.f9651k ? bVar.f9652l : hVar.f4700e.f9636c);
                i6 = iB;
                i7 = bVar.f9655o;
                String str3 = "right";
                String str4 = "left";
                if (i7 != 1) {
                    if (z5) {
                    }
                    str4 = "top";
                    i8 = 2;
                    str = str3;
                } else if (i7 != 2) {
                    str = z5 ? "bottom" : "top";
                    i8 = 2;
                } else {
                    if (!z5) {
                        str3 = "left";
                    }
                    str4 = "top";
                    i8 = 2;
                    str = str3;
                }
                if (i7 != i8 || i7 == 1) {
                    str2 = "height";
                    i9 = i6;
                    i6 = iB2;
                } else {
                    str2 = "width";
                    i9 = iB2;
                }
                c.b bVarA = c.a(bVar.f9641a, getContext().getResources().getDisplayMetrics().density);
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str5 = (String) it.next();
                    String str6 = (String) map.put(str5, (String) map.get(str5));
                    com.google.android.exoplayer2.util.a.g(str6 == null || str6.equals(map.get(str5)));
                    it = it2;
                }
                sb.append(s0.D("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str4, Float.valueOf(f9), str, strD, str2, strD2, strC, strF, strE, strB, Integer.valueOf(i9), Integer.valueOf(i6)));
                sb.append(s0.D("<span class='%s'>", "default_bg"));
                sb.append(bVarA.f4661a);
                sb.append("</span>");
                sb.append("</div>");
                i11++;
                f7 = 1.2f;
                c6 = 0;
                hVar = this;
                i10 = 1;
            }
            z5 = false;
            f6 = bVar.f9649i;
            if (f6 == -3.4028235E38f) {
            }
            String strC2 = c(bVar.f9642b);
            String strF2 = f(bVar.f9655o);
            String strE2 = hVar.e(bVar.f9653m, bVar.f9654n);
            String strB2 = com.google.android.exoplayer2.ui.b.b(!bVar.f9651k ? bVar.f9652l : hVar.f4700e.f9636c);
            i6 = iB;
            i7 = bVar.f9655o;
            String str32 = "right";
            String str42 = "left";
            if (i7 != 1) {
            }
            if (i7 != i8) {
                str2 = "height";
                i9 = i6;
                i6 = iB2;
            }
            c.b bVarA2 = c.a(bVar.f9641a, getContext().getResources().getDisplayMetrics().density);
            it = map.keySet().iterator();
            while (it.hasNext()) {
            }
            sb.append(s0.D("<div style='position:absolute;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%);'>", str42, Float.valueOf(f9), str, strD, str2, strD2, strC2, strF2, strE2, strB2, Integer.valueOf(i9), Integer.valueOf(i6)));
            sb.append(s0.D("<span class='%s'>", "default_bg"));
            sb.append(bVarA2.f4661a);
            sb.append("</span>");
            sb.append("</div>");
            i11++;
            f7 = 1.2f;
            c6 = 0;
            hVar = this;
            i10 = 1;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str7 : map.keySet()) {
            sb2.append(str7);
            sb2.append("{");
            sb2.append((String) map.get(str7));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, sb2.toString());
        this.f4698c.loadData(Base64.encodeToString(sb.toString().getBytes(com.google.common.base.b.f5713c), 1), "text/html", "base64");
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void a(List list, e2.a aVar, float f6, int i6, float f7) {
        this.f4700e = aVar;
        this.f4701f = f6;
        this.f4702g = i6;
        this.f4703h = f7;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            e2.b bVar = (e2.b) list.get(i7);
            if (bVar.f9643c != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.f4699d.isEmpty() || !arrayList2.isEmpty()) {
            this.f4699d = arrayList2;
            h();
        }
        this.f4697b.a(arrayList, aVar, f6, i6, f7);
        invalidate();
    }

    public void g() {
        this.f4698c.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (!z5 || this.f4699d.isEmpty()) {
            return;
        }
        h();
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4699d = Collections.emptyList();
        this.f4700e = e2.a.f9633g;
        this.f4701f = 0.0533f;
        this.f4702g = 0;
        this.f4703h = 0.08f;
        com.google.android.exoplayer2.ui.a aVar = new com.google.android.exoplayer2.ui.a(context, attributeSet);
        this.f4697b = aVar;
        a aVar2 = new a(this, context, attributeSet);
        this.f4698c = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
