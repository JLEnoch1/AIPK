package com.bytedance.sdk.openadsdk.core.nativeexpress;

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
import androidx.core.view.ViewCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeDrawVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.bytedance.sdk.openadsdk.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
class jy extends BackupView {
    private static w[] jy = {new w(2, 3.0241935f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 124), new w(3, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new w(4, 1.4044944f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 267), new w(16, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new w(5, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300), new w(15, 1.25f, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, 300)};
    private NativeExpressView av;
    private View az;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw i;
    private ImageView kt;
    private TextView mi;
    private TextView w;
    private int ws;

    jy(Context context) {
        super(context);
        this.j = context;
    }

    private void ae() {
        View viewQb = com.bytedance.sdk.openadsdk.res.up.qb(this.j);
        this.az = viewQb;
        addView(viewQb);
        this.az.findViewById(2114387740).setVisibility(0);
        this.az.findViewById(2114387955).setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) this.az.findViewById(2114387965);
        ImageView imageView = (ImageView) this.az.findViewById(2114387919);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        TextView textView = (TextView) this.az.findViewById(2114387861);
        TextView textView2 = (TextView) this.az.findViewById(2114387862);
        TextView textView3 = (TextView) this.az.findViewById(2114387639);
        TextView textView4 = (TextView) this.az.findViewById(2114387914);
        TTRatingBar tTRatingBar = (TTRatingBar) this.az.findViewById(2114387880);
        ed.j((TextView) this.az.findViewById(2114387623), this.xt);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.ig()).j(imageView);
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        int iUp = this.xt.by() != null ? this.xt.by().up() : 4;
        textView4.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iUp)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iUp);
        tTRatingBar.setStarImageWidth(ed.cw(this.j, 15.0f));
        tTRatingBar.setStarImageHeight(ed.cw(this.j, 14.0f));
        tTRatingBar.setStarImagePadding(ed.cw(this.j, 4.0f));
        tTRatingBar.j();
        textView.setText(getNameOrSource());
        textView2.setText(getTitle());
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView3.setText(this.xt.sf());
        }
        View viewJ = j(this.av);
        if (viewJ != null) {
            int i = (this.m * 123) / MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS;
            frameLayout.removeAllViews();
            frameLayout.addView(viewJ, new ViewGroup.LayoutParams(i, (i * 16) / 9));
        }
        j(this, false);
        j(textView3, true);
    }

    private void cw(int i) {
        w wVarR = r(this.xt.ve());
        this.m = ed.cw(this.j, this.av.getExpectExpressWidth());
        this.ae = ed.cw(this.j, this.av.getExpectExpressHeight());
        if (this.m <= 0) {
            this.m = ed.r(this.j);
        }
        if (this.ae <= 0) {
            this.ae = Float.valueOf(this.m / wVarR.cw).intValue();
        }
        int i2 = this.m;
        if (i2 > 0 && i2 > ed.r(this.j)) {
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
        if (i == 9) {
            this.up = "draw_ad";
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt)) {
                qv();
                return;
            } else {
                tl();
                return;
            }
        }
        this.up = "embeded_ad";
        int iVe = this.xt.ve();
        if (iVe == 2) {
            cw();
            return;
        }
        if (iVe == 3) {
            m();
            return;
        }
        if (iVe == 4) {
            r();
            return;
        }
        if (iVe == 5) {
            g();
            return;
        }
        if (iVe == 15) {
            ae();
            return;
        }
        if (iVe == 16) {
            oq();
            return;
        }
        if (iVe == 131) {
            oq();
        } else if (iVe != 166) {
            oq();
        } else {
            vl();
        }
    }

    private void g() {
        View viewHl = com.bytedance.sdk.openadsdk.res.up.hl(this.j);
        this.az = viewHl;
        addView(viewHl);
        FrameLayout frameLayout = (FrameLayout) this.az.findViewById(2114387740);
        frameLayout.setVisibility(0);
        this.az.findViewById(2114387955).setVisibility(8);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        TextView textView = (TextView) this.az.findViewById(2114387639);
        ed.j((TextView) this.az.findViewById(2114387664), this.xt);
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView.setText(this.xt.sf());
        }
        View viewJ = j(this.av);
        if (viewJ != null) {
            frameLayout.removeAllViews();
            int i = this.m;
            frameLayout.addView(viewJ, new ViewGroup.LayoutParams(i, (i * 9) / 16));
        }
        j(this, false);
        j(textView, true);
    }

    private com.bytedance.sdk.openadsdk.core.xt.j jy() {
        Context context = this.j;
        n nVar = this.xt;
        String str = this.up;
        final com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(context, nVar, str, uf.xt(str)) { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.8
            @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
                if (view == null) {
                    super.j(view, qvVar);
                    return;
                }
                HashMap map = new HashMap();
                map.put("click_live_element", view.getTag());
                ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
                super.j(view, qvVar);
            }
        };
        cw cwVar = new cw() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.9
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.cw
            public void j(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
                try {
                    xVar.j().put("click_extra_map", ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).up());
                } catch (JSONException unused) {
                }
                jy.this.j(view, i, xVar);
            }
        };
        com.bytedance.sdk.openadsdk.core.xt.j.xt.j jVar2 = (com.bytedance.sdk.openadsdk.core.xt.j.xt.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.xt.j.class);
        if (jVar2 != null) {
            jVar2.j(cwVar);
            jVar2.j(2);
        }
        return jVar;
    }

    private void m() {
        View viewHl = com.bytedance.sdk.openadsdk.res.up.hl(this.j);
        this.az = viewHl;
        addView(viewHl);
        this.az.findViewById(2114387740).setVisibility(8);
        this.az.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.az.findViewById(2114387942);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        TextView textView = (TextView) this.az.findViewById(2114387639);
        ed.j((TextView) this.az.findViewById(2114387664), this.xt);
        imageView.setAdjustViewBounds(true);
        imageView.setMaxHeight(this.ae);
        j(imageView);
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView.setText(this.xt.sf());
        }
        j(this, false);
        j(textView, true);
    }

    private void oq() {
        View viewQb = com.bytedance.sdk.openadsdk.res.up.qb(this.j);
        this.az = viewQb;
        addView(viewQb);
        this.az.findViewById(2114387740).setVisibility(8);
        this.az.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.az.findViewById(2114387942);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        TextView textView = (TextView) this.az.findViewById(2114387639);
        ed.j((TextView) this.az.findViewById(2114387664), this.xt);
        j(imageView);
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView.setText(this.xt.sf());
        }
        j(this, false);
        j(textView, true);
    }

    private void qv() {
        String strValueOf;
        String strValueOf2;
        if (this.xt == null) {
            return;
        }
        View viewZ = com.bytedance.sdk.openadsdk.res.up.z(this.j);
        this.az = viewZ;
        addView(viewZ);
        FrameLayout frameLayout = (FrameLayout) this.az.findViewById(2114387771);
        TextView textView = (TextView) this.az.findViewById(2114387905);
        View view = (RelativeLayout) this.az.findViewById(2114387656);
        RoundImageView roundImageView = (RoundImageView) this.az.findViewById(2114387824);
        RelativeLayout relativeLayout = (RelativeLayout) this.az.findViewById(2114387783);
        TextView textView2 = (TextView) this.az.findViewById(2114387774);
        TextView textView3 = (TextView) this.az.findViewById(2114387625);
        TextView textView4 = (TextView) this.az.findViewById(2114387901);
        ImageView imageView = (ImageView) this.az.findViewById(2114387887);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt)) {
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(this.xt);
            if (TextUtils.isEmpty(strG) || roundImageView == null) {
                ed.j((View) relativeLayout, 8);
            } else {
                ed.j((View) relativeLayout, 0);
                com.bytedance.sdk.openadsdk.g.xt.j(strG).j(roundImageView);
            }
            if (textView != null) {
                textView.setText(com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.xt));
            }
            if (textView2 != null) {
                int iR = com.bytedance.sdk.openadsdk.core.tj.ed.r(this.xt);
                if (iR < 0) {
                    textView2.setVisibility(4);
                    ed.j((View) imageView, 4);
                } else {
                    String strJ = com.bytedance.sdk.component.utils.kt.j(this.j, "tt_live_fans_text");
                    if (iR > 10000) {
                        strValueOf2 = (iR / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iR);
                    }
                    textView2.setText(String.format(strJ, strValueOf2));
                }
            }
            if (textView3 != null) {
                int iUp = com.bytedance.sdk.openadsdk.core.tj.ed.up(this.xt);
                if (iUp < 0) {
                    ed.j((View) imageView, 4);
                    textView3.setVisibility(4);
                } else {
                    String strJ2 = com.bytedance.sdk.component.utils.kt.j(this.j, "tt_live_watch_text");
                    if (iUp > 10000) {
                        strValueOf = (iUp / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iUp);
                    }
                    textView3.setText(String.format(strJ2, strValueOf));
                }
            }
            if (textView4 != null) {
                textView4.setText(com.bytedance.sdk.openadsdk.core.tj.ed.m(this.xt));
            }
            View viewJ = j(this.av);
            if (viewJ != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(viewJ, new ViewGroup.LayoutParams(-1, -1));
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVarJy = jy();
            j(roundImageView, jVarJy, "click_live_avata");
            j(textView, jVarJy, "click_live_author_nickname");
            j(textView2, jVarJy, "click_live_author_follower_count");
            j(textView3, jVarJy, "click_live_author_following_count");
            j(textView4, jVarJy, "click_live_author_description");
            j(frameLayout, jVarJy, "click_live_feed");
            j(view, jVarJy, "click_live_button");
        }
    }

    private w r(int i) {
        w[] wVarArr = jy;
        w wVar = wVarArr[0];
        try {
            for (w wVar2 : wVarArr) {
                if (wVar2.j == i) {
                    return wVar2;
                }
            }
            return wVar;
        } catch (Throwable unused) {
            return wVar;
        }
    }

    private void tl() {
        View viewHh = com.bytedance.sdk.openadsdk.res.up.hh(this.j);
        this.az = viewHh;
        addView(viewHh);
        FrameLayout frameLayout = (FrameLayout) this.az.findViewById(2114387740);
        ImageView imageView = (ImageView) this.az.findViewById(2114387942);
        TextView textView = (TextView) this.az.findViewById(2114387926);
        TextView textView2 = (TextView) this.az.findViewById(2114387946);
        TextView textView3 = (TextView) this.az.findViewById(2114387639);
        TextView textView4 = (TextView) this.az.findViewById(2114387664);
        textView.setText(getDescription());
        textView2.setText(getTitle());
        ed.j(textView4, this.xt);
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView3.setText(this.xt.sf());
        }
        if (n.xt(this.xt)) {
            imageView.setVisibility(8);
        } else {
            j(imageView);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        View viewJ = j(this.av);
        NativeExpressView nativeExpressView = this.av;
        if ((nativeExpressView instanceof NativeExpressVideoView) && (viewJ instanceof NativeVideoTsView)) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) nativeExpressView;
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) viewJ;
            nativeVideoTsView.setVideoAdLoadListener(nativeExpressVideoView);
            nativeVideoTsView.setVideoAdInteractionListener(nativeExpressVideoView);
        }
        if (viewJ != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(viewJ, new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.az.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        j(textView2, false);
        j(textView, false);
        j(textView3, true);
    }

    private void up(int i) {
        if (i == 1) {
            xt();
            this.az.setBackgroundColor(0);
            if (this.kt != null) {
                com.bytedance.sdk.component.utils.kt.j(getContext(), "tt_dislike_icon_night", this.kt);
                return;
            }
            return;
        }
        j();
        this.az.setBackgroundColor(-1);
        if (this.kt != null) {
            com.bytedance.sdk.component.utils.kt.j(getContext(), "tt_dislike_icon2", this.kt);
        }
    }

    private void vl() {
        String strValueOf;
        String strValueOf2;
        if (this.xt == null) {
            return;
        }
        View viewB = com.bytedance.sdk.openadsdk.res.up.b(this.j);
        this.az = viewB;
        addView(viewB);
        FrameLayout frameLayout = (FrameLayout) this.az.findViewById(2114387627);
        TextView textView = (TextView) this.az.findViewById(2114387833);
        TextView textView2 = (TextView) this.az.findViewById(2114387943);
        View view = (TextView) this.az.findViewById(2114387867);
        RoundImageView roundImageView = (RoundImageView) this.az.findViewById(2114387908);
        RelativeLayout relativeLayout = (RelativeLayout) this.az.findViewById(2114387857);
        TextView textView3 = (TextView) this.az.findViewById(2114387628);
        TextView textView4 = (TextView) this.az.findViewById(2114387678);
        TextView textView5 = (TextView) this.az.findViewById(2114387709);
        ImageView imageView = (ImageView) this.az.findViewById(2114387887);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt)) {
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(this.xt);
            if (TextUtils.isEmpty(strG) || roundImageView == null) {
                ed.j((View) relativeLayout, 8);
            } else {
                ed.j((View) relativeLayout, 0);
                com.bytedance.sdk.openadsdk.g.xt.j(strG).j(roundImageView);
            }
            if (textView2 != null) {
                textView2.setText(com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.xt));
            }
            if (textView3 != null) {
                int iR = com.bytedance.sdk.openadsdk.core.tj.ed.r(this.xt);
                if (iR < 0) {
                    textView3.setVisibility(4);
                    ed.j((View) imageView, 4);
                } else {
                    String strJ = com.bytedance.sdk.component.utils.kt.j(this.j, "tt_live_fans_text");
                    if (iR > 10000) {
                        strValueOf2 = (iR / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iR);
                    }
                    textView3.setText(String.format(strJ, strValueOf2));
                }
            }
            if (textView4 != null) {
                int iUp = com.bytedance.sdk.openadsdk.core.tj.ed.up(this.xt);
                if (iUp < 0) {
                    textView4.setVisibility(4);
                    ed.j((View) imageView, 4);
                } else {
                    String strJ2 = com.bytedance.sdk.component.utils.kt.j(this.j, "tt_live_watch_text");
                    if (iUp > 10000) {
                        strValueOf = (iUp / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iUp);
                    }
                    textView4.setText(String.format(strJ2, strValueOf));
                }
            }
            if (textView != null) {
                textView.setText(com.bytedance.sdk.openadsdk.core.tj.ed.m(this.xt));
            }
            View viewJ = j(this.av);
            if (viewJ != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(viewJ, new ViewGroup.LayoutParams(-1, -1));
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVarJy = jy();
            j(roundImageView, jVarJy, "click_live_avata");
            j(textView2, jVarJy, "click_live_author_nickname");
            j(textView3, jVarJy, "click_live_author_follower_count");
            j(textView4, jVarJy, "click_live_author_following_count");
            j(textView, jVarJy, "click_live_author_description");
            j(frameLayout, jVarJy, "click_live_feed");
            j(view, jVarJy, "click_live_button");
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    jy.this.up();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView, com.bytedance.sdk.component.adexpress.theme.j
    public void b_(int i) {
        super.b_(i);
        up(i);
    }

    void j(n nVar, NativeExpressView nativeExpressView, com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar) {
        setBackgroundColor(-1);
        this.xt = nVar;
        this.av = nativeExpressView;
        this.i = cwVar;
        int iG = uf.g(nVar);
        this.ws = iG;
        xt(iG);
        int iTl = uf.tl(this.xt);
        cw(iTl);
        up(com.bytedance.sdk.openadsdk.core.oq.i().q());
        int i = iTl != 9 ? -2 : -1;
        this.av.addView(this, new ViewGroup.LayoutParams(i, i));
    }

    public void xt() {
        TextView textView = this.w;
        if (textView == null || this.mi == null) {
            return;
        }
        textView.setTextColor(-1);
        this.mi.setTextColor(-1);
    }

    private void r() {
        View viewE = com.bytedance.sdk.openadsdk.res.up.e(this.j);
        this.az = viewE;
        addView(viewE);
        ImageView imageView = (ImageView) this.az.findViewById(2114387701);
        ImageView imageView2 = (ImageView) this.az.findViewById(2114387698);
        ImageView imageView3 = (ImageView) this.az.findViewById(2114387696);
        ImageView imageView4 = (ImageView) this.az.findViewById(2114387937);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        TextView textView = (TextView) this.az.findViewById(2114387639);
        ed.j((TextView) this.az.findViewById(2114387664), this.xt);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(0)).j(imageView);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(1)).j(imageView2);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(2)).j(imageView3);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.ig()).j(imageView4);
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        if (!TextUtils.isEmpty(this.xt.sf())) {
            textView.setText(this.xt.sf());
        }
        j(this, false);
        j(textView, true);
    }

    private void j(ImageView imageView) {
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(0)).j(imageView);
        if (com.bytedance.sdk.openadsdk.up.j.r(this.xt)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), com.bytedance.sdk.openadsdk.up.j.g(this.xt), com.bytedance.sdk.openadsdk.up.j.oq(this.xt));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            com.bytedance.sdk.openadsdk.up.j.j(imageView, upieImageView);
        }
    }

    private void j(View view, TextView textView, n nVar) {
        if (view == null || textView == null) {
            return;
        }
        if (nVar == null) {
            view.setVisibility(0);
            return;
        }
        if (TextUtils.isEmpty(nVar.ek())) {
            view.setVisibility(0);
            textView.setVisibility(8);
            ed.j(view, nVar);
        } else {
            view.setVisibility(8);
            textView.setVisibility(0);
            ed.j(textView, nVar);
        }
    }

    private void j(View view, com.bytedance.sdk.openadsdk.core.xt.xt xtVar, String str) {
        if (view == null || xtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        view.setTag(str);
        view.setOnClickListener(xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void j(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        NativeExpressView nativeExpressView = this.av;
        if (nativeExpressView != null) {
            if (i == 1 && nativeExpressView.getClickListener() != null) {
                this.av.getClickListener().xt(this.kt);
            }
            if (i == 2 && this.av.getClickCreativeListener() != null) {
                this.av.getClickCreativeListener().xt(this.kt);
            }
            this.av.j(view, i, xVar);
        }
    }

    private void cw() {
        View viewN = com.bytedance.sdk.openadsdk.res.up.n(this.j);
        this.az = viewN;
        addView(viewN);
        ImageView imageView = (ImageView) this.az.findViewById(2114387942);
        this.kt = (ImageView) this.az.findViewById(2114387860);
        this.mi = (TextView) this.az.findViewById(2114387926);
        this.w = (TextView) this.az.findViewById(2114387946);
        j((LinearLayout) this.az.findViewById(2114387666), (TextView) this.az.findViewById(2114387664), this.xt);
        j(imageView);
        this.mi.setText(getDescription());
        this.w.setText(getTitle());
        this.kt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.jy.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                jy.this.up();
            }
        });
        j(this, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected NativeVideoTsView j(Context context, n nVar, String str, boolean z, boolean z2) {
        if ("draw_ad".equals(str)) {
            return new NativeDrawVideoTsView(context, nVar, str, z, z2);
        }
        return new NativeVideoTsView(context, nVar, str, z, z2);
    }

    public void j() {
        if (this.w == null || this.mi == null) {
            return;
        }
        int iVe = this.xt.ve();
        if (iVe != 2) {
            if (iVe != 3) {
                if (iVe == 4) {
                    this.w.setTextColor(Color.parseColor("#FF3E3E3E"));
                    this.mi.setTextColor(Color.parseColor("#FF3E3E3E"));
                    return;
                } else if (iVe != 5 && iVe != 15 && iVe != 16) {
                    return;
                }
            }
            this.w.setTextColor(Color.parseColor("#FF222222"));
            this.mi.setTextColor(Color.parseColor("#FF505050"));
            return;
        }
        this.w.setTextColor(Color.parseColor("#FFBCBCBC"));
        this.mi.setTextColor(Color.parseColor("#FF999999"));
    }
}
