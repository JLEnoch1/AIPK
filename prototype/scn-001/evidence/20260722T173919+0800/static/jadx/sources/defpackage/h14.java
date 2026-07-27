package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.baidu.mapapi.http.HttpClient;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class h14 {
    public static void a(Spannable spannable, int i, int i2, i14 i14Var, @Nullable f14 f14Var, Map<String, i14> map, int i3) {
        f14 f14VarE;
        i14 i14VarF;
        int i4;
        if (i14Var.l() != -1) {
            spannable.setSpan(new StyleSpan(i14Var.l()), i, i2, 33);
        }
        if (i14Var.s()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (i14Var.t()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (i14Var.q()) {
            on3.a(spannable, new ForegroundColorSpan(i14Var.c()), i, i2, 33);
        }
        if (i14Var.p()) {
            on3.a(spannable, new BackgroundColorSpan(i14Var.b()), i, i2, 33);
        }
        if (i14Var.d() != null) {
            on3.a(spannable, new TypefaceSpan(i14Var.d()), i, i2, 33);
        }
        if (i14Var.o() != null) {
            wu3 wu3Var = (wu3) mf.e(i14Var.o());
            int i5 = wu3Var.f27559a;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = wu3Var.f27560b;
            }
            int i6 = wu3Var.f27561c;
            if (i6 == -2) {
                i6 = 1;
            }
            on3.a(spannable, new xu3(i5, i4, i6), i, i2, 33);
        }
        int iJ = i14Var.j();
        if (iJ == 2) {
            f14 f14VarD = d(f14Var, map);
            if (f14VarD != null && (f14VarE = e(f14VarD, map)) != null) {
                if (f14VarE.g() != 1 || f14VarE.f(0).f20675b == null) {
                    yy1.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) p54.j(f14VarE.f(0).f20675b);
                    i14 i14VarF2 = f(f14VarE.f, f14VarE.l(), map);
                    int i7 = i14VarF2 != null ? i14VarF2.i() : -1;
                    if (i7 == -1 && (i14VarF = f(f14VarD.f, f14VarD.l(), map)) != null) {
                        i7 = i14VarF.i();
                    }
                    spannable.setSpan(new da3(str, i7), i, i2, 33);
                }
            }
        } else if (iJ == 3 || iJ == 4) {
            spannable.setSpan(new ph0(), i, i2, 33);
        }
        if (i14Var.n()) {
            on3.a(spannable, new zd1(), i, i2, 33);
        }
        int iF = i14Var.f();
        if (iF == 1) {
            on3.a(spannable, new AbsoluteSizeSpan((int) i14Var.e(), true), i, i2, 33);
        } else if (iF == 2) {
            on3.a(spannable, new RelativeSizeSpan(i14Var.e()), i, i2, 33);
        } else {
            if (iF != 3) {
                return;
            }
            on3.a(spannable, new RelativeSizeSpan(i14Var.e() / 100.0f), i, i2, 33);
        }
    }

    static String b(String str) {
        return str.replaceAll(HttpClient.NEWLINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    static void c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    @Nullable
    private static f14 d(@Nullable f14 f14Var, Map<String, i14> map) {
        while (f14Var != null) {
            i14 i14VarF = f(f14Var.f, f14Var.l(), map);
            if (i14VarF != null && i14VarF.j() == 1) {
                return f14Var;
            }
            f14Var = f14Var.j;
        }
        return null;
    }

    @Nullable
    private static f14 e(f14 f14Var, Map<String, i14> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(f14Var);
        while (!arrayDeque.isEmpty()) {
            f14 f14Var2 = (f14) arrayDeque.pop();
            i14 i14VarF = f(f14Var2.f, f14Var2.l(), map);
            if (i14VarF != null && i14VarF.j() == 3) {
                return f14Var2;
            }
            for (int iG = f14Var2.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(f14Var2.f(iG));
            }
        }
        return null;
    }

    @Nullable
    public static i14 f(@Nullable i14 i14Var, @Nullable String[] strArr, Map<String, i14> map) {
        int i = 0;
        if (i14Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                i14 i14Var2 = new i14();
                int length = strArr.length;
                while (i < length) {
                    i14Var2.a(map.get(strArr[i]));
                    i++;
                }
                return i14Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return i14Var.a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    i14Var.a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return i14Var;
    }
}
