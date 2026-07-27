package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.beizi.fusion.widget.ScrollClickView;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends j {
    private Paint ae;
    private String cw;
    private PorterDuffXfermode g;
    private View m;
    private LinearGradient oq;
    private Matrix qv;
    private float r;
    private Paint tl;
    private float up;

    public cw(com.bytedance.adsdk.ugeno.xt.cw cwVar, JSONObject jSONObject) {
        super(cwVar, jSONObject);
        this.m = this.xt.g();
        Paint paint = new Paint();
        this.ae = paint;
        paint.setAntiAlias(true);
        this.m.setLayerType(2, null);
        this.g = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.tl = new Paint();
        this.qv = new Matrix();
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public List<PropertyValuesHolder> cw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.j.up.ALPHA.xt(), 0.0f, 1.0f));
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // com.bytedance.adsdk.ugeno.j.j.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Canvas canvas) {
        byte b2;
        try {
            if (this.xt.b() > 0.0f) {
                int iB = (int) (this.r * this.xt.b());
                int iB2 = (int) (this.up * this.xt.b());
                this.ae.setXfermode(this.g);
                String str = this.cw;
                switch (str.hashCode()) {
                    case -1383228885:
                        b2 = !str.equals("bottom") ? (byte) -1 : (byte) 2;
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            b2 = 3;
                            break;
                        }
                        break;
                    case 3317767:
                        if (str.equals(ScrollClickView.DIR_LEFT)) {
                            b2 = 1;
                            break;
                        }
                        break;
                    case 108511772:
                        if (str.equals(ScrollClickView.DIR_RIGHT)) {
                            b2 = 0;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b2 == 0) {
                    float f = iB;
                    canvas.drawRect(f, 0.0f, this.r, this.up, this.ae);
                    this.qv.setTranslate(f, this.up);
                    this.oq.setLocalMatrix(this.qv);
                    this.tl.setShader(this.oq);
                    if (this.xt.b() <= 1.0f && this.xt.b() > 0.9f) {
                        this.tl.setAlpha((int) (255.0f - (this.xt.b() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, f, this.up, this.tl);
                    return;
                }
                if (b2 == 1) {
                    float f2 = iB;
                    canvas.drawRect(0.0f, 0.0f, this.r - f2, this.up, this.ae);
                    this.qv.setTranslate(this.r - f2, 0.0f);
                    this.oq.setLocalMatrix(this.qv);
                    this.tl.setShader(this.oq);
                    if (this.xt.b() <= 1.0f && this.xt.b() > 0.9f) {
                        this.tl.setAlpha((int) (255.0f - (this.xt.b() * 255.0f)));
                    }
                    float f3 = this.r;
                    canvas.drawRect(f3, this.up, f3 - f2, 0.0f, this.tl);
                    return;
                }
                if (b2 == 2) {
                    float f4 = iB2;
                    canvas.drawRect(0.0f, f4, this.r, this.up, this.ae);
                    this.qv.setTranslate(0.0f, f4);
                    this.oq.setLocalMatrix(this.qv);
                    this.tl.setShader(this.oq);
                    if (this.xt.b() <= 1.0f && this.xt.b() > 0.9f) {
                        this.tl.setAlpha((int) (255.0f - (this.xt.b() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, this.r, f4, this.tl);
                    return;
                }
                if (b2 != 3) {
                    return;
                }
                float f5 = iB2;
                canvas.drawRect(0.0f, 0.0f, this.r, this.up - f5, this.ae);
                this.qv.setTranslate(0.0f, this.up - f5);
                this.oq.setLocalMatrix(this.qv);
                this.tl.setShader(this.oq);
                if (this.xt.b() <= 1.0f && this.xt.b() > 0.9f) {
                    this.tl.setAlpha((int) (255.0f - (this.xt.b() * 255.0f)));
                }
                float f6 = this.r;
                float f7 = this.up;
                canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.tl);
            }
        } catch (Throwable th) {
            vl.r("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void xt() {
        this.cw = this.j.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, ScrollClickView.DIR_LEFT);
    }

    @Override // com.bytedance.adsdk.ugeno.j.j.j
    public void j(int i, int i2) {
        this.r = i;
        this.up = i2;
        String str = this.cw;
        str.hashCode();
        switch (str) {
            case "bottom":
                this.oq = new LinearGradient(0.0f, -this.up, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.oq = new LinearGradient(0.0f, this.up, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.oq = new LinearGradient(this.r, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.oq = new LinearGradient(-this.r, 0.0f, 0.0f, this.up, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }
}
