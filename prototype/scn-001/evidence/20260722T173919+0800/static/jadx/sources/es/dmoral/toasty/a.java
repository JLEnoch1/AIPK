package es.dmoral.toasty;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"InflateParams"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColorInt
    private static int f20578a = Color.parseColor("#FFFFFF");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    private static int f20579b = Color.parseColor("#D50000");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    private static int f20580c = Color.parseColor("#3F51B5");

    @ColorInt
    private static int d = Color.parseColor("#388E3C");

    @ColorInt
    private static int e = Color.parseColor("#FFA900");

    @ColorInt
    private static int f = Color.parseColor("#353A3E");
    private static final Typeface g;
    private static Typeface h;
    private static int i;
    private static boolean j;

    /* JADX INFO: renamed from: es.dmoral.toasty.a$a, reason: collision with other inner class name */
    public static class C0669a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ColorInt
        private int f20581a = a.f20578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ColorInt
        private int f20582b = a.f20579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ColorInt
        private int f20583c = a.f20580c;

        @ColorInt
        private int d = a.d;

        @ColorInt
        private int e = a.e;
        private Typeface f = a.h;
        private int g = a.i;
        private boolean h = a.j;

        private C0669a() {
        }

        @CheckResult
        public static C0669a b() {
            return new C0669a();
        }

        public void a() {
            int unused = a.f20578a = this.f20581a;
            int unused2 = a.f20579b = this.f20582b;
            int unused3 = a.f20580c = this.f20583c;
            int unused4 = a.d = this.d;
            int unused5 = a.e = this.e;
            Typeface unused6 = a.h = this.f;
            int unused7 = a.i = this.g;
            boolean unused8 = a.j = this.h;
        }
    }

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-condensed", 0);
        g = typefaceCreate;
        h = typefaceCreate;
        i = 16;
        j = true;
    }

    @CheckResult
    public static Toast A(@NonNull Context context, @NonNull CharSequence charSequence, int i2, boolean z) {
        return q(context, charSequence, b.a(context, R.drawable.ic_error_outline_white_48dp), e, i2, z, true);
    }

    @CheckResult
    @SuppressLint({"ShowToast"})
    public static Toast q(@NonNull Context context, @NonNull CharSequence charSequence, Drawable drawable, @ColorInt int i2, int i3, boolean z, boolean z2) {
        Toast toastMakeText = Toast.makeText(context, "", i3);
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.toast_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.toast_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.toast_text);
        b.b(viewInflate, z2 ? b.c(context, i2) : b.a(context, R.drawable.toast_frame));
        if (!z) {
            imageView.setVisibility(8);
        } else {
            if (drawable == null) {
                throw new IllegalArgumentException("Avoid passing 'icon' as null if 'withIcon' is set to true");
            }
            if (j) {
                drawable = b.d(drawable, f20578a);
            }
            b.b(imageView, drawable);
        }
        textView.setText(charSequence);
        textView.setTextColor(f20578a);
        textView.setTypeface(h);
        textView.setTextSize(2, i);
        toastMakeText.setView(viewInflate);
        return toastMakeText;
    }

    @CheckResult
    public static Toast r(@NonNull Context context, @NonNull CharSequence charSequence, int i2) {
        return s(context, charSequence, i2, true);
    }

    @CheckResult
    public static Toast s(@NonNull Context context, @NonNull CharSequence charSequence, int i2, boolean z) {
        return q(context, charSequence, b.a(context, R.drawable.ic_clear_white_48dp), f20579b, i2, z, true);
    }

    @CheckResult
    public static Toast t(@NonNull Context context, @NonNull CharSequence charSequence, int i2) {
        return u(context, charSequence, i2, true);
    }

    @CheckResult
    public static Toast u(@NonNull Context context, @NonNull CharSequence charSequence, int i2, boolean z) {
        return q(context, charSequence, b.a(context, R.drawable.ic_info_outline_white_48dp), f20580c, i2, z, true);
    }

    @CheckResult
    public static Toast v(@NonNull Context context, @NonNull CharSequence charSequence, int i2) {
        return w(context, charSequence, i2, null, false);
    }

    @CheckResult
    public static Toast w(@NonNull Context context, @NonNull CharSequence charSequence, int i2, Drawable drawable, boolean z) {
        return q(context, charSequence, drawable, f, i2, z, true);
    }

    @CheckResult
    public static Toast x(@NonNull Context context, @NonNull CharSequence charSequence, int i2) {
        return y(context, charSequence, i2, true);
    }

    @CheckResult
    public static Toast y(@NonNull Context context, @NonNull CharSequence charSequence, int i2, boolean z) {
        return q(context, charSequence, b.a(context, R.drawable.ic_check_white_48dp), d, i2, z, true);
    }

    @CheckResult
    public static Toast z(@NonNull Context context, @NonNull CharSequence charSequence, int i2) {
        return A(context, charSequence, i2, true);
    }
}
