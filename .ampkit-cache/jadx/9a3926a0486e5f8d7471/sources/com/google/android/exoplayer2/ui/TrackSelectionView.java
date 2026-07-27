package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import o2.f;
import o2.h;
import w1.x0;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LayoutInflater f4636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f4637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CheckedTextView f4638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f4639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray f4640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p2.e f4643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckedTextView[][] f4644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h.a f4645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y0 f4647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Comparator f4649p;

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
        public final int f4651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s0 f4653c;

        public c(int i6, int i7, s0 s0Var) {
            this.f4651a = i6;
            this.f4652b = i7;
            this.f4653c = s0Var;
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static int[] b(int[] iArr, int i6) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i6;
        return iArrCopyOf;
    }

    private static int[] c(int[] iArr, int i6) {
        int[] iArr2 = new int[iArr.length - 1];
        int i7 = 0;
        for (int i8 : iArr) {
            if (i8 != i6) {
                iArr2[i7] = i8;
                i7++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        if (view == this.f4637d) {
            f();
        } else if (view == this.f4638e) {
            e();
        } else {
            g(view);
        }
        j();
    }

    private void e() {
        this.f4648o = false;
        this.f4640g.clear();
    }

    private void f() {
        this.f4648o = true;
        this.f4640g.clear();
    }

    private void g(View view) {
        SparseArray sparseArray;
        f.e eVar;
        SparseArray sparseArray2;
        f.e eVar2;
        this.f4648o = false;
        c cVar = (c) com.google.android.exoplayer2.util.a.e(view.getTag());
        int i6 = cVar.f4651a;
        int i7 = cVar.f4652b;
        f.e eVar3 = (f.e) this.f4640g.get(i6);
        com.google.android.exoplayer2.util.a.e(this.f4645l);
        if (eVar3 != null) {
            int i8 = eVar3.f12640c;
            int[] iArr = eVar3.f12639b;
            boolean zIsChecked = ((CheckedTextView) view).isChecked();
            boolean zH = h(i6);
            boolean z5 = zH || i();
            if (zIsChecked && z5) {
                if (i8 == 1) {
                    this.f4640g.remove(i6);
                    return;
                } else {
                    int[] iArrC = c(iArr, i7);
                    sparseArray2 = this.f4640g;
                    eVar2 = new f.e(i6, iArrC);
                }
            } else {
                if (zIsChecked) {
                    return;
                }
                if (zH) {
                    int[] iArrB = b(iArr, i7);
                    sparseArray2 = this.f4640g;
                    eVar2 = new f.e(i6, iArrB);
                } else {
                    sparseArray = this.f4640g;
                    eVar = new f.e(i6, i7);
                }
            }
            sparseArray2.put(i6, eVar2);
            return;
        }
        if (!this.f4642i && this.f4640g.size() > 0) {
            this.f4640g.clear();
        }
        sparseArray = this.f4640g;
        eVar = new f.e(i6, i7);
        sparseArray.put(i6, eVar);
    }

    private boolean h(int i6) {
        return this.f4641h && this.f4647n.e(i6).f14506a > 1 && this.f4645l.a(this.f4646m, i6, false) != 0;
    }

    private boolean i() {
        return this.f4642i && this.f4647n.f14514a > 1;
    }

    private void j() {
        this.f4637d.setChecked(this.f4648o);
        this.f4638e.setChecked(!this.f4648o && this.f4640g.size() == 0);
        for (int i6 = 0; i6 < this.f4644k.length; i6++) {
            f.e eVar = (f.e) this.f4640g.get(i6);
            int i7 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f4644k[i6];
                if (i7 < checkedTextViewArr.length) {
                    if (eVar != null) {
                        this.f4644k[i6][i7].setChecked(eVar.e(((c) com.google.android.exoplayer2.util.a.e(checkedTextViewArr[i7].getTag())).f4652b));
                    } else {
                        checkedTextViewArr[i7].setChecked(false);
                    }
                    i7++;
                }
            }
        }
    }

    private void k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f4645l == null) {
            this.f4637d.setEnabled(false);
            this.f4638e.setEnabled(false);
            return;
        }
        this.f4637d.setEnabled(true);
        this.f4638e.setEnabled(true);
        y0 y0VarE = this.f4645l.e(this.f4646m);
        this.f4647n = y0VarE;
        this.f4644k = new CheckedTextView[y0VarE.f14514a][];
        boolean zI = i();
        int i6 = 0;
        while (true) {
            y0 y0Var = this.f4647n;
            if (i6 >= y0Var.f14514a) {
                j();
                return;
            }
            x0 x0VarE = y0Var.e(i6);
            boolean zH = h(i6);
            CheckedTextView[][] checkedTextViewArr = this.f4644k;
            int i7 = x0VarE.f14506a;
            checkedTextViewArr[i6] = new CheckedTextView[i7];
            c[] cVarArr = new c[i7];
            for (int i8 = 0; i8 < x0VarE.f14506a; i8++) {
                cVarArr[i8] = new c(i6, i8, x0VarE.e(i8));
            }
            Comparator comparator = this.f4649p;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i9 = 0; i9 < i7; i9++) {
                if (i9 == 0) {
                    addView(this.f4636c.inflate(p2.b.f12832a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f4636c.inflate((zH || zI) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f4635b);
                checkedTextView.setText(this.f4643j.a(cVarArr[i9].f4653c));
                if (this.f4645l.f(this.f4646m, i6, i9) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setTag(cVarArr[i9]);
                    checkedTextView.setOnClickListener(this.f4639f);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f4644k[i6][i9] = checkedTextView;
                addView(checkedTextView);
            }
            i6++;
        }
    }

    public boolean getIsDisabled() {
        return this.f4648o;
    }

    public List<f.e> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f4640g.size());
        for (int i6 = 0; i6 < this.f4640g.size(); i6++) {
            arrayList.add((f.e) this.f4640g.valueAt(i6));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z5) {
        if (this.f4641h != z5) {
            this.f4641h = z5;
            k();
        }
    }

    public void setAllowMultipleOverrides(boolean z5) {
        if (this.f4642i != z5) {
            this.f4642i = z5;
            if (!z5 && this.f4640g.size() > 1) {
                for (int size = this.f4640g.size() - 1; size > 0; size--) {
                    this.f4640g.remove(size);
                }
            }
            k();
        }
    }

    public void setShowDisableOption(boolean z5) {
        this.f4637d.setVisibility(z5 ? 0 : 8);
    }

    public void setTrackNameProvider(p2.e eVar) {
        this.f4643j = (p2.e) com.google.android.exoplayer2.util.a.e(eVar);
        k();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        setOrientation(1);
        this.f4640g = new SparseArray();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f4635b = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f4636c = layoutInflaterFrom;
        b bVar = new b();
        this.f4639f = bVar;
        this.f4643j = new p2.a(getResources());
        this.f4647n = y0.f14513d;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f4637d = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(p2.c.f12842j);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(p2.b.f12832a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f4638e = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(p2.c.f12841i);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
