package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.az3;
import defpackage.h12;
import defpackage.mf;
import defpackage.vg0;
import defpackage.xy3;
import defpackage.zy3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f10097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f10098c;
    private final CheckedTextView d;
    private final b e;
    private final SparseArray<vg0.e> f;
    private boolean g;
    private boolean h;
    private az3 i;
    private CheckedTextView[][] j;
    private h12.a k;
    private int l;
    private zy3 m;
    private boolean n;

    @Nullable
    private Comparator<c> o;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.d(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v0 f10102c;

        public c(int i, int i2, v0 v0Var) {
            this.f10100a = i;
            this.f10101b = i2;
            this.f10102c = v0Var;
        }
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int[] b(int[] iArr, int i) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i;
        return iArrCopyOf;
    }

    private static int[] c(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != i) {
                iArr2[i2] = i3;
                i2++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        if (view == this.f10098c) {
            f();
        } else if (view == this.d) {
            e();
        } else {
            g(view);
        }
        j();
    }

    private void e() {
        this.n = false;
        this.f.clear();
    }

    private void f() {
        this.n = true;
        this.f.clear();
    }

    private void g(View view) {
        this.n = false;
        c cVar = (c) mf.e(view.getTag());
        int i = cVar.f10100a;
        int i2 = cVar.f10101b;
        vg0.e eVar = this.f.get(i);
        mf.e(this.k);
        if (eVar == null) {
            if (!this.h && this.f.size() > 0) {
                this.f.clear();
            }
            this.f.put(i, new vg0.e(i, i2));
            return;
        }
        int i3 = eVar.f27091c;
        int[] iArr = eVar.f27090b;
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zH = h(i);
        boolean z = zH || i();
        if (zIsChecked && z) {
            if (i3 == 1) {
                this.f.remove(i);
                return;
            } else {
                this.f.put(i, new vg0.e(i, c(iArr, i2)));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (zH) {
            this.f.put(i, new vg0.e(i, b(iArr, i2)));
        } else {
            this.f.put(i, new vg0.e(i, i2));
        }
    }

    @RequiresNonNull({"mappedTrackInfo"})
    private boolean h(int i) {
        return this.g && this.m.b(i).f27904a > 1 && this.k.a(this.l, i, false) != 0;
    }

    private boolean i() {
        return this.h && this.m.f28813a > 1;
    }

    private void j() {
        this.f10098c.setChecked(this.n);
        this.d.setChecked(!this.n && this.f.size() == 0);
        for (int i = 0; i < this.j.length; i++) {
            vg0.e eVar = this.f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.j[i];
                if (i2 < checkedTextViewArr.length) {
                    if (eVar != null) {
                        this.j[i][i2].setChecked(eVar.b(((c) mf.e(checkedTextViewArr[i2].getTag())).f10101b));
                    } else {
                        checkedTextViewArr[i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    private void k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.k == null) {
            this.f10098c.setEnabled(false);
            this.d.setEnabled(false);
            return;
        }
        this.f10098c.setEnabled(true);
        this.d.setEnabled(true);
        zy3 zy3VarF = this.k.f(this.l);
        this.m = zy3VarF;
        this.j = new CheckedTextView[zy3VarF.f28813a][];
        boolean zI = i();
        int i = 0;
        while (true) {
            zy3 zy3Var = this.m;
            if (i >= zy3Var.f28813a) {
                j();
                return;
            }
            xy3 xy3VarB = zy3Var.b(i);
            boolean zH = h(i);
            CheckedTextView[][] checkedTextViewArr = this.j;
            int i2 = xy3VarB.f27904a;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            c[] cVarArr = new c[i2];
            for (int i3 = 0; i3 < xy3VarB.f27904a; i3++) {
                cVarArr[i3] = new c(i, i3, xy3VarB.c(i3));
            }
            Comparator<c> comparator = this.o;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.f10097b.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f10097b.inflate((zH || zI) ? android.R.layout.simple_list_item_multiple_choice : android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f10096a);
                checkedTextView.setText(this.i.a(cVarArr[i4].f10102c));
                checkedTextView.setTag(cVarArr[i4]);
                if (this.k.g(this.l, i, i4) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.j[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
            i++;
        }
    }

    public boolean getIsDisabled() {
        return this.n;
    }

    public List<vg0.e> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f.size());
        for (int i = 0; i < this.f.size(); i++) {
            arrayList.add(this.f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.g != z) {
            this.g = z;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.h != z) {
            this.h = z;
            if (!z && this.f.size() > 1) {
                for (int size = this.f.size() - 1; size > 0; size--) {
                    this.f.remove(size);
                }
            }
            k();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f10098c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(az3 az3Var) {
        this.i = (az3) mf.e(az3Var);
        k();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f10096a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f10097b = layoutInflaterFrom;
        b bVar = new b();
        this.e = bVar;
        this.i = new com.google.android.exoplayer2.ui.b(getResources());
        this.m = zy3.d;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f10098c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
