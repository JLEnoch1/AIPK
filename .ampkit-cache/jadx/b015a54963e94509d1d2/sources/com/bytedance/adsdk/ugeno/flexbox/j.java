package com.bytedance.adsdk.ugeno.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface j {
    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<cw> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    int j(int i, int i2, int i3);

    int j(View view);

    int j(View view, int i, int i2);

    View j(int i);

    void j(View view, int i, int i2, cw cwVar);

    void j(cw cwVar);

    boolean j();

    void setFlexLines(List<cw> list);

    int xt(int i, int i2, int i3);

    View xt(int i);
}
