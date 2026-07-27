package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.w;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.res.up;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class BannerExpressBackupView extends BackupView {
    private static w[] jy = {new w(1, 6.4f, 640, 100), new w(3, 1.2f, 600, 500)};
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw av;
    private NativeExpressView az;
    private int i;
    private TextView kt;
    private TextView mi;
    private ImageView tj;
    private w w;
    private View ws;

    public BannerExpressBackupView(Context context) {
        super(context);
        this.i = 1;
        this.j = context;
    }

    private void cw(int i) {
        if (i == 1) {
            r();
            this.ws.setBackgroundColor(0);
        } else {
            cw();
            this.ws.setBackgroundColor(-1);
        }
    }

    private void r() {
        int i = this.w.j;
        if (i == 2 || i == 3) {
            TextView textView = this.mi;
            if (textView != null) {
                textView.setTextColor(-1);
            }
            TextView textView2 = this.kt;
            if (textView2 != null) {
                textView2.setTextColor(-1);
            }
        } else {
            TextView textView3 = this.mi;
            if (textView3 != null) {
                textView3.setTextColor(-1);
            }
        }
        if (this.tj != null) {
            kt.j(getContext(), "tt_dislike_icon_night", this.tj);
        }
    }

    private void xt() {
        float fCw = (this.ae * 1.0f) / ed.cw(this.j, 50.0f);
        float f = this.ae * 1.0f;
        int i = this.m;
        if (f / i > 0.21875f) {
            fCw = (i * 1.0f) / ed.cw(this.j, 320.0f);
        }
        View viewNd = up.nd(this.j);
        this.ws = viewNd;
        addView(viewNd);
        this.tj = (ImageView) this.ws.findViewById(2114387860);
        ImageView imageView = (ImageView) this.ws.findViewById(2114387937);
        this.mi = (TextView) this.ws.findViewById(2114387946);
        TextView textView = (TextView) this.ws.findViewById(2114387800);
        TTRatingBar tTRatingBar = (TTRatingBar) this.ws.findViewById(2114387897);
        TextView textView2 = (TextView) this.ws.findViewById(2114387639);
        this.mi.setTextSize(2, ed.xt(this.j, r5.getTextSize()) * fCw);
        textView.setTextSize(2, ed.xt(this.j, textView.getTextSize()) * fCw);
        textView2.setTextSize(2, ed.xt(this.j, textView2.getTextSize()) * fCw);
        TextView textView3 = (TextView) this.ws.findViewById(2114387664);
        this.tj.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.up();
            }
        });
        ed.j(textView3, this.xt, 27, 11);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.ig()).j(imageView);
        this.mi.setText(getTitle());
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (ed.cw(this.j, 45.0f) * fCw);
            layoutParams.height = (int) (ed.cw(this.j, 45.0f) * fCw);
        }
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView2.setText(this.xt.sf());
        }
        int iUp = this.xt.by() != null ? this.xt.by().up() : 4;
        textView.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iUp)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iUp);
        tTRatingBar.setStarImageWidth(ed.cw(this.j, 15.0f) * fCw);
        tTRatingBar.setStarImageHeight(ed.cw(this.j, 14.0f) * fCw);
        tTRatingBar.setStarImagePadding(ed.cw(this.j, 4.0f));
        tTRatingBar.j();
        j((View) this, true);
        j((View) textView2, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView, com.bytedance.sdk.component.adexpress.theme.j
    public void b_(int i) {
        super.b_(i);
        cw(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void j(View view, int i, x xVar) {
        if (this.az != null) {
            if (i == 1 || i == 2) {
                View viewFindViewById = this.ws.findViewById(2114387860);
                if (i == 1) {
                    this.az.getClickListener().xt(viewFindViewById);
                } else {
                    this.az.getClickCreativeListener().xt(viewFindViewById);
                }
            }
            this.az.j(view, i, xVar);
        }
    }

    private void cw() {
        int i = this.w.j;
        if (i != 2 && i != 3) {
            TextView textView = this.mi;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#FF333333"));
            }
            if (this.tj != null) {
                kt.j(getContext(), "tt_dislike_icon", this.tj);
                return;
            }
            return;
        }
        TextView textView2 = this.mi;
        if (textView2 != null) {
            textView2.setTextColor(Color.parseColor("#FFAEAEAE"));
        }
        TextView textView3 = this.kt;
        if (textView3 != null) {
            textView3.setTextColor(Color.parseColor("#3E3E3E"));
        }
        if (this.tj != null) {
            this.tj.setImageDrawable(up.ol(this.j));
        }
    }

    void j(n nVar, NativeExpressView nativeExpressView, com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar) {
        setBackgroundColor(-1);
        this.xt = nVar;
        this.az = nativeExpressView;
        this.av = cwVar;
        this.up = "banner_ad";
        nativeExpressView.addView(this, new ViewGroup.LayoutParams(-2, -2));
        int iG = uf.g(this.xt);
        this.tl = iG;
        xt(iG);
        j();
        cw(oq.i().q());
    }

    private void j() {
        this.w = j(this.az.getExpectExpressWidth(), this.az.getExpectExpressHeight());
        if (this.az.getExpectExpressWidth() > 0 && this.az.getExpectExpressHeight() > 0) {
            this.m = ed.cw(this.j, this.az.getExpectExpressWidth());
            this.ae = ed.cw(this.j, this.az.getExpectExpressHeight());
        } else {
            int iR = ed.r(this.j);
            this.m = iR;
            this.ae = Float.valueOf(iR / this.w.cw).intValue();
        }
        int i = this.m;
        if (i > 0 && i > ed.r(this.j)) {
            this.m = ed.r(this.j);
            this.ae = Float.valueOf(this.ae * (ed.r(this.j) / this.m)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.m, this.ae);
        }
        layoutParams.width = this.m;
        layoutParams.height = this.ae;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        w wVar = this.w;
        int i2 = wVar.j;
        if (i2 != 1 && i2 == 3) {
            j(wVar);
        } else {
            xt();
        }
    }

    private void j(ImageView imageView) {
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(0)).j(imageView);
        if (com.bytedance.sdk.openadsdk.up.j.r(this.xt)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), com.bytedance.sdk.openadsdk.up.j.g(this.xt), com.bytedance.sdk.openadsdk.up.j.oq(this.xt));
            upieImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            com.bytedance.sdk.openadsdk.up.j.j(imageView, upieImageView);
        }
    }

    private void j(w wVar) {
        View viewJ;
        float fCw = (this.ae * 1.0f) / ed.cw(this.j, 250.0f);
        View viewRh = up.rh(this.j);
        this.ws = viewRh;
        addView(viewRh);
        FrameLayout frameLayout = (FrameLayout) this.ws.findViewById(2114387778);
        this.tj = (ImageView) this.ws.findViewById(2114387860);
        ImageView imageView = (ImageView) this.ws.findViewById(2114387942);
        ImageView imageView2 = (ImageView) this.ws.findViewById(2114387937);
        this.mi = (TextView) this.ws.findViewById(2114387946);
        this.kt = (TextView) this.ws.findViewById(2114387926);
        TextView textView = (TextView) this.ws.findViewById(2114387933);
        TextView textView2 = (TextView) this.ws.findViewById(2114387639);
        ed.j((TextView) this.ws.findViewById(2114387664), this.xt);
        LinearLayout linearLayout = (LinearLayout) this.ws.findViewById(2114387877);
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (ed.cw(this.j, 45.0f) * fCw);
            layoutParams.height = (int) (ed.cw(this.j, 45.0f) * fCw);
        }
        this.mi.setTextSize(2, ed.xt(this.j, r8.getTextSize()) * fCw);
        this.kt.setTextSize(2, ed.xt(this.j, r8.getTextSize()) * fCw);
        textView.setTextSize(2, ed.xt(this.j, textView.getTextSize()) * fCw);
        textView2.setTextSize(2, ed.xt(this.j, textView2.getTextSize()) * fCw);
        try {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            float f = fCw - 1.0f;
            if (f > 0.0f) {
                layoutParams2.topMargin = ed.cw(this.j, f * 8.0f);
            }
            ((RelativeLayout.LayoutParams) textView2.getLayoutParams()).setMargins(0, (int) (ed.cw(this.j, 16.0f) * fCw), 0, 0);
        } catch (Throwable unused) {
        }
        this.tj.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.up();
            }
        });
        int iCw = ed.cw(this.j, 15.0f);
        ed.j(this.tj, iCw, iCw, iCw, iCw);
        if (ln.ws(this.xt) != null && (viewJ = j(this.az)) != null) {
            int i = (this.m * 406) / 600;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i, (i * 9) / 16);
            int i2 = wVar.xt;
            if (i2 == 1) {
                int i3 = (this.m * 406) / 600;
                layoutParams3 = new FrameLayout.LayoutParams(i3, (i3 * 9) / 16);
            } else if (i2 == 2) {
                layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            } else if (i2 == 3) {
                int i4 = (this.ae * 188) / 260;
                layoutParams3 = new FrameLayout.LayoutParams((i4 * 16) / 9, i4);
            } else if (i2 == 4) {
                int i5 = (this.m * FaceEnvironment.VALUE_CROP_WIDTH) / 690;
                layoutParams3 = new FrameLayout.LayoutParams(i5, (i5 * 9) / 16);
            }
            layoutParams3.gravity = 17;
            frameLayout.addView(viewJ, 0, layoutParams3);
            ed.j((View) imageView, 8);
        } else {
            j(imageView);
            ed.j((View) imageView, 0);
        }
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.ig()).j(imageView2);
        textView.setText(getNameOrSource());
        this.mi.setText(String.format(Locale.getDefault(), "%s提供的广告", getNameOrSource()));
        this.kt.setText(getDescription());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView2.setText(this.xt.sf());
        }
        j((View) this, true);
        j((View) textView2, true);
        j(frameLayout);
    }

    private w j(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 300.0d) / 600.0d) ? jy[1] : jy[0];
        } catch (Throwable unused) {
            return jy[0];
        }
    }
}
