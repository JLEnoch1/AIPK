package com.bytedance.adsdk.ugeno.j.j;

import android.animation.PropertyValuesHolder;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.beizi.fusion.widget.ScrollClickView;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.j.j.cw.j(android.graphics.Canvas):void");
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
