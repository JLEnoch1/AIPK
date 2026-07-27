package com.luck.picture.lib;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import defpackage.jv2;
import defpackage.s11;
import defpackage.yg;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureSelectorWeChatStyleActivity extends PictureSelectorActivity {
    private RelativeLayout T;

    private void k1() {
        this.u.setVisibility(8);
        this.s.setVisibility(8);
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_wechat_style_selector;
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    public void E() {
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        this.r.setBackgroundResource(R.drawable.picture_send_button_default_bg);
        this.T.setBackgroundResource(R.drawable.picture_album_bg);
        this.r.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
        int iB = yg.b(getContext(), R.attr.picture_bottom_bg);
        RelativeLayout relativeLayout = this.D;
        if (iB == 0) {
            iB = ContextCompat.getColor(getContext(), R.color.picture_color_grey);
        }
        relativeLayout.setBackgroundColor(iB);
        this.M.setTextColor(ContextCompat.getColor(this, R.color.picture_color_white));
        this.n.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.picture_icon_wechat_down));
        if (this.f13038a.O) {
            this.M.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
        }
        super.E();
        k1();
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    protected void F() {
        super.F();
        this.T = (RelativeLayout) findViewById(R.id.rlAlbum);
        this.r.setOnClickListener(this);
        this.r.setText(getString(R.string.picture_send));
        this.v.setTextSize(16.0f);
        this.M.setTextSize(16.0f);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        boolean z = pictureSelectionConfig.o == 1 && pictureSelectionConfig.f13112c;
        this.r.setVisibility(z ? 8 : 0);
        this.r.setOnClickListener(this);
        if (this.T.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.T.getLayoutParams();
            if (z) {
                layoutParams.addRule(14);
            } else {
                layoutParams.addRule(1, R.id.pictureLeftBack);
            }
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity
    protected void P0(List<LocalMedia> list) {
        super.P0(list);
        l1(list);
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity
    protected void k0(List<LocalMedia> list) {
        int size = list.size();
        if (!(size != 0)) {
            this.r.setEnabled(false);
            this.r.setSelected(false);
            this.v.setEnabled(false);
            this.v.setSelected(false);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            this.r.setBackgroundResource(R.drawable.picture_send_button_default_bg);
            this.r.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
            this.v.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_9b));
            this.v.setText(getString(R.string.picture_preview));
            this.r.setText(getString(R.string.picture_send));
            return;
        }
        this.r.setEnabled(true);
        this.r.setSelected(true);
        this.v.setEnabled(true);
        this.v.setSelected(true);
        l1(list);
        PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
        this.r.setBackgroundResource(R.drawable.picture_send_button_bg);
        TextView textView = this.r;
        Context context = getContext();
        int i = R.color.picture_color_white;
        textView.setTextColor(ContextCompat.getColor(context, i));
        this.v.setTextColor(ContextCompat.getColor(getContext(), i));
        this.v.setText(getString(R.string.picture_preview_num, Integer.valueOf(size)));
    }

    protected void l1(List<LocalMedia> list) {
        int i;
        int size = list.size();
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.A0) {
            if (pictureSelectionConfig.o != 1) {
                this.r.setText(getString(R.string.picture_send_num, Integer.valueOf(size), Integer.valueOf(this.f13038a.p)));
                return;
            } else if (size <= 0) {
                this.r.setText(getString(R.string.picture_send));
                return;
            } else {
                this.r.setText(getString(R.string.picture_send));
                return;
            }
        }
        if (!jv2.j(list.get(0).i()) || (i = this.f13038a.r) <= 0) {
            i = this.f13038a.p;
        }
        if (this.f13038a.o == 1) {
            this.r.setText(getString(R.string.picture_send));
        } else {
            this.r.setText(getString(R.string.picture_send_num, Integer.valueOf(size), Integer.valueOf(i)));
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.picture_right) {
            super.onClick(view);
            return;
        }
        s11 s11Var = this.F;
        if (s11Var == null || !s11Var.isShowing()) {
            this.s.performClick();
        } else {
            this.F.dismiss();
        }
    }
}
