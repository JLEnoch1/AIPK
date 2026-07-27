package com.google.android.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.google.android.exoplayer2.ui.c;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f4660a = Pattern.compile("(&#13;)?&#10;");

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f4662b;

        private b(String str, Map map) {
            this.f4661a = str;
            this.f4662b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.c$c, reason: collision with other inner class name */
    static final class C0043c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator f4663e = new Comparator() { // from class: com.google.android.exoplayer2.ui.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.C0043c.e((c.C0043c) obj, (c.C0043c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator f4664f = new Comparator() { // from class: com.google.android.exoplayer2.ui.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.C0043c.f((c.C0043c) obj, (c.C0043c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4668d;

        private C0043c(int i6, int i7, String str, String str2) {
            this.f4665a = i6;
            this.f4666b = i7;
            this.f4667c = str;
            this.f4668d = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(C0043c c0043c, C0043c c0043c2) {
            int iCompare = Integer.compare(c0043c2.f4666b, c0043c.f4666b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = c0043c.f4667c.compareTo(c0043c2.f4667c);
            return iCompareTo != 0 ? iCompareTo : c0043c.f4668d.compareTo(c0043c2.f4668d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int f(C0043c c0043c, C0043c c0043c2) {
            int iCompare = Integer.compare(c0043c2.f4665a, c0043c.f4665a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = c0043c2.f4667c.compareTo(c0043c.f4667c);
            return iCompareTo != 0 ? iCompareTo : c0043c2.f4668d.compareTo(c0043c.f4668d);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4669a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f4670b = new ArrayList();
    }

    public static b a(CharSequence charSequence, float f6) {
        if (charSequence == null) {
            return new b(HttpUrl.FRAGMENT_ENCODE_SET, a0.of());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(b(charSequence), a0.of());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i6 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            StringBuilder sb = new StringBuilder(14);
            sb.append("bg_");
            sb.append(iIntValue);
            map.put(com.google.android.exoplayer2.ui.b.a(sb.toString()), s0.D("background-color:%s;", com.google.android.exoplayer2.ui.b.b(iIntValue)));
        }
        SparseArray sparseArrayC = c(spanned, f6);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i7 = 0;
        while (i6 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i6);
            sb2.append(b(spanned.subSequence(i7, iKeyAt)));
            d dVar = (d) sparseArrayC.get(iKeyAt);
            Collections.sort(dVar.f4670b, C0043c.f4664f);
            Iterator it2 = dVar.f4670b.iterator();
            while (it2.hasNext()) {
                sb2.append(((C0043c) it2.next()).f4668d);
            }
            Collections.sort(dVar.f4669a, C0043c.f4663e);
            Iterator it3 = dVar.f4669a.iterator();
            while (it3.hasNext()) {
                sb2.append(((C0043c) it3.next()).f4667c);
            }
            i6++;
            i7 = iKeyAt;
        }
        sb2.append(b(spanned.subSequence(i7, spanned.length())));
        return new b(sb2.toString(), map);
    }

    private static String b(CharSequence charSequence) {
        return f4660a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray c(Spanned spanned, float f6) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, f6);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                com.google.android.exoplayer2.util.a.e(strD);
                C0043c c0043c = new C0043c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f4669a.add(c0043c);
                f(sparseArray, spanEnd).f4670b.add(c0043c);
            }
        }
        return sparseArray;
    }

    private static String d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof i2.a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof i2.b) {
                String strB = b(((i2.b) obj).f11235a);
                StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 16);
                sb.append("<rt>");
                sb.append(strB);
                sb.append("</rt></ruby>");
                return sb.toString();
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    private static String e(Object obj, float f6) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return s0.D("<span style='color:%s;'>", com.google.android.exoplayer2.ui.b.b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return s0.D("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof i2.a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            boolean dip = absoluteSizeSpan.getDip();
            float size = absoluteSizeSpan.getSize();
            if (!dip) {
                size /= f6;
            }
            return s0.D("<span style='font-size:%.2fpx;'>", Float.valueOf(size));
        }
        if (obj instanceof RelativeSizeSpan) {
            return s0.D("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return s0.D("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof i2.b)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            return null;
        }
        int i6 = ((i2.b) obj).f11236b;
        if (i6 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i6 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i6 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d f(SparseArray sparseArray, int i6) {
        d dVar = (d) sparseArray.get(i6);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i6, dVar2);
        return dVar2;
    }
}
