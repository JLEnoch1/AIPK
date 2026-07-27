package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import e0.b0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {
    static final Object A0 = "CONFIRM_BUTTON_TAG";
    static final Object B0 = "CANCEL_BUTTON_TAG";
    static final Object C0 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final LinkedHashSet f5269k0 = new LinkedHashSet();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final LinkedHashSet f5270l0 = new LinkedHashSet();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final LinkedHashSet f5271m0 = new LinkedHashSet();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final LinkedHashSet f5272n0 = new LinkedHashSet();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f5273o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private m f5274p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f5275q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private MaterialCalendar f5276r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f5277s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private CharSequence f5278t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f5279u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f5280v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private TextView f5281w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private CheckableImageButton f5282x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private h3.g f5283y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private Button f5284z0;

    class a extends l {
        a() {
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Button unused = MaterialDatePicker.this.f5284z0;
            MaterialDatePicker.t1(MaterialDatePicker.this);
            throw null;
        }
    }

    private void A1(Context context) {
        this.f5282x0.setTag(C0);
        this.f5282x0.setImageDrawable(v1(context));
        this.f5282x0.setChecked(this.f5280v0 != 0);
        b0.l0(this.f5282x0, null);
        G1(this.f5282x0);
        this.f5282x0.setOnClickListener(new b());
    }

    static boolean B1(Context context) {
        return D1(context, R.attr.windowFullscreen);
    }

    static boolean C1(Context context) {
        return D1(context, u2.a.f13722y);
    }

    static boolean D1(Context context, int i6) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e3.b.c(context, u2.a.f13717t, MaterialCalendar.class.getCanonicalName()), new int[]{i6});
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z5;
    }

    private void E1() {
        int iZ1 = z1(Y0());
        this.f5276r0 = MaterialCalendar.B1(null, iZ1, this.f5275q0);
        this.f5274p0 = this.f5282x0.isChecked() ? MaterialTextInputPicker.o1(null, iZ1, this.f5275q0) : this.f5276r0;
        F1();
        androidx.fragment.app.l lVarA = o().a();
        lVarA.i(u2.e.G, this.f5274p0);
        lVarA.e();
        this.f5274p0.m1(new a());
    }

    private void F1() {
        String strX1 = x1();
        this.f5281w0.setContentDescription(String.format(I(u2.h.f13825q), strX1));
        this.f5281w0.setText(strX1);
    }

    private void G1(CheckableImageButton checkableImageButton) {
        this.f5282x0.setContentDescription(checkableImageButton.getContext().getString(this.f5282x0.isChecked() ? u2.h.f13828t : u2.h.f13830v));
    }

    static /* synthetic */ d t1(MaterialDatePicker materialDatePicker) {
        materialDatePicker.getClass();
        return null;
    }

    private static Drawable v1(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, e.b.d(context, u2.d.f13757b));
        stateListDrawable.addState(new int[0], e.b.d(context, u2.d.f13758c));
        return stateListDrawable;
    }

    private static int w1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(u2.c.E) + resources.getDimensionPixelOffset(u2.c.F) + resources.getDimensionPixelOffset(u2.c.D);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(u2.c.f13755z);
        int i6 = j.f5328f;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(u2.c.f13753x) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(u2.c.C)) + resources.getDimensionPixelOffset(u2.c.f13751v);
    }

    private static int y1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(u2.c.f13752w);
        int i6 = i.h().f5324d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(u2.c.f13754y) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(u2.c.B));
    }

    private int z1(Context context) {
        int i6 = this.f5273o0;
        if (i6 != 0) {
            return i6;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void Z(Bundle bundle) {
        super.Z(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.f5273o0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        android.support.v4.media.a.a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f5275q0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f5277s0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f5278t0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f5280v0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f5279u0 ? u2.g.f13808s : u2.g.f13807r, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f5279u0) {
            viewInflate.findViewById(u2.e.G).setLayoutParams(new LinearLayout.LayoutParams(y1(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(u2.e.H);
            View viewFindViewById2 = viewInflate.findViewById(u2.e.G);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(y1(context), -1));
            viewFindViewById2.setMinimumHeight(w1(Y0()));
        }
        TextView textView = (TextView) viewInflate.findViewById(u2.e.K);
        this.f5281w0 = textView;
        b0.n0(textView, 1);
        this.f5282x0 = (CheckableImageButton) viewInflate.findViewById(u2.e.L);
        TextView textView2 = (TextView) viewInflate.findViewById(u2.e.M);
        CharSequence charSequence = this.f5278t0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f5277s0);
        }
        A1(context);
        this.f5284z0 = (Button) viewInflate.findViewById(u2.e.f13765c);
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f5271m0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f5272n0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) K();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog q1(Bundle bundle) {
        Dialog dialog = new Dialog(Y0(), z1(Y0()));
        Context context = dialog.getContext();
        this.f5279u0 = B1(context);
        int iC = e3.b.c(context, u2.a.f13709l, MaterialDatePicker.class.getCanonicalName());
        h3.g gVar = new h3.g(context, null, u2.a.f13717t, u2.i.f13846n);
        this.f5283y0 = gVar;
        gVar.K(context);
        this.f5283y0.U(ColorStateList.valueOf(iC));
        this.f5283y0.T(b0.w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void v0(Bundle bundle) {
        super.v0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f5273o0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        a.b bVar = new a.b(this.f5275q0);
        if (this.f5276r0.x1() != null) {
            bVar.b(this.f5276r0.x1().f5326f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f5277s0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f5278t0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void w0() {
        super.w0();
        Window window = r1().getWindow();
        if (this.f5279u0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f5283y0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = C().getDimensionPixelOffset(u2.c.A);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f5283y0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new z2.a(r1(), rect));
        }
        E1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void x0() {
        this.f5274p0.n1();
        super.x0();
    }

    public String x1() {
        p();
        throw null;
    }
}
