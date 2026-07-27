package com.luck.picture.lib;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import defpackage.cd3;
import defpackage.jv2;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {
    private RecyclerView O;
    private View P;
    private TextView Q;
    private PictureWeChatPreviewGalleryAdapter R;

    private void A0() {
        if (this.p.getVisibility() == 0) {
            this.p.setVisibility(8);
        }
        if (this.r.getVisibility() == 0) {
            this.r.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.B.getText())) {
            return;
        }
        this.B.setText("");
    }

    private boolean B0(String str, String str2) {
        return this.w || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.equals(getString(R.string.picture_camera_roll)) || str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(int i, LocalMedia localMedia, View view) {
        if (this.t == null || localMedia == null || !B0(localMedia.n(), this.K)) {
            return;
        }
        if (!this.w) {
            i = this.J ? localMedia.k - 1 : localMedia.k;
        }
        this.t.setCurrentItem(i);
    }

    private void D0(LocalMedia localMedia) {
        int itemCount;
        PictureWeChatPreviewGalleryAdapter pictureWeChatPreviewGalleryAdapter = this.R;
        if (pictureWeChatPreviewGalleryAdapter == null || (itemCount = pictureWeChatPreviewGalleryAdapter.getItemCount()) <= 0) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < itemCount; i++) {
            LocalMedia localMediaC = this.R.c(i);
            if (localMediaC != null && !TextUtils.isEmpty(localMediaC.o())) {
                boolean zU = localMediaC.u();
                boolean z2 = true;
                boolean z3 = localMediaC.o().equals(localMedia.o()) || localMediaC.h() == localMedia.h();
                if (!z) {
                    if ((!zU || z3) && (zU || !z3)) {
                        z2 = false;
                    }
                    z = z2;
                }
                localMediaC.A(z3);
            }
        }
        if (z) {
            this.R.notifyDataSetChanged();
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_wechat_style_preview;
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    public void E() {
        super.E();
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        this.o.setBackgroundResource(R.drawable.picture_send_button_bg);
        TextView textView = this.o;
        Context context = getContext();
        int i = R.color.picture_color_white;
        textView.setTextColor(ContextCompat.getColor(context, i));
        this.H.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.picture_color_half_grey));
        this.B.setBackgroundResource(R.drawable.picture_wechat_select_cb);
        this.n.setImageResource(R.drawable.picture_icon_back);
        this.I.setTextColor(ContextCompat.getColor(this, i));
        if (this.f13038a.O) {
            this.I.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
        }
        r0(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e6, code lost:
    
        r5 = true;
     */
    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void F() {
        super.F();
        A0();
        this.O = (RecyclerView) findViewById(R.id.rv_gallery);
        this.P = findViewById(R.id.bottomLine);
        this.o.setVisibility(0);
        this.o.setText(getString(R.string.picture_send));
        this.I.setTextSize(16.0f);
        this.Q = (TextView) findViewById(R.id.tv_selected);
        this.o.setOnClickListener(this);
        this.R = new PictureWeChatPreviewGalleryAdapter(this.f13038a);
        WrapContentLinearLayoutManager wrapContentLinearLayoutManager = new WrapContentLinearLayoutManager(getContext());
        wrapContentLinearLayoutManager.setOrientation(0);
        this.O.setLayoutManager(wrapContentLinearLayoutManager);
        this.O.addItemDecoration(new GridSpacingItemDecoration(Integer.MAX_VALUE, cd3.a(this, 8.0f), false));
        this.O.setAdapter(this.R);
        this.R.i(new PictureWeChatPreviewGalleryAdapter.a() { // from class: cw2
            @Override // com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter.a
            public final void a(int i, LocalMedia localMedia, View view) {
                this.f19956a.C0(i, localMedia, view);
            }
        });
        if (!this.w) {
            List<LocalMedia> list = this.y;
            int size = list != null ? list.size() : 0;
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia = this.y.get(i);
                if (B0(localMedia.n(), this.K)) {
                    boolean z = this.J ? false : false;
                    localMedia.A(z);
                }
            }
            return;
        }
        List<LocalMedia> list2 = this.y;
        if (list2 == null || list2.size() <= this.v) {
            return;
        }
        int size2 = this.y.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.y.get(i2).A(false);
        }
        this.y.get(this.v).A(true);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void d0(int i) {
        int i2;
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.A0) {
            if (pictureSelectionConfig.o != 1) {
                this.o.setText(getString(R.string.picture_send_num, Integer.valueOf(this.y.size()), Integer.valueOf(this.f13038a.p)));
                return;
            } else if (i <= 0) {
                this.o.setText(getString(R.string.picture_send));
                return;
            } else {
                this.o.setText(getString(R.string.picture_send));
                return;
            }
        }
        if (!jv2.j(this.y.get(0).i()) || (i2 = this.f13038a.r) <= 0) {
            i2 = this.f13038a.p;
        }
        if (this.f13038a.o != 1) {
            this.o.setText(getString(R.string.picture_send_num, Integer.valueOf(this.y.size()), Integer.valueOf(i2)));
        } else if (i <= 0) {
            this.o.setText(getString(R.string.picture_send));
        } else {
            this.o.setText(getString(R.string.picture_send));
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        super.onClick(view);
        if (view.getId() == R.id.picture_right) {
            if (this.y.size() != 0) {
                this.r.performClick();
                return;
            }
            this.C.performClick();
            if (this.y.size() != 0) {
                this.r.performClick();
            }
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void q0(LocalMedia localMedia) {
        super.q0(localMedia);
        A0();
        if (this.f13038a.v0) {
            return;
        }
        D0(localMedia);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void r0(boolean z) {
        A0();
        List<LocalMedia> list = this.y;
        if (!((list == null || list.size() == 0) ? false : true)) {
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            this.o.setText(getString(R.string.picture_send));
            this.O.animate().alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.O.setVisibility(8);
            this.P.animate().alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.P.setVisibility(8);
            return;
        }
        d0(this.y.size());
        if (this.O.getVisibility() == 8) {
            this.O.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.O.setVisibility(0);
            this.P.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.P.setVisibility(0);
            this.R.j(this.y);
        }
        PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
        this.o.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
        this.o.setBackgroundResource(R.drawable.picture_send_button_bg);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void s0(boolean z, LocalMedia localMedia) {
        if (z) {
            localMedia.A(true);
            if (this.f13038a.o == 1) {
                this.R.b(localMedia);
            }
        } else {
            localMedia.A(false);
            this.R.h(localMedia);
            if (this.w) {
                List<LocalMedia> list = this.y;
                if (list != null) {
                    int size = list.size();
                    int i = this.v;
                    if (size > i) {
                        this.y.get(i).A(true);
                    }
                }
                if (this.R.d()) {
                    f();
                } else {
                    int currentItem = this.t.getCurrentItem();
                    this.z.m(currentItem);
                    this.z.n(currentItem);
                    this.v = currentItem;
                    this.q.setText(getString(R.string.picture_preview_image_num, Integer.valueOf(currentItem + 1), Integer.valueOf(this.z.i())));
                    this.B.setSelected(true);
                    this.z.notifyDataSetChanged();
                }
            }
        }
        int itemCount = this.R.getItemCount();
        if (itemCount > 5) {
            this.O.smoothScrollToPosition(itemCount - 1);
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void t0(LocalMedia localMedia) {
        D0(localMedia);
    }
}
