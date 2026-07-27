package f;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import f.c;

/* JADX INFO: loaded from: classes.dex */
abstract class e extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f9901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9902o;

    static class a extends c.AbstractC0161c {
        int[][] J;

        a(a aVar, e eVar, Resources resources) {
            super(aVar, eVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[f()][];
            }
        }

        int A(int[] iArr) {
            int[][] iArr2 = this.J;
            int iH = h();
            for (int i6 = 0; i6 < iH; i6++) {
                if (StateSet.stateSetMatches(iArr2[i6], iArr)) {
                    return i6;
                }
            }
            return -1;
        }

        @Override // f.c.AbstractC0161c
        public void o(int i6, int i7) {
            super.o(i6, i7);
            int[][] iArr = new int[i7][];
            System.arraycopy(this.J, 0, iArr, 0, i6);
            this.J = iArr;
        }

        @Override // f.c.AbstractC0161c
        abstract void r();

        int z(int[] iArr, Drawable drawable) {
            int iA = a(drawable);
            this.J[iA] = iArr;
            return iA;
        }
    }

    e(a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // f.c
    void h(c.AbstractC0161c abstractC0161c) {
        super.h(abstractC0161c);
        if (abstractC0161c instanceof a) {
            this.f9901n = (a) abstractC0161c;
        }
    }

    int[] j(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i6 = 0;
        for (int i7 = 0; i7 < attributeCount; i7++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i7);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i8 = i6 + 1;
                if (!attributeSet.getAttributeBooleanValue(i7, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i6] = attributeNameResource;
                i6 = i8;
            }
        }
        return StateSet.trimStateSet(iArr, i6);
    }

    @Override // f.c, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f9902o && super.mutate() == this) {
            this.f9901n.r();
            this.f9902o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected abstract boolean onStateChange(int[] iArr);
}
