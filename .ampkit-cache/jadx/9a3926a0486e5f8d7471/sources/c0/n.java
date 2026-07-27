package c0;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Spannable {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f3239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f3240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f3243e;

        /* JADX INFO: renamed from: c0.n$a$a, reason: collision with other inner class name */
        public static class C0032a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f3244a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f3245b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f3246c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f3247d;

            public C0032a(TextPaint textPaint) {
                this.f3244a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f3246c = 1;
                    this.f3247d = 1;
                } else {
                    this.f3247d = 0;
                    this.f3246c = 0;
                }
                this.f3245b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public a a() {
                return new a(this.f3244a, this.f3245b, this.f3246c, this.f3247d);
            }

            public C0032a b(int i6) {
                this.f3246c = i6;
                return this;
            }

            public C0032a c(int i6) {
                this.f3247d = i6;
                return this;
            }

            public C0032a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f3245b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            this.f3239a = params.getTextPaint();
            this.f3240b = params.getTextDirection();
            this.f3241c = params.getBreakStrategy();
            this.f3242d = params.getHyphenationFrequency();
            this.f3243e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        public boolean a(a aVar) {
            int i6 = Build.VERSION.SDK_INT;
            if ((i6 >= 23 && (this.f3241c != aVar.b() || this.f3242d != aVar.c())) || this.f3239a.getTextSize() != aVar.e().getTextSize() || this.f3239a.getTextScaleX() != aVar.e().getTextScaleX() || this.f3239a.getTextSkewX() != aVar.e().getTextSkewX() || this.f3239a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f3239a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f3239a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i6 >= 24) {
                if (!this.f3239a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f3239a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            return this.f3239a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f3239a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f3241c;
        }

        public int c() {
            return this.f3242d;
        }

        public TextDirectionHeuristic d() {
            return this.f3240b;
        }

        public TextPaint e() {
            return this.f3239a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f3240b == aVar.d();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? d0.d.b(Float.valueOf(this.f3239a.getTextSize()), Float.valueOf(this.f3239a.getTextScaleX()), Float.valueOf(this.f3239a.getTextSkewX()), Float.valueOf(this.f3239a.getLetterSpacing()), Integer.valueOf(this.f3239a.getFlags()), this.f3239a.getTextLocales(), this.f3239a.getTypeface(), Boolean.valueOf(this.f3239a.isElegantTextHeight()), this.f3240b, Integer.valueOf(this.f3241c), Integer.valueOf(this.f3242d)) : d0.d.b(Float.valueOf(this.f3239a.getTextSize()), Float.valueOf(this.f3239a.getTextScaleX()), Float.valueOf(this.f3239a.getTextSkewX()), Float.valueOf(this.f3239a.getLetterSpacing()), Integer.valueOf(this.f3239a.getFlags()), this.f3239a.getTextLocale(), this.f3239a.getTypeface(), Boolean.valueOf(this.f3239a.isElegantTextHeight()), this.f3240b, Integer.valueOf(this.f3241c), Integer.valueOf(this.f3242d));
        }

        public String toString() {
            StringBuilder sb;
            Object textLocale;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f3239a.getTextSize());
            sb2.append(", textScaleX=" + this.f3239a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f3239a.getTextSkewX());
            int i6 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f3239a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f3239a.isElegantTextHeight());
            if (i6 >= 24) {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3239a.getTextLocales();
            } else {
                sb = new StringBuilder();
                sb.append(", textLocale=");
                textLocale = this.f3239a.getTextLocale();
            }
            sb.append(textLocale);
            sb2.append(sb.toString());
            sb2.append(", typeface=" + this.f3239a.getTypeface());
            if (i6 >= 26) {
                sb2.append(", variationSettings=" + this.f3239a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f3240b);
            sb2.append(", breakStrategy=" + this.f3241c);
            sb2.append(", hyphenationFrequency=" + this.f3242d);
            sb2.append("}");
            return sb2.toString();
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i6, int i7) {
            PrecomputedText.Params paramsBuild;
            if (Build.VERSION.SDK_INT >= 29) {
                d.a();
                paramsBuild = c.a(textPaint).setBreakStrategy(i6).setHyphenationFrequency(i7).setTextDirection(textDirectionHeuristic).build();
            } else {
                paramsBuild = null;
            }
            this.f3243e = paramsBuild;
            this.f3239a = textPaint;
            this.f3240b = textDirectionHeuristic;
            this.f3241c = i6;
            this.f3242d = i7;
        }
    }
}
