package t0;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.b;
import com.flask.colorpicker.a;
import s0.e;
import s0.f;
import s0.h;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b.a f13589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f13590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.flask.colorpicker.a f13591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v0.c f13592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v0.b f13593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f13594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f13595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f13602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f13603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Integer[] f13604p;

    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t0.a f13605b;

        a(t0.a aVar) {
            this.f13605b = aVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            b.this.k(dialogInterface, this.f13605b);
        }
    }

    private b(Context context) {
        this(context, 0);
    }

    private static int e(Context context, int i6) {
        return (int) (context.getResources().getDimension(i6) + 0.5f);
    }

    private int f(Integer[] numArr) {
        Integer numG = g(numArr);
        if (numG == null) {
            return -1;
        }
        return numArr[numG.intValue()].intValue();
    }

    private Integer g(Integer[] numArr) {
        int i6 = 0;
        int iValueOf = 0;
        while (i6 < numArr.length && numArr[i6] != null) {
            i6++;
            iValueOf = Integer.valueOf(i6 / 2);
        }
        return iValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(DialogInterface dialogInterface, t0.a aVar) {
        aVar.a(dialogInterface, this.f13591c.getSelectedColor(), this.f13591c.getAllColors());
    }

    public static b s(Context context) {
        return new b(context);
    }

    public b b() {
        this.f13596h = false;
        this.f13597i = true;
        return this;
    }

    public androidx.appcompat.app.b c() {
        Context context = this.f13589a.getContext();
        com.flask.colorpicker.a aVar = this.f13591c;
        Integer[] numArr = this.f13604p;
        aVar.j(numArr, g(numArr).intValue());
        this.f13591c.setShowBorder(this.f13598j);
        if (this.f13596h) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, e(context, s0.d.f13358d));
            v0.c cVar = new v0.c(context);
            this.f13592d = cVar;
            cVar.setLayoutParams(layoutParams);
            this.f13590b.addView(this.f13592d);
            this.f13591c.setLightnessSlider(this.f13592d);
            this.f13592d.setColor(f(this.f13604p));
            this.f13592d.setShowBorder(this.f13598j);
        }
        if (this.f13597i) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, e(context, s0.d.f13358d));
            v0.b bVar = new v0.b(context);
            this.f13593e = bVar;
            bVar.setLayoutParams(layoutParams2);
            this.f13590b.addView(this.f13593e);
            this.f13591c.setAlphaSlider(this.f13593e);
            this.f13593e.setColor(f(this.f13604p));
            this.f13593e.setShowBorder(this.f13598j);
        }
        if (this.f13599k) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            EditText editText = (EditText) View.inflate(context, f.f13362a, null);
            this.f13594f = editText;
            editText.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
            this.f13594f.setSingleLine();
            this.f13594f.setVisibility(8);
            this.f13594f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f13597i ? 9 : 7)});
            this.f13590b.addView(this.f13594f, layoutParams3);
            this.f13594f.setText(h.e(f(this.f13604p), this.f13597i));
            this.f13591c.setColorEdit(this.f13594f);
        }
        if (this.f13600l) {
            LinearLayout linearLayout = (LinearLayout) View.inflate(context, f.f13363b, null);
            this.f13595g = linearLayout;
            linearLayout.setVisibility(8);
            this.f13590b.addView(this.f13595g);
            if (this.f13604p.length == 0) {
                ((ImageView) View.inflate(context, f.f13364c, null)).setImageDrawable(new ColorDrawable(-1));
            } else {
                int i6 = 0;
                while (true) {
                    Integer[] numArr2 = this.f13604p;
                    if (i6 >= numArr2.length || i6 >= this.f13601m || numArr2[i6] == null) {
                        break;
                    }
                    LinearLayout linearLayout2 = (LinearLayout) View.inflate(context, f.f13364c, null);
                    ((ImageView) linearLayout2.findViewById(e.f13361b)).setImageDrawable(new ColorDrawable(this.f13604p[i6].intValue()));
                    this.f13595g.addView(linearLayout2);
                    i6++;
                }
            }
            this.f13595g.setVisibility(0);
            this.f13591c.h(this.f13595g, g(this.f13604p));
        }
        return this.f13589a.create();
    }

    public b d(int i6) {
        this.f13591c.setDensity(i6);
        return this;
    }

    public b h(int i6) {
        this.f13604p[0] = Integer.valueOf(i6);
        return this;
    }

    public b i() {
        this.f13596h = true;
        this.f13597i = false;
        return this;
    }

    public b j() {
        this.f13596h = false;
        this.f13597i = false;
        return this;
    }

    public b l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f13589a.d(charSequence, onClickListener);
        return this;
    }

    public b m(s0.c cVar) {
        this.f13591c.a(cVar);
        return this;
    }

    public b n(CharSequence charSequence, t0.a aVar) {
        this.f13589a.f(charSequence, new a(aVar));
        return this;
    }

    public b o(String str) {
        this.f13589a.setTitle(str);
        return this;
    }

    public b p(boolean z5) {
        this.f13598j = z5;
        return this;
    }

    public b q(boolean z5) {
        this.f13599k = z5;
        return this;
    }

    public b r(a.c cVar) {
        this.f13591c.setRenderer(c.a(cVar));
        return this;
    }

    private b(Context context, int i6) {
        this.f13596h = true;
        this.f13597i = true;
        this.f13598j = true;
        this.f13599k = false;
        this.f13600l = false;
        this.f13601m = 1;
        this.f13602n = 0;
        this.f13603o = 0;
        this.f13604p = new Integer[]{null, null, null, null, null};
        this.f13602n = e(context, s0.d.f13359e);
        this.f13603o = e(context, s0.d.f13355a);
        this.f13589a = new b.a(context, i6);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f13590b = linearLayout;
        linearLayout.setOrientation(1);
        this.f13590b.setGravity(1);
        LinearLayout linearLayout2 = this.f13590b;
        int i7 = this.f13602n;
        linearLayout2.setPadding(i7, this.f13603o, i7, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        com.flask.colorpicker.a aVar = new com.flask.colorpicker.a(context);
        this.f13591c = aVar;
        this.f13590b.addView(aVar, layoutParams);
        this.f13589a.setView(this.f13590b);
    }
}
