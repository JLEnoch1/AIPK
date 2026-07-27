package com.luck.picture.lib;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.animators.AlphaInAnimationAdapter;
import com.luck.picture.lib.animators.SlideInBottomAnimationAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.dialog.PhotoItemSelectedDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.model.CutInfo;
import defpackage.c90;
import defpackage.cd3;
import defpackage.cv2;
import defpackage.dm2;
import defpackage.fw1;
import defpackage.h64;
import defpackage.ho;
import defpackage.hw1;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.kk1;
import defpackage.md3;
import defpackage.p24;
import defpackage.pm2;
import defpackage.q62;
import defpackage.qk0;
import defpackage.s11;
import defpackage.sm2;
import defpackage.tu2;
import defpackage.um2;
import defpackage.vm2;
import defpackage.xm2;
import defpackage.yg;
import defpackage.yr1;
import defpackage.yr2;
import defpackage.zx3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureSelectorActivity extends PictureBaseActivity implements View.OnClickListener, dm2, sm2<LocalMedia>, pm2, vm2 {
    protected TextView A;
    protected TextView B;
    protected RecyclerPreloadView C;
    protected RelativeLayout D;
    protected PictureImageGridAdapter E;
    protected s11 F;
    protected MediaPlayer I;
    protected SeekBar J;
    protected tu2 L;
    protected CheckBox M;
    protected int N;
    protected boolean O;
    private int Q;
    private int R;
    protected ImageView m;
    protected ImageView n;
    protected View o;
    protected View p;
    protected TextView q;
    protected TextView r;
    protected TextView s;
    protected TextView t;
    protected TextView u;
    protected TextView v;
    protected TextView w;
    protected TextView x;
    protected TextView y;
    protected TextView z;
    protected Animation G = null;
    protected boolean H = false;
    protected boolean K = false;
    private long P = 0;
    public Runnable S = new d();

    class a extends PictureThreadUtils.d<List<LocalMediaFolder>> {
        a() {
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public List<LocalMediaFolder> d() {
            return new fw1(PictureSelectorActivity.this.getContext()).l();
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(List<LocalMediaFolder> list) {
            PictureSelectorActivity.this.u0(list);
        }
    }

    class b extends PictureThreadUtils.d<Boolean> {
        b() {
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Boolean d() {
            int size = PictureSelectorActivity.this.F.e().size();
            for (int i = 0; i < size; i++) {
                LocalMediaFolder localMediaFolderD = PictureSelectorActivity.this.F.d(i);
                if (localMediaFolderD != null) {
                    localMediaFolderD.u(hw1.u(PictureSelectorActivity.this.getContext()).r(localMediaFolderD.a()));
                }
            }
            return Boolean.TRUE;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(Boolean bool) {
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                PictureSelectorActivity.this.I.seekTo(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                if (pictureSelectorActivity.I != null) {
                    pictureSelectorActivity.B.setText(c90.b(r1.getCurrentPosition()));
                    PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                    pictureSelectorActivity2.J.setProgress(pictureSelectorActivity2.I.getCurrentPosition());
                    PictureSelectorActivity pictureSelectorActivity3 = PictureSelectorActivity.this;
                    pictureSelectorActivity3.J.setMax(pictureSelectorActivity3.I.getDuration());
                    PictureSelectorActivity.this.A.setText(c90.b(r0.I.getDuration()));
                    PictureSelectorActivity pictureSelectorActivity4 = PictureSelectorActivity.this;
                    Handler handler = pictureSelectorActivity4.h;
                    if (handler != null) {
                        handler.postDelayed(pictureSelectorActivity4.S, 200L);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    class e extends PictureThreadUtils.d<LocalMedia> {
        final /* synthetic */ boolean f;
        final /* synthetic */ Intent g;

        e(boolean z, Intent intent) {
            this.f = z;
            this.g = intent;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public LocalMedia d() {
            LocalMedia localMedia = new LocalMedia();
            boolean z = this.f;
            String strD = z ? "audio/mpeg" : "";
            if (!z) {
                long jD = 0;
                if (jv2.e(PictureSelectorActivity.this.f13038a.U0)) {
                    String strN = cv2.n(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.f13038a.U0));
                    if (!TextUtils.isEmpty(strN)) {
                        File file = new File(strN);
                        String strD2 = jv2.d(PictureSelectorActivity.this.f13038a.V0);
                        localMedia.V(file.length());
                        strD = strD2;
                    }
                    if (jv2.i(strD)) {
                        int[] iArrK = q62.k(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.f13038a.U0);
                        localMedia.W(iArrK[0]);
                        localMedia.H(iArrK[1]);
                    } else if (jv2.j(strD)) {
                        q62.p(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.f13038a.U0), localMedia);
                        jD = q62.d(PictureSelectorActivity.this.getContext(), md3.a(), PictureSelectorActivity.this.f13038a.U0);
                    }
                    int iLastIndexOf = PictureSelectorActivity.this.f13038a.U0.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
                    localMedia.I(iLastIndexOf > 0 ? h64.c(PictureSelectorActivity.this.f13038a.U0.substring(iLastIndexOf)) : -1L);
                    localMedia.U(strN);
                    Intent intent = this.g;
                    localMedia.y(intent != null ? intent.getStringExtra("mediaPath") : null);
                } else {
                    File file2 = new File(PictureSelectorActivity.this.f13038a.U0);
                    strD = jv2.d(PictureSelectorActivity.this.f13038a.V0);
                    localMedia.V(file2.length());
                    if (jv2.i(strD)) {
                        ho.a(cv2.w(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.f13038a.U0), PictureSelectorActivity.this.f13038a.U0);
                        int[] iArrJ = q62.j(PictureSelectorActivity.this.f13038a.U0);
                        localMedia.W(iArrJ[0]);
                        localMedia.H(iArrJ[1]);
                    } else if (jv2.j(strD)) {
                        int[] iArrQ = q62.q(PictureSelectorActivity.this.f13038a.U0);
                        jD = q62.d(PictureSelectorActivity.this.getContext(), md3.a(), PictureSelectorActivity.this.f13038a.U0);
                        localMedia.W(iArrQ[0]);
                        localMedia.H(iArrQ[1]);
                    }
                    localMedia.I(System.currentTimeMillis());
                }
                localMedia.S(PictureSelectorActivity.this.f13038a.U0);
                localMedia.G(jD);
                localMedia.K(strD);
                if (md3.a() && jv2.j(localMedia.i())) {
                    localMedia.R(Environment.DIRECTORY_MOVIES);
                } else {
                    localMedia.R("Camera");
                }
                localMedia.B(PictureSelectorActivity.this.f13038a.f13110a);
                localMedia.z(q62.f(PictureSelectorActivity.this.getContext()));
                Context context = PictureSelectorActivity.this.getContext();
                PictureSelectionConfig pictureSelectionConfig = PictureSelectorActivity.this.f13038a;
                q62.v(context, localMedia, pictureSelectionConfig.d1, pictureSelectionConfig.e1);
            }
            return localMedia;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(LocalMedia localMedia) {
            int iG;
            PictureSelectorActivity.this.w();
            if (!md3.a()) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                if (pictureSelectorActivity.f13038a.i1) {
                    new com.luck.picture.lib.a(pictureSelectorActivity.getContext(), PictureSelectorActivity.this.f13038a.U0);
                } else {
                    pictureSelectorActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(PictureSelectorActivity.this.f13038a.U0))));
                }
            }
            PictureSelectorActivity.this.O0(localMedia);
            if (md3.a() || !jv2.i(localMedia.i()) || (iG = q62.g(PictureSelectorActivity.this.getContext())) == -1) {
                return;
            }
            q62.t(PictureSelectorActivity.this.getContext(), iG);
        }
    }

    public class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13053a;

        public f(String str) {
            this.f13053a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            PictureSelectorActivity.this.A0(this.f13053a);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Handler handler;
            int id = view.getId();
            if (id == R.id.tv_PlayPause) {
                PictureSelectorActivity.this.T0();
            }
            if (id == R.id.tv_Stop) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                pictureSelectorActivity.z.setText(pictureSelectorActivity.getString(R.string.picture_stop_audio));
                PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                pictureSelectorActivity2.w.setText(pictureSelectorActivity2.getString(R.string.picture_play_audio));
                PictureSelectorActivity.this.A0(this.f13053a);
            }
            if (id != R.id.tv_Quit || (handler = PictureSelectorActivity.this.h) == null) {
                return;
            }
            handler.postDelayed(new Runnable() { // from class: zv2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28794a.b();
                }
            }, 30L);
            try {
                tu2 tu2Var = PictureSelectorActivity.this.L;
                if (tu2Var != null && tu2Var.isShowing()) {
                    PictureSelectorActivity.this.L.dismiss();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            PictureSelectorActivity pictureSelectorActivity3 = PictureSelectorActivity.this;
            pictureSelectorActivity3.h.removeCallbacks(pictureSelectorActivity3.S);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(final String str, DialogInterface dialogInterface) {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacks(this.S);
        }
        new Handler().postDelayed(new Runnable() { // from class: yv2
            @Override // java.lang.Runnable
            public final void run() {
                this.f28529a.A0(str);
            }
        }, 30L);
        try {
            tu2 tu2Var = this.L;
            if (tu2Var == null || !tu2Var.isShowing()) {
                return;
            }
            this.L.dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(List list, int i, boolean z) {
        if (isFinishing()) {
            return;
        }
        w();
        if (this.E != null) {
            this.j = true;
            if (z && list.size() == 0) {
                j();
                return;
            }
            int iP = this.E.p();
            int size = list.size();
            int i2 = this.N + iP;
            this.N = i2;
            if (size >= iP) {
                if (iP <= 0 || iP >= size || i2 == size || x0((LocalMedia) list.get(0))) {
                    this.E.g(list);
                } else {
                    this.E.l().addAll(list);
                }
            }
            if (this.E.q()) {
                Z0(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
            } else {
                q0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(CompoundButton compoundButton, boolean z) {
        this.f13038a.E0 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(long j, List list, int i, boolean z) {
        if (isFinishing()) {
            return;
        }
        this.j = z;
        if (!z) {
            if (this.E.q()) {
                Z0(getString(j == -1 ? R.string.picture_empty : R.string.picture_data_null), R.drawable.picture_icon_no_data);
                return;
            }
            return;
        }
        q0();
        int size = list.size();
        if (size > 0) {
            int iP = this.E.p();
            this.E.l().addAll(list);
            this.E.notifyItemRangeChanged(iP, this.E.getItemCount());
        } else {
            j();
        }
        if (size < 10) {
            RecyclerPreloadView recyclerPreloadView = this.C;
            recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.C.getScrollY());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(List list, int i, boolean z) {
        this.j = z;
        if (isFinishing()) {
            return;
        }
        if (list.size() == 0) {
            this.E.j();
        }
        this.E.g(list);
        this.C.onScrolled(0, 0);
        this.C.smoothScrollToPosition(0);
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(List list, int i, boolean z) {
        if (isFinishing()) {
            return;
        }
        this.j = true;
        s0(list);
        i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(tu2 tu2Var, boolean z, View view) {
        if (!isFinishing()) {
            tu2Var.dismiss();
        }
        if (z) {
            return;
        }
        xm2 xm2Var = PictureSelectionConfig.m1;
        if (xm2Var != null) {
            xm2Var.onCancel();
        }
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(tu2 tu2Var, View view) {
        if (!isFinishing()) {
            tu2Var.dismiss();
        }
        yr2.c(getContext());
        this.O = true;
    }

    private void J0() {
        if (yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") && yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            W0();
        } else {
            yr2.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        }
    }

    private void K0() {
        if (this.E == null || !this.j) {
            return;
        }
        this.k++;
        final long jC = h64.c(this.q.getTag(R.id.view_tag));
        hw1.u(getContext()).H(jC, this.k, p0(), new um2() { // from class: tv2
            @Override // defpackage.um2
            public final void a(List list, int i, boolean z) {
                this.f26602a.E0(jC, list, i, z);
            }
        });
    }

    private void L0(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolder;
        try {
            boolean zG = this.F.g();
            int iF = this.F.d(0) != null ? this.F.d(0).f() : 0;
            if (zG) {
                v(this.F.e());
                localMediaFolder = this.F.e().size() > 0 ? this.F.e().get(0) : null;
                if (localMediaFolder == null) {
                    localMediaFolder = new LocalMediaFolder();
                    this.F.e().add(0, localMediaFolder);
                }
            } else {
                localMediaFolder = this.F.e().get(0);
            }
            localMediaFolder.u(localMedia.o());
            localMediaFolder.t(this.E.l());
            localMediaFolder.o(-1L);
            localMediaFolder.w(v0(iF) ? localMediaFolder.f() : localMediaFolder.f() + 1);
            LocalMediaFolder localMediaFolderZ = z(localMedia.o(), localMedia.q(), this.F.e());
            if (localMediaFolderZ != null) {
                localMediaFolderZ.w(v0(iF) ? localMediaFolderZ.f() : localMediaFolderZ.f() + 1);
                if (!v0(iF)) {
                    localMediaFolderZ.d().add(0, localMedia);
                }
                localMediaFolderZ.o(localMedia.b());
                localMediaFolderZ.u(this.f13038a.U0);
            }
            s11 s11Var = this.F;
            s11Var.c(s11Var.e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void M0(LocalMedia localMedia) {
        if (localMedia == null) {
            return;
        }
        int size = this.F.e().size();
        boolean z = false;
        LocalMediaFolder localMediaFolder = size > 0 ? this.F.e().get(0) : new LocalMediaFolder();
        if (localMediaFolder != null) {
            int iF = localMediaFolder.f();
            localMediaFolder.u(localMedia.o());
            localMediaFolder.w(v0(iF) ? localMediaFolder.f() : localMediaFolder.f() + 1);
            if (size == 0) {
                localMediaFolder.x(getString(this.f13038a.f13110a == jv2.o() ? R.string.picture_all_audio : R.string.picture_camera_roll));
                localMediaFolder.y(this.f13038a.f13110a);
                localMediaFolder.p(true);
                localMediaFolder.q(true);
                localMediaFolder.o(-1L);
                this.F.e().add(0, localMediaFolder);
                LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                localMediaFolder2.x(localMedia.n());
                localMediaFolder2.w(v0(iF) ? localMediaFolder2.f() : localMediaFolder2.f() + 1);
                localMediaFolder2.u(localMedia.o());
                localMediaFolder2.o(localMedia.b());
                this.F.e().add(this.F.e().size(), localMediaFolder2);
            } else {
                String str = (md3.a() && jv2.j(localMedia.i())) ? Environment.DIRECTORY_MOVIES : "Camera";
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    LocalMediaFolder localMediaFolder3 = this.F.e().get(i);
                    if (TextUtils.isEmpty(localMediaFolder3.h()) || !localMediaFolder3.h().startsWith(str)) {
                        i++;
                    } else {
                        localMedia.z(localMediaFolder3.a());
                        localMediaFolder3.u(this.f13038a.U0);
                        localMediaFolder3.w(v0(iF) ? localMediaFolder3.f() : localMediaFolder3.f() + 1);
                        if (localMediaFolder3.d() != null && localMediaFolder3.d().size() > 0) {
                            localMediaFolder3.d().add(0, localMedia);
                        }
                        z = true;
                    }
                }
                if (!z) {
                    LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                    localMediaFolder4.x(localMedia.n());
                    localMediaFolder4.w(v0(iF) ? localMediaFolder4.f() : localMediaFolder4.f() + 1);
                    localMediaFolder4.u(localMedia.o());
                    localMediaFolder4.o(localMedia.b());
                    this.F.e().add(localMediaFolder4);
                    R(this.F.e());
                }
            }
            s11 s11Var = this.F;
            s11Var.c(s11Var.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void O0(LocalMedia localMedia) {
        if (this.E != null) {
            if (!v0(this.F.d(0) != null ? this.F.d(0).f() : 0)) {
                this.E.l().add(0, localMedia);
                this.R++;
            }
            if (l0(localMedia)) {
                if (this.f13038a.o == 1) {
                    o0(localMedia);
                } else {
                    n0(localMedia);
                }
            }
            this.E.notifyItemInserted(this.f13038a.P ? 1 : 0);
            PictureImageGridAdapter pictureImageGridAdapter = this.E;
            pictureImageGridAdapter.notifyItemRangeChanged(this.f13038a.P ? 1 : 0, pictureImageGridAdapter.p());
            if (this.f13038a.X0) {
                M0(localMedia);
            } else {
                L0(localMedia);
            }
            this.t.setVisibility((this.E.p() > 0 || this.f13038a.f13112c) ? 8 : 0);
            if (this.F.d(0) != null) {
                this.q.setTag(R.id.view_count_tag, Integer.valueOf(this.F.d(0).f()));
            }
            this.Q = 0;
        }
    }

    private void Q0() {
        int i;
        int i2;
        List<LocalMedia> listN = this.E.n();
        int size = listN.size();
        LocalMedia localMedia = listN.size() > 0 ? listN.get(0) : null;
        String strI = localMedia != null ? localMedia.i() : "";
        boolean zI = jv2.i(strI);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.A0) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                if (jv2.j(listN.get(i5).i())) {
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
        PictureSelectionConfig pictureSelectionConfig3 = this.f13038a;
        if (!pictureSelectionConfig3.x0 || size != 0) {
            if (pictureSelectionConfig3.E0) {
                L(listN);
                return;
            } else if (pictureSelectionConfig3.f13110a == jv2.n() && this.f13038a.A0) {
                j0(zI, listN);
                return;
            } else {
                X0(zI, listN);
                return;
            }
        }
        if (pictureSelectionConfig3.o == 2) {
            int i8 = pictureSelectionConfig3.q;
            if (i8 > 0 && size < i8) {
                Q(getString(R.string.picture_min_img_num, Integer.valueOf(i8)));
                return;
            }
            int i9 = pictureSelectionConfig3.s;
            if (i9 > 0 && size < i9) {
                Q(getString(R.string.picture_min_video_num, Integer.valueOf(i9)));
                return;
            }
        }
        xm2 xm2Var = PictureSelectionConfig.m1;
        if (xm2Var != null) {
            xm2Var.a(listN);
        } else {
            setResult(-1, com.luck.picture.lib.c.f(listN));
        }
        x();
    }

    private void S0() {
        List<LocalMedia> listN = this.E.n();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int size = listN.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(listN.get(i));
        }
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("previewSelectList", arrayList);
        bundle.putParcelableArrayList("selectList", (ArrayList) listN);
        bundle.putBoolean("bottom_preview", true);
        bundle.putBoolean("isOriginal", this.f13038a.E0);
        bundle.putBoolean("isShowCamera", this.E.s());
        bundle.putString("currentDirectory", this.q.getText().toString());
        Context context = getContext();
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        yr1.a(context, pictureSelectionConfig.K, bundle, pictureSelectionConfig.o == 1 ? 69 : 609);
        overridePendingTransition(PictureSelectionConfig.k1.f13127c, R.anim.picture_anim_fade_in);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        MediaPlayer mediaPlayer = this.I;
        if (mediaPlayer != null) {
            this.J.setProgress(mediaPlayer.getCurrentPosition());
            this.J.setMax(this.I.getDuration());
        }
        String string = this.w.getText().toString();
        int i = R.string.picture_play_audio;
        if (string.equals(getString(i))) {
            this.w.setText(getString(R.string.picture_pause_audio));
            this.z.setText(getString(i));
            U0();
        } else {
            this.w.setText(getString(i));
            this.z.setText(getString(R.string.picture_pause_audio));
            U0();
        }
        if (this.K) {
            return;
        }
        Handler handler = this.h;
        if (handler != null) {
            handler.post(this.S);
        }
        this.K = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void V0(android.content.Intent r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            com.luck.picture.lib.config.PictureSelectionConfig r0 = r5.f13038a
            boolean r1 = r0.O
            if (r1 == 0) goto L1c
            java.lang.String r1 = "isOriginal"
            boolean r2 = r0.E0
            boolean r1 = r6.getBooleanExtra(r1, r2)
            r0.E0 = r1
            android.widget.CheckBox r0 = r5.M
            com.luck.picture.lib.config.PictureSelectionConfig r1 = r5.f13038a
            boolean r1 = r1.E0
            r0.setChecked(r1)
        L1c:
            java.lang.String r0 = "selectList"
            java.util.ArrayList r0 = r6.getParcelableArrayListExtra(r0)
            com.luck.picture.lib.adapter.PictureImageGridAdapter r1 = r5.E
            if (r1 == 0) goto La5
            if (r0 == 0) goto La5
            java.lang.String r1 = "isCompleteOrSelected"
            r2 = 0
            boolean r6 = r6.getBooleanExtra(r1, r2)
            r1 = 1
            if (r6 == 0) goto L99
            r5.P0(r0)
            com.luck.picture.lib.config.PictureSelectionConfig r6 = r5.f13038a
            boolean r6 = r6.A0
            if (r6 == 0) goto L6c
            int r6 = r0.size()
            r3 = 0
        L40:
            if (r3 >= r6) goto L57
            java.lang.Object r4 = r0.get(r3)
            com.luck.picture.lib.entity.LocalMedia r4 = (com.luck.picture.lib.entity.LocalMedia) r4
            java.lang.String r4 = r4.i()
            boolean r4 = defpackage.jv2.i(r4)
            if (r4 == 0) goto L54
            r2 = 1
            goto L57
        L54:
            int r3 = r3 + 1
            goto L40
        L57:
            if (r2 <= 0) goto L68
            com.luck.picture.lib.config.PictureSelectionConfig r6 = r5.f13038a
            boolean r1 = r6.N
            if (r1 == 0) goto L68
            boolean r6 = r6.E0
            if (r6 == 0) goto L64
            goto L68
        L64:
            r5.t(r0)
            goto L9b
        L68:
            r5.L(r0)
            goto L9b
        L6c:
            int r6 = r0.size()
            if (r6 <= 0) goto L7d
            java.lang.Object r6 = r0.get(r2)
            com.luck.picture.lib.entity.LocalMedia r6 = (com.luck.picture.lib.entity.LocalMedia) r6
            java.lang.String r6 = r6.i()
            goto L7f
        L7d:
            java.lang.String r6 = ""
        L7f:
            com.luck.picture.lib.config.PictureSelectionConfig r1 = r5.f13038a
            boolean r1 = r1.N
            if (r1 == 0) goto L95
            boolean r6 = defpackage.jv2.i(r6)
            if (r6 == 0) goto L95
            com.luck.picture.lib.config.PictureSelectionConfig r6 = r5.f13038a
            boolean r6 = r6.E0
            if (r6 != 0) goto L95
            r5.t(r0)
            goto L9b
        L95:
            r5.L(r0)
            goto L9b
        L99:
            r5.H = r1
        L9b:
            com.luck.picture.lib.adapter.PictureImageGridAdapter r6 = r5.E
            r6.h(r0)
            com.luck.picture.lib.adapter.PictureImageGridAdapter r6 = r5.E
            r6.notifyDataSetChanged()
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorActivity.V0(android.content.Intent):void");
    }

    private void X0(boolean z, List<LocalMedia> list) {
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia == null) {
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (!pictureSelectionConfig.Y || !z) {
            if (pictureSelectionConfig.N && z) {
                t(list);
                return;
            } else {
                L(list);
                return;
            }
        }
        if (pictureSelectionConfig.o == 1) {
            pictureSelectionConfig.T0 = localMedia.o();
            p24.b(this, this.f13038a.T0, localMedia.i());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = list.get(i);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.o())) {
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.h());
                cutInfo.setPath(localMedia2.o());
                cutInfo.setImageWidth(localMedia2.t());
                cutInfo.setImageHeight(localMedia2.f());
                cutInfo.setMimeType(localMedia2.i());
                cutInfo.setDuration(localMedia2.e());
                cutInfo.setRealPath(localMedia2.q());
                arrayList.add(cutInfo);
            }
        }
        p24.c(this, arrayList);
    }

    private void Y0() {
        LocalMediaFolder localMediaFolderD = this.F.d(h64.a(this.q.getTag(R.id.view_index_tag)));
        localMediaFolderD.t(this.E.l());
        localMediaFolderD.s(this.k);
        localMediaFolderD.v(this.j);
    }

    private void Z0(String str, int i) {
        if (this.t.getVisibility() == 8 || this.t.getVisibility() == 4) {
            this.t.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i, 0, 0);
            this.t.setText(str);
            this.t.setVisibility(0);
        }
    }

    private void b1(Intent intent) {
        Uri output;
        if (intent == null || (output = UCrop.getOutput(intent)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String path = output.getPath();
        if (this.E != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList");
            if (parcelableArrayListExtra != null) {
                this.E.h(parcelableArrayListExtra);
                this.E.notifyDataSetChanged();
            }
            List<LocalMedia> listN = this.E.n();
            LocalMedia localMedia = null;
            LocalMedia localMedia2 = (listN == null || listN.size() <= 0) ? null : listN.get(0);
            if (localMedia2 != null) {
                this.f13038a.T0 = localMedia2.o();
                localMedia2.F(path);
                localMedia2.B(this.f13038a.f13110a);
                boolean z = !TextUtils.isEmpty(path);
                if (md3.a() && jv2.e(localMedia2.o())) {
                    if (z) {
                        localMedia2.V(new File(path).length());
                    } else {
                        localMedia2.V(TextUtils.isEmpty(localMedia2.q()) ? 0L : new File(localMedia2.q()).length());
                    }
                    localMedia2.y(path);
                } else {
                    localMedia2.V(z ? new File(path).length() : 0L);
                }
                localMedia2.E(z);
                arrayList.add(localMedia2);
                C(arrayList);
                return;
            }
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                localMedia = (LocalMedia) parcelableArrayListExtra.get(0);
            }
            if (localMedia != null) {
                this.f13038a.T0 = localMedia.o();
                localMedia.F(path);
                localMedia.B(this.f13038a.f13110a);
                boolean z2 = !TextUtils.isEmpty(path);
                if (md3.a() && jv2.e(localMedia.o())) {
                    if (z2) {
                        localMedia.V(new File(path).length());
                    } else {
                        localMedia.V(TextUtils.isEmpty(localMedia.q()) ? 0L : new File(localMedia.q()).length());
                    }
                    localMedia.y(path);
                } else {
                    localMedia.V(z2 ? new File(path).length() : 0L);
                }
                localMedia.E(z2);
                arrayList.add(localMedia);
                C(arrayList);
            }
        }
    }

    private void c1(String str) {
        boolean zI = jv2.i(str);
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.Y && zI) {
            String str2 = pictureSelectionConfig.U0;
            pictureSelectionConfig.T0 = str2;
            p24.b(this, str2, str);
        } else if (pictureSelectionConfig.N && zI) {
            t(this.E.n());
        } else {
            L(this.E.n());
        }
    }

    private void d1() {
        List<LocalMedia> listN = this.E.n();
        if (listN == null || listN.size() <= 0) {
            return;
        }
        int iP = listN.get(0).p();
        listN.clear();
        this.E.notifyItemChanged(iP);
    }

    private void f0(final String str) {
        if (isFinishing()) {
            return;
        }
        tu2 tu2Var = new tu2(getContext(), R.layout.picture_audio_dialog);
        this.L = tu2Var;
        if (tu2Var.getWindow() != null) {
            this.L.getWindow().setWindowAnimations(R.style.Picture_Theme_Dialog_AudioStyle);
        }
        this.z = (TextView) this.L.findViewById(R.id.tv_musicStatus);
        this.B = (TextView) this.L.findViewById(R.id.tv_musicTime);
        this.J = (SeekBar) this.L.findViewById(R.id.musicSeekBar);
        this.A = (TextView) this.L.findViewById(R.id.tv_musicTotal);
        this.w = (TextView) this.L.findViewById(R.id.tv_PlayPause);
        this.x = (TextView) this.L.findViewById(R.id.tv_Stop);
        this.y = (TextView) this.L.findViewById(R.id.tv_Quit);
        Handler handler = this.h;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: vv2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27227a.z0(str);
                }
            }, 30L);
        }
        this.w.setOnClickListener(new f(str));
        this.x.setOnClickListener(new f(str));
        this.y.setOnClickListener(new f(str));
        this.J.setOnSeekBarChangeListener(new c());
        this.L.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wv2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f27564a.B0(str, dialogInterface);
            }
        });
        Handler handler2 = this.h;
        if (handler2 != null) {
            handler2.post(this.S);
        }
        this.L.show();
    }

    private void f1() {
        if (!yr2.a(this, "android.permission.RECORD_AUDIO")) {
            yr2.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 4);
        } else {
            startActivityForResult(new Intent(this, (Class<?>) PictureCustomCameraActivity.class), 909);
            overridePendingTransition(PictureSelectionConfig.k1.f13125a, R.anim.picture_anim_fade_in);
        }
    }

    private void i1() {
        if (this.f13038a.f13110a == jv2.n()) {
            PictureThreadUtils.h(new b());
        }
    }

    private void j0(boolean z, List<LocalMedia> list) {
        int i = 0;
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia == null) {
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (!pictureSelectionConfig.Y) {
            if (!pictureSelectionConfig.N) {
                L(list);
                return;
            }
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                if (jv2.i(list.get(i2).i())) {
                    i = 1;
                    break;
                }
                i2++;
            }
            if (i <= 0) {
                L(list);
                return;
            } else {
                t(list);
                return;
            }
        }
        if (pictureSelectionConfig.o == 1 && z) {
            pictureSelectionConfig.T0 = localMedia.o();
            p24.b(this, this.f13038a.T0, localMedia.i());
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size2 = list.size();
        int i3 = 0;
        while (i < size2) {
            LocalMedia localMedia2 = list.get(i);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.o())) {
                if (jv2.i(localMedia2.i())) {
                    i3++;
                }
                CutInfo cutInfo = new CutInfo();
                cutInfo.setId(localMedia2.h());
                cutInfo.setPath(localMedia2.o());
                cutInfo.setImageWidth(localMedia2.t());
                cutInfo.setImageHeight(localMedia2.f());
                cutInfo.setMimeType(localMedia2.i());
                cutInfo.setDuration(localMedia2.e());
                cutInfo.setRealPath(localMedia2.q());
                arrayList.add(cutInfo);
            }
            i++;
        }
        if (i3 <= 0) {
            L(list);
        } else {
            p24.c(this, arrayList);
        }
    }

    private void j1(List<LocalMediaFolder> list, LocalMedia localMedia) {
        File parentFile = new File(localMedia.q()).getParentFile();
        if (parentFile == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            LocalMediaFolder localMediaFolder = list.get(i);
            String strH = localMediaFolder.h();
            if (!TextUtils.isEmpty(strH) && strH.equals(parentFile.getName())) {
                localMediaFolder.u(this.f13038a.U0);
                localMediaFolder.w(localMediaFolder.f() + 1);
                localMediaFolder.r(1);
                localMediaFolder.d().add(0, localMedia);
                return;
            }
        }
    }

    private boolean l0(LocalMedia localMedia) {
        if (!jv2.j(localMedia.i())) {
            return true;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        int i = pictureSelectionConfig.w;
        if (i <= 0 || pictureSelectionConfig.v <= 0) {
            if (i > 0) {
                long jE = localMedia.e();
                int i2 = this.f13038a.w;
                if (jE >= i2) {
                    return true;
                }
                Q(getString(R.string.picture_choose_min_seconds, Integer.valueOf(i2 / 1000)));
            } else {
                if (pictureSelectionConfig.v <= 0) {
                    return true;
                }
                long jE2 = localMedia.e();
                int i3 = this.f13038a.v;
                if (jE2 <= i3) {
                    return true;
                }
                Q(getString(R.string.picture_choose_max_seconds, Integer.valueOf(i3 / 1000)));
            }
        } else {
            if (localMedia.e() >= this.f13038a.w && localMedia.e() <= this.f13038a.v) {
                return true;
            }
            Q(getString(R.string.picture_choose_limit_seconds, Integer.valueOf(this.f13038a.w / 1000), Integer.valueOf(this.f13038a.v / 1000)));
        }
        return false;
    }

    private void m0(Intent intent) {
        PictureSelectionConfig pictureSelectionConfig = intent != null ? (PictureSelectionConfig) intent.getParcelableExtra("PictureSelectorConfig") : null;
        if (pictureSelectionConfig != null) {
            this.f13038a = pictureSelectionConfig;
        }
        boolean z = this.f13038a.f13110a == jv2.o();
        PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
        pictureSelectionConfig2.U0 = z ? y(intent) : pictureSelectionConfig2.U0;
        if (TextUtils.isEmpty(this.f13038a.U0)) {
            return;
        }
        P();
        PictureThreadUtils.h(new e(z, intent));
    }

    private void n0(LocalMedia localMedia) {
        int i;
        List<LocalMedia> listN = this.E.n();
        int size = listN.size();
        String strI = size > 0 ? listN.get(0).i() : "";
        boolean zL = jv2.l(strI, localMedia.i());
        if (!this.f13038a.A0) {
            if (!jv2.j(strI) || (i = this.f13038a.r) <= 0) {
                if (size >= this.f13038a.p) {
                    Q(jq3.b(getContext(), strI, this.f13038a.p));
                    return;
                } else {
                    if (zL || size == 0) {
                        listN.add(0, localMedia);
                        this.E.h(listN);
                        return;
                    }
                    return;
                }
            }
            if (size >= i) {
                Q(jq3.b(getContext(), strI, this.f13038a.r));
                return;
            } else {
                if ((zL || size == 0) && listN.size() < this.f13038a.r) {
                    listN.add(0, localMedia);
                    this.E.h(listN);
                    return;
                }
                return;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (jv2.j(listN.get(i3).i())) {
                i2++;
            }
        }
        if (!jv2.j(localMedia.i())) {
            if (listN.size() >= this.f13038a.p) {
                Q(jq3.b(getContext(), localMedia.i(), this.f13038a.p));
                return;
            } else {
                listN.add(0, localMedia);
                this.E.h(listN);
                return;
            }
        }
        int i4 = this.f13038a.r;
        if (i4 <= 0) {
            Q(getString(R.string.picture_rule));
        } else if (i2 >= i4) {
            Q(getString(R.string.picture_message_max_num, Integer.valueOf(i4)));
        } else {
            listN.add(0, localMedia);
            this.E.h(listN);
        }
    }

    private void o0(LocalMedia localMedia) {
        if (this.f13038a.f13112c) {
            List<LocalMedia> listN = this.E.n();
            listN.add(localMedia);
            this.E.h(listN);
            c1(localMedia.i());
            return;
        }
        List<LocalMedia> listN2 = this.E.n();
        if (jv2.l(listN2.size() > 0 ? listN2.get(0).i() : "", localMedia.i()) || listN2.size() == 0) {
            d1();
            listN2.add(localMedia);
            this.E.h(listN2);
        }
    }

    private int p0() {
        if (h64.a(this.q.getTag(R.id.view_tag)) != -1) {
            return this.f13038a.W0;
        }
        int i = this.R;
        int i2 = i > 0 ? this.f13038a.W0 - i : this.f13038a.W0;
        this.R = 0;
        return i2;
    }

    private void q0() {
        if (this.t.getVisibility() == 0) {
            this.t.setVisibility(8);
        }
    }

    private void s0(List<LocalMediaFolder> list) {
        if (list == null) {
            Z0(getString(R.string.picture_data_exception), R.drawable.picture_icon_data_error);
            w();
            return;
        }
        this.F.c(list);
        this.k = 1;
        LocalMediaFolder localMediaFolderD = this.F.d(0);
        this.q.setTag(R.id.view_count_tag, Integer.valueOf(localMediaFolderD != null ? localMediaFolderD.f() : 0));
        this.q.setTag(R.id.view_index_tag, 0);
        long jA = localMediaFolderD != null ? localMediaFolderD.a() : -1L;
        this.C.setEnabledLoadMore(true);
        hw1.u(getContext()).I(jA, this.k, new um2() { // from class: uv2
            @Override // defpackage.um2
            public final void a(List list2, int i, boolean z) {
                this.f26906a.C0(list2, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void z0(String str) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.I = mediaPlayer;
        try {
            mediaPlayer.setDataSource(str);
            this.I.prepare();
            this.I.setLooping(true);
            T0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<LocalMediaFolder> list) {
        if (list == null) {
            Z0(getString(R.string.picture_data_exception), R.drawable.picture_icon_data_error);
        } else if (list.size() > 0) {
            this.F.c(list);
            LocalMediaFolder localMediaFolder = list.get(0);
            localMediaFolder.q(true);
            this.q.setTag(R.id.view_count_tag, Integer.valueOf(localMediaFolder.f()));
            List<LocalMedia> listD = localMediaFolder.d();
            PictureImageGridAdapter pictureImageGridAdapter = this.E;
            if (pictureImageGridAdapter != null) {
                int iP = pictureImageGridAdapter.p();
                int size = listD.size();
                int i = this.N + iP;
                this.N = i;
                if (size >= iP) {
                    if (iP <= 0 || iP >= size || i == size) {
                        this.E.g(listD);
                    } else {
                        this.E.l().addAll(listD);
                        LocalMedia localMedia = this.E.l().get(0);
                        localMediaFolder.u(localMedia.o());
                        localMediaFolder.d().add(0, localMedia);
                        localMediaFolder.r(1);
                        localMediaFolder.w(localMediaFolder.f() + 1);
                        j1(this.F.e(), localMedia);
                    }
                }
                if (this.E.q()) {
                    Z0(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
                } else {
                    q0();
                }
            }
        } else {
            Z0(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
        }
        w();
    }

    private boolean v0(int i) {
        int i2;
        return i != 0 && (i2 = this.Q) > 0 && i2 < i;
    }

    private boolean w0(int i) {
        this.q.setTag(R.id.view_index_tag, Integer.valueOf(i));
        LocalMediaFolder localMediaFolderD = this.F.d(i);
        if (localMediaFolderD == null || localMediaFolderD.d() == null || localMediaFolderD.d().size() <= 0) {
            return false;
        }
        this.E.g(localMediaFolderD.d());
        this.k = localMediaFolderD.c();
        this.j = localMediaFolderD.n();
        this.C.smoothScrollToPosition(0);
        return true;
    }

    private boolean x0(LocalMedia localMedia) {
        LocalMedia localMediaM = this.E.m(0);
        if (localMediaM != null && localMedia != null) {
            if (localMediaM.o().equals(localMedia.o())) {
                return true;
            }
            if (jv2.e(localMedia.o()) && jv2.e(localMediaM.o()) && !TextUtils.isEmpty(localMedia.o()) && !TextUtils.isEmpty(localMediaM.o()) && localMedia.o().substring(localMedia.o().lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1).equals(localMediaM.o().substring(localMediaM.o().lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1))) {
                return true;
            }
        }
        return false;
    }

    private void y0(boolean z) {
        if (z) {
            r0(0);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int A() {
        return R.layout.picture_selector;
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public void E() {
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        int iB = yg.b(getContext(), R.attr.picture_title_textColor);
        if (iB != 0) {
            this.q.setTextColor(iB);
        }
        int iB2 = yg.b(getContext(), R.attr.picture_right_textColor);
        if (iB2 != 0) {
            this.r.setTextColor(iB2);
        }
        int iB3 = yg.b(getContext(), R.attr.picture_container_backgroundColor);
        if (iB3 != 0) {
            this.i.setBackgroundColor(iB3);
        }
        this.m.setImageDrawable(yg.d(getContext(), R.attr.picture_leftBack_icon, R.drawable.picture_icon_back));
        int i = this.f13038a.R0;
        if (i != 0) {
            this.n.setImageDrawable(ContextCompat.getDrawable(this, i));
        } else {
            this.n.setImageDrawable(yg.d(getContext(), R.attr.picture_arrow_down_icon, R.drawable.picture_icon_arrow_down));
        }
        int iB4 = yg.b(getContext(), R.attr.picture_bottom_bg);
        if (iB4 != 0) {
            this.D.setBackgroundColor(iB4);
        }
        ColorStateList colorStateListC = yg.c(getContext(), R.attr.picture_complete_textColor);
        if (colorStateListC != null) {
            this.s.setTextColor(colorStateListC);
        }
        ColorStateList colorStateListC2 = yg.c(getContext(), R.attr.picture_preview_textColor);
        if (colorStateListC2 != null) {
            this.v.setTextColor(colorStateListC2);
        }
        int iF = yg.f(getContext(), R.attr.picture_titleRightArrow_LeftPadding);
        if (iF != 0) {
            ((RelativeLayout.LayoutParams) this.n.getLayoutParams()).leftMargin = iF;
        }
        this.u.setBackground(yg.d(getContext(), R.attr.picture_num_style, R.drawable.picture_num_oval));
        int iF2 = yg.f(getContext(), R.attr.picture_titleBar_height);
        if (iF2 > 0) {
            this.o.getLayoutParams().height = iF2;
        }
        if (this.f13038a.O) {
            this.M.setButtonDrawable(yg.d(getContext(), R.attr.picture_original_check_style, R.drawable.picture_original_wechat_checkbox));
            int iB5 = yg.b(getContext(), R.attr.picture_original_text_color);
            if (iB5 != 0) {
                this.M.setTextColor(iB5);
            }
        }
        this.o.setBackgroundColor(this.d);
        this.E.h(this.g);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void F() {
        super.F();
        this.i = findViewById(R.id.container);
        this.o = findViewById(R.id.titleBar);
        this.m = (ImageView) findViewById(R.id.pictureLeftBack);
        this.q = (TextView) findViewById(R.id.picture_title);
        this.r = (TextView) findViewById(R.id.picture_right);
        this.s = (TextView) findViewById(R.id.picture_tv_ok);
        this.M = (CheckBox) findViewById(R.id.cb_original);
        this.n = (ImageView) findViewById(R.id.ivArrow);
        this.p = findViewById(R.id.viewClickMask);
        this.v = (TextView) findViewById(R.id.picture_id_preview);
        this.u = (TextView) findViewById(R.id.tv_media_num);
        this.C = (RecyclerPreloadView) findViewById(R.id.picture_recycler);
        this.D = (RelativeLayout) findViewById(R.id.select_bar_layout);
        this.t = (TextView) findViewById(R.id.tv_empty);
        y0(this.f13040c);
        if (!this.f13040c) {
            this.G = AnimationUtils.loadAnimation(this, R.anim.picture_anim_modal_in);
        }
        this.v.setOnClickListener(this);
        if (this.f13038a.b1) {
            this.o.setOnClickListener(this);
        }
        this.v.setVisibility((this.f13038a.f13110a == jv2.o() || !this.f13038a.T) ? 8 : 0);
        RelativeLayout relativeLayout = this.D;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        relativeLayout.setVisibility((pictureSelectionConfig.o == 1 && pictureSelectionConfig.f13112c) ? 8 : 0);
        this.m.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.q.setText(getString(this.f13038a.f13110a == jv2.o() ? R.string.picture_all_audio : R.string.picture_camera_roll));
        this.q.setTag(R.id.view_tag, -1);
        s11 s11Var = new s11(this);
        this.F = s11Var;
        s11Var.i(this.n);
        this.F.j(this);
        RecyclerPreloadView recyclerPreloadView = this.C;
        int i = this.f13038a.A;
        if (i <= 0) {
            i = 4;
        }
        recyclerPreloadView.addItemDecoration(new GridSpacingItemDecoration(i, cd3.a(this, 2.0f), false));
        RecyclerPreloadView recyclerPreloadView2 = this.C;
        Context context = getContext();
        int i2 = this.f13038a.A;
        recyclerPreloadView2.setLayoutManager(new GridLayoutManager(context, i2 > 0 ? i2 : 4));
        if (this.f13038a.X0) {
            this.C.setReachBottomRow(2);
            this.C.setOnRecyclerViewPreloadListener(this);
        } else {
            this.C.setHasFixedSize(true);
        }
        RecyclerView.ItemAnimator itemAnimator = this.C.getItemAnimator();
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            this.C.setItemAnimator(null);
        }
        J0();
        this.t.setText(this.f13038a.f13110a == jv2.o() ? getString(R.string.picture_audio_empty) : getString(R.string.picture_empty));
        jq3.g(this.t, this.f13038a.f13110a);
        PictureImageGridAdapter pictureImageGridAdapter = new PictureImageGridAdapter(getContext(), this.f13038a);
        this.E = pictureImageGridAdapter;
        pictureImageGridAdapter.z(this);
        int i3 = this.f13038a.a1;
        if (i3 == 1) {
            this.C.setAdapter(new AlphaInAnimationAdapter(this.E));
        } else if (i3 != 2) {
            this.C.setAdapter(this.E);
        } else {
            this.C.setAdapter(new SlideInBottomAnimationAdapter(this.E));
        }
        if (this.f13038a.O) {
            this.M.setVisibility(0);
            this.M.setChecked(this.f13038a.E0);
            this.M.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: pv2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f25351a.D0(compoundButton, z);
                }
            });
        }
    }

    protected void N0(Intent intent) {
        List<CutInfo> multipleOutput;
        if (intent == null || (multipleOutput = UCrop.getMultipleOutput(intent)) == null || multipleOutput.size() == 0) {
            return;
        }
        int size = multipleOutput.size();
        boolean zA = md3.a();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList");
        if (parcelableArrayListExtra != null) {
            this.E.h(parcelableArrayListExtra);
            this.E.notifyDataSetChanged();
        }
        PictureImageGridAdapter pictureImageGridAdapter = this.E;
        int i = 0;
        if ((pictureImageGridAdapter != null ? pictureImageGridAdapter.n().size() : 0) == size) {
            List<LocalMedia> listN = this.E.n();
            while (i < size) {
                CutInfo cutInfo = multipleOutput.get(i);
                LocalMedia localMedia = listN.get(i);
                localMedia.E(!TextUtils.isEmpty(cutInfo.getCutPath()));
                localMedia.S(cutInfo.getPath());
                localMedia.K(cutInfo.getMimeType());
                localMedia.F(cutInfo.getCutPath());
                localMedia.W(cutInfo.getImageWidth());
                localMedia.H(cutInfo.getImageHeight());
                localMedia.y(zA ? cutInfo.getCutPath() : localMedia.a());
                localMedia.V(!TextUtils.isEmpty(cutInfo.getCutPath()) ? new File(cutInfo.getCutPath()).length() : localMedia.s());
                i++;
            }
            C(listN);
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i < size) {
            CutInfo cutInfo2 = multipleOutput.get(i);
            LocalMedia localMedia2 = new LocalMedia();
            localMedia2.I(cutInfo2.getId());
            localMedia2.E(!TextUtils.isEmpty(cutInfo2.getCutPath()));
            localMedia2.S(cutInfo2.getPath());
            localMedia2.F(cutInfo2.getCutPath());
            localMedia2.K(cutInfo2.getMimeType());
            localMedia2.W(cutInfo2.getImageWidth());
            localMedia2.H(cutInfo2.getImageHeight());
            localMedia2.G(cutInfo2.getDuration());
            localMedia2.B(this.f13038a.f13110a);
            localMedia2.y(zA ? cutInfo2.getCutPath() : cutInfo2.getAndroidQToPath());
            if (!TextUtils.isEmpty(cutInfo2.getCutPath())) {
                localMedia2.V(new File(cutInfo2.getCutPath()).length());
            } else if (md3.a() && jv2.e(cutInfo2.getPath())) {
                localMedia2.V(!TextUtils.isEmpty(cutInfo2.getRealPath()) ? new File(cutInfo2.getRealPath()).length() : 0L);
            } else {
                localMedia2.V(new File(cutInfo2.getPath()).length());
            }
            arrayList.add(localMedia2);
            i++;
        }
        C(arrayList);
    }

    protected void P0(List<LocalMedia> list) {
    }

    @Override // defpackage.sm2
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public void d(LocalMedia localMedia, int i) {
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.o != 1 || !pictureSelectionConfig.f13112c) {
            g1(this.E.l(), i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localMedia);
        if (!this.f13038a.Y || !jv2.i(localMedia.i()) || this.f13038a.E0) {
            C(arrayList);
        } else {
            this.E.h(arrayList);
            p24.b(this, localMedia.o(), localMedia.i());
        }
    }

    public void U0() {
        try {
            MediaPlayer mediaPlayer = this.I;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    this.I.pause();
                } else {
                    this.I.start();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected void W0() {
        P();
        if (this.f13038a.X0) {
            hw1.u(getContext()).F(new um2() { // from class: sv2
                @Override // defpackage.um2
                public final void a(List list, int i, boolean z) {
                    this.f26322a.G0(list, i, z);
                }
            });
        } else {
            PictureThreadUtils.h(new a());
        }
    }

    protected void a1(final boolean z, String str) {
        if (isFinishing()) {
            return;
        }
        final tu2 tu2Var = new tu2(getContext(), R.layout.picture_wind_base_dialog);
        tu2Var.setCancelable(false);
        tu2Var.setCanceledOnTouchOutside(false);
        Button button = (Button) tu2Var.findViewById(R.id.btn_cancel);
        Button button2 = (Button) tu2Var.findViewById(R.id.btn_commit);
        button2.setText(getString(R.string.picture_go_setting));
        TextView textView = (TextView) tu2Var.findViewById(R.id.tvTitle);
        TextView textView2 = (TextView) tu2Var.findViewById(R.id.tv_content);
        textView.setText(getString(R.string.picture_prompt));
        textView2.setText(str);
        button.setOnClickListener(new View.OnClickListener() { // from class: qv2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25719a.H0(tu2Var, z, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: rv2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f26016a.I0(tu2Var, view);
            }
        });
        tu2Var.show();
    }

    @Override // defpackage.pm2
    public void c(View view, int i) {
        if (i == 0) {
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            S();
        } else {
            if (i != 1) {
                return;
            }
            PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
            U();
        }
    }

    public void e1() {
        if (qk0.a()) {
            return;
        }
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (pictureSelectionConfig.L) {
            f1();
            return;
        }
        int i = pictureSelectionConfig.f13110a;
        if (i == 0) {
            PhotoItemSelectedDialog photoItemSelectedDialogF = PhotoItemSelectedDialog.f();
            photoItemSelectedDialogF.h(this);
            photoItemSelectedDialogF.show(getSupportFragmentManager(), "PhotoItemSelectedDialog");
        } else if (i == 1) {
            S();
        } else if (i == 2) {
            U();
        } else {
            if (i != 3) {
                return;
            }
            T();
        }
    }

    public void g1(List<LocalMedia> list, int i) {
        LocalMedia localMedia = list.get(i);
        String strI = localMedia.i();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        if (jv2.j(strI)) {
            PictureSelectionConfig pictureSelectionConfig = this.f13038a;
            if (pictureSelectionConfig.o == 1 && !pictureSelectionConfig.U) {
                arrayList.add(localMedia);
                L(arrayList);
                return;
            } else {
                PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
                bundle.putParcelable("mediaKey", localMedia);
                yr1.b(getContext(), bundle, 166);
                return;
            }
        }
        if (jv2.g(strI)) {
            if (this.f13038a.o != 1) {
                f0(localMedia.o());
                return;
            } else {
                arrayList.add(localMedia);
                L(arrayList);
                return;
            }
        }
        PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
        List<LocalMedia> listN = this.E.n();
        kk1.b().d(new ArrayList(list));
        bundle.putParcelableArrayList("selectList", (ArrayList) listN);
        bundle.putInt("position", i);
        bundle.putBoolean("isOriginal", this.f13038a.E0);
        bundle.putBoolean("isShowCamera", this.E.s());
        bundle.putLong("bucket_id", h64.c(this.q.getTag(R.id.view_tag)));
        bundle.putInt("page", this.k);
        bundle.putParcelable("PictureSelectorConfig", this.f13038a);
        bundle.putInt("count", h64.a(this.q.getTag(R.id.view_count_tag)));
        bundle.putString("currentDirectory", this.q.getText().toString());
        Context context = getContext();
        PictureSelectionConfig pictureSelectionConfig2 = this.f13038a;
        yr1.a(context, pictureSelectionConfig2.K, bundle, pictureSelectionConfig2.o == 1 ? 69 : 609);
        overridePendingTransition(PictureSelectionConfig.k1.f13127c, R.anim.picture_anim_fade_in);
    }

    @Override // defpackage.sm2
    public void h(List<LocalMedia> list) {
        k0(list);
    }

    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public void A0(String str) {
        MediaPlayer mediaPlayer = this.I;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.I.reset();
                this.I.setDataSource(str);
                this.I.prepare();
                this.I.seekTo(0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // defpackage.sm2
    public void i() {
        if (!yr2.a(this, "android.permission.CAMERA")) {
            yr2.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 2);
        } else if (yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") && yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            e1();
        } else {
            yr2.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 5);
        }
    }

    @Override // defpackage.vm2
    public void j() {
        K0();
    }

    protected void k0(List<LocalMedia> list) {
        if (!(list.size() != 0)) {
            this.s.setEnabled(this.f13038a.x0);
            this.s.setSelected(false);
            this.v.setEnabled(false);
            this.v.setSelected(false);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            if (this.f13040c) {
                r0(list.size());
                return;
            } else {
                this.u.setVisibility(4);
                this.s.setText(getString(R.string.picture_please_select));
                return;
            }
        }
        this.s.setEnabled(true);
        this.s.setSelected(true);
        this.v.setEnabled(true);
        this.v.setSelected(true);
        PictureCropParameterStyle pictureCropParameterStyle2 = PictureSelectionConfig.j1;
        if (this.f13040c) {
            r0(list.size());
            return;
        }
        if (!this.H) {
            this.u.startAnimation(this.G);
        }
        this.u.setVisibility(0);
        this.u.setText(String.valueOf(list.size()));
        this.s.setText(getString(R.string.picture_completed));
        this.H = false;
    }

    @Override // defpackage.dm2
    public void m(int i, boolean z, long j, String str, List<LocalMedia> list) {
        this.E.A(this.f13038a.P && z);
        this.q.setText(str);
        TextView textView = this.q;
        int i2 = R.id.view_tag;
        long jC = h64.c(textView.getTag(i2));
        this.q.setTag(R.id.view_count_tag, Integer.valueOf(this.F.d(i) != null ? this.F.d(i).f() : 0));
        if (!this.f13038a.X0) {
            this.E.g(list);
            this.C.smoothScrollToPosition(0);
        } else if (jC != j) {
            Y0();
            if (!w0(i)) {
                this.k = 1;
                P();
                hw1.u(getContext()).I(j, this.k, new um2() { // from class: xv2
                    @Override // defpackage.um2
                    public final void a(List list2, int i3, boolean z2) {
                        this.f27878a.F0(list2, i3, z2);
                    }
                });
            }
        }
        this.q.setTag(i2, Long.valueOf(j));
        this.F.dismiss();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Throwable th;
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            if (i2 == 0) {
                V0(intent);
                return;
            } else {
                if (i2 != 96 || intent == null || (th = (Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)) == null) {
                    return;
                }
                zx3.b(getContext(), th.getMessage());
                return;
            }
        }
        if (i == 69) {
            b1(intent);
            return;
        }
        if (i == 166) {
            if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("selectList")) == null || parcelableArrayListExtra.size() <= 0) {
                return;
            }
            L(parcelableArrayListExtra);
            return;
        }
        if (i == 609) {
            N0(intent);
        } else {
            if (i != 909) {
                return;
            }
            m0(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void k0() {
        super.k0();
        xm2 xm2Var = PictureSelectionConfig.m1;
        if (xm2Var != null) {
            xm2Var.onCancel();
        }
        x();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pictureLeftBack || id == R.id.picture_right) {
            s11 s11Var = this.F;
            if (s11Var == null || !s11Var.isShowing()) {
                k0();
                return;
            } else {
                this.F.dismiss();
                return;
            }
        }
        if (id == R.id.picture_title || id == R.id.ivArrow || id == R.id.viewClickMask) {
            if (this.F.isShowing()) {
                this.F.dismiss();
                return;
            }
            if (this.F.g()) {
                return;
            }
            this.F.showAsDropDown(this.o);
            if (this.f13038a.f13112c) {
                return;
            }
            this.F.k(this.E.n());
            return;
        }
        if (id == R.id.picture_id_preview) {
            S0();
            return;
        }
        if (id == R.id.picture_tv_ok || id == R.id.tv_media_num) {
            Q0();
            return;
        }
        if (id == R.id.titleBar && this.f13038a.b1) {
            if (SystemClock.uptimeMillis() - this.P >= 500) {
                this.P = SystemClock.uptimeMillis();
            } else if (this.E.getItemCount() > 0) {
                this.C.scrollToPosition(0);
            }
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.Q = bundle.getInt("all_folder_size");
            this.N = bundle.getInt("oldCurrentListSize", 0);
            List<LocalMedia> listD = com.luck.picture.lib.c.d(bundle);
            if (listD == null) {
                listD = this.g;
            }
            this.g = listD;
            PictureImageGridAdapter pictureImageGridAdapter = this.E;
            if (pictureImageGridAdapter != null) {
                this.H = true;
                pictureImageGridAdapter.h(listD);
            }
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Handler handler;
        super.onDestroy();
        Animation animation = this.G;
        if (animation != null) {
            animation.cancel();
            this.G = null;
        }
        if (this.I == null || (handler = this.h) == null) {
            return;
        }
        handler.removeCallbacks(this.S);
        this.I.release();
        this.I = null;
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                a1(false, getString(R.string.picture_jurisdiction));
                return;
            } else {
                W0();
                return;
            }
        }
        if (i == 2) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                a1(true, getString(R.string.picture_camera));
                return;
            } else {
                i();
                return;
            }
        }
        if (i == 4) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                a1(false, getString(R.string.picture_audio));
                return;
            } else {
                f1();
                return;
            }
        }
        if (i != 5) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            a1(false, getString(R.string.picture_jurisdiction));
        } else {
            e1();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        CheckBox checkBox;
        super.onResume();
        if (this.O) {
            if (!yr2.a(this, "android.permission.READ_EXTERNAL_STORAGE") || !yr2.a(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                a1(false, getString(R.string.picture_jurisdiction));
            } else if (this.E.q()) {
                W0();
            }
            this.O = false;
        }
        PictureSelectionConfig pictureSelectionConfig = this.f13038a;
        if (!pictureSelectionConfig.O || (checkBox = this.M) == null) {
            return;
        }
        checkBox.setChecked(pictureSelectionConfig.E0);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PictureImageGridAdapter pictureImageGridAdapter = this.E;
        if (pictureImageGridAdapter != null) {
            bundle.putInt("oldCurrentListSize", pictureImageGridAdapter.p());
            if (this.F.e().size() > 0) {
                bundle.putInt("all_folder_size", this.F.d(0).f());
            }
            if (this.E.n() != null) {
                com.luck.picture.lib.c.g(bundle, this.E.n());
            }
        }
    }

    protected void r0(int i) {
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
}
