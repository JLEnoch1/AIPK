package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.bytedance.sdk.component.adexpress.dynamic.r.qv;
import com.bytedance.sdk.component.adexpress.widget.AnimationText;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicTextView extends DynamicBaseWidgetImp {
    public DynamicTextView(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        this.tl += 6;
        if (this.vl.c()) {
            AnimationText animationText = new AnimationText(context, this.vl.ae(), this.vl.up(), 1, this.vl.tl());
            this.az = animationText;
            animationText.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.az = textView;
            textView.setIncludeFontPadding(false);
        }
        this.az.setTag(Integer.valueOf(getClickArea()));
        addView(this.az, getWidgetLayoutParams());
    }

    private boolean g() {
        DynamicRootView dynamicRootView = this.ws;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.ws.getRenderRequest().jy() == 4) ? false : true;
    }

    private void oq() {
        int iJ;
        if (TextUtils.equals(this.jy.oq().getType(), "source") || TextUtils.equals(this.jy.oq().getType(), "title") || TextUtils.equals(this.jy.oq().getType(), "text_star")) {
            int[] iArrXt = qv.xt(this.vl.m(), this.vl.up(), true);
            int iJ2 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), this.vl.xt());
            int iJ3 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), this.vl.cw());
            int iJ4 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), this.vl.r());
            int iJ5 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), this.vl.j());
            int iMin = Math.min(iJ2, iJ5);
            if (TextUtils.equals(this.jy.oq().getType(), "source") && (iJ = ((this.tl - ((int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), this.vl.up()))) - iJ2) - iJ5) > 1 && iJ <= iMin * 2) {
                int i = iJ / 2;
                this.az.setPadding(iJ3, iJ2 - i, iJ4, iJ5 - (iJ - i));
                return;
            }
            int i2 = (((iArrXt[1] + iJ2) + iJ5) - this.tl) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.az.setPadding(iJ3, iJ2 - i3, iJ4, iJ5 - (i2 - i3));
            } else if (i2 > iJ2 + iJ5) {
                final int i4 = (i2 - iJ2) - iJ5;
                this.az.setPadding(iJ3, 0, iJ4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), 1.0f)) + 1) {
                    ((TextView) this.az).setTextSize(this.vl.up() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.az).setTextSize(this.vl.up() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTextView.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = DynamicTextView.this.az.getLayoutParams();
                                DynamicTextView dynamicTextView = DynamicTextView.this;
                                layoutParams.height = dynamicTextView.tl + i4;
                                dynamicTextView.az.setLayoutParams(layoutParams);
                                DynamicTextView.this.az.setTranslationY(-i4);
                                ((ViewGroup) DynamicTextView.this.az.getParent()).setClipChildren(false);
                                ((ViewGroup) DynamicTextView.this.az.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iJ2 > iJ5) {
                this.az.setPadding(iJ3, iJ2 - (i2 - iMin), iJ4, iJ5 - iMin);
            } else {
                this.az.setPadding(iJ3, iJ2 - iMin, iJ4, iJ5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.jy.oq().getType(), "fillButton")) {
            this.az.setTextAlignment(2);
            ((TextView) this.az).setGravity(17);
        }
    }

    private void qv() {
        if (this.az instanceof AnimationText) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException e) {
                vl.j(e);
                arrayList.add(text);
            }
            ((AnimationText) this.az).setMaxLines(1);
            ((AnimationText) this.az).setTextColor(this.vl.ae());
            ((AnimationText) this.az).setTextSize(this.vl.up());
            ((AnimationText) this.az).setAnimationText(arrayList);
            ((AnimationText) this.az).setAnimationType(this.vl.n());
            ((AnimationText) this.az).setAnimationDuration(this.vl.gx() * 1000);
            ((AnimationText) this.az).j();
        }
    }

    public String getText() {
        String strM = this.vl.m();
        if (TextUtils.isEmpty(strM)) {
            if (!com.bytedance.sdk.component.adexpress.r.j() && TextUtils.equals(this.jy.oq().getType(), "text_star")) {
                strM = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.r.j() && TextUtils.equals(this.jy.oq().getType(), "score-count")) {
                strM = "6870";
            }
        }
        return (TextUtils.equals(this.jy.oq().getType(), "title") || TextUtils.equals(this.jy.oq().getType(), MediaFormat.KEY_SUBTITLE)) ? strM.replace("\n", "") : strM;
    }

    public void j(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(kt.j(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        int i;
        double d;
        super.tl();
        if (TextUtils.isEmpty(getText())) {
            this.az.setVisibility(4);
            return true;
        }
        if (this.vl.c()) {
            qv();
            return true;
        }
        ((TextView) this.az).setText(this.vl.m());
        ((TextView) this.az).setTextDirection(5);
        this.az.setTextAlignment(this.vl.tl());
        ((TextView) this.az).setTextColor(this.vl.ae());
        ((TextView) this.az).setTextSize(this.vl.up());
        if (this.vl.f()) {
            int iV = this.vl.v();
            if (iV > 0) {
                ((TextView) this.az).setLines(iV);
                ((TextView) this.az).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.az).setMaxLines(1);
            ((TextView) this.az).setGravity(17);
            ((TextView) this.az).setEllipsize(TextUtils.TruncateAt.END);
        }
        tl tlVar = this.jy;
        if (tlVar != null && tlVar.oq() != null) {
            if (com.bytedance.sdk.component.adexpress.r.j() && g() && (TextUtils.equals(this.jy.oq().getType(), "text_star") || TextUtils.equals(this.jy.oq().getType(), "score-count") || TextUtils.equals(this.jy.oq().getType(), "score-count-type-1") || TextUtils.equals(this.jy.oq().getType(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.jy.oq().getType(), "score-count") || TextUtils.equals(this.jy.oq().getType(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (NumberFormatException unused) {
                        i = -1;
                    }
                    if (i < 0) {
                        if (com.bytedance.sdk.component.adexpress.r.j()) {
                            setVisibility(8);
                            return true;
                        }
                        this.az.setVisibility(0);
                    }
                    if (TextUtils.equals(this.jy.oq().getType(), "score-count-type-2")) {
                        ((TextView) this.az).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                        ((TextView) this.az).setGravity(17);
                        return true;
                    }
                    j((TextView) this.az, i, getContext(), "tt_comment_num");
                } catch (Exception unused2) {
                }
            } else if (TextUtils.equals(this.jy.oq().getType(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception e) {
                    vl.r("DynamicStarView applyNativeStyle", e.toString());
                    d = -1.0d;
                }
                if (d < 0.0d || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.r.j()) {
                        setVisibility(8);
                        return true;
                    }
                    this.az.setVisibility(0);
                }
                ((TextView) this.az).setIncludeFontPadding(false);
                ((TextView) this.az).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.jy.oq().getType())) {
                ((TextView) this.az).setText("功能 | 权限 | 隐私");
            } else if (TextUtils.equals(this.jy.oq().getType(), "development-name")) {
                ((TextView) this.az).setText(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.jy.oq().getType(), "app-version")) {
                ((TextView) this.az).setText(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.az).setText(getText());
            }
            this.az.setTextAlignment(this.vl.tl());
            ((TextView) this.az).setGravity(this.vl.g());
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                oq();
            }
        }
        return true;
    }
}
