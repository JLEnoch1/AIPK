package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import defpackage.h60;
import defpackage.mf;
import defpackage.ot1;
import defpackage.xz2;

/* JADX INFO: loaded from: classes3.dex */
final class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(Object obj) {
        return !(obj instanceof ot1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static void e(h60.b bVar) {
        bVar.b();
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            g((Spannable) mf.e(bVar.e()), new xz2() { // from class: com.google.android.exoplayer2.ui.i
                @Override // defpackage.xz2
                public final boolean apply(Object obj) {
                    return j.c(obj);
                }
            });
        }
        f(bVar);
    }

    public static void f(h60.b bVar) {
        bVar.q(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.e() instanceof Spanned) {
            if (!(bVar.e() instanceof Spannable)) {
                bVar.o(SpannableString.valueOf(bVar.e()));
            }
            g((Spannable) mf.e(bVar.e()), new xz2() { // from class: com.google.android.exoplayer2.ui.h
                @Override // defpackage.xz2
                public final boolean apply(Object obj) {
                    return j.d(obj);
                }
            });
        }
    }

    private static void g(Spannable spannable, xz2<Object> xz2Var) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (xz2Var.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float h(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }
}
