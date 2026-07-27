package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TimePickerView f5643o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ViewStub f5644p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private f f5645q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private i f5646r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private g f5647s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f5648t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f5649u0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private String f5651w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private MaterialButton f5652x0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private e f5654z0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Set f5639k0 = new LinkedHashSet();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Set f5640l0 = new LinkedHashSet();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Set f5641m0 = new LinkedHashSet();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Set f5642n0 = new LinkedHashSet();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f5650v0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f5653y0 = 0;
    private int A0 = 0;

    class a implements TimePickerView.e {
        a() {
        }

        @Override // com.google.android.material.timepicker.TimePickerView.e
        public void a() {
            MaterialTimePicker.this.f5653y0 = 1;
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.E1(materialTimePicker.f5652x0);
            MaterialTimePicker.this.f5646r0.j();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialTimePicker.this.f5639k0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialTimePicker.this.m1();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialTimePicker.this.f5640l0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialTimePicker.this.m1();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.f5653y0 = materialTimePicker.f5653y0 == 0 ? 1 : 0;
            MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
            materialTimePicker2.E1(materialTimePicker2.f5652x0);
        }
    }

    private Pair A1(int i6) {
        if (i6 == 0) {
            return new Pair(Integer.valueOf(this.f5648t0), Integer.valueOf(u2.h.f13823o));
        }
        if (i6 == 1) {
            return new Pair(Integer.valueOf(this.f5649u0), Integer.valueOf(u2.h.f13820l));
        }
        throw new IllegalArgumentException("no icon for mode: " + i6);
    }

    private int B1() {
        int i6 = this.A0;
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValueA = e3.b.a(Y0(), u2.a.f13721x);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private g C1(int i6) {
        if (i6 != 0) {
            if (this.f5646r0 == null) {
                this.f5646r0 = new i((LinearLayout) this.f5644p0.inflate(), this.f5654z0);
            }
            this.f5646r0.e();
            return this.f5646r0;
        }
        f fVar = this.f5645q0;
        if (fVar == null) {
            fVar = new f(this.f5643o0, this.f5654z0);
        }
        this.f5645q0 = fVar;
        return fVar;
    }

    private void D1(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        e eVar = (e) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f5654z0 = eVar;
        if (eVar == null) {
            this.f5654z0 = new e();
        }
        this.f5653y0 = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.f5650v0 = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f5651w0 = bundle.getString("TIME_PICKER_TITLE_TEXT");
        this.A0 = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E1(MaterialButton materialButton) {
        g gVar = this.f5647s0;
        if (gVar != null) {
            gVar.g();
        }
        g gVarC1 = C1(this.f5653y0);
        this.f5647s0 = gVarC1;
        gVarC1.a();
        this.f5647s0.b();
        Pair pairA1 = A1(this.f5653y0);
        materialButton.setIconResource(((Integer) pairA1.first).intValue());
        materialButton.setContentDescription(C().getString(((Integer) pairA1.second).intValue()));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void Z(Bundle bundle) {
        super.Z(bundle);
        if (bundle == null) {
            bundle = n();
        }
        D1(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(u2.g.f13800k, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(u2.e.f13786x);
        this.f5643o0 = timePickerView;
        timePickerView.D(new a());
        this.f5644p0 = (ViewStub) viewGroup2.findViewById(u2.e.f13782t);
        this.f5652x0 = (MaterialButton) viewGroup2.findViewById(u2.e.f13784v);
        TextView textView = (TextView) viewGroup2.findViewById(u2.e.f13770h);
        if (!TextUtils.isEmpty(this.f5651w0)) {
            textView.setText(this.f5651w0);
        }
        int i6 = this.f5650v0;
        if (i6 != 0) {
            textView.setText(i6);
        }
        E1(this.f5652x0);
        ((Button) viewGroup2.findViewById(u2.e.f13785w)).setOnClickListener(new b());
        ((Button) viewGroup2.findViewById(u2.e.f13783u)).setOnClickListener(new c());
        this.f5652x0.setOnClickListener(new d());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f5641m0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f5642n0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog q1(Bundle bundle) {
        Dialog dialog = new Dialog(Y0(), B1());
        Context context = dialog.getContext();
        int iC = e3.b.c(context, u2.a.f13709l, MaterialTimePicker.class.getCanonicalName());
        int i6 = u2.a.f13720w;
        int i7 = u2.i.f13847o;
        h3.g gVar = new h3.g(context, null, i6, i7);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, j.f13854a3, i6, i7);
        this.f5649u0 = typedArrayObtainStyledAttributes.getResourceId(j.f13861b3, 0);
        this.f5648t0 = typedArrayObtainStyledAttributes.getResourceId(j.f13868c3, 0);
        typedArrayObtainStyledAttributes.recycle();
        gVar.K(context);
        gVar.U(ColorStateList.valueOf(iC));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(gVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void v0(Bundle bundle) {
        super.v0(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f5654z0);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f5653y0);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f5650v0);
        bundle.putString("TIME_PICKER_TITLE_TEXT", this.f5651w0);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.A0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void x0() {
        super.x0();
        this.f5647s0 = null;
        this.f5645q0 = null;
        this.f5646r0 = null;
        this.f5643o0 = null;
    }
}
