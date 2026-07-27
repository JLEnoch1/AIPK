package com.bytedance.adsdk.ugeno.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.adsdk.ugeno.m.m;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class r {
    static final /* synthetic */ boolean cw = true;
    int[] j;
    private long[] m;
    private final com.bytedance.adsdk.ugeno.flexbox.j r;
    private boolean[] up;
    long[] xt;

    static class j {
        List<cw> j;
        int xt;

        j() {
        }

        void j() {
            this.j = null;
            this.xt = 0;
        }
    }

    private static class xt implements Comparable<xt> {
        int j;
        int xt;

        private xt() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(xt xtVar) {
            int i = this.xt;
            int i2 = xtVar.xt;
            return i != i2 ? i - i2 : this.j - xtVar.j;
        }

        public String toString() {
            return "Order{order=" + this.xt + ", index=" + this.j + '}';
        }
    }

    r(com.bytedance.adsdk.ugeno.flexbox.j jVar) {
        this.r = jVar;
    }

    private int cw(boolean z) {
        return z ? this.r.getPaddingTop() : this.r.getPaddingStart();
    }

    private int m(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        return z ? xtVar.av() : xtVar.az();
    }

    private int r(boolean z) {
        return z ? this.r.getPaddingBottom() : this.r.getPaddingEnd();
    }

    private int up(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        return z ? xtVar.ws() : xtVar.jy();
    }

    private List<xt> xt(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) this.r.j(i2).getLayoutParams();
            xt xtVar2 = new xt();
            xtVar2.xt = xtVar.cw();
            xtVar2.j = i2;
            arrayList.add(xtVar2);
        }
        return arrayList;
    }

    int j(long j2) {
        return (int) j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] j(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.r.getFlexItemCount();
        List<xt> listXt = xt(flexItemCount);
        xt xtVar = new xt();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.flexbox.xt)) {
            xtVar.xt = 1;
        } else {
            xtVar.xt = ((com.bytedance.adsdk.ugeno.flexbox.xt) layoutParams).cw();
        }
        if (i == -1 || i == flexItemCount || i >= this.r.getFlexItemCount()) {
            xtVar.j = flexItemCount;
        } else {
            xtVar.j = i;
            while (i < flexItemCount) {
                listXt.get(i).j++;
                i++;
            }
        }
        listXt.add(xtVar);
        return j(flexItemCount + 1, listXt, sparseIntArray);
    }

    int xt(long j2) {
        return (int) (j2 >> 32);
    }

    long xt(int i, int i2) {
        return (((long) i) & KeyboardMap.kValueMask) | (((long) i2) << 32);
    }

    private int cw(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        if (z) {
            return xtVar.jy();
        }
        return xtVar.ws();
    }

    private int r(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        if (z) {
            return xtVar.az();
        }
        return xtVar.av();
    }

    private void cw(int i) {
        boolean[] zArr = this.up;
        if (zArr == null) {
            this.up = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.up = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    boolean xt(SparseIntArray sparseIntArray) {
        int flexItemCount = this.r.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewJ = this.r.j(i);
            if (viewJ != null && ((com.bytedance.adsdk.ugeno.flexbox.xt) viewJ.getLayoutParams()).cw() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    void xt(j jVar, int i, int i2) {
        j(jVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<cw>) null);
    }

    private int xt(boolean z) {
        if (z) {
            return this.r.getPaddingEnd();
        }
        return this.r.getPaddingBottom();
    }

    int[] j(SparseIntArray sparseIntArray) {
        int flexItemCount = this.r.getFlexItemCount();
        return j(flexItemCount, xt(flexItemCount), sparseIntArray);
    }

    private int xt(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] j(int i, List<xt> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (xt xtVar : list) {
            int i3 = xtVar.j;
            iArr[i2] = i3;
            sparseIntArray.append(i3, xtVar.xt);
            i2++;
        }
        return iArr;
    }

    private int xt(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        if (z) {
            return xtVar.xt();
        }
        return xtVar.j();
    }

    private void xt(int i, int i2, cw cwVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        int i7 = cwVar.up;
        float f = cwVar.qv;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i7) {
            return;
        }
        float f3 = (i7 - i3) / f;
        cwVar.up = i4 + cwVar.m;
        if (!z) {
            cwVar.ae = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < cwVar.tl) {
            int i10 = cwVar.az + i8;
            View viewXt = this.r.xt(i10);
            if (viewXt == null || viewXt.getVisibility() == 8) {
                i5 = i7;
                i6 = i8;
            } else {
                com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) viewXt.getLayoutParams();
                int flexDirection = this.r.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewXt.getMeasuredHeight();
                    long[] jArr = this.m;
                    if (jArr != null) {
                        measuredHeight = xt(jArr[i10]);
                    }
                    int measuredWidth = viewXt.getMeasuredWidth();
                    long[] jArr2 = this.m;
                    if (jArr2 != null) {
                        measuredWidth = j(jArr2[i10]);
                    }
                    if (this.up[i10] || xtVar.up() <= f2) {
                        i5 = i7;
                        i6 = i8;
                    } else {
                        float fUp = measuredHeight - (xtVar.up() * f3);
                        if (i8 == cwVar.tl - 1) {
                            fUp += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(fUp);
                        if (iRound < xtVar.tl()) {
                            iRound = xtVar.tl();
                            this.up[i10] = true;
                            cwVar.qv -= xtVar.up();
                            i5 = i7;
                            i6 = i8;
                            z2 = true;
                        } else {
                            f4 += fUp - iRound;
                            i5 = i7;
                            i6 = i8;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                        }
                        int iJ = j(i, xtVar, cwVar.jy);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewXt.measure(iJ, iMakeMeasureSpec);
                        measuredWidth = viewXt.getMeasuredWidth();
                        int measuredHeight2 = viewXt.getMeasuredHeight();
                        j(i10, iJ, iMakeMeasureSpec, viewXt);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + xtVar.jy() + xtVar.az() + this.r.j(viewXt));
                    cwVar.up += measuredHeight + xtVar.ws() + xtVar.av();
                } else {
                    i5 = i7;
                    int i11 = i8;
                    int measuredWidth2 = viewXt.getMeasuredWidth();
                    long[] jArr3 = this.m;
                    if (jArr3 != null) {
                        measuredWidth2 = j(jArr3[i10]);
                    }
                    int measuredHeight3 = viewXt.getMeasuredHeight();
                    long[] jArr4 = this.m;
                    if (jArr4 != null) {
                        measuredHeight3 = xt(jArr4[i10]);
                    }
                    if (this.up[i10] || xtVar.up() <= 0.0f) {
                        i6 = i11;
                    } else {
                        float fUp2 = measuredWidth2 - (xtVar.up() * f3);
                        i6 = i11;
                        if (i6 == cwVar.tl - 1) {
                            fUp2 += f4;
                            f4 = 0.0f;
                        }
                        int iRound2 = Math.round(fUp2);
                        if (iRound2 < xtVar.ae()) {
                            iRound2 = xtVar.ae();
                            this.up[i10] = true;
                            cwVar.qv -= xtVar.up();
                            z2 = true;
                        } else {
                            f4 += fUp2 - iRound2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f4 += 1.0f;
                            }
                        }
                        int iXt = xt(i2, xtVar, cwVar.jy);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewXt.measure(iMakeMeasureSpec2, iXt);
                        int measuredWidth3 = viewXt.getMeasuredWidth();
                        int measuredHeight4 = viewXt.getMeasuredHeight();
                        j(i10, iMakeMeasureSpec2, iXt, viewXt);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + xtVar.ws() + xtVar.av() + this.r.j(viewXt));
                    cwVar.up += measuredWidth2 + xtVar.jy() + xtVar.az();
                    iMax = iMax2;
                }
                cwVar.ae = Math.max(cwVar.ae, iMax);
                i9 = iMax;
            }
            i8 = i6 + 1;
            i7 = i5;
            f2 = 0.0f;
        }
        int i12 = i7;
        if (!z2 || i12 == cwVar.up) {
            return;
        }
        xt(i, i2, cwVar, i3, i4, true);
    }

    void j(j jVar, int i, int i2) {
        j(jVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<cw>) null);
    }

    void j(j jVar, int i, int i2, int i3, int i4, int i5, List<cw> list) {
        int i6;
        j jVar2;
        int i7;
        int i8;
        int i9;
        List<cw> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        cw cwVar;
        int i18;
        int i19 = i;
        int i20 = i2;
        int i21 = i5;
        boolean zJ = this.r.j();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<cw> arrayList = list == null ? new ArrayList() : list;
        jVar.j = arrayList;
        boolean z = i21 == -1;
        int iJ = j(zJ);
        int iXt = xt(zJ);
        int iCw = cw(zJ);
        int iR = r(zJ);
        cw cwVar2 = new cw();
        int i22 = i4;
        cwVar2.az = i22;
        int i23 = iXt + iJ;
        cwVar2.up = i23;
        int flexItemCount = this.r.getFlexItemCount();
        boolean z2 = z;
        int i24 = 0;
        int iCombineMeasuredStates = 0;
        int i25 = 0;
        int i26 = Integer.MIN_VALUE;
        while (true) {
            if (i22 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                jVar2 = jVar;
                break;
            }
            View viewXt = this.r.xt(i22);
            if (viewXt == null) {
                if (j(i22, flexItemCount, cwVar2)) {
                    j(arrayList, cwVar2, i22, i24);
                }
            } else if (viewXt.getVisibility() == 8) {
                cwVar2.g++;
                cwVar2.tl++;
                if (j(i22, flexItemCount, cwVar2)) {
                    j(arrayList, cwVar2, i22, i24);
                }
            } else {
                if (viewXt instanceof CompoundButton) {
                    j((CompoundButton) viewXt);
                }
                com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) viewXt.getLayoutParams();
                int i27 = flexItemCount;
                if (xtVar.m() == 4) {
                    cwVar2.ws.add(Integer.valueOf(i22));
                }
                int iJ2 = j(xtVar, zJ);
                if (xtVar.vl() != -1.0f && mode == 1073741824) {
                    iJ2 = Math.round(size * xtVar.vl());
                }
                if (zJ) {
                    int iJ3 = this.r.j(i19, i23 + cw(xtVar, true) + r(xtVar, true), iJ2);
                    i7 = size;
                    i8 = mode;
                    int iXt2 = this.r.xt(i20, iCw + iR + up(xtVar, true) + m(xtVar, true) + i24, xt(xtVar, true));
                    viewXt.measure(iJ3, iXt2);
                    j(i22, iJ3, iXt2, viewXt);
                    i9 = iJ3;
                } else {
                    i7 = size;
                    i8 = mode;
                    int iJ4 = this.r.j(i20, iCw + iR + up(xtVar, false) + m(xtVar, false) + i24, xt(xtVar, false));
                    int iXt3 = this.r.xt(i19, cw(xtVar, false) + i23 + r(xtVar, false), iJ2);
                    viewXt.measure(iJ4, iXt3);
                    j(i22, iJ4, iXt3, viewXt);
                    i9 = iXt3;
                }
                j(viewXt, i22);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewXt.getMeasuredState());
                int i28 = i24;
                int i29 = i23;
                cw cwVar3 = cwVar2;
                int i30 = i22;
                list2 = arrayList;
                int i31 = i9;
                if (j(viewXt, i8, i7, cwVar2.up, r(xtVar, zJ) + j(viewXt, zJ) + cw(xtVar, zJ), xtVar, i30, i25, arrayList.size())) {
                    if (cwVar3.xt() > 0) {
                        if (i30 > 0) {
                            i18 = i30 - 1;
                            cwVar = cwVar3;
                        } else {
                            cwVar = cwVar3;
                            i18 = 0;
                        }
                        j(list2, cwVar, i18, i28);
                        i24 = cwVar.ae + i28;
                    } else {
                        i24 = i28;
                    }
                    if (zJ) {
                        if (xtVar.xt() == -1) {
                            com.bytedance.adsdk.ugeno.flexbox.j jVar3 = this.r;
                            i10 = i2;
                            i22 = i30;
                            view = viewXt;
                            view.measure(i31, jVar3.xt(i10, jVar3.getPaddingTop() + this.r.getPaddingBottom() + xtVar.ws() + xtVar.av() + i24, xtVar.xt()));
                            j(view, i22);
                        } else {
                            i10 = i2;
                            view = viewXt;
                            i22 = i30;
                        }
                    } else {
                        i10 = i2;
                        view = viewXt;
                        i22 = i30;
                        if (xtVar.j() == -1) {
                            com.bytedance.adsdk.ugeno.flexbox.j jVar4 = this.r;
                            view.measure(jVar4.j(i10, jVar4.getPaddingLeft() + this.r.getPaddingRight() + xtVar.jy() + xtVar.az() + i24, xtVar.j()), i31);
                            j(view, i22);
                        }
                    }
                    cwVar2 = new cw();
                    i12 = 1;
                    cwVar2.tl = 1;
                    i11 = i29;
                    cwVar2.up = i11;
                    cwVar2.az = i22;
                    i13 = 0;
                    i14 = Integer.MIN_VALUE;
                } else {
                    i10 = i2;
                    view = viewXt;
                    i22 = i30;
                    cwVar2 = cwVar3;
                    i11 = i29;
                    i12 = 1;
                    cwVar2.tl++;
                    i13 = i25 + 1;
                    i24 = i28;
                    i14 = i26;
                }
                cwVar2.i |= xtVar.r() != 0.0f;
                cwVar2.w |= xtVar.up() != 0.0f;
                int[] iArr = this.j;
                if (iArr != null) {
                    iArr[i22] = list2.size();
                }
                cwVar2.up += j(view, zJ) + cw(xtVar, zJ) + r(xtVar, zJ);
                cwVar2.oq += xtVar.r();
                cwVar2.qv += xtVar.up();
                this.r.j(view, i22, i13, cwVar2);
                int iMax = Math.max(i14, xt(view, zJ) + up(xtVar, zJ) + m(xtVar, zJ) + this.r.j(view));
                cwVar2.ae = Math.max(cwVar2.ae, iMax);
                if (zJ) {
                    if (this.r.getFlexWrap() != 2) {
                        cwVar2.vl = Math.max(cwVar2.vl, view.getBaseline() + xtVar.ws());
                    } else {
                        cwVar2.vl = Math.max(cwVar2.vl, (view.getMeasuredHeight() - view.getBaseline()) + xtVar.av());
                    }
                }
                i15 = i27;
                if (j(i22, i15, cwVar2)) {
                    j(list2, cwVar2, i22, i24);
                    i24 += cwVar2.ae;
                }
                i16 = i5;
                if (i16 == -1 || list2.size() <= 0 || list2.get(list2.size() - i12).av < i16 || i22 < i16 || z2) {
                    i17 = i3;
                } else {
                    i24 = -cwVar2.j();
                    i17 = i3;
                    z2 = true;
                }
                if (i24 > i17 && z2) {
                    jVar2 = jVar;
                    i6 = iCombineMeasuredStates;
                    break;
                }
                i25 = i13;
                i26 = iMax;
                i22++;
                i19 = i;
                flexItemCount = i15;
                i20 = i10;
                i23 = i11;
                arrayList = list2;
                size = i7;
                i21 = i16;
                mode = i8;
            }
            i7 = size;
            i8 = mode;
            i10 = i20;
            i16 = i21;
            list2 = arrayList;
            i11 = i23;
            i15 = flexItemCount;
            i22++;
            i19 = i;
            flexItemCount = i15;
            i20 = i10;
            i23 = i11;
            arrayList = list2;
            size = i7;
            i21 = i16;
            mode = i8;
        }
        jVar2.xt = i6;
    }

    private int xt(int i, com.bytedance.adsdk.ugeno.flexbox.xt xtVar, int i2) {
        com.bytedance.adsdk.ugeno.flexbox.j jVar = this.r;
        int iXt = jVar.xt(i, jVar.getPaddingTop() + this.r.getPaddingBottom() + xtVar.ws() + xtVar.av() + i2, xtVar.xt());
        int size = View.MeasureSpec.getSize(iXt);
        if (size > xtVar.oq()) {
            return View.MeasureSpec.makeMeasureSpec(xtVar.oq(), View.MeasureSpec.getMode(iXt));
        }
        return size < xtVar.tl() ? View.MeasureSpec.makeMeasureSpec(xtVar.tl(), View.MeasureSpec.getMode(iXt)) : iXt;
    }

    void xt(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.r.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        }
        List<cw> flexLinesInternal = this.r.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.r.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).ae = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.r.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    cw cwVar = new cw();
                    cwVar.ae = i5;
                    flexLinesInternal.add(0, cwVar);
                    return;
                }
                if (alignContent == 2) {
                    this.r.setFlexLines(j(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                cw cwVar2 = new cw();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    cwVar2.ae = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    cwVar2.ae = Math.round(size3);
                                }
                                int i6 = cwVar2.ae;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    cwVar2.ae = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    cwVar2.ae = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(cwVar2);
                            }
                            i4++;
                        }
                        this.r.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.r.setFlexLines(j(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    cw cwVar3 = new cw();
                    cwVar3.ae = size5;
                    for (cw cwVar4 : flexLinesInternal) {
                        arrayList2.add(cwVar3);
                        arrayList2.add(cwVar4);
                        arrayList2.add(cwVar3);
                    }
                    this.r.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        cw cwVar5 = flexLinesInternal.get(i4);
                        float f3 = cwVar5.ae + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        cwVar5.ae = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private void j(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) compoundButton.getLayoutParams();
        int iAe = xtVar.ae();
        int iTl = xtVar.tl();
        Drawable drawableJ = com.bytedance.adsdk.ugeno.m.up.j(compoundButton);
        int minimumWidth = drawableJ == null ? 0 : drawableJ.getMinimumWidth();
        int minimumHeight = drawableJ != null ? drawableJ.getMinimumHeight() : 0;
        if (iAe == -1) {
            iAe = minimumWidth;
        }
        xtVar.j(iAe);
        if (iTl == -1) {
            iTl = minimumHeight;
        }
        xtVar.xt(iTl);
    }

    private int j(boolean z) {
        if (z) {
            return this.r.getPaddingStart();
        }
        return this.r.getPaddingTop();
    }

    private int j(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void xt(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - xtVar.jy()) - xtVar.az()) - this.r.j(view), xtVar.ae()), xtVar.g());
        long[] jArr = this.m;
        if (jArr != null) {
            measuredHeight = xt(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        j(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int j(com.bytedance.adsdk.ugeno.flexbox.xt xtVar, boolean z) {
        if (z) {
            return xtVar.j();
        }
        return xtVar.xt();
    }

    private boolean j(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.flexbox.xt xtVar, int i5, int i6, int i7) {
        if (this.r.getFlexWrap() == 0) {
            return false;
        }
        if (xtVar.qv()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.r.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iJ = this.r.j(view, i5, i6);
        if (iJ > 0) {
            i4 += iJ;
        }
        return i2 < i3 + i4;
    }

    private boolean j(int i, int i2, cw cwVar) {
        return i == i2 - 1 && cwVar.xt() != 0;
    }

    private void j(List<cw> list, cw cwVar, int i, int i2) {
        cwVar.jy = i2;
        this.r.j(cwVar);
        cwVar.av = i;
        list.add(cwVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.flexbox.xt r0 = (com.bytedance.adsdk.ugeno.flexbox.xt) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.ae()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.ae()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.g()
            if (r1 <= r3) goto L26
            int r1 = r0.g()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.tl()
            if (r2 >= r5) goto L32
            int r2 = r0.tl()
            goto L3e
        L32:
            int r5 = r0.oq()
            if (r2 <= r5) goto L3d
            int r2 = r0.oq()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.j(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.flexbox.r.j(android.view.View, int):void");
    }

    void j(int i, int i2) {
        j(i, i2, 0);
    }

    void j(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        cw(this.r.getFlexItemCount());
        if (i3 >= this.r.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.r.getFlexDirection();
        int flexDirection2 = this.r.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.r.getLargestMainSize();
            }
            paddingLeft = this.r.getPaddingTop();
            paddingRight = this.r.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.r.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.r.getPaddingLeft();
            paddingRight = this.r.getPaddingRight();
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.j;
        List<cw> flexLinesInternal = this.r.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            cw cwVar = flexLinesInternal.get(i5);
            int i6 = cwVar.up;
            if (i6 < size && cwVar.i) {
                j(i, i2, cwVar, size, i4, false);
            } else if (i6 > size && cwVar.w) {
                xt(i, i2, cwVar, size, i4, false);
            }
        }
    }

    private void j(int i, int i2, cw cwVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        double d;
        int i7;
        double d2;
        float f = cwVar.oq;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = cwVar.up)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        cwVar.up = i4 + cwVar.m;
        if (!z) {
            cwVar.ae = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < cwVar.tl) {
            int i10 = cwVar.az + i8;
            View viewXt = this.r.xt(i10);
            if (viewXt == null || viewXt.getVisibility() == 8) {
                i6 = i5;
            } else {
                com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) viewXt.getLayoutParams();
                int flexDirection = this.r.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewXt.getMeasuredHeight();
                    long[] jArr = this.m;
                    if (jArr != null) {
                        measuredHeight = xt(jArr[i10]);
                    }
                    int measuredWidth = viewXt.getMeasuredWidth();
                    long[] jArr2 = this.m;
                    if (jArr2 != null) {
                        measuredWidth = j(jArr2[i10]);
                    }
                    if (this.up[i10] || xtVar.r() <= f2) {
                        i7 = i5;
                    } else {
                        float fR = measuredHeight + (xtVar.r() * f3);
                        if (i8 == cwVar.tl - 1) {
                            fR += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(fR);
                        if (iRound > xtVar.oq()) {
                            iRound = xtVar.oq();
                            this.up[i10] = true;
                            cwVar.oq -= xtVar.r();
                            i7 = i5;
                            z2 = true;
                        } else {
                            f4 += fR - iRound;
                            i7 = i5;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d2 = d3 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int iJ = j(i, xtVar, cwVar.jy);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewXt.measure(iJ, iMakeMeasureSpec);
                        measuredWidth = viewXt.getMeasuredWidth();
                        int measuredHeight2 = viewXt.getMeasuredHeight();
                        j(i10, iJ, iMakeMeasureSpec, viewXt);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + xtVar.jy() + xtVar.az() + this.r.j(viewXt));
                    cwVar.up += measuredHeight + xtVar.ws() + xtVar.av();
                    i6 = i7;
                } else {
                    int i11 = i5;
                    int measuredWidth2 = viewXt.getMeasuredWidth();
                    long[] jArr3 = this.m;
                    if (jArr3 != null) {
                        measuredWidth2 = j(jArr3[i10]);
                    }
                    int measuredHeight3 = viewXt.getMeasuredHeight();
                    long[] jArr4 = this.m;
                    i6 = i11;
                    if (jArr4 != null) {
                        measuredHeight3 = xt(jArr4[i10]);
                    }
                    if (!this.up[i10] && xtVar.r() > 0.0f) {
                        float fR2 = measuredWidth2 + (xtVar.r() * f3);
                        if (i8 == cwVar.tl - 1) {
                            fR2 += f4;
                            f4 = 0.0f;
                        }
                        int iRound2 = Math.round(fR2);
                        if (iRound2 > xtVar.g()) {
                            iRound2 = xtVar.g();
                            this.up[i10] = true;
                            cwVar.oq -= xtVar.r();
                            z2 = true;
                        } else {
                            f4 += fR2 - iRound2;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d = d4 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int iXt = xt(i2, xtVar, cwVar.jy);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewXt.measure(iMakeMeasureSpec2, iXt);
                        int measuredWidth3 = viewXt.getMeasuredWidth();
                        int measuredHeight4 = viewXt.getMeasuredHeight();
                        j(i10, iMakeMeasureSpec2, iXt, viewXt);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + xtVar.ws() + xtVar.av() + this.r.j(viewXt));
                    cwVar.up += measuredWidth2 + xtVar.jy() + xtVar.az();
                    iMax = iMax2;
                }
                cwVar.ae = Math.max(cwVar.ae, iMax);
                i9 = iMax;
            }
            i8++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i12 = i5;
        if (!z2 || i12 == cwVar.up) {
            return;
        }
        j(i, i2, cwVar, i3, i4, true);
    }

    private int j(int i, com.bytedance.adsdk.ugeno.flexbox.xt xtVar, int i2) {
        com.bytedance.adsdk.ugeno.flexbox.j jVar = this.r;
        int iJ = jVar.j(i, jVar.getPaddingLeft() + this.r.getPaddingRight() + xtVar.jy() + xtVar.az() + i2, xtVar.j());
        int size = View.MeasureSpec.getSize(iJ);
        if (size > xtVar.g()) {
            return View.MeasureSpec.makeMeasureSpec(xtVar.g(), View.MeasureSpec.getMode(iJ));
        }
        return size < xtVar.ae() ? View.MeasureSpec.makeMeasureSpec(xtVar.ae(), View.MeasureSpec.getMode(iJ)) : iJ;
    }

    private List<cw> j(List<cw> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        cw cwVar = new cw();
        cwVar.ae = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(cwVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(cwVar);
            }
        }
        return arrayList;
    }

    void j() {
        j(0);
    }

    void j(int i) {
        View viewXt;
        if (i >= this.r.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.r.getFlexDirection();
        if (this.r.getAlignItems() == 4) {
            int[] iArr = this.j;
            List<cw> flexLinesInternal = this.r.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                cw cwVar = flexLinesInternal.get(i2);
                int i3 = cwVar.tl;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = cwVar.az + i4;
                    if (i4 < this.r.getFlexItemCount() && (viewXt = this.r.xt(i5)) != null && viewXt.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) viewXt.getLayoutParams();
                        if (xtVar.m() == -1 || xtVar.m() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                xt(viewXt, cwVar.ae, i5);
                            } else {
                                j(viewXt, cwVar.ae, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (cw cwVar2 : this.r.getFlexLinesInternal()) {
            for (Integer num : cwVar2.ws) {
                View viewXt2 = this.r.xt(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    xt(viewXt2, cwVar2.ae, num.intValue());
                } else {
                    j(viewXt2, cwVar2.ae, num.intValue());
                }
            }
        }
    }

    private void j(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - xtVar.ws()) - xtVar.av()) - this.r.j(view), xtVar.tl()), xtVar.oq());
        long[] jArr = this.m;
        if (jArr != null) {
            measuredWidth = j(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        j(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    void j(View view, cw cwVar, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) view.getLayoutParams();
        int alignItems = this.r.getAlignItems();
        if (xtVar.m() != -1) {
            alignItems = xtVar.m();
        }
        int i5 = cwVar.ae;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.r.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - xtVar.av(), i3, i6 - xtVar.av());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + xtVar.ws(), i3, (i4 - i5) + view.getMeasuredHeight() + xtVar.ws());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + xtVar.ws()) - xtVar.av()) / 2;
                if (this.r.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.r.getFlexWrap() != 2) {
                    int iMax = Math.max(cwVar.vl - view.getBaseline(), xtVar.ws());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((cwVar.vl - view.getMeasuredHeight()) + view.getBaseline(), xtVar.av());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.r.getFlexWrap() != 2) {
            view.layout(i, i2 + xtVar.ws(), i3, i4 + xtVar.ws());
        } else {
            view.layout(i, i2 - xtVar.av(), i3, i4 - xtVar.av());
        }
    }

    void j(View view, cw cwVar, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.flexbox.xt xtVar = (com.bytedance.adsdk.ugeno.flexbox.xt) view.getLayoutParams();
        int alignItems = this.r.getAlignItems();
        if (xtVar.m() != -1) {
            alignItems = xtVar.m();
        }
        int i5 = cwVar.ae;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - xtVar.az(), i2, ((i3 + i5) - view.getMeasuredWidth()) - xtVar.az(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + xtVar.jy(), i2, (i3 - i5) + view.getMeasuredWidth() + xtVar.jy(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + m.j(marginLayoutParams)) - m.xt(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + xtVar.jy(), i2, i3 + xtVar.jy(), i4);
        } else {
            view.layout(i - xtVar.az(), i2, i3 - xtVar.az(), i4);
        }
    }

    private void j(int i, int i2, int i3, View view) {
        long[] jArr = this.xt;
        if (jArr != null) {
            jArr[i] = xt(i2, i3);
        }
        long[] jArr2 = this.m;
        if (jArr2 != null) {
            jArr2[i] = xt(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
