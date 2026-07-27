package com.bytedance.sdk.openadsdk.core.xt.j;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    public xt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.j
    public int j(Map<String, Object> map, cw cwVar) {
        return !xt(this.r) ? 1 : 0;
    }

    public boolean xt(View view) {
        if (view != null && this.j != null) {
            String strValueOf = String.valueOf(view.getTag(2097610717));
            if (view.getTag(2097610717) != null && !TextUtils.isEmpty(strValueOf)) {
                if (AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK.equals(strValueOf)) {
                    return this.cw.up();
                }
                return true;
            }
            Context context = this.xt;
            if (context == null) {
                context = v.getContext();
            }
            if (j(view, context)) {
                return this.j.nd() != 1 || this.cw.up();
            }
            if (this.j.n() == 1 && !this.cw.up()) {
                return false;
            }
        }
        return true;
    }

    public xt(n nVar, Context context) {
        this.j = nVar;
        this.xt = context;
    }

    public boolean j(View view, Context context) {
        int id = view.getId();
        List<Integer> listQv = this.cw.qv();
        if (listQv != null && listQv.size() == 0) {
            listQv.add(2114387836);
            listQv.add(2114387870);
            listQv.add(2114387639);
            listQv.add(2114387472);
            listQv.add(2114387474);
            listQv.add(2114387962);
            listQv.add(2114387631);
        }
        return listQv != null && listQv.contains(Integer.valueOf(id));
    }

    public boolean j(View view, Point point) {
        int i;
        int i2;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                Context context = this.xt;
                if (context == null) {
                    context = v.getContext();
                }
                if (j(childAt, context)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    int i4 = point.x;
                    int i5 = iArr[0];
                    return i4 >= i5 && i4 <= i5 + childAt.getWidth() && (i = point.y) >= (i2 = iArr[1]) && i <= i2 + childAt.getHeight();
                }
                if (j(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }
}
