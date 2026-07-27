package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.j;
import com.google.android.material.internal.l;
import e0.b0;
import e0.g;
import f0.y;
import h3.k;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import u2.i;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f5134l = "MaterialButtonToggleGroup";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f5135m = i.f13845m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f5137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f5138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f5139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Comparator f5140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer[] f5141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5145k;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends e0.a {
        b() {
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.Z(y.c.a(0, 1, MaterialButtonToggleGroup.this.o(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private class c implements MaterialButton.a {
        private c() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z5) {
            if (MaterialButtonToggleGroup.this.f5142h) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f5143i) {
                MaterialButtonToggleGroup.this.f5145k = z5 ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.v(materialButton.getId(), z5)) {
                MaterialButtonToggleGroup.this.m(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ c(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final h3.c f5149e = new h3.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        h3.c f5150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h3.c f5151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        h3.c f5152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        h3.c f5153d;

        d(h3.c cVar, h3.c cVar2, h3.c cVar3, h3.c cVar4) {
            this.f5150a = cVar;
            this.f5151b = cVar3;
            this.f5152c = cVar4;
            this.f5153d = cVar2;
        }

        public static d a(d dVar) {
            h3.c cVar = f5149e;
            return new d(cVar, dVar.f5153d, cVar, dVar.f5152c);
        }

        public static d b(d dVar, View view) {
            return l.d(view) ? c(dVar) : d(dVar);
        }

        public static d c(d dVar) {
            h3.c cVar = dVar.f5150a;
            h3.c cVar2 = dVar.f5153d;
            h3.c cVar3 = f5149e;
            return new d(cVar, cVar2, cVar3, cVar3);
        }

        public static d d(d dVar) {
            h3.c cVar = f5149e;
            return new d(cVar, cVar, dVar.f5151b, dVar.f5152c);
        }

        public static d e(d dVar, View view) {
            return l.d(view) ? d(dVar) : c(dVar);
        }

        public static d f(d dVar) {
            h3.c cVar = dVar.f5150a;
            h3.c cVar2 = f5149e;
            return new d(cVar, cVar2, dVar.f5151b, cVar2);
        }
    }

    public interface e {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z5);
    }

    private class f implements MaterialButton.b {
        private f() {
        }

        @Override // com.google.android.material.button.MaterialButton.b
        public void a(MaterialButton materialButton, boolean z5) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ f(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13716s);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (q(i6)) {
                return i6;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (q(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if ((getChildAt(i7) instanceof MaterialButton) && q(i7)) {
                i6++;
            }
        }
        return i6;
    }

    private void h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i6 = firstVisibleChildIndex + 1; i6 < getChildCount(); i6++) {
            MaterialButton materialButtonN = n(i6);
            int iMin = Math.min(materialButtonN.getStrokeWidth(), n(i6 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsI = i(materialButtonN);
            if (getOrientation() == 0) {
                g.c(layoutParamsI, 0);
                g.d(layoutParamsI, -iMin);
                layoutParamsI.topMargin = 0;
            } else {
                layoutParamsI.bottomMargin = 0;
                layoutParamsI.topMargin = -iMin;
                g.d(layoutParamsI, 0);
            }
            materialButtonN.setLayoutParams(layoutParamsI);
        }
        s(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void k(int i6, boolean z5) {
        MaterialButton materialButton = (MaterialButton) findViewById(i6);
        if (materialButton != null) {
            materialButton.setChecked(z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i6, boolean z5) {
        Iterator it = this.f5139e.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(this, i6, z5);
        }
    }

    private MaterialButton n(int i6) {
        return (MaterialButton) getChildAt(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) == view) {
                return i6;
            }
            if ((getChildAt(i7) instanceof MaterialButton) && q(i7)) {
                i6++;
            }
        }
        return -1;
    }

    private d p(int i6, int i7, int i8) {
        d dVar = (d) this.f5136b.get(i6);
        if (i7 == i8) {
            return dVar;
        }
        boolean z5 = getOrientation() == 0;
        if (i6 == i7) {
            return z5 ? d.e(dVar, this) : d.f(dVar);
        }
        if (i6 == i8) {
            return z5 ? d.b(dVar, this) : d.a(dVar);
        }
        return null;
    }

    private boolean q(int i6) {
        return getChildAt(i6).getVisibility() != 8;
    }

    private void s(int i6) {
        if (getChildCount() == 0 || i6 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n(i6).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            g.c(layoutParams, 0);
            g.d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void setCheckedId(int i6) {
        this.f5145k = i6;
        m(i6, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(b0.k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.a(this.f5137c);
        materialButton.setOnPressedChangeListenerInternal(this.f5138d);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private void t(int i6, boolean z5) {
        View viewFindViewById = findViewById(i6);
        if (viewFindViewById instanceof MaterialButton) {
            this.f5142h = true;
            ((MaterialButton) viewFindViewById).setChecked(z5);
            this.f5142h = false;
        }
    }

    private static void u(k.b bVar, d dVar) {
        if (dVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.B(dVar.f5150a).t(dVar.f5153d).F(dVar.f5151b).x(dVar.f5152c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v(int i6, boolean z5) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f5144j && checkedButtonIds.isEmpty()) {
            t(i6, true);
            this.f5145k = i6;
            return false;
        }
        if (z5 && this.f5143i) {
            checkedButtonIds.remove(Integer.valueOf(i6));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                t(iIntValue, false);
                m(iIntValue, false);
            }
        }
        return true;
    }

    private void w() {
        TreeMap treeMap = new TreeMap(this.f5140f);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            treeMap.put(n(i6), Integer.valueOf(i6));
        }
        this.f5141g = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f5134l, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i6, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            v(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f5136b.add(new d(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        b0.l0(materialButton, new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        w();
        super.dispatchDraw(canvas);
    }

    public void g(e eVar) {
        this.f5139e.add(eVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f5143i) {
            return this.f5145k;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            MaterialButton materialButtonN = n(i6);
            if (materialButtonN.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonN.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        Integer[] numArr = this.f5141g;
        if (numArr != null && i7 < numArr.length) {
            return numArr[i7].intValue();
        }
        Log.w(f5134l, "Child order wasn't updated");
        return i7;
    }

    public void j(int i6) {
        if (i6 == this.f5145k) {
            return;
        }
        k(i6, true);
    }

    public void l() {
        this.f5142h = true;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            MaterialButton materialButtonN = n(i6);
            materialButtonN.setChecked(false);
            m(materialButtonN.getId(), false);
        }
        this.f5142h = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f5145k;
        if (i6 != -1) {
            k(i6, true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y.w0(accessibilityNodeInfo).Y(y.b.a(1, getVisibleButtonCount(), false, r() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        x();
        h();
        super.onMeasure(i6, i7);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.h(this.f5137c);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f5136b.remove(iIndexOfChild);
        }
        x();
        h();
    }

    public boolean r() {
        return this.f5143i;
    }

    public void setSelectionRequired(boolean z5) {
        this.f5144j = z5;
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }

    void x() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i6 = 0; i6 < childCount; i6++) {
            MaterialButton materialButtonN = n(i6);
            if (materialButtonN.getVisibility() != 8) {
                k.b bVarV = materialButtonN.getShapeAppearanceModel().v();
                u(bVarV, p(i6, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonN.setShapeAppearanceModel(bVarV.m());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i6) {
        int i7 = f5135m;
        super(i3.a.c(context, attributeSet, i6, i7), attributeSet, i6);
        this.f5136b = new ArrayList();
        a aVar = null;
        this.f5137c = new c(this, aVar);
        this.f5138d = new f(this, aVar);
        this.f5139e = new LinkedHashSet();
        this.f5140f = new a();
        this.f5142h = false;
        TypedArray typedArrayH = j.h(getContext(), attributeSet, u2.j.f13923k2, i6, i7, new int[0]);
        setSingleSelection(typedArrayH.getBoolean(u2.j.f13943n2, false));
        this.f5145k = typedArrayH.getResourceId(u2.j.f13930l2, -1);
        this.f5144j = typedArrayH.getBoolean(u2.j.f13937m2, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayH.recycle();
        b0.u0(this, 1);
    }

    public void setSingleSelection(boolean z5) {
        if (this.f5143i != z5) {
            this.f5143i = z5;
            l();
        }
    }
}
