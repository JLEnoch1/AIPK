package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.kt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m extends ae {
    private final LinearLayout.LayoutParams g;
    private final List<String> oq;
    private final List<TextView> qv;
    private LinearLayout tl;
    private String vl;

    public m(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, Context context) {
        List<g.xt> listCw;
        super(tlVar, tlVar2);
        this.g = new LinearLayout.LayoutParams(-2, -2);
        this.oq = new ArrayList();
        this.qv = new ArrayList();
        com.bytedance.adsdk.lottie.g gVar = ((ae) this).ae;
        if (gVar == null || (listCw = gVar.cw()) == null || listCw.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.tl = linearLayout;
        int i = 0;
        linearLayout.setOrientation(0);
        xt(listCw.get(0).g);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.tl.addView(linearLayout2);
        List<String> listWs = ws();
        while (i < listCw.size()) {
            g.xt xtVar = listCw.get(i);
            TextView textView = new TextView(context);
            j(textView, xtVar, (listWs == null || i >= listWs.size()) ? "" : listWs.get(i));
            int i2 = xtVar.tl;
            if (i2 != 0) {
                this.g.bottomMargin = (int) (i2 * com.bytedance.adsdk.lottie.up.g.j());
                linearLayout2.addView(textView, this.g);
            } else {
                linearLayout2.addView(textView);
            }
            i++;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        j(this.tl, (int) (((ae) this).ae.j() * fJ), (int) (((ae) this).ae.xt() * fJ));
    }

    private void cw(float f) {
        List<g.xt> listCw;
        com.bytedance.adsdk.lottie.g gVar = ((ae) this).ae;
        if (gVar == null || (listCw = gVar.cw()) == null || listCw.size() <= 0) {
            return;
        }
        this.tl.setOrientation(0);
        this.tl.setGravity(17);
        if (this.tl.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.tl.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.tl.removeAllViews();
        if (linearLayout.getChildCount() != listCw.size()) {
            return;
        }
        List<String> listWs = ws();
        this.qv.clear();
        int i = 0;
        while (i < listCw.size()) {
            g.xt xtVar = listCw.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.qv.add(textView);
            j(textView, xtVar, (listWs == null || i >= listWs.size()) ? "" : listWs.get(i));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listCw.size(); i2++) {
            g.xt xtVar2 = listCw.get(i2);
            TextView textView2 = this.qv.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = xtVar2.tl;
            if (i3 != 0) {
                this.g.bottomMargin = (int) (i3 * com.bytedance.adsdk.lottie.up.g.j());
                linearLayout.addView(textView2, this.g);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.tl.setAlpha(f);
        this.tl.addView(linearLayout);
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        j(this.tl, (int) (((ae) this).ae.j() * fJ), (int) (((ae) this).ae.xt() * fJ));
    }

    private void j(TextView textView, g.xt xtVar, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(xtVar.cw)) {
            textView.setTextColor(Color.parseColor(xtVar.cw));
        } else if (!TextUtils.isEmpty(xtVar.r)) {
            textView.setTextColor(Color.parseColor(xtVar.r));
        }
        if (!TextUtils.isEmpty(xtVar.up)) {
            textView.setBackgroundColor(Color.parseColor(xtVar.up));
        }
        if (xtVar.ae == 0) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
        textView.setGravity(17);
        textView.setTextSize(1, xtVar.m);
    }

    private List<String> ws() {
        com.bytedance.adsdk.lottie.tl tlVar;
        kt ktVarCh;
        List<g.xt> listCw;
        if (((ae) this).ae == null || (tlVar = this.xt) == null || (ktVarCh = tlVar.ch()) == null) {
            return null;
        }
        String strR = ((ae) this).ae.r();
        if ((!TextUtils.isEmpty(strR) || !TextUtils.isEmpty(this.vl)) && (listCw = ((ae) this).ae.cw()) != null) {
            String strJ = this.vl;
            if (TextUtils.isEmpty(strJ)) {
                strJ = ktVarCh.j(strR);
            }
            if (!TextUtils.isEmpty(strJ)) {
                int length = strJ.length();
                this.oq.clear();
                for (int i = 0; i < listCw.size(); i++) {
                    g.xt xtVar = listCw.get(i);
                    int iMax = xtVar.j;
                    int iMax2 = xtVar.xt;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.oq.add("");
                    } else {
                        if (listCw.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.oq.add(strJ.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.oq;
            }
        }
        return null;
    }

    private void xt(String str) {
        if (TextUtils.isEmpty(str)) {
            this.tl.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals(ScrollClickView.DIR_LEFT)) {
            this.tl.setGravity(3);
        } else if (str.equals(ScrollClickView.DIR_RIGHT)) {
            this.tl.setGravity(5);
        } else {
            this.tl.setGravity(17);
        }
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.ae, com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        if (this.tl != null) {
            canvas.save();
            canvas.concat(matrix);
            j(i);
            cw(tl());
            this.tl.draw(canvas);
            canvas.restore();
            return;
        }
        super.xt(canvas, matrix, i);
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void j(String str) {
        this.vl = str;
    }
}
