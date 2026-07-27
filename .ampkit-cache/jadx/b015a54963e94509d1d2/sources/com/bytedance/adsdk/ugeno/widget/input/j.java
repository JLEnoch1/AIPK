package com.bytedance.adsdk.ugeno.widget.input;

import android.content.Context;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.core.app.NotificationCompat;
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
    */
    private int qv(String str) {
        byte b2;
        switch (str.hashCode()) {
            case -1034364087:
                b2 = !str.equals("number") ? (byte) -1 : (byte) 2;
                break;
            case 3556653:
                if (str.equals("text")) {
                    b2 = 4;
                    break;
                }
                break;
            case 96619420:
                if (str.equals(NotificationCompat.CATEGORY_EMAIL)) {
                    b2 = 3;
                    break;
                }
                break;
            case 106642798:
                if (str.equals("phone")) {
                    b2 = 1;
                    break;
                }
                break;
            case 1216985755:
                if (str.equals("password")) {
                    b2 = 0;
                    break;
                }
                break;
        }
        if (b2 == 0) {
            return 128;
        }
        if (b2 == 1) {
            return 3;
        }
        if (b2 != 2) {
            return b2 != 3 ? 1 : 32;
        }
        return 2;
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
