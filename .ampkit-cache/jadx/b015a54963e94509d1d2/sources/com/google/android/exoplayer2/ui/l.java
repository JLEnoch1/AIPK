package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.ui.d;
import com.umeng.analytics.pro.cj;
import defpackage.h60;
import defpackage.iw;
import defpackage.mf;
import defpackage.p54;
import defpackage.wu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class l extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.ui.a f10118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f10119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h60> f10120c;
    private wu d;
    private float e;
    private int f;
    private float g;

    class a extends WebView {
        a(l lVar, Context context, AttributeSet attributeSet) {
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
        static final /* synthetic */ int[] f10121a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f10121a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10121a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10121a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(Context context) {
        this(context, null);
    }

    private static int a(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String b(@Nullable Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i = b.f10121a[alignment.ordinal()];
        return i != 1 ? i != 2 ? "center" : cj.s : cj.r;
    }

    private static String c(wu wuVar) {
        int i = wuVar.d;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unset" : p54.C("-0.05em -0.05em 0.15em %s", c.b(wuVar.e)) : p54.C("0.06em 0.08em 0.15em %s", c.b(wuVar.e)) : p54.C("0.1em 0.12em 0.15em %s", c.b(wuVar.e)) : p54.C("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", c.b(wuVar.e));
    }

    private String d(int i, float f) {
        float fH = j.h(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fH == -3.4028235E38f ? "unset" : p54.C("%.2fpx", Float.valueOf(fH / getContext().getResources().getDisplayMetrics().density));
    }

    private static String e(int i) {
        return i != 1 ? i != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String g(h60 h60Var) {
        float f = h60Var.q;
        if (f == 0.0f) {
            return "";
        }
        int i = h60Var.p;
        return p54.C("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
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
    /* JADX WARN: Removed duplicated region for block: B:62:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h() {
        String strC;
        int iA;
        boolean z;
        float f;
        String strC2;
        int i;
        int i2;
        int i3;
        String str;
        String str2;
        int i4;
        Iterator it;
        Layout.Alignment alignment;
        l lVar = this;
        StringBuilder sb = new StringBuilder();
        char c2 = 0;
        int i5 = 1;
        float f2 = 1.2f;
        sb.append(p54.C("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", c.b(lVar.d.f27553a), lVar.d(lVar.f, lVar.e), Float.valueOf(1.2f), c(lVar.d)));
        HashMap map = new HashMap();
        map.put(c.a("default_bg"), p54.C("background-color:%s;", c.b(lVar.d.f27554b)));
        int i6 = 0;
        while (i6 < lVar.f10120c.size()) {
            h60 h60Var = lVar.f10120c.get(i6);
            float f3 = h60Var.h;
            float f4 = f3 != -3.4028235E38f ? f3 * 100.0f : 50.0f;
            int iA2 = a(h60Var.i);
            float f5 = h60Var.e;
            if (f5 == -3.4028235E38f) {
                Object[] objArr = new Object[i5];
                objArr[c2] = Float.valueOf((1.0f - lVar.g) * 100.0f);
                strC = p54.C("%.2f%%", objArr);
                iA = -100;
            } else if (h60Var.f != i5) {
                Object[] objArr2 = new Object[i5];
                objArr2[c2] = Float.valueOf(f5 * 100.0f);
                strC = p54.C("%.2f%%", objArr2);
                iA = h60Var.p == i5 ? -a(h60Var.g) : a(h60Var.g);
            } else if (f5 >= 0.0f) {
                Object[] objArr3 = new Object[i5];
                objArr3[c2] = Float.valueOf(f5 * f2);
                strC = p54.C("%.2fem", objArr3);
                iA = 0;
            } else {
                Object[] objArr4 = new Object[i5];
                objArr4[c2] = Float.valueOf(((-f5) - 1.0f) * f2);
                strC = p54.C("%.2fem", objArr4);
                iA = 0;
                z = true;
                f = h60Var.j;
                if (f == -3.4028235E38f) {
                    Object[] objArr5 = new Object[i5];
                    objArr5[0] = Float.valueOf(f * 100.0f);
                    strC2 = p54.C("%.2f%%", objArr5);
                } else {
                    strC2 = "fit-content";
                }
                String strB = b(h60Var.f21751b);
                String strE = e(h60Var.p);
                String strD = lVar.d(h60Var.n, h60Var.o);
                String strB2 = c.b(!h60Var.l ? h60Var.m : lVar.d.f27555c);
                i = iA;
                i2 = h60Var.p;
                String str3 = ScrollClickView.DIR_RIGHT;
                String str4 = ScrollClickView.DIR_LEFT;
                if (i2 != 1) {
                    if (z) {
                    }
                    str4 = "top";
                    i3 = 2;
                    str = str3;
                } else if (i2 != 2) {
                    str = z ? "bottom" : "top";
                    i3 = 2;
                } else {
                    if (!z) {
                        str3 = ScrollClickView.DIR_LEFT;
                    }
                    str4 = "top";
                    i3 = 2;
                    str = str3;
                }
                if (i2 != i3 || i2 == 1) {
                    str2 = MediaFormat.KEY_HEIGHT;
                    i4 = i;
                    i = iA2;
                } else {
                    str2 = MediaFormat.KEY_WIDTH;
                    i4 = iA2;
                }
                d.b bVarA = d.a(h60Var.f21750a, getContext().getResources().getDisplayMetrics().density);
                it = map.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str5 = (String) it.next();
                    d.b bVar = bVarA;
                    String str6 = (String) map.put(str5, (String) map.get(str5));
                    mf.g(str6 == null || str6.equals(map.get(str5)));
                    it = it2;
                    bVarA = bVar;
                }
                d.b bVar2 = bVarA;
                sb.append(p54.C("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i6), str4, Float.valueOf(f4), str, strC, str2, strC2, strB, strE, strD, strB2, Integer.valueOf(i4), Integer.valueOf(i), g(h60Var)));
                sb.append(p54.C("<span class='%s'>", "default_bg"));
                alignment = h60Var.f21752c;
                if (alignment == null) {
                    sb.append(p54.C("<span style='display:inline-block; text-align:%s;'>", b(alignment)));
                    sb.append(bVar2.f10108a);
                    sb.append("</span>");
                } else {
                    sb.append(bVar2.f10108a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i6++;
                f2 = 1.2f;
                c2 = 0;
                lVar = this;
                i5 = 1;
            }
            z = false;
            f = h60Var.j;
            if (f == -3.4028235E38f) {
            }
            String strB3 = b(h60Var.f21751b);
            String strE2 = e(h60Var.p);
            String strD2 = lVar.d(h60Var.n, h60Var.o);
            String strB22 = c.b(!h60Var.l ? h60Var.m : lVar.d.f27555c);
            i = iA;
            i2 = h60Var.p;
            String str32 = ScrollClickView.DIR_RIGHT;
            String str42 = ScrollClickView.DIR_LEFT;
            if (i2 != 1) {
            }
            if (i2 != i3) {
                str2 = MediaFormat.KEY_HEIGHT;
                i4 = i;
                i = iA2;
            }
            d.b bVarA2 = d.a(h60Var.f21750a, getContext().getResources().getDisplayMetrics().density);
            it = map.keySet().iterator();
            while (it.hasNext()) {
            }
            d.b bVar22 = bVarA2;
            sb.append(p54.C("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i6), str42, Float.valueOf(f4), str, strC, str2, strC2, strB3, strE2, strD2, strB22, Integer.valueOf(i4), Integer.valueOf(i), g(h60Var)));
            sb.append(p54.C("<span class='%s'>", "default_bg"));
            alignment = h60Var.f21752c;
            if (alignment == null) {
            }
            sb.append("</span>");
            sb.append("</div>");
            i6++;
            f2 = 1.2f;
            c2 = 0;
            lVar = this;
            i5 = 1;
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
        this.f10119b.loadData(Base64.encodeToString(sb.toString().getBytes(iw.f22876c), 1), "text/html", "base64");
    }

    public void f() {
        this.f10119b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f10120c.isEmpty()) {
            return;
        }
        h();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void update(List<h60> list, wu wuVar, float f, int i, float f2) {
        this.d = wuVar;
        this.e = f;
        this.f = i;
        this.g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            h60 h60Var = list.get(i2);
            if (h60Var.d != null) {
                arrayList.add(h60Var);
            } else {
                arrayList2.add(h60Var);
            }
        }
        if (!this.f10120c.isEmpty() || !arrayList2.isEmpty()) {
            this.f10120c = arrayList2;
            h();
        }
        this.f10118a.update(arrayList, wuVar, f, i, f2);
        invalidate();
    }

    public l(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10120c = Collections.emptyList();
        this.d = wu.g;
        this.e = 0.0533f;
        this.f = 0;
        this.g = 0.08f;
        com.google.android.exoplayer2.ui.a aVar = new com.google.android.exoplayer2.ui.a(context, attributeSet);
        this.f10118a = aVar;
        a aVar2 = new a(this, context, attributeSet);
        this.f10119b = aVar2;
        aVar2.setBackgroundColor(0);
        addView(aVar);
        addView(aVar2);
    }
}
