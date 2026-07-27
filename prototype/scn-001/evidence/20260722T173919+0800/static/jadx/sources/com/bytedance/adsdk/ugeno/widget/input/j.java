package com.bytedance.adsdk.ugeno.widget.input;

import android.content.Context;
import android.text.TextUtils;
import android.widget.EditText;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes2.dex */
public class j extends cw<EditText> {
    private int d;
    private int j;
    private int ll;
    private float oy;
    private int px;
    private int qe;
    private String tk;
    private String wi;
    private String xw;
    private String yl;

    public j(Context context) {
        super(context);
        this.j = 1;
        this.qe = Integer.MAX_VALUE;
        this.d = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int qv(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1034364087: goto L33;
                case 3556653: goto L29;
                case 96619420: goto L1f;
                case 106642798: goto L15;
                case 1216985755: goto Lb;
                default: goto La;
            }
        La:
            goto L3d
        Lb:
            java.lang.String r0 = "password"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3d
            r5 = 0
            goto L3e
        L15:
            java.lang.String r0 = "phone"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3d
            r5 = 1
            goto L3e
        L1f:
            java.lang.String r0 = "email"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3d
            r5 = 3
            goto L3e
        L29:
            java.lang.String r0 = "text"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3d
            r5 = 4
            goto L3e
        L33:
            java.lang.String r0 = "number"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3d
            r5 = 2
            goto L3e
        L3d:
            r5 = -1
        L3e:
            if (r5 == 0) goto L4c
            if (r5 == r3) goto L4b
            if (r5 == r2) goto L4a
            if (r5 == r1) goto L47
            return r3
        L47:
            r5 = 32
            return r5
        L4a:
            return r2
        L4b:
            return r1
        L4c:
            r5 = 128(0x80, float:1.8E-43)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.widget.input.j.qv(java.lang.String):int");
    }

    private int vl(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 17;
            case "left":
                return 3;
            case "right":
                return 5;
            default:
                return 2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public EditText j() {
        UGEditText uGEditText = new UGEditText(this.xt);
        uGEditText.j(this);
        return uGEditText;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        ((EditText) this.up).setInputType(this.j);
        ((EditText) this.up).setText(this.wi);
        ((EditText) this.up).setTextSize(1, this.oy);
        ((EditText) this.up).setTextColor(this.ll);
        ((EditText) this.up).setLines(this.px);
        ((EditText) this.up).setMaxLines(this.qe);
        ((EditText) this.up).setGravity(this.d);
        ((EditText) this.up).setHint(this.tk);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "textAlign":
                this.d = vl(str2);
                break;
            case "textColor":
                this.ll = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case "textStyle":
                this.yl = str2;
                break;
            case "textSize":
                this.oy = Float.parseFloat(str2);
                break;
            case "hint":
                this.tk = str2;
                break;
            case "text":
                this.wi = str2;
                break;
            case "lines":
                this.px = Integer.parseInt(str2);
                break;
            case "maxLines":
                this.qe = Integer.parseInt(str2);
                break;
            case "ellipsize":
                this.xw = str2;
                break;
            case "inputType":
                this.j = qv(str2);
                break;
        }
    }
}
