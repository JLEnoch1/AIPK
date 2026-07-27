package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.google.android.material.internal.j;
import e0.b0;
import f0.y;
import java.util.ArrayList;
import java.util.List;
import u2.i;

/* JADX INFO: loaded from: classes.dex */
public class ChipGroup extends com.google.android.material.internal.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f5198n = i.f13841i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f5203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f5204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5206m;

    private class b implements CompoundButton.OnCheckedChangeListener {
        private b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            if (ChipGroup.this.f5206m) {
                return;
            }
            if (ChipGroup.this.getCheckedChipIds().isEmpty() && ChipGroup.this.f5202i) {
                ChipGroup.this.r(compoundButton.getId(), true);
                ChipGroup.this.q(compoundButton.getId(), false);
                return;
            }
            int id = compoundButton.getId();
            if (!z5) {
                if (ChipGroup.this.f5205l == id) {
                    ChipGroup.this.setCheckedId(-1);
                }
            } else {
                if (ChipGroup.this.f5205l != -1 && ChipGroup.this.f5205l != id && ChipGroup.this.f5201h) {
                    ChipGroup chipGroup = ChipGroup.this;
                    chipGroup.r(chipGroup.f5205l, false);
                }
                ChipGroup.this.setCheckedId(id);
            }
        }
    }

    public static class c extends ViewGroup.MarginLayoutParams {
        public c(int i6, int i7) {
            super(i6, i7);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public interface d {
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ViewGroup.OnHierarchyChangeListener f5208b;

        private e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(b0.k());
                }
                Chip chip = (Chip) view2;
                if (chip.isChecked()) {
                    ((ChipGroup) view).m(chip.getId());
                }
                chip.setOnCheckedChangeListenerInternal(ChipGroup.this.f5203j);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5208b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                ((Chip) view2).setOnCheckedChangeListenerInternal(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f5208b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13702e);
    }

    private int getChipCount() {
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) instanceof Chip) {
                i6++;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(int i6, boolean z5) {
        this.f5205l = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i6, boolean z5) {
        View viewFindViewById = findViewById(i6);
        if (viewFindViewById instanceof Chip) {
            this.f5206m = true;
            ((Chip) viewFindViewById).setChecked(z5);
            this.f5206m = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i6) {
        q(i6, true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i7 = this.f5205l;
                if (i7 != -1 && this.f5201h) {
                    r(i7, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i6, layoutParams);
    }

    @Override // com.google.android.material.internal.c
    public boolean c() {
        return super.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof c);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        if (this.f5201h) {
            return this.f5205l;
        }
        return -1;
    }

    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f5201h) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f5199f;
    }

    public int getChipSpacingVertical() {
        return this.f5200g;
    }

    public void m(int i6) {
        int i7 = this.f5205l;
        if (i6 == i7) {
            return;
        }
        if (i7 != -1 && this.f5201h) {
            r(i7, false);
        }
        if (i6 != -1) {
            r(i6, true);
        }
        setCheckedId(i6);
    }

    public void n() {
        this.f5206m = true;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof Chip) {
                ((Chip) childAt).setChecked(false);
            }
        }
        this.f5206m = false;
        setCheckedId(-1);
    }

    int o(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) instanceof Chip) {
                if (((Chip) getChildAt(i7)) == view) {
                    return i6;
                }
                i6++;
            }
        }
        return -1;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i6 = this.f5205l;
        if (i6 != -1) {
            r(i6, true);
            setCheckedId(this.f5205l);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y.w0(accessibilityNodeInfo).Y(y.b.a(getRowCount(), c() ? getChipCount() : -1, false, p() ? 1 : 2));
    }

    public boolean p() {
        return this.f5201h;
    }

    public void setChipSpacing(int i6) {
        setChipSpacingHorizontal(i6);
        setChipSpacingVertical(i6);
    }

    public void setChipSpacingHorizontal(int i6) {
        if (this.f5199f != i6) {
            this.f5199f = i6;
            setItemSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i6) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingResource(int i6) {
        setChipSpacing(getResources().getDimensionPixelOffset(i6));
    }

    public void setChipSpacingVertical(int i6) {
        if (this.f5200g != i6) {
            this.f5200g = i6;
            setLineSpacing(i6);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i6) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i6));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i6) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(d dVar) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f5204k.f5208b = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z5) {
        this.f5202i = z5;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i6) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i6) {
        setSingleLine(getResources().getBoolean(i6));
    }

    public void setSingleSelection(int i6) {
        setSingleSelection(getResources().getBoolean(i6));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i6) {
        int i7 = f5198n;
        super(i3.a.c(context, attributeSet, i6, i7), attributeSet, i6);
        this.f5203j = new b();
        this.f5204k = new e();
        this.f5205l = -1;
        this.f5206m = false;
        TypedArray typedArrayH = j.h(getContext(), attributeSet, u2.j.G0, i6, i7, new int[0]);
        int dimensionPixelOffset = typedArrayH.getDimensionPixelOffset(u2.j.I0, 0);
        setChipSpacingHorizontal(typedArrayH.getDimensionPixelOffset(u2.j.J0, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayH.getDimensionPixelOffset(u2.j.K0, dimensionPixelOffset));
        setSingleLine(typedArrayH.getBoolean(u2.j.M0, false));
        setSingleSelection(typedArrayH.getBoolean(u2.j.N0, false));
        setSelectionRequired(typedArrayH.getBoolean(u2.j.L0, false));
        int resourceId = typedArrayH.getResourceId(u2.j.H0, -1);
        if (resourceId != -1) {
            this.f5205l = resourceId;
        }
        typedArrayH.recycle();
        super.setOnHierarchyChangeListener(this.f5204k);
        b0.u0(this, 1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    @Override // com.google.android.material.internal.c
    public void setSingleLine(boolean z5) {
        super.setSingleLine(z5);
    }

    public void setSingleSelection(boolean z5) {
        if (this.f5201h != z5) {
            this.f5201h = z5;
            n();
        }
    }
}
