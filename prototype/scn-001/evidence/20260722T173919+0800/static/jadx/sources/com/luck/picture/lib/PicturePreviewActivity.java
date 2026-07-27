package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.model.CutInfo;
import defpackage.cd3;
import defpackage.h64;
import defpackage.hw1;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.kk1;
import defpackage.p24;
import defpackage.q62;
import defpackage.um2;
import defpackage.va4;
import defpackage.yg;
import defpackage.zx3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PicturePreviewActivity extends PictureBaseActivity implements View.OnClickListener, PictureSimpleFragmentAdapter.a {
    protected Animation A;
    protected TextView B;
    protected View C;
    protected boolean D;
    protected int E;
    protected int F;
    protected Handler G;
    protected RelativeLayout H;
    protected CheckBox I;
    protected boolean J;
    protected String K;
    protected boolean L;
    protected boolean M;
    protected ViewGroup m;
    protected ImageView n;
    protected TextView o;
    protected TextView p;
    protected TextView q;
    protected TextView r;
    protected ImageView s;
    protected PreviewViewPager t;
    protected View u;
    protected int v;
    protected boolean w;
    private int x;
    protected PictureSimpleFragmentAdapter z;
    protected List<LocalMedia> y = new ArrayList();
    private int N = 0;

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            PicturePreviewActivity picturePreviewActivity = PicturePreviewActivity.this;
            picturePreviewActivity.f0(picturePreviewActivity.f13038a.v0, i, i2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            PicturePreviewActivity picturePreviewActivity = PicturePreviewActivity.this;
            picturePreviewActivity.v = i;
            picturePreviewActivity.w0();
            PicturePreviewActivity picturePreviewActivity2 = PicturePreviewActivity.this;
            LocalMedia localMediaH = picturePreviewActivity2.z.h(picturePreviewActivity2.v);
            if (localMediaH == null) {
                return;
            }
            PicturePreviewActivity.this.E = localMediaH.p();
            PicturePreviewActivity picturePreviewActivity3 = PicturePreviewActivity.this;
            PictureSelectionConfig pictureSelectionConfig = picturePreviewActivity3.f13038a;
            if (!pictureSelectionConfig.v0) {
                if (pictureSelectionConfig.W) {
                    picturePreviewActivity3.B.setText(h64.e(Integer.valueOf(localMediaH.k())));
                    PicturePreviewActivity.this.m0(localMediaH);
                }
                PicturePreviewActivity picturePreviewActivity4 = PicturePreviewActivity.this;
                picturePreviewActivity4.p0(picturePreviewActivity4.v);
            }
            if (PicturePreviewActivity.this.f13038a.O) {
                PicturePreviewActivity.this.I.setVisibility(jv2.j(localMediaH.i()) ? 8 : 0);
                PicturePreviewActivity picturePreviewActivity5 = PicturePreviewActivity.this;
                picturePreviewActivity5.I.setChecked(picturePreviewActivity5.f13038a.E0);
            }
            PicturePreviewActivity.this.q0(localMediaH);
            PicturePreviewActivity picturePreviewActivity6 = PicturePreviewActivity.this;
            if (picturePreviewActivity6.f13038a.X0 && !picturePreviewActivity6.w && picturePreviewActivity6.j) {
                if (picturePreviewActivity6.v != (picturePreviewActivity6.z.i() - 1) - 10) {
                    if (PicturePreviewActivity.this.v != r4.z.i() - 1) {
                        return;
                    }
                }
                PicturePreviewActivity.this.l0();
            }
        }
    }

    private void c0(String str, LocalMedia localMedia) {
        if (!this.f13038a.Y) {
            onBackPressed();
            return;
        }
        this.L = false;
        boolean zI = jv2.i(str);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.o == 1 && zI) {
            pictureSelectionConfig.T0 = localMedia.o();
            p24.b(this, this.f13038a.T0, localMedia.i());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.y.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            LocalMedia localMedia2 = this.y.get(i2);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.o())) {
                if (jv2.i(localMedia2.i())) {
                    i++;
                }
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.h());
                cutInfo.setPath(localMedia2.o());
                cutInfo.setImageWidth(localMedia2.t());
                cutInfo.setImageHeight(localMedia2.f());
                cutInfo.setMimeType(localMedia2.i());
                cutInfo.setAndroidQToPath(localMedia2.a());
                cutInfo.setId(localMedia2.h());
                cutInfo.setDuration(localMedia2.e());
                cutInfo.setRealPath(localMedia2.q());
                arrayList.add(cutInfo);
            }
        }
        if (i > 0) {
            p24.c(this, arrayList);
        } else {
            this.L = true;
            onBackPressed();
        }
    }

    private void e0(List<LocalMedia> list) {
        PictureSimpleFragmentAdapter pictureSimpleFragmentAdapter = new PictureSimpleFragmentAdapter(this.f13038a, this);
        this.z = pictureSimpleFragmentAdapter;
        pictureSimpleFragmentAdapter.d(list);
        this.t.setAdapter(this.z);
        this.t.setCurrentItem(this.v);
        w0();
        p0(this.v);
        LocalMedia localMediaH = this.z.h(this.v);
        if (localMediaH != null) {
            this.E = localMediaH.p();
            if (this.f13038a.W) {
                this.p.setSelected(true);
                this.B.setText(h64.e(Integer.valueOf(localMediaH.k())));
                m0(localMediaH);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(boolean z, int i, int i2) {
        if (!z || this.z.i() <= 0) {
            return;
        }
        if (i2 < this.F / 2) {
            LocalMedia localMediaH = this.z.h(i);
            if (localMediaH != null) {
                this.B.setSelected(g0(localMediaH));
                PictureSelectionConfig pictureSelectionConfig = this.f13038a;
                if (pictureSelectionConfig.K) {
                    t0(localMediaH);
                    return;
                } else {
                    if (pictureSelectionConfig.W) {
                        this.B.setText(h64.e(Integer.valueOf(localMediaH.k())));
                        m0(localMediaH);
                        p0(i);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = i + 1;
        LocalMedia localMediaH2 = this.z.h(i3);
        if (localMediaH2 != null) {
            this.B.setSelected(g0(localMediaH2));
            PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
            if (pictureSelectionConfig2.K) {
                t0(localMediaH2);
            } else if (pictureSelectionConfig2.W) {
                this.B.setText(h64.e(Integer.valueOf(localMediaH2.k())));
                m0(localMediaH2);
                p0(i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(CompoundButton compoundButton, boolean z) {
        this.f13038a.E0 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(List list, int i, boolean z) {
        PictureSimpleFragmentAdapter pictureSimpleFragmentAdapter;
        if (isFinishing()) {
            return;
        }
        this.j = z;
        if (z) {
            if (list.size() <= 0 || (pictureSimpleFragmentAdapter = this.z) == null) {
                l0();
            } else {
                pictureSimpleFragmentAdapter.g().addAll(list);
                this.z.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(List list, int i, boolean z) {
        PictureSimpleFragmentAdapter pictureSimpleFragmentAdapter;
        if (isFinishing()) {
            return;
        }
        this.j = z;
        if (z) {
            if (list.size() <= 0 || (pictureSimpleFragmentAdapter = this.z) == null) {
                l0();
            } else {
                pictureSimpleFragmentAdapter.g().addAll(list);
                this.z.notifyDataSetChanged();
            }
        }
    }

    private void k0() {
        long longExtra = getIntent().getLongExtra("bucket_id", -1L);
        this.N++;
        hw1.u(getContext()).H(longExtra, this.N, this.f13038a.W0, new um2() { // from class: nv2
            @Override // defpackage.um2
            public final void a(List list, int i, boolean z) {
                this.f24663a.i0(list, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        long longExtra = getIntent().getLongExtra("bucket_id", -1L);
        this.N++;
        hw1.u(getContext()).H(longExtra, this.N, this.f13038a.W0, new um2() { // from class: ov2
            @Override // defpackage.um2
            public final void a(List list, int i, boolean z) {
                this.f25052a.j0(list, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(LocalMedia localMedia) {
        if (this.f13038a.W) {
            this.B.setText("");
            int size = this.y.size();
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia2 = this.y.get(i);
                if (localMedia2.o().equals(localMedia.o()) || localMedia2.h() == localMedia.h()) {
                    localMedia.L(localMedia2.k());
                    this.B.setText(String.valueOf(localMedia.k()));
                }
            }
        }
    }

    private void u0(String str, LocalMedia localMedia) {
        if (!this.f13038a.Y || !jv2.i(str)) {
            onBackPressed();
            return;
        }
        this.L = false;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.o == 1) {
            pictureSelectionConfig.T0 = localMedia.o();
            p24.b(this, this.f13038a.T0, localMedia.i());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.y.get(i);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.o())) {
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.h());
                cutInfo.setPath(localMedia2.o());
                cutInfo.setImageWidth(localMedia2.t());
                cutInfo.setImageHeight(localMedia2.f());
                cutInfo.setMimeType(localMedia2.i());
                cutInfo.setAndroidQToPath(localMedia2.a());
                cutInfo.setId(localMedia2.h());
                cutInfo.setDuration(localMedia2.e());
                cutInfo.setRealPath(localMedia2.q());
                arrayList.add(cutInfo);
            }
        }
        p24.c(this, arrayList);
    }

    private void v0() {
        this.N = 0;
        this.v = 0;
        w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        if (!this.f13038a.X0 || this.w) {
            this.q.setText(getString(R.string.picture_preview_image_num, Integer.valueOf(this.v + 1), Integer.valueOf(this.z.i())));
        } else {
            this.q.setText(getString(R.string.picture_preview_image_num, Integer.valueOf(this.v + 1), Integer.valueOf(this.x)));
        }
    }

    private void x0() {
        int size = this.y.size();
        int i = 0;
        while (i < size) {
            LocalMedia localMedia = this.y.get(i);
            i++;
            localMedia.L(i);
        }
    }

    private void y0() {
        Intent intent = new Intent();
        if (this.M) {
            intent.putExtra("isCompleteOrSelected", this.L);
            intent.putParcelableArrayListExtra("selectList", (ArrayList) this.y);
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.O) {
            intent.putExtra("isOriginal", pictureSelectionConfig.E0);
        }
        setResult(0, intent);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_preview;
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public void E() {
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        this.B.setBackground(yg.d(getContext(), R.attr.picture_checked_style, R.drawable.picture_checkbox_selector));
        ColorStateList colorStateListC = yg.c(getContext(), R.attr.picture_ac_preview_complete_textColor);
        if (colorStateListC != null) {
            this.r.setTextColor(colorStateListC);
        }
        this.n.setImageDrawable(yg.d(getContext(), R.attr.picture_preview_leftBack_icon, R.drawable.picture_icon_back));
        this.p.setBackground(yg.d(getContext(), R.attr.picture_num_style, R.drawable.picture_num_oval));
        int iB = yg.b(getContext(), R.attr.picture_ac_preview_bottom_bg);
        if (iB != 0) {
            this.H.setBackgroundColor(iB);
        }
        int iF = yg.f(getContext(), R.attr.picture_titleBar_height);
        if (iF > 0) {
            this.m.getLayoutParams().height = iF;
        }
        if (this.f13038a.O) {
            this.I.setButtonDrawable(yg.d(getContext(), R.attr.picture_original_check_style, R.drawable.picture_original_wechat_checkbox));
            int iB2 = yg.b(getContext(), R.attr.picture_original_text_color);
            if (iB2 != 0) {
                this.I.setTextColor(iB2);
            }
        }
        this.m.setBackgroundColor(this.d);
        r0(false);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void F() {
        super.F();
        this.G = new Handler();
        this.m = (ViewGroup) findViewById(R.id.titleBar);
        this.F = cd3.c(this);
        this.A = AnimationUtils.loadAnimation(this, R.anim.picture_anim_modal_in);
        this.n = (ImageView) findViewById(R.id.pictureLeftBack);
        this.o = (TextView) findViewById(R.id.picture_right);
        this.s = (ImageView) findViewById(R.id.ivArrow);
        this.t = (PreviewViewPager) findViewById(R.id.preview_pager);
        this.u = findViewById(R.id.picture_id_preview);
        this.C = findViewById(R.id.btnCheck);
        this.B = (TextView) findViewById(R.id.check);
        this.n.setOnClickListener(this);
        this.r = (TextView) findViewById(R.id.picture_tv_ok);
        this.I = (CheckBox) findViewById(R.id.cb_original);
        this.p = (TextView) findViewById(R.id.tv_media_num);
        this.H = (RelativeLayout) findViewById(R.id.select_bar_layout);
        this.r.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q = (TextView) findViewById(R.id.picture_title);
        this.u.setVisibility(8);
        this.s.setVisibility(8);
        this.o.setVisibility(8);
        this.B.setVisibility(0);
        this.C.setVisibility(0);
        this.v = getIntent().getIntExtra("position", 0);
        if (this.f13040c) {
            d0(0);
        }
        this.p.setSelected(this.f13038a.W);
        this.C.setOnClickListener(this);
        if (getIntent().getParcelableArrayListExtra("selectList") != null) {
            this.y = getIntent().getParcelableArrayListExtra("selectList");
        }
        this.w = getIntent().getBooleanExtra("bottom_preview", false);
        this.J = getIntent().getBooleanExtra("isShowCamera", this.f13038a.P);
        this.K = getIntent().getStringExtra("currentDirectory");
        if (this.w) {
            e0(getIntent().getParcelableArrayListExtra("previewSelectList"));
        } else {
            ArrayList arrayList = new ArrayList(kk1.b().c());
            boolean z = arrayList.size() == 0;
            this.x = getIntent().getIntExtra("count", 0);
            if (this.f13038a.X0) {
                if (z) {
                    v0();
                } else {
                    this.N = getIntent().getIntExtra("page", 0);
                }
                e0(arrayList);
                k0();
                w0();
            } else {
                e0(arrayList);
                if (z) {
                    this.f13038a.X0 = true;
                    v0();
                    k0();
                }
            }
        }
        this.t.addOnPageChangeListener(new a());
        if (this.f13038a.O) {
            boolean booleanExtra = getIntent().getBooleanExtra("isOriginal", this.f13038a.E0);
            this.I.setVisibility(0);
            this.f13038a.E0 = booleanExtra;
            this.I.setChecked(booleanExtra);
            this.I.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: mv2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    this.f24404a.h0(compoundButton, z2);
                }
            });
        }
    }

    protected void d0(int i) {
        if (this.f13038a.o == 1) {
            if (i <= 0) {
                PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
                return;
            } else {
                PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
                return;
            }
        }
        if (i <= 0) {
            PictureCropParameterStyle pictureCropParameterStyle3 = PictureSelectionConfig.j1;
        } else {
            PictureCropParameterStyle pictureCropParameterStyle4 = PictureSelectionConfig.j1;
        }
    }

    @Override // com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter.a
    public void f() {
        onBackPressed();
    }

    protected boolean g0(LocalMedia localMedia) {
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.y.get(i);
            if (localMedia2.o().equals(localMedia.o()) || localMedia2.h() == localMedia.h()) {
                return true;
            }
        }
        return false;
    }

    protected void n0() throws Throwable {
        int i;
        boolean z;
        if (this.z.i() > 0) {
            LocalMedia localMediaH = this.z.h(this.t.getCurrentItem());
            String strQ = localMediaH.q();
            if (!TextUtils.isEmpty(strQ) && !new File(strQ).exists()) {
                zx3.b(getContext(), jv2.u(getContext(), localMediaH.i()));
                return;
            }
            String strI = this.y.size() > 0 ? this.y.get(0).i() : "";
            int size = this.y.size();
            if (this.f13038a.A0) {
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    if (jv2.j(this.y.get(i3).i())) {
                        i2++;
                    }
                }
                if (jv2.j(localMediaH.i())) {
                    PictureSelectionConfig pictureSelectionConfig = this.f13038a;
                    if (pictureSelectionConfig.r <= 0) {
                        Q(getString(R.string.picture_rule));
                        return;
                    }
                    if (size >= pictureSelectionConfig.p && !this.B.isSelected()) {
                        Q(getString(R.string.picture_message_max_num, Integer.valueOf(this.f13038a.p)));
                        return;
                    }
                    if (i2 >= this.f13038a.r && !this.B.isSelected()) {
                        Q(jq3.b(getContext(), localMediaH.i(), this.f13038a.r));
                        return;
                    }
                    if (!this.B.isSelected() && this.f13038a.w > 0 && localMediaH.e() < this.f13038a.w) {
                        Q(getContext().getString(R.string.picture_choose_min_seconds, Integer.valueOf(this.f13038a.w / 1000)));
                        return;
                    } else if (!this.B.isSelected() && this.f13038a.v > 0 && localMediaH.e() > this.f13038a.v) {
                        Q(getContext().getString(R.string.picture_choose_max_seconds, Integer.valueOf(this.f13038a.v / 1000)));
                        return;
                    }
                } else if (size >= this.f13038a.p && !this.B.isSelected()) {
                    Q(getString(R.string.picture_message_max_num, Integer.valueOf(this.f13038a.p)));
                    return;
                }
            } else {
                if (!TextUtils.isEmpty(strI) && !jv2.l(strI, localMediaH.i())) {
                    Q(getString(R.string.picture_rule));
                    return;
                }
                if (!jv2.j(strI) || (i = this.f13038a.r) <= 0) {
                    if (size >= this.f13038a.p && !this.B.isSelected()) {
                        Q(jq3.b(getContext(), strI, this.f13038a.p));
                        return;
                    }
                    if (jv2.j(localMediaH.i())) {
                        if (!this.B.isSelected() && this.f13038a.w > 0 && localMediaH.e() < this.f13038a.w) {
                            Q(getContext().getString(R.string.picture_choose_min_seconds, Integer.valueOf(this.f13038a.w / 1000)));
                            return;
                        } else if (!this.B.isSelected() && this.f13038a.v > 0 && localMediaH.e() > this.f13038a.v) {
                            Q(getContext().getString(R.string.picture_choose_max_seconds, Integer.valueOf(this.f13038a.v / 1000)));
                            return;
                        }
                    }
                } else {
                    if (size >= i && !this.B.isSelected()) {
                        Q(jq3.b(getContext(), strI, this.f13038a.r));
                        return;
                    }
                    if (!this.B.isSelected() && this.f13038a.w > 0 && localMediaH.e() < this.f13038a.w) {
                        Q(getContext().getString(R.string.picture_choose_min_seconds, Integer.valueOf(this.f13038a.w / 1000)));
                        return;
                    } else if (!this.B.isSelected() && this.f13038a.v > 0 && localMediaH.e() > this.f13038a.v) {
                        Q(getContext().getString(R.string.picture_choose_max_seconds, Integer.valueOf(this.f13038a.v / 1000)));
                        return;
                    }
                }
            }
            if (this.B.isSelected()) {
                this.B.setSelected(false);
                z = false;
            } else {
                this.B.setSelected(true);
                this.B.startAnimation(this.A);
                z = true;
            }
            this.M = true;
            if (z) {
                va4.a().d();
                if (this.f13038a.o == 1) {
                    this.y.clear();
                }
                if (localMediaH.t() == 0 || localMediaH.f() == 0) {
                    localMediaH.N(-1);
                    if (jv2.e(localMediaH.o())) {
                        if (jv2.j(localMediaH.i())) {
                            q62.p(getContext(), Uri.parse(localMediaH.o()), localMediaH);
                        } else if (jv2.i(localMediaH.i())) {
                            int[] iArrI = q62.i(getContext(), Uri.parse(localMediaH.o()));
                            localMediaH.W(iArrI[0]);
                            localMediaH.H(iArrI[1]);
                        }
                    } else if (jv2.j(localMediaH.i())) {
                        int[] iArrQ = q62.q(localMediaH.o());
                        localMediaH.W(iArrQ[0]);
                        localMediaH.H(iArrQ[1]);
                    } else if (jv2.i(localMediaH.i())) {
                        int[] iArrJ = q62.j(localMediaH.o());
                        localMediaH.W(iArrJ[0]);
                        localMediaH.H(iArrJ[1]);
                    }
                }
                Context context = getContext();
                PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
                q62.u(context, localMediaH, pictureSelectionConfig2.d1, pictureSelectionConfig2.e1, null);
                this.y.add(localMediaH);
                s0(true, localMediaH);
                localMediaH.L(this.y.size());
                if (this.f13038a.W) {
                    this.B.setText(String.valueOf(localMediaH.k()));
                }
            } else {
                int size2 = this.y.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    LocalMedia localMedia = this.y.get(i4);
                    if (localMedia.o().equals(localMediaH.o()) || localMedia.h() == localMediaH.h()) {
                        this.y.remove(localMedia);
                        s0(false, localMediaH);
                        x0();
                        m0(localMedia);
                        break;
                    }
                }
            }
            r0(true);
        }
    }

    protected void o0() {
        int i;
        int i2;
        int size = this.y.size();
        LocalMedia localMedia = this.y.size() > 0 ? this.y.get(0) : null;
        String strI = localMedia != null ? localMedia.i() : "";
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.A0) {
            int size2 = this.y.size();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size2; i5++) {
                if (jv2.j(this.y.get(i5).i())) {
                    i4++;
                } else {
                    i3++;
                }
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
            if (pictureSelectionConfig2.o == 2) {
                int i6 = pictureSelectionConfig2.q;
                if (i6 > 0 && i3 < i6) {
                    Q(getString(R.string.picture_min_img_num, Integer.valueOf(i6)));
                    return;
                }
                int i7 = pictureSelectionConfig2.s;
                if (i7 > 0 && i4 < i7) {
                    Q(getString(R.string.picture_min_video_num, Integer.valueOf(i7)));
                    return;
                }
            }
        } else if (pictureSelectionConfig.o == 2) {
            if (jv2.i(strI) && (i2 = this.f13038a.q) > 0 && size < i2) {
                Q(getString(R.string.picture_min_img_num, Integer.valueOf(i2)));
                return;
            } else if (jv2.j(strI) && (i = this.f13038a.s) > 0 && size < i) {
                Q(getString(R.string.picture_min_video_num, Integer.valueOf(i)));
                return;
            }
        }
        this.L = true;
        this.M = true;
        PictureSelectionConfig pictureSelectionConfig3 = this.f13038a;
        if (pictureSelectionConfig3.E0) {
            onBackPressed();
        } else if (pictureSelectionConfig3.f13110a == jv2.n() && this.f13038a.A0) {
            c0(strI, localMedia);
        } else {
            u0(strI, localMedia);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Throwable th;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            if (i2 != 96 || (th = (Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)) == null) {
                return;
            }
            zx3.b(getContext(), th.getMessage());
            return;
        }
        if (i == 69) {
            if (intent != null) {
                intent.putParcelableArrayListExtra("selectList", (ArrayList) this.y);
                setResult(-1, intent);
            }
            finish();
            return;
        }
        if (i != 609) {
            return;
        }
        intent.putParcelableArrayListExtra(UCrop.Options.EXTRA_OUTPUT_URI_LIST, (ArrayList) UCrop.getMultipleOutput(intent));
        intent.putParcelableArrayListExtra("selectList", (ArrayList) this.y);
        setResult(-1, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        y0();
        finish();
        overridePendingTransition(0, PictureSelectionConfig.k1.d);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        int id = view.getId();
        if (id == R.id.pictureLeftBack) {
            onBackPressed();
            return;
        }
        if (id == R.id.picture_tv_ok || id == R.id.tv_media_num) {
            o0();
        } else if (id == R.id.btnCheck) {
            n0();
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            List<LocalMedia> listD = c.d(bundle);
            if (listD == null) {
                listD = this.y;
            }
            this.y = listD;
            this.L = bundle.getBoolean("isCompleteOrSelected", false);
            this.M = bundle.getBoolean("isChangeSelectedData", false);
            p0(this.v);
            r0(false);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (!this.l) {
            kk1.b().a();
        }
        Handler handler = this.G;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.G = null;
        }
        Animation animation = this.A;
        if (animation != null) {
            animation.cancel();
            this.A = null;
        }
        PictureSimpleFragmentAdapter pictureSimpleFragmentAdapter = this.z;
        if (pictureSimpleFragmentAdapter != null) {
            pictureSimpleFragmentAdapter.e();
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isCompleteOrSelected", this.L);
        bundle.putBoolean("isChangeSelectedData", this.M);
        c.g(bundle, this.y);
    }

    public void p0(int i) {
        if (this.z.i() <= 0) {
            this.B.setSelected(false);
            return;
        }
        LocalMedia localMediaH = this.z.h(i);
        if (localMediaH != null) {
            this.B.setSelected(g0(localMediaH));
        }
    }

    protected void q0(LocalMedia localMedia) {
    }

    protected void r0(boolean z) {
        this.D = z;
        List<LocalMedia> list = this.y;
        if (!((list == null || list.size() == 0) ? false : true)) {
            this.r.setEnabled(false);
            this.r.setSelected(false);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            if (this.f13040c) {
                d0(0);
                return;
            } else {
                this.p.setVisibility(4);
                this.r.setText(getString(R.string.picture_please_select));
                return;
            }
        }
        this.r.setEnabled(true);
        this.r.setSelected(true);
        PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
        if (this.f13040c) {
            d0(this.y.size());
            return;
        }
        if (this.D) {
            this.p.startAnimation(this.A);
        }
        this.p.setVisibility(0);
        this.p.setText(String.valueOf(this.y.size()));
        this.r.setText(getString(R.string.picture_completed));
    }

    protected void s0(boolean z, LocalMedia localMedia) {
    }

    protected void t0(LocalMedia localMedia) {
    }
}
