package com.bytedance.adsdk.ugeno.flexbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.flexbox.r;
import com.bytedance.adsdk.ugeno.m.ae;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements com.bytedance.adsdk.ugeno.flexbox.j {
    private Drawable ae;
    private List<cw> av;
    private r az;
    private int cw;
    private int g;
    private com.bytedance.adsdk.ugeno.cw i;
    private int j;
    private int[] jy;
    private int m;
    private int oq;
    private int qv;
    private int r;
    private Drawable tl;
    private int up;
    private int vl;
    private r.j w;
    private SparseIntArray ws;
    private int xt;

    public static class j extends ViewGroup.MarginLayoutParams implements xt {
        public static final Parcelable.Creator<j> CREATOR = new Parcelable.Creator<j>() { // from class: com.bytedance.adsdk.ugeno.flexbox.FlexboxLayout.j.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel) {
                return new j(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public j[] newArray(int i) {
                return new j[i];
            }
        };
        private int ae;
        private float cw;
        private int g;
        private int j;
        private int m;
        private boolean oq;
        private int r;
        private int tl;
        private float up;
        private float xt;

        public j(j jVar) {
            super((ViewGroup.MarginLayoutParams) jVar);
            this.j = 1;
            this.xt = 0.0f;
            this.cw = 0.0f;
            this.r = -1;
            this.up = -1.0f;
            this.m = -1;
            this.ae = -1;
            this.tl = ViewCompat.MEASURED_SIZE_MASK;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.j = jVar.j;
            this.xt = jVar.xt;
            this.cw = jVar.cw;
            this.r = jVar.r;
            this.up = jVar.up;
            this.m = jVar.m;
            this.ae = jVar.ae;
            this.tl = jVar.tl;
            this.g = jVar.g;
            this.oq = jVar.oq;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int ae() {
            return this.m;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int av() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int az() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int cw() {
            return this.j;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int g() {
            return this.tl;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int j() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int jy() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int m() {
            return this.r;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int oq() {
            return this.g;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public boolean qv() {
            return this.oq;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public float r() {
            return this.xt;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int tl() {
            return this.ae;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public float up() {
            return this.cw;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public float vl() {
            return this.up;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.j);
            parcel.writeFloat(this.xt);
            parcel.writeFloat(this.cw);
            parcel.writeInt(this.r);
            parcel.writeFloat(this.up);
            parcel.writeInt(this.m);
            parcel.writeInt(this.ae);
            parcel.writeInt(this.tl);
            parcel.writeInt(this.g);
            parcel.writeByte(this.oq ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int ws() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public int xt() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        public void cw(int i) {
            this.j = i;
        }

        public void j(float f) {
            this.xt = f;
        }

        public void r(int i) {
            this.r = i;
        }

        public void xt(float f) {
            this.cw = f;
        }

        public void cw(float f) {
            this.up = f;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public void j(int i) {
            this.m = i;
        }

        @Override // com.bytedance.adsdk.ugeno.flexbox.xt
        public void xt(int i) {
            this.ae = i;
        }

        public j(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.j = 1;
            this.xt = 0.0f;
            this.cw = 0.0f;
            this.r = -1;
            this.up = -1.0f;
            this.m = -1;
            this.ae = -1;
            this.tl = ViewCompat.MEASURED_SIZE_MASK;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
        }

        public j(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.j = 1;
            this.xt = 0.0f;
            this.cw = 0.0f;
            this.r = -1;
            this.up = -1.0f;
            this.m = -1;
            this.ae = -1;
            this.tl = ViewCompat.MEASURED_SIZE_MASK;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
        }

        public j(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.j = 1;
            this.xt = 0.0f;
            this.cw = 0.0f;
            this.r = -1;
            this.up = -1.0f;
            this.m = -1;
            this.ae = -1;
            this.tl = ViewCompat.MEASURED_SIZE_MASK;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
        }

        protected j(Parcel parcel) {
            super(0, 0);
            this.j = 1;
            this.xt = 0.0f;
            this.cw = 0.0f;
            this.r = -1;
            this.up = -1.0f;
            this.m = -1;
            this.ae = -1;
            this.tl = ViewCompat.MEASURED_SIZE_MASK;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.j = parcel.readInt();
            this.xt = parcel.readFloat();
            this.cw = parcel.readFloat();
            this.r = parcel.readInt();
            this.up = parcel.readFloat();
            this.m = parcel.readInt();
            this.ae = parcel.readInt();
            this.tl = parcel.readInt();
            this.g = parcel.readInt();
            this.oq = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayout(Context context) {
        super(context, null);
        this.m = -1;
        this.az = new r(this);
        this.av = new ArrayList();
        this.w = new r.j();
    }

    private void j(int i, int i2) {
        if (this.ws == null) {
            this.ws = new SparseIntArray(getChildCount());
        }
        if (this.az.xt(this.ws)) {
            this.jy = this.az.j(this.ws);
        }
        int i3 = this.j;
        if (i3 == 0 || i3 == 1) {
            xt(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            cw(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.j);
        }
    }

    private boolean m(int i) {
        if (i >= 0 && i < this.av.size()) {
            for (int i2 = i + 1; i2 < this.av.size(); i2++) {
                if (this.av.get(i2).xt() > 0) {
                    return false;
                }
            }
            if (j()) {
                return (this.g & 4) != 0;
            }
            if ((this.oq & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean r(int i, int i2) {
        return up(i, i2) ? j() ? (this.oq & 1) != 0 : (this.g & 1) != 0 : j() ? (this.oq & 2) != 0 : (this.g & 2) != 0;
    }

    private boolean up(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewCw = cw(i - i3);
            if (viewCw != null && viewCw.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.ws == null) {
            this.ws = new SparseIntArray(getChildCount());
        }
        this.jy = this.az.j(view, i, layoutParams, this.ws);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof j;
    }

    public View cw(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.jy;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof j ? new j((j) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new j((ViewGroup.MarginLayoutParams) layoutParams) : new j(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getAlignContent() {
        return this.up;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getAlignItems() {
        return this.r;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.ae;
    }

    public Drawable getDividerDrawableVertical() {
        return this.tl;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getFlexDirection() {
        return this.j;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<cw> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.av.size());
        for (cw cwVar : this.av) {
            if (cwVar.xt() != 0) {
                arrayList.add(cwVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public List<cw> getFlexLinesInternal() {
        return this.av;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getFlexWrap() {
        return this.xt;
    }

    public int getJustifyContent() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getLargestMainSize() {
        Iterator<cw> it = this.av.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().up);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getMaxLine() {
        return this.m;
    }

    public int getShowDividerHorizontal() {
        return this.g;
    }

    public int getShowDividerVertical() {
        return this.oq;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int getSumOfCrossSize() {
        int size = this.av.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            cw cwVar = this.av.get(i2);
            if (r(i2)) {
                i += j() ? this.qv : this.vl;
            }
            if (m(i2)) {
                i += j() ? this.qv : this.vl;
            }
            i += cwVar.ae;
        }
        return i;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int j(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.tl == null && this.ae == null) {
            return;
        }
        if (this.g == 0 && this.oq == 0) {
            return;
        }
        int iJ = ae.j(this);
        int i = this.j;
        if (i == 0) {
            j(canvas, iJ == 1, this.xt == 2);
            return;
        }
        if (i == 1) {
            j(canvas, iJ != 1, this.xt == 2);
            return;
        }
        if (i == 2) {
            boolean z = iJ == 1;
            if (this.xt == 2) {
                z = !z;
            }
            xt(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iJ == 1;
        if (this.xt == 2) {
            z2 = !z2;
        }
        xt(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.r();
        }
        int iJ = ae.j(this);
        int i5 = this.j;
        if (i5 == 0) {
            j(iJ == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            j(iJ != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            z2 = iJ == 1;
            j(this.xt == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else {
            if (i5 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.j);
            }
            z2 = iJ == 1;
            j(this.xt == 2 ? !z2 : z2, true, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.cw cwVar2 = this.i;
        if (cwVar2 != null) {
            cwVar2.j(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            int[] iArrJ = cwVar.j(i, i2);
            j(iArrJ[0], iArrJ[1]);
        } else {
            j(i, i2);
        }
        com.bytedance.adsdk.ugeno.cw cwVar2 = this.i;
        if (cwVar2 != null) {
            cwVar2.cw();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.bytedance.adsdk.ugeno.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    public void setAlignContent(int i) {
        if (this.up != i) {
            this.up = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.r != i) {
            this.r = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.ae) {
            return;
        }
        this.ae = drawable;
        if (drawable != null) {
            this.qv = drawable.getIntrinsicHeight();
        } else {
            this.qv = 0;
        }
        xt();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.tl) {
            return;
        }
        this.tl = drawable;
        if (drawable != null) {
            this.vl = drawable.getIntrinsicWidth();
        } else {
            this.vl = 0;
        }
        xt();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.j != i) {
            this.j = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public void setFlexLines(List<cw> list) {
        this.av = list;
    }

    public void setFlexWrap(int i) {
        if (this.xt != i) {
            this.xt = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.cw != i) {
            this.cw = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.m != i) {
            this.m = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.g) {
            this.g = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.oq) {
            this.oq = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public View xt(int i) {
        return cw(i);
    }

    private void xt(int i, int i2) {
        this.av.clear();
        this.w.j();
        this.az.j(this.w, i, i2);
        this.av = this.w.j;
        this.az.j(i, i2);
        if (this.r == 3) {
            for (cw cwVar : this.av) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < cwVar.tl; i3++) {
                    View viewCw = cw(cwVar.az + i3);
                    if (viewCw != null && viewCw.getVisibility() != 8) {
                        j jVar = (j) viewCw.getLayoutParams();
                        iMax = this.xt != 2 ? Math.max(iMax, viewCw.getMeasuredHeight() + Math.max(cwVar.vl - viewCw.getBaseline(), ((ViewGroup.MarginLayoutParams) jVar).topMargin) + ((ViewGroup.MarginLayoutParams) jVar).bottomMargin) : Math.max(iMax, viewCw.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) jVar).topMargin + Math.max((cwVar.vl - viewCw.getMeasuredHeight()) + viewCw.getBaseline(), ((ViewGroup.MarginLayoutParams) jVar).bottomMargin));
                    }
                }
                cwVar.ae = iMax;
            }
        }
        this.az.xt(i, i2, getPaddingTop() + getPaddingBottom());
        this.az.j();
        j(this.j, i, i2, this.w.xt);
    }

    private void cw(int i, int i2) {
        this.av.clear();
        this.w.j();
        this.az.xt(this.w, i, i2);
        this.av = this.w.j;
        this.az.j(i, i2);
        this.az.xt(i, i2, getPaddingLeft() + getPaddingRight());
        this.az.j();
        j(this.j, i, i2, this.w.xt);
    }

    private boolean up(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.av.get(i2).xt() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean r(int i) {
        if (i >= 0 && i < this.av.size()) {
            if (up(i)) {
                return j() ? (this.g & 1) != 0 : (this.oq & 1) != 0;
            }
            if (j()) {
                return (this.g & 2) != 0;
            }
            if ((this.oq & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public View j(int i) {
        return getChildAt(i);
    }

    private void j(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void xt(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.av.size();
        for (int i3 = 0; i3 < size; i3++) {
            cw cwVar = this.av.get(i3);
            for (int i4 = 0; i4 < cwVar.tl; i4++) {
                int i5 = cwVar.az + i4;
                View viewCw = cw(i5);
                if (viewCw != null && viewCw.getVisibility() != 8) {
                    j jVar = (j) viewCw.getLayoutParams();
                    if (r(i5, i4)) {
                        if (z2) {
                            top = viewCw.getBottom() + ((ViewGroup.MarginLayoutParams) jVar).bottomMargin;
                        } else {
                            top = (viewCw.getTop() - ((ViewGroup.MarginLayoutParams) jVar).topMargin) - this.qv;
                        }
                        xt(canvas, cwVar.j, top, cwVar.ae);
                    }
                    if (i4 == cwVar.tl - 1 && (this.g & 4) > 0) {
                        if (z2) {
                            bottom = (viewCw.getTop() - ((ViewGroup.MarginLayoutParams) jVar).topMargin) - this.qv;
                        } else {
                            bottom = viewCw.getBottom() + ((ViewGroup.MarginLayoutParams) jVar).bottomMargin;
                        }
                        xt(canvas, cwVar.j, bottom, cwVar.ae);
                    }
                }
            }
            if (r(i3)) {
                if (z) {
                    i2 = cwVar.cw;
                } else {
                    i2 = cwVar.j - this.vl;
                }
                j(canvas, i2, paddingTop, iMax);
            }
            if (m(i3) && (this.oq & 4) > 0) {
                if (z) {
                    i = cwVar.j - this.vl;
                } else {
                    i = cwVar.cw;
                }
                j(canvas, i, paddingTop, iMax);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public boolean j() {
        int i = this.j;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        j jVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i9 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.av.size();
        int i10 = 0;
        while (i10 < size) {
            cw cwVar = this.av.get(i10);
            if (r(i10)) {
                int i11 = this.qv;
                paddingBottom -= i11;
                paddingTop += i11;
            }
            int i12 = this.cw;
            int i13 = 1;
            if (i12 == 0) {
                measuredWidth = paddingLeft;
                f = i9 - paddingRight;
            } else if (i12 == 1) {
                int i14 = cwVar.up;
                f = i14 - paddingLeft;
                measuredWidth = (i9 - i14) + paddingRight;
            } else if (i12 == 2) {
                int i15 = cwVar.up;
                measuredWidth = paddingLeft + ((i9 - i15) / 2.0f);
                f = (i9 - paddingRight) - ((i9 - i15) / 2.0f);
            } else {
                if (i12 == 3) {
                    measuredWidth = paddingLeft;
                    f2 = (i9 - cwVar.up) / (cwVar.xt() != 1 ? r10 - 1 : 1.0f);
                    f = i9 - paddingRight;
                } else if (i12 == 4) {
                    int iXt = cwVar.xt();
                    f2 = iXt != 0 ? (i9 - cwVar.up) / iXt : 0.0f;
                    float f4 = f2 / 2.0f;
                    measuredWidth = paddingLeft + f4;
                    f = (i9 - paddingRight) - f4;
                } else if (i12 == 5) {
                    f2 = cwVar.xt() != 0 ? (i9 - cwVar.up) / (r7 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i9 - paddingRight) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.cw);
                }
                float fMax = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < cwVar.tl) {
                    int i16 = cwVar.az + i5;
                    View viewCw = cw(i16);
                    if (viewCw == null || viewCw.getVisibility() == 8) {
                        i6 = paddingLeft;
                        i7 = i5;
                    } else {
                        j jVar2 = (j) viewCw.getLayoutParams();
                        float f5 = measuredWidth + ((ViewGroup.MarginLayoutParams) jVar2).leftMargin;
                        float f6 = f - ((ViewGroup.MarginLayoutParams) jVar2).rightMargin;
                        if (r(i16, i5)) {
                            int i17 = this.vl;
                            float f7 = i17;
                            f5 += f7;
                            i8 = i17;
                            f3 = f6 - f7;
                        } else {
                            f3 = f6;
                            i8 = 0;
                        }
                        int i18 = (i5 != cwVar.tl - i13 || (this.oq & 4) <= 0) ? 0 : this.vl;
                        if (this.xt != 2) {
                            i6 = paddingLeft;
                            i7 = i5;
                            jVar = jVar2;
                            if (z) {
                                this.az.j(viewCw, cwVar, Math.round(f3) - viewCw.getMeasuredWidth(), paddingTop, Math.round(f3), paddingTop + viewCw.getMeasuredHeight());
                            } else {
                                this.az.j(viewCw, cwVar, Math.round(f5), paddingTop, Math.round(f5) + viewCw.getMeasuredWidth(), paddingTop + viewCw.getMeasuredHeight());
                            }
                        } else if (z) {
                            i7 = i5;
                            i6 = paddingLeft;
                            jVar = jVar2;
                            this.az.j(viewCw, cwVar, Math.round(f3) - viewCw.getMeasuredWidth(), paddingBottom - viewCw.getMeasuredHeight(), Math.round(f3), paddingBottom);
                        } else {
                            i6 = paddingLeft;
                            i7 = i5;
                            jVar = jVar2;
                            this.az.j(viewCw, cwVar, Math.round(f5), paddingBottom - viewCw.getMeasuredHeight(), Math.round(f5) + viewCw.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f5 + viewCw.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) jVar).rightMargin;
                        float measuredWidth2 = f3 - ((viewCw.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) jVar).leftMargin);
                        if (z) {
                            cwVar.j(viewCw, i18, 0, i8, 0);
                        } else {
                            cwVar.j(viewCw, i8, 0, i18, 0);
                        }
                        f = measuredWidth2;
                    }
                    i5 = i7 + 1;
                    paddingLeft = i6;
                    i13 = 1;
                }
                int i19 = paddingLeft;
                int i20 = cwVar.ae;
                paddingTop += i20;
                paddingBottom -= i20;
                i10++;
                paddingLeft = i19;
            }
            f2 = 0.0f;
            float fMax2 = Math.max(f2, 0.0f);
            i5 = 0;
            while (i5 < cwVar.tl) {
            }
            int i192 = paddingLeft;
            int i202 = cwVar.ae;
            paddingTop += i202;
            paddingBottom -= i202;
            i10++;
            paddingLeft = i192;
        }
    }

    private void xt(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.ae;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.qv + i2);
        this.ae.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int xt(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void xt() {
        if (this.ae == null && this.tl == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float f3;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        j jVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i9 = i4 - i2;
        int i10 = (i3 - i) - paddingRight;
        int size = this.av.size();
        for (int i11 = 0; i11 < size; i11++) {
            cw cwVar = this.av.get(i11);
            if (r(i11)) {
                int i12 = this.vl;
                paddingLeft += i12;
                i10 -= i12;
            }
            int i13 = this.cw;
            if (i13 == 0) {
                f = paddingTop;
                i5 = i9 - paddingBottom;
            } else if (i13 == 1) {
                int i14 = cwVar.up;
                f = (i9 - i14) + paddingBottom;
                i5 = i14 - paddingTop;
            } else if (i13 == 2) {
                int i15 = cwVar.up;
                f2 = (i9 - paddingBottom) - ((i9 - i15) / 2.0f);
                f = paddingTop + ((i9 - i15) / 2.0f);
                f3 = 0.0f;
                float fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < cwVar.tl) {
                }
                int i16 = cwVar.ae;
                paddingLeft += i16;
                i10 -= i16;
            } else {
                if (i13 == 3) {
                    f = paddingTop;
                    f3 = (i9 - cwVar.up) / (cwVar.xt() != 1 ? r7 - 1 : 1.0f);
                    f2 = i9 - paddingBottom;
                } else if (i13 == 4) {
                    int iXt = cwVar.xt();
                    f3 = iXt != 0 ? (i9 - cwVar.up) / iXt : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i9 - paddingBottom) - f6;
                } else if (i13 == 5) {
                    f3 = cwVar.xt() != 0 ? (i9 - cwVar.up) / (r10 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i9 - paddingBottom) - f3;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.cw);
                }
                float fMax2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < cwVar.tl) {
                    int i17 = cwVar.az + i6;
                    View viewCw = cw(i17);
                    if (viewCw == null || viewCw.getVisibility() == 8) {
                        i7 = i6;
                    } else {
                        j jVar2 = (j) viewCw.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) jVar2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) jVar2).bottomMargin;
                        if (r(i17, i6)) {
                            int i18 = this.qv;
                            float f9 = i18;
                            f4 = f7 + f9;
                            i8 = i18;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        int i19 = (i6 != cwVar.tl - 1 || (this.g & 4) <= 0) ? 0 : this.qv;
                        if (!z) {
                            i7 = i6;
                            jVar = jVar2;
                            if (z2) {
                                this.az.j(viewCw, cwVar, false, paddingLeft, Math.round(f5) - viewCw.getMeasuredHeight(), paddingLeft + viewCw.getMeasuredWidth(), Math.round(f5));
                            } else {
                                this.az.j(viewCw, cwVar, false, paddingLeft, Math.round(f4), paddingLeft + viewCw.getMeasuredWidth(), Math.round(f4) + viewCw.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i7 = i6;
                            jVar = jVar2;
                            this.az.j(viewCw, cwVar, true, i10 - viewCw.getMeasuredWidth(), Math.round(f5) - viewCw.getMeasuredHeight(), i10, Math.round(f5));
                        } else {
                            i7 = i6;
                            jVar = jVar2;
                            this.az.j(viewCw, cwVar, true, i10 - viewCw.getMeasuredWidth(), Math.round(f4), i10, Math.round(f4) + viewCw.getMeasuredHeight());
                        }
                        j jVar3 = jVar;
                        float measuredHeight = f4 + viewCw.getMeasuredHeight() + fMax2 + ((ViewGroup.MarginLayoutParams) jVar3).bottomMargin;
                        float measuredHeight2 = f5 - ((viewCw.getMeasuredHeight() + fMax2) + ((ViewGroup.MarginLayoutParams) jVar3).topMargin);
                        if (z2) {
                            cwVar.j(viewCw, 0, i19, 0, i8);
                        } else {
                            cwVar.j(viewCw, 0, i8, 0, i19);
                        }
                        f = measuredHeight;
                        f2 = measuredHeight2;
                    }
                    i6 = i7 + 1;
                }
                int i162 = cwVar.ae;
                paddingLeft += i162;
                i10 -= i162;
            }
            f2 = i5;
            f3 = 0.0f;
            float fMax22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < cwVar.tl) {
            }
            int i1622 = cwVar.ae;
            paddingLeft += i1622;
            i10 -= i1622;
        }
    }

    private void j(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.av.size();
        for (int i3 = 0; i3 < size; i3++) {
            cw cwVar = this.av.get(i3);
            for (int i4 = 0; i4 < cwVar.tl; i4++) {
                int i5 = cwVar.az + i4;
                View viewCw = cw(i5);
                if (viewCw != null && viewCw.getVisibility() != 8) {
                    j jVar = (j) viewCw.getLayoutParams();
                    if (r(i5, i4)) {
                        if (z) {
                            left = viewCw.getRight() + ((ViewGroup.MarginLayoutParams) jVar).rightMargin;
                        } else {
                            left = (viewCw.getLeft() - ((ViewGroup.MarginLayoutParams) jVar).leftMargin) - this.vl;
                        }
                        j(canvas, left, cwVar.xt, cwVar.ae);
                    }
                    if (i4 == cwVar.tl - 1 && (this.oq & 4) > 0) {
                        if (z) {
                            right = (viewCw.getLeft() - ((ViewGroup.MarginLayoutParams) jVar).leftMargin) - this.vl;
                        } else {
                            right = viewCw.getRight() + ((ViewGroup.MarginLayoutParams) jVar).rightMargin;
                        }
                        j(canvas, right, cwVar.xt, cwVar.ae);
                    }
                }
            }
            if (r(i3)) {
                if (z2) {
                    i2 = cwVar.r;
                } else {
                    i2 = cwVar.xt - this.qv;
                }
                xt(canvas, paddingLeft, i2, iMax);
            }
            if (m(i3) && (this.g & 4) > 0) {
                if (z2) {
                    i = cwVar.xt - this.qv;
                } else {
                    i = cwVar.r;
                }
                xt(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void j(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.tl;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.vl + i, i3 + i2);
        this.tl.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int j(View view, int i, int i2) {
        int i3;
        int i4;
        if (j()) {
            i3 = r(i, i2) ? 0 + this.vl : 0;
            if ((this.oq & 4) <= 0) {
                return i3;
            }
            i4 = this.vl;
        } else {
            i3 = r(i, i2) ? 0 + this.qv : 0;
            if ((this.g & 4) <= 0) {
                return i3;
            }
            i4 = this.qv;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public void j(cw cwVar) {
        if (j()) {
            if ((this.oq & 4) > 0) {
                int i = cwVar.up;
                int i2 = this.vl;
                cwVar.up = i + i2;
                cwVar.m += i2;
                return;
            }
            return;
        }
        if ((this.g & 4) > 0) {
            int i3 = cwVar.up;
            int i4 = this.qv;
            cwVar.up = i3 + i4;
            cwVar.m += i4;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public int j(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.flexbox.j
    public void j(View view, int i, int i2, cw cwVar) {
        if (r(i, i2)) {
            if (j()) {
                int i3 = cwVar.up;
                int i4 = this.vl;
                cwVar.up = i3 + i4;
                cwVar.m += i4;
                return;
            }
            int i5 = cwVar.up;
            int i6 = this.qv;
            cwVar.up = i5 + i6;
            cwVar.m += i6;
        }
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.i = cwVar;
    }
}
