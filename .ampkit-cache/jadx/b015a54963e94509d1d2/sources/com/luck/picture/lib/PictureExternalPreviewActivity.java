package com.luck.picture.lib;

import android.content.ContentValues;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.luck.picture.lib.PictureExternalPreviewActivity;
import com.luck.picture.lib.a;
import com.luck.picture.lib.compress.Checker;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import defpackage.am2;
import defpackage.c90;
import defpackage.cv2;
import defpackage.en2;
import defpackage.h64;
import defpackage.hq;
import defpackage.jv2;
import defpackage.md3;
import defpackage.om2;
import defpackage.q62;
import defpackage.ri1;
import defpackage.tu2;
import defpackage.vp;
import defpackage.yg;
import defpackage.yr1;
import defpackage.yr2;
import defpackage.zx3;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PictureExternalPreviewActivity extends PictureBaseActivity implements View.OnClickListener {
    private ImageButton m;
    private TextView n;
    private PreviewViewPager o;
    private List<LocalMedia> p = new ArrayList();
    private int q = 0;
    private SimpleFragmentAdapter r;
    private String s;
    private String t;
    private ImageButton u;
    private TextView v;
    private View w;

    public class SimpleFragmentAdapter extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SparseArray<View> f13044a = new SparseArray<>();

        class a implements om2 {
            a() {
            }

            @Override // defpackage.om2
            public void a() {
                PictureExternalPreviewActivity.this.P();
            }

            @Override // defpackage.om2
            public void b() {
                PictureExternalPreviewActivity.this.w();
            }
        }

        public SimpleFragmentAdapter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            SparseArray<View> sparseArray = this.f13044a;
            if (sparseArray != null) {
                sparseArray.clear();
                this.f13044a = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(View view, float f, float f2) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.exitAnimation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(View view) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.exitAnimation();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean j(String str, LocalMedia localMedia, View view) {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            if (pictureExternalPreviewActivity.f13038a.z0) {
                if (yr2.a(pictureExternalPreviewActivity.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    PictureExternalPreviewActivity.this.s = str;
                    String strA = jv2.h(str) ? jv2.a(localMedia.o()) : localMedia.i();
                    PictureExternalPreviewActivity pictureExternalPreviewActivity2 = PictureExternalPreviewActivity.this;
                    if (jv2.k(strA)) {
                        strA = Checker.MIME_TYPE_JPEG;
                    }
                    pictureExternalPreviewActivity2.t = strA;
                    PictureExternalPreviewActivity.this.u0();
                } else {
                    yr2.requestPermissions(PictureExternalPreviewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean k(String str, LocalMedia localMedia, View view) {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            if (pictureExternalPreviewActivity.f13038a.z0) {
                if (yr2.a(pictureExternalPreviewActivity.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    PictureExternalPreviewActivity.this.s = str;
                    String strA = jv2.h(str) ? jv2.a(localMedia.o()) : localMedia.i();
                    PictureExternalPreviewActivity pictureExternalPreviewActivity2 = PictureExternalPreviewActivity.this;
                    if (jv2.k(strA)) {
                        strA = Checker.MIME_TYPE_JPEG;
                    }
                    pictureExternalPreviewActivity2.t = strA;
                    PictureExternalPreviewActivity.this.u0();
                } else {
                    yr2.requestPermissions(PictureExternalPreviewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void l(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putString("videoPath", str);
            intent.putExtras(bundle);
            yr1.b(viewGroup.getContext(), bundle, 166);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
            if (this.f13044a.size() > 20) {
                this.f13044a.remove(i);
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (PictureExternalPreviewActivity.this.p != null) {
                return PictureExternalPreviewActivity.this.p.size();
            }
            return 0;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(final ViewGroup viewGroup, int i) {
            View viewInflate = this.f13044a.get(i);
            if (viewInflate == null) {
                viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_image_preview, viewGroup, false);
                this.f13044a.put(i, viewInflate);
            }
            PhotoView photoView = (PhotoView) viewInflate.findViewById(R.id.preview_image);
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate.findViewById(R.id.longImg);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_play);
            final LocalMedia localMedia = (LocalMedia) PictureExternalPreviewActivity.this.p.get(i);
            if (localMedia != null) {
                final String strC = (!localMedia.w() || localMedia.v()) ? (localMedia.v() || (localMedia.w() && localMedia.v())) ? localMedia.c() : !TextUtils.isEmpty(localMedia.a()) ? localMedia.a() : localMedia.o() : localMedia.d();
                boolean zH = jv2.h(strC);
                String strA = zH ? jv2.a(localMedia.o()) : localMedia.i();
                boolean zJ = jv2.j(strA);
                int i2 = 8;
                imageView.setVisibility(zJ ? 0 : 8);
                boolean zF = jv2.f(strA);
                boolean zS = q62.s(localMedia);
                photoView.setVisibility((!zS || zF) ? 0 : 8);
                if (zS && !zF) {
                    i2 = 0;
                }
                subsamplingScaleImageView.setVisibility(i2);
                if (!zF || localMedia.v()) {
                    ri1 ri1Var = PictureSelectionConfig.f13109l1;
                    if (ri1Var != null) {
                        if (zH) {
                            ri1Var.e(viewInflate.getContext(), strC, photoView, subsamplingScaleImageView, new a());
                        } else if (zS) {
                            PictureExternalPreviewActivity.this.k0(jv2.e(strC) ? Uri.parse(strC) : Uri.fromFile(new File(strC)), subsamplingScaleImageView);
                        } else {
                            ri1Var.b(viewInflate.getContext(), strC, photoView);
                        }
                    }
                } else {
                    ri1 ri1Var2 = PictureSelectionConfig.f13109l1;
                    if (ri1Var2 != null) {
                        ri1Var2.d(PictureExternalPreviewActivity.this.getContext(), strC, photoView);
                    }
                }
                photoView.setOnViewTapListener(new en2() { // from class: xu2
                    @Override // defpackage.en2
                    public final void onViewTap(View view, float f, float f2) {
                        this.f27869a.h(view, f, f2);
                    }
                });
                subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: yu2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f28511a.i(view);
                    }
                });
                if (!zJ) {
                    subsamplingScaleImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: zu2
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return this.f28788a.j(strC, localMedia, view);
                        }
                    });
                }
                if (!zJ) {
                    photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: av2
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return this.f1923a.k(strC, localMedia, view);
                        }
                    });
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: bv2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PictureExternalPreviewActivity.SimpleFragmentAdapter.l(localMedia, strC, viewGroup, view);
                    }
                });
            }
            viewGroup.addView(viewInflate, 0);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public void m(int i) {
            SparseArray<View> sparseArray = this.f13044a;
            if (sparseArray == null || i >= sparseArray.size()) {
                return;
            }
            this.f13044a.removeAt(i);
        }
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            PictureExternalPreviewActivity.this.n.setText(PictureExternalPreviewActivity.this.getString(R.string.picture_preview_image_num, Integer.valueOf(i + 1), Integer.valueOf(PictureExternalPreviewActivity.this.p.size())));
            PictureExternalPreviewActivity.this.q = i;
            PictureExternalPreviewActivity.this.n0();
        }
    }

    class b extends PictureThreadUtils.d<String> {
        b() {
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public String d() {
            PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
            return pictureExternalPreviewActivity.v0(pictureExternalPreviewActivity.s);
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(String str) {
            PictureExternalPreviewActivity.this.r0(str);
        }
    }

    class c extends PictureThreadUtils.d<String> {
        final /* synthetic */ Uri f;
        final /* synthetic */ Uri g;

        c(Uri uri, Uri uri2) {
            this.f = uri;
            this.g = uri2;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public String d() {
            hq hqVarD = null;
            try {
                try {
                    InputStream inputStreamOpenInputStream = PictureExternalPreviewActivity.this.getContentResolver().openInputStream(this.f);
                    Objects.requireNonNull(inputStreamOpenInputStream);
                    hqVarD = am2.d(am2.l(inputStreamOpenInputStream));
                    if (cv2.b(hqVarD, PictureExternalPreviewActivity.this.getContentResolver().openOutputStream(this.g))) {
                        String strN = cv2.n(PictureExternalPreviewActivity.this.getContext(), this.g);
                        if (hqVarD != null && hqVarD.isOpen()) {
                            cv2.d(hqVarD);
                        }
                        return strN;
                    }
                    if (hqVarD == null || !hqVarD.isOpen()) {
                        return "";
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (hqVarD == null || !hqVarD.isOpen()) {
                        return "";
                    }
                }
                cv2.d(hqVarD);
                return "";
            } catch (Throwable th) {
                if (hqVarD != null && hqVarD.isOpen()) {
                    cv2.d(hqVarD);
                }
                throw th;
            }
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(String str) {
            PictureThreadUtils.e(PictureThreadUtils.j());
            PictureExternalPreviewActivity.this.r0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitAnimation() {
        overridePendingTransition(R.anim.picture_anim_fade_in, PictureSelectionConfig.k1.d);
    }

    private Uri j0() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", c90.d("IMG_"));
        contentValues.put("datetaken", h64.e(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.t);
        contentValues.put("relative_path", "DCIM/Camera");
        return getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.D0(com.luck.picture.lib.widget.longimage.a.n(uri), new ImageViewState(0.0f, new PointF(0.0f, 0.0f), 0));
    }

    private void m0() {
        this.n.setText(getString(R.string.picture_preview_image_num, Integer.valueOf(this.q + 1), Integer.valueOf(this.p.size())));
        SimpleFragmentAdapter simpleFragmentAdapter = new SimpleFragmentAdapter();
        this.r = simpleFragmentAdapter;
        this.o.setAdapter(simpleFragmentAdapter);
        this.o.setCurrentItem(this.q);
        this.o.addOnPageChangeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        LocalMedia localMedia = this.p.get(this.q);
        boolean zH = jv2.h(l0(localMedia));
        this.v.setVisibility((!this.f13038a.z0 || !(jv2.j(zH ? jv2.a(localMedia.o()) : localMedia.i()) ^ true) || !zH) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(tu2 tu2Var, View view) {
        if (isFinishing()) {
            return;
        }
        tu2Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(tu2 tu2Var, View view) {
        boolean zH = jv2.h(this.s);
        P();
        if (zH) {
            PictureThreadUtils.h(new b());
        } else {
            try {
                if (jv2.e(this.s)) {
                    t0(jv2.e(this.s) ? Uri.parse(this.s) : Uri.fromFile(new File(this.s)));
                } else {
                    s0();
                }
            } catch (Exception e) {
                zx3.b(getContext(), getString(R.string.picture_save_error) + "\n" + e.getMessage());
                w();
                e.printStackTrace();
            }
        }
        if (isFinishing()) {
            return;
        }
        tu2Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(String str) {
        w();
        if (TextUtils.isEmpty(str)) {
            zx3.b(getContext(), getString(R.string.picture_save_error));
            return;
        }
        try {
            if (!md3.a()) {
                File file = new File(str);
                MediaStore.Images.Media.insertImage(getContentResolver(), file.getAbsolutePath(), file.getName(), (String) null);
                new com.luck.picture.lib.a(getContext(), file.getAbsolutePath(), new a.InterfaceC0493a() { // from class: wu2
                    @Override // com.luck.picture.lib.a.InterfaceC0493a
                    public final void a() {
                        PictureExternalPreviewActivity.o0();
                    }
                });
            }
            zx3.b(getContext(), getString(R.string.picture_save_success) + "\n" + str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void s0() throws Exception {
        String absolutePath;
        String strB = jv2.b(this.t);
        String externalStorageState = Environment.getExternalStorageState();
        File externalStoragePublicDirectory = externalStorageState.equals("mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) : getContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalStoragePublicDirectory != null && !externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        if (md3.a() || !externalStorageState.equals("mounted")) {
            absolutePath = externalStoragePublicDirectory.getAbsolutePath();
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(externalStoragePublicDirectory.getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("Camera");
            sb.append(str);
            absolutePath = sb.toString();
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, c90.d("IMG_") + strB);
        cv2.e(this.s, file2.getAbsolutePath());
        r0(file2.getAbsolutePath());
    }

    private void t0(Uri uri) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", c90.d("IMG_"));
        contentValues.put("datetaken", h64.e(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.t);
        contentValues.put("relative_path", "DCIM/Camera");
        Uri uriInsert = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            zx3.b(getContext(), getString(R.string.picture_save_error));
        } else {
            PictureThreadUtils.h(new c(uri, uriInsert));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        if (isFinishing() || TextUtils.isEmpty(this.s)) {
            return;
        }
        final tu2 tu2Var = new tu2(getContext(), R.layout.picture_wind_base_dialog);
        Button button = (Button) tu2Var.findViewById(R.id.btn_cancel);
        Button button2 = (Button) tu2Var.findViewById(R.id.btn_commit);
        TextView textView = (TextView) tu2Var.findViewById(R.id.tvTitle);
        TextView textView2 = (TextView) tu2Var.findViewById(R.id.tv_content);
        textView.setText(getString(R.string.picture_prompt));
        textView2.setText(getString(R.string.picture_prompt_content));
        button.setOnClickListener(new View.OnClickListener() { // from class: uu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f26893a.p0(tu2Var, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: vu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f27220a.q0(tu2Var, view);
            }
        });
        tu2Var.show();
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_activity_external_preview;
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public void E() {
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        int iB = yg.b(getContext(), R.attr.picture_ac_preview_title_bg);
        if (iB != 0) {
            this.w.setBackgroundColor(iB);
        } else {
            this.w.setBackgroundColor(this.d);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void F() {
        super.F();
        this.w = findViewById(R.id.titleBar);
        this.n = (TextView) findViewById(R.id.picture_title);
        this.v = (TextView) findViewById(R.id.tv_download);
        this.m = (ImageButton) findViewById(R.id.left_back);
        this.u = (ImageButton) findViewById(R.id.ib_delete);
        this.o = (PreviewViewPager) findViewById(R.id.preview_pager);
        this.q = getIntent().getIntExtra("position", 0);
        if (getIntent().getSerializableExtra("previewSelectList") != null) {
            this.p = (List) getIntent().getSerializableExtra("previewSelectList");
        }
        this.m.setOnClickListener(this);
        this.u.setOnClickListener(this);
        ImageButton imageButton = this.u;
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        imageButton.setVisibility(8);
        this.v.setOnClickListener(this);
        n0();
        m0();
    }

    public String l0(LocalMedia localMedia) {
        return localMedia != null ? (!localMedia.w() || localMedia.v()) ? (localMedia.v() || (localMedia.w() && localMedia.v())) ? localMedia.c() : !TextUtils.isEmpty(localMedia.a()) ? localMedia.a() : localMedia.o() : localMedia.d() : "";
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void k0() {
        super.k0();
        finish();
        exitAnimation();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.left_back) {
            finish();
            exitAnimation();
            return;
        }
        if (id != R.id.ib_delete) {
            if (id == R.id.tv_download) {
                if (!yr2.a(getContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    yr2.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                    return;
                }
                LocalMedia localMedia = this.p.get(this.q);
                String strL0 = l0(localMedia);
                this.s = strL0;
                String strA = jv2.h(strL0) ? jv2.a(localMedia.o()) : localMedia.i();
                if (jv2.k(strA)) {
                    strA = Checker.MIME_TYPE_JPEG;
                }
                this.t = strA;
                u0();
                return;
            }
            return;
        }
        List<LocalMedia> list = this.p;
        if (list == null || list.size() <= 0) {
            return;
        }
        int currentItem = this.o.getCurrentItem();
        this.p.remove(currentItem);
        this.r.m(currentItem);
        Bundle bundle = new Bundle();
        bundle.putInt("position", currentItem);
        vp.e(getContext()).a("com.luck.picture.lib.action.delete_preview_position").d(bundle).b();
        if (this.p.size() == 0) {
            k0();
            return;
        }
        this.n.setText(getString(R.string.picture_preview_image_num, Integer.valueOf(this.q + 1), Integer.valueOf(this.p.size())));
        this.q = currentItem;
        this.r.notifyDataSetChanged();
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SimpleFragmentAdapter simpleFragmentAdapter = this.r;
        if (simpleFragmentAdapter != null) {
            simpleFragmentAdapter.g();
        }
        PictureSelectionConfig.a();
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            for (int i2 : iArr) {
                if (i2 == 0) {
                    u0();
                } else {
                    zx3.b(getContext(), getString(R.string.picture_jurisdiction));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [hq, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.Closeable] */
    public String v0(String str) throws Throwable {
        Throwable th;
        Closeable closeable;
        OutputStream outputStreamOpenOutputStream;
        Object obj;
        Uri uriFromFile;
        ?? D;
        String string;
        ?? r1 = 0;
        r1 = 0;
        try {
            try {
                try {
                    if (md3.a()) {
                        uriFromFile = j0();
                    } else {
                        String strB = jv2.b(this.t);
                        String externalStorageState = Environment.getExternalStorageState();
                        File externalStoragePublicDirectory = externalStorageState.equals("mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) : getContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                        if (externalStoragePublicDirectory != null) {
                            if (!externalStoragePublicDirectory.exists()) {
                                externalStoragePublicDirectory.mkdirs();
                            }
                            if (externalStorageState.equals("mounted")) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(externalStoragePublicDirectory.getAbsolutePath());
                                String str2 = File.separator;
                                sb.append(str2);
                                sb.append("Camera");
                                sb.append(str2);
                                string = sb.toString();
                            } else {
                                string = externalStoragePublicDirectory.getAbsolutePath();
                            }
                            File file = new File(string);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            uriFromFile = Uri.fromFile(new File(file, c90.d("IMG_") + strB));
                        } else {
                            uriFromFile = null;
                        }
                    }
                    if (uriFromFile != null) {
                        try {
                            outputStreamOpenOutputStream = getContentResolver().openOutputStream(uriFromFile);
                            Objects.requireNonNull(outputStreamOpenOutputStream);
                            try {
                                str = new URL(str).openStream();
                            } catch (Exception unused) {
                                str = 0;
                                D = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = null;
                                cv2.d(r1);
                                cv2.d(outputStreamOpenOutputStream);
                                cv2.d(closeable);
                                throw th;
                            }
                            try {
                                D = am2.d(am2.l(str));
                                try {
                                    if (cv2.b(D, outputStreamOpenOutputStream)) {
                                        String strN = cv2.n(this, uriFromFile);
                                        cv2.d(str);
                                        cv2.d(outputStreamOpenOutputStream);
                                        cv2.d(D);
                                        return strN;
                                    }
                                } catch (Exception unused2) {
                                    D = D;
                                    str = str;
                                    if (uriFromFile != null && md3.a()) {
                                        getContentResolver().delete(uriFromFile, null, null);
                                    }
                                }
                            } catch (Exception unused3) {
                                D = 0;
                                str = str;
                            } catch (Throwable th3) {
                                th = th3;
                                closeable = null;
                                r1 = str;
                                th = th;
                                cv2.d(r1);
                                cv2.d(outputStreamOpenOutputStream);
                                cv2.d(closeable);
                                throw th;
                            }
                        } catch (Exception unused4) {
                            obj = null;
                            outputStreamOpenOutputStream = null;
                            D = outputStreamOpenOutputStream;
                            str = obj;
                            if (uriFromFile != null) {
                                getContentResolver().delete(uriFromFile, null, null);
                            }
                            cv2.d(str);
                            cv2.d(outputStreamOpenOutputStream);
                            cv2.d(D);
                            return null;
                        }
                    } else {
                        str = 0;
                        outputStreamOpenOutputStream = null;
                        D = 0;
                    }
                } catch (Exception unused5) {
                    obj = null;
                    uriFromFile = null;
                    outputStreamOpenOutputStream = null;
                }
                cv2.d(str);
                cv2.d(outputStreamOpenOutputStream);
                cv2.d(D);
                return null;
            } catch (Throwable th4) {
                th = th4;
                outputStreamOpenOutputStream = null;
                closeable = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
