package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.ArrayRow;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class Chain {
    private static final boolean DEBUG = false;

    Chain() {
    }

    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i) {
        int i2;
        ChainHead[] chainHeadArr;
        int i3;
        if (i == 0) {
            i2 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i3 = 0;
        } else {
            i2 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            ChainHead chainHead = chainHeadArr[i4];
            chainHead.define();
            if (!constraintWidgetContainer.optimizeFor(4)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            } else if (!Optimizer.applyChainOptimized(constraintWidgetContainer, linearSystem, i, i3, chainHead)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e A[PHI: r8 r15
      0x003e: PHI (r8v3 boolean) = (r8v1 boolean), (r8v32 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r15v3 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[PHI: r8 r15
      0x0040: PHI (r8v30 boolean) = (r8v1 boolean), (r8v32 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r15v33 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:24:0x003c, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0137  */
    /* JADX WARN: Type inference failed for: r35v0, types: [androidx.constraintlayout.solver.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [androidx.constraintlayout.solver.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        ConstraintWidget constraintWidget2;
        float f;
        int size;
        ArrayList<ConstraintWidget> arrayList;
        int i4;
        float f2;
        int i5;
        boolean z4;
        ConstraintWidget constraintWidget3;
        boolean z5;
        int i6;
        ConstraintWidget constraintWidget4 = chainHead.mFirst;
        ConstraintWidget constraintWidget5 = chainHead.mLast;
        ConstraintWidget constraintWidget6 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget7 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget8 = chainHead.mHead;
        float f3 = chainHead.mTotalWeight;
        boolean z6 = constraintWidgetContainer.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            int i7 = constraintWidget8.mHorizontalChainStyle;
            z = i7 == 0;
            z2 = i7 == 1;
            z3 = i7 == 2;
        } else {
            int i8 = constraintWidget8.mVerticalChainStyle;
            z = i8 == 0;
            z2 = i8 == 1;
            if (i8 == 2) {
            }
        }
        boolean z7 = z2;
        boolean z8 = false;
        boolean z9 = z;
        ?? r8 = constraintWidget4;
        while (true) {
            if (z8) {
                break;
            }
            ConstraintAnchor constraintAnchor3 = r8.mListAnchors[i2];
            int i9 = (z6 || z3) ? 1 : 4;
            int margin = constraintAnchor3.getMargin();
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && r8 != constraintWidget4) {
                margin += constraintAnchor4.getMargin();
            }
            int i10 = margin;
            if (z3 && r8 != constraintWidget4 && r8 != constraintWidget6) {
                f2 = f3;
                z4 = z8;
                i5 = 6;
            } else if (z9 && z6) {
                f2 = f3;
                z4 = z8;
                i5 = 4;
            } else {
                f2 = f3;
                i5 = i9;
                z4 = z8;
            }
            ConstraintAnchor constraintAnchor5 = constraintAnchor3.mTarget;
            if (constraintAnchor5 != null) {
                if (r8 == constraintWidget6) {
                    z5 = z9;
                    constraintWidget3 = constraintWidget8;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i10, 5);
                } else {
                    constraintWidget3 = constraintWidget8;
                    z5 = z9;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i10, 6);
                }
                linearSystem.addEquality(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i10, i5);
            } else {
                constraintWidget3 = constraintWidget8;
                z5 = z9;
            }
            if (z6) {
                if (r8.getVisibility() == 8 || r8.mListDimensionBehaviors[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r8.mListAnchors;
                    i6 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i2 + 1].mSolverVariable, constraintAnchorArr[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r8.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i6, 6);
            }
            ConstraintAnchor constraintAnchor6 = r8.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor6 != null) {
                ConstraintWidget constraintWidget9 = constraintAnchor6.mOwner;
                ConstraintAnchor constraintAnchor7 = constraintWidget9.mListAnchors[i2].mTarget;
                if (constraintAnchor7 != null && constraintAnchor7.mOwner == r8) {
                    obj = constraintWidget9;
                }
            }
            if (obj != null) {
                r8 = obj;
                z8 = z4;
            } else {
                z8 = true;
            }
            f3 = f2;
            z9 = z5;
            constraintWidget8 = constraintWidget3;
            r8 = r8;
        }
        ConstraintWidget constraintWidget10 = constraintWidget8;
        float f4 = f3;
        boolean z10 = z9;
        if (constraintWidget7 != null) {
            int i11 = i2 + 1;
            ConstraintAnchor constraintAnchor8 = constraintWidget5.mListAnchors[i11].mTarget;
            if (constraintAnchor8 != null) {
                ConstraintAnchor constraintAnchor9 = constraintWidget7.mListAnchors[i11];
                linearSystem.addLowerThan(constraintAnchor9.mSolverVariable, constraintAnchor8.mSolverVariable, -constraintAnchor9.getMargin(), 5);
            }
        }
        if (z6) {
            int i12 = i2 + 1;
            SolverVariable solverVariable5 = constraintWidgetContainer.mListAnchors[i12].mSolverVariable;
            ConstraintAnchor constraintAnchor10 = constraintWidget5.mListAnchors[i12];
            linearSystem.addGreaterThan(solverVariable5, constraintAnchor10.mSolverVariable, constraintAnchor10.getMargin(), 6);
        }
        ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f5 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f4 : chainHead.mWidgetsMatchCount;
            float f6 = 0.0f;
            ConstraintWidget constraintWidget11 = null;
            int i13 = 0;
            float f7 = 0.0f;
            while (i13 < size) {
                ConstraintWidget constraintWidget12 = arrayList2.get(i13);
                float f8 = constraintWidget12.mWeight[i];
                if (f8 < f6) {
                    if (chainHead.mHasComplexMatchWeights) {
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget12.mListAnchors;
                        linearSystem.addEquality(constraintAnchorArr2[i2 + 1].mSolverVariable, constraintAnchorArr2[i2].mSolverVariable, 0, 4);
                        arrayList = arrayList2;
                        i4 = size;
                        i13++;
                        size = i4;
                        arrayList2 = arrayList;
                        f6 = 0.0f;
                    } else {
                        f8 = 1.0f;
                    }
                }
                if (f8 == 0.0f) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget12.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr3[i2 + 1].mSolverVariable, constraintAnchorArr3[i2].mSolverVariable, 0, 6);
                    arrayList = arrayList2;
                    i4 = size;
                    i13++;
                    size = i4;
                    arrayList2 = arrayList;
                    f6 = 0.0f;
                } else {
                    if (constraintWidget11 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget11.mListAnchors;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i2].mSolverVariable;
                        int i14 = i2 + 1;
                        SolverVariable solverVariable7 = constraintAnchorArr4[i14].mSolverVariable;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget12.mListAnchors;
                        arrayList = arrayList2;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i2].mSolverVariable;
                        SolverVariable solverVariable9 = constraintAnchorArr5[i14].mSolverVariable;
                        i4 = size;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f7, f5, f8, solverVariable6, solverVariable7, solverVariable8, solverVariable9);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    } else {
                        arrayList = arrayList2;
                        i4 = size;
                    }
                    constraintWidget11 = constraintWidget12;
                    f7 = f8;
                    i13++;
                    size = i4;
                    arrayList2 = arrayList;
                    f6 = 0.0f;
                }
            }
        }
        if (constraintWidget6 != null && (constraintWidget6 == constraintWidget7 || z3)) {
            ConstraintAnchor constraintAnchor11 = constraintWidget4.mListAnchors[i2];
            int i15 = i2 + 1;
            ConstraintAnchor constraintAnchor12 = constraintWidget5.mListAnchors[i15];
            ConstraintAnchor constraintAnchor13 = constraintAnchor11.mTarget;
            SolverVariable solverVariable10 = constraintAnchor13 != null ? constraintAnchor13.mSolverVariable : null;
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
            SolverVariable solverVariable11 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
            if (constraintWidget6 == constraintWidget7) {
                ConstraintAnchor[] constraintAnchorArr6 = constraintWidget6.mListAnchors;
                ConstraintAnchor constraintAnchor15 = constraintAnchorArr6[i2];
                constraintAnchor12 = constraintAnchorArr6[i15];
                constraintAnchor11 = constraintAnchor15;
            }
            if (solverVariable10 != null && solverVariable11 != null) {
                if (i == 0) {
                    f = constraintWidget10.mHorizontalBiasPercent;
                } else {
                    f = constraintWidget10.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor11.mSolverVariable, solverVariable10, constraintAnchor11.getMargin(), f, solverVariable11, constraintAnchor12.mSolverVariable, constraintAnchor12.getMargin(), 5);
            }
        } else if (z10 && constraintWidget6 != null) {
            int i16 = chainHead.mWidgetsMatchCount;
            boolean z11 = i16 > 0 && chainHead.mWidgetsCount == i16;
            ConstraintWidget constraintWidget13 = constraintWidget6;
            ConstraintWidget constraintWidget14 = constraintWidget13;
            while (constraintWidget13 != null) {
                ConstraintWidget constraintWidget15 = constraintWidget13.mNextChainWidget[i];
                while (constraintWidget15 != null && constraintWidget15.getVisibility() == 8) {
                    constraintWidget15 = constraintWidget15.mNextChainWidget[i];
                }
                if (constraintWidget15 != null || constraintWidget13 == constraintWidget7) {
                    ConstraintAnchor constraintAnchor16 = constraintWidget13.mListAnchors[i2];
                    SolverVariable solverVariable12 = constraintAnchor16.mSolverVariable;
                    ConstraintAnchor constraintAnchor17 = constraintAnchor16.mTarget;
                    SolverVariable solverVariable13 = constraintAnchor17 != null ? constraintAnchor17.mSolverVariable : null;
                    if (constraintWidget14 != constraintWidget13) {
                        solverVariable13 = constraintWidget14.mListAnchors[i2 + 1].mSolverVariable;
                    } else if (constraintWidget13 == constraintWidget6 && constraintWidget14 == constraintWidget13) {
                        ConstraintAnchor constraintAnchor18 = constraintWidget4.mListAnchors[i2].mTarget;
                        solverVariable13 = constraintAnchor18 != null ? constraintAnchor18.mSolverVariable : null;
                    }
                    int margin2 = constraintAnchor16.getMargin();
                    int i17 = i2 + 1;
                    int margin3 = constraintWidget13.mListAnchors[i17].getMargin();
                    if (constraintWidget15 != null) {
                        constraintAnchor2 = constraintWidget15.mListAnchors[i2];
                        solverVariable3 = constraintAnchor2.mSolverVariable;
                        solverVariable4 = constraintWidget13.mListAnchors[i17].mSolverVariable;
                    } else {
                        constraintAnchor2 = constraintWidget5.mListAnchors[i17].mTarget;
                        solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.mSolverVariable : null;
                        solverVariable4 = constraintWidget13.mListAnchors[i17].mSolverVariable;
                    }
                    if (constraintAnchor2 != null) {
                        margin3 += constraintAnchor2.getMargin();
                    }
                    if (constraintWidget14 != null) {
                        margin2 += constraintWidget14.mListAnchors[i17].getMargin();
                    }
                    if (solverVariable12 == null || solverVariable13 == null || solverVariable3 == null || solverVariable4 == null) {
                        constraintWidget2 = constraintWidget15;
                    } else {
                        if (constraintWidget13 == constraintWidget6) {
                            margin2 = constraintWidget6.mListAnchors[i2].getMargin();
                        }
                        int i18 = margin2;
                        constraintWidget2 = constraintWidget15;
                        linearSystem.addCentering(solverVariable12, solverVariable13, i18, 0.5f, solverVariable3, solverVariable4, constraintWidget13 == constraintWidget7 ? constraintWidget7.mListAnchors[i17].getMargin() : margin3, z11 ? 6 : 4);
                    }
                }
                if (constraintWidget13.getVisibility() != 8) {
                    constraintWidget14 = constraintWidget13;
                }
                constraintWidget13 = constraintWidget2;
            }
        } else if (z7 && constraintWidget6 != null) {
            int i19 = chainHead.mWidgetsMatchCount;
            boolean z12 = i19 > 0 && chainHead.mWidgetsCount == i19;
            ConstraintWidget constraintWidget16 = constraintWidget6;
            ConstraintWidget constraintWidget17 = constraintWidget16;
            while (constraintWidget16 != null) {
                ConstraintWidget constraintWidget18 = constraintWidget16.mNextChainWidget[i];
                while (constraintWidget18 != null && constraintWidget18.getVisibility() == 8) {
                    constraintWidget18 = constraintWidget18.mNextChainWidget[i];
                }
                if (constraintWidget16 != constraintWidget6 && constraintWidget16 != constraintWidget7 && constraintWidget18 != null) {
                    ConstraintWidget constraintWidget19 = constraintWidget18 == constraintWidget7 ? null : constraintWidget18;
                    ConstraintAnchor constraintAnchor19 = constraintWidget16.mListAnchors[i2];
                    SolverVariable solverVariable14 = constraintAnchor19.mSolverVariable;
                    ConstraintAnchor constraintAnchor20 = constraintAnchor19.mTarget;
                    if (constraintAnchor20 != null) {
                        SolverVariable solverVariable15 = constraintAnchor20.mSolverVariable;
                    }
                    int i20 = i2 + 1;
                    SolverVariable solverVariable16 = constraintWidget17.mListAnchors[i20].mSolverVariable;
                    int margin4 = constraintAnchor19.getMargin();
                    int margin5 = constraintWidget16.mListAnchors[i20].getMargin();
                    if (constraintWidget19 != null) {
                        constraintAnchor = constraintWidget19.mListAnchors[i2];
                        solverVariable2 = constraintAnchor.mSolverVariable;
                        ConstraintAnchor constraintAnchor21 = constraintAnchor.mTarget;
                        solverVariable = constraintAnchor21 != null ? constraintAnchor21.mSolverVariable : null;
                    } else {
                        ConstraintAnchor constraintAnchor22 = constraintWidget16.mListAnchors[i20];
                        ConstraintAnchor constraintAnchor23 = constraintAnchor22.mTarget;
                        SolverVariable solverVariable17 = constraintAnchor23 != null ? constraintAnchor23.mSolverVariable : null;
                        solverVariable = constraintAnchor22.mSolverVariable;
                        constraintAnchor = constraintAnchor23;
                        solverVariable2 = solverVariable17;
                    }
                    if (constraintAnchor != null) {
                        margin5 += constraintAnchor.getMargin();
                    }
                    int i21 = margin5;
                    int margin6 = constraintWidget17.mListAnchors[i20].getMargin() + margin4;
                    int i22 = z12 ? 6 : 4;
                    if (solverVariable14 == null || solverVariable16 == null || solverVariable2 == null || solverVariable == null) {
                        constraintWidget = constraintWidget19;
                    } else {
                        constraintWidget = constraintWidget19;
                        linearSystem.addCentering(solverVariable14, solverVariable16, margin6, 0.5f, solverVariable2, solverVariable, i21, i22);
                    }
                    constraintWidget18 = constraintWidget;
                }
                if (constraintWidget16.getVisibility() != 8) {
                    constraintWidget17 = constraintWidget16;
                }
                constraintWidget16 = constraintWidget18;
            }
            ConstraintAnchor constraintAnchor24 = constraintWidget6.mListAnchors[i2];
            ConstraintAnchor constraintAnchor25 = constraintWidget4.mListAnchors[i2].mTarget;
            int i23 = i2 + 1;
            ConstraintAnchor constraintAnchor26 = constraintWidget7.mListAnchors[i23];
            ConstraintAnchor constraintAnchor27 = constraintWidget5.mListAnchors[i23].mTarget;
            if (constraintAnchor25 == null) {
                i3 = 5;
            } else if (constraintWidget6 != constraintWidget7) {
                i3 = 5;
                linearSystem.addEquality(constraintAnchor24.mSolverVariable, constraintAnchor25.mSolverVariable, constraintAnchor24.getMargin(), 5);
            } else {
                i3 = 5;
                if (constraintAnchor27 != null) {
                    linearSystem.addCentering(constraintAnchor24.mSolverVariable, constraintAnchor25.mSolverVariable, constraintAnchor24.getMargin(), 0.5f, constraintAnchor26.mSolverVariable, constraintAnchor27.mSolverVariable, constraintAnchor26.getMargin(), 5);
                }
            }
            if (constraintAnchor27 != null && constraintWidget6 != constraintWidget7) {
                linearSystem.addEquality(constraintAnchor26.mSolverVariable, constraintAnchor27.mSolverVariable, -constraintAnchor26.getMargin(), i3);
            }
        }
        if ((z10 || z7) && constraintWidget6 != null) {
            ConstraintAnchor[] constraintAnchorArr7 = constraintWidget6.mListAnchors;
            ConstraintAnchor constraintAnchor28 = constraintAnchorArr7[i2];
            int i24 = i2 + 1;
            ConstraintAnchor constraintAnchor29 = constraintWidget7.mListAnchors[i24];
            ConstraintAnchor constraintAnchor30 = constraintAnchor28.mTarget;
            SolverVariable solverVariable18 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : null;
            ConstraintAnchor constraintAnchor31 = constraintAnchor29.mTarget;
            ?? r5 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : 0;
            if (constraintWidget5 != constraintWidget7) {
                ConstraintAnchor constraintAnchor32 = constraintWidget5.mListAnchors[i24].mTarget;
                r5 = constraintAnchor32 != null ? constraintAnchor32.mSolverVariable : null;
            }
            if (constraintWidget6 == constraintWidget7) {
                constraintAnchor29 = constraintAnchorArr7[i24];
            }
            if (solverVariable18 == null || r5 == 0) {
                return;
            }
            linearSystem.addCentering(constraintAnchor28.mSolverVariable, solverVariable18, constraintAnchor28.getMargin(), 0.5f, r5, constraintAnchor29.mSolverVariable, constraintWidget7.mListAnchors[i24].getMargin(), 5);
        }
    }
}
