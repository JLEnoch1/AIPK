package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.internal.view.SupportMenu;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.ae;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.r.tl;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    Paint j;
    private int m;
    private int r;
    private int up;
    Path xt = new Path();
    Path cw = new Path();

    public j() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
    }

    public void j(Canvas canvas, xt xtVar, View view) {
        int iIntValue;
        int iIntValue2;
        String str;
        float[] fArrXt;
        if (xtVar.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null) {
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrXt = ae.xt(str);
                    } catch (Exception unused) {
                        fArrXt = null;
                    }
                } catch (Exception unused2) {
                    str = "";
                }
                if (str.startsWith("#")) {
                    this.j.setColor(Color.parseColor(str));
                    this.j.setAlpha(90);
                } else if (fArrXt != null) {
                    this.j.setColor(tl.j(fArrXt[3] * (1.0f - xtVar.getRippleValue()), fArrXt[0] / 256.0f, fArrXt[1] / 256.0f, fArrXt[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            canvas.drawCircle(this.r, this.up, Math.min(r1, r4) * 2 * xtVar.getRippleValue(), this.j);
        }
        if (xtVar.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.xt.reset();
            try {
                iIntValue2 = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue2 = 0;
            }
            if (iIntValue2 >= 0) {
                int shineValue = ((int) ((((this.r * 4) + (iIntValue2 * 2)) + (this.up * 2)) * xtVar.getShineValue())) - ((this.up * 2) + iIntValue2);
                float f = shineValue;
                int i = this.up;
                this.j.setShader(new LinearGradient(f, 0.0f, ((iIntValue2 + i) / 2) + shineValue, i / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.j.setStrokeWidth(this.r * 2);
                Path path = this.cw;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i2 = shineValue + iIntValue2;
                canvas.drawLine(f, 0.0f, i2 + r1, this.up, this.j);
            }
        }
        if (xtVar.getMarqueeValue() != 0.0f) {
            try {
                iIntValue = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                this.xt.reset();
                this.xt.moveTo(0.0f, 0.0f);
                this.xt.lineTo(this.r * 2, 0.0f);
                this.xt.lineTo(this.r * 2, this.up * 2);
                this.xt.lineTo(0.0f, this.up * 2);
                this.xt.lineTo(0.0f, 0.0f);
                this.j.setShader(new LinearGradient(0.0f, 0.0f, this.r * 2, this.up * 2, new int[]{(int) (xtVar.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - xtVar.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.j.setColor(SupportMenu.CATEGORY_MASK);
                this.j.setStyle(Paint.Style.STROKE);
                this.j.setStrokeWidth(iIntValue);
                canvas.drawPath(this.xt, this.j);
            }
        }
    }

    public void j(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.m * f);
        view.setTranslationX((r1 - r6) / 2);
        if (view instanceof DynamicImageView) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i).setTranslationX((-(this.m - layoutParams.width)) / 2);
                i++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void j(View view, int i, int i2) {
        String str;
        this.r = i / 2;
        this.up = i2 / 2;
        if (this.m == 0 && view.getLayoutParams().width > 0) {
            this.m = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.cw.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i2 / 2, i2 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if (ScrollClickView.DIR_RIGHT.equals(str)) {
            view.setPivotX(this.r * 2);
            view.setPivotY(this.up);
        } else if (ScrollClickView.DIR_LEFT.equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.up);
        } else {
            view.setPivotX(this.r);
            view.setPivotY(this.up);
        }
    }
}
