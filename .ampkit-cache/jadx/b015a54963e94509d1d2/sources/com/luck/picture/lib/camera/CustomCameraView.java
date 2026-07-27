package com.luck.picture.lib.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.view.CameraView;
import androidx.camera.view.video.OnVideoSavedCallback;
import androidx.camera.view.video.OutputFileResults;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.luck.picture.lib.R;
import com.luck.picture.lib.camera.CustomCameraView;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.umeng.analytics.pro.by;
import defpackage.c90;
import defpackage.cv2;
import defpackage.dt;
import defpackage.fv;
import defpackage.ix;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.l8;
import defpackage.md3;
import defpackage.q62;
import defpackage.t14;
import defpackage.vh1;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class CustomCameraView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PictureSelectionConfig f13070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private dt f13071c;
    private ix d;
    private vh1 e;
    private CameraView f;
    private ImageView g;
    private ImageView h;
    private ImageView i;
    private CaptureLayout j;
    private MediaPlayer k;
    private TextureView l;
    private long m;
    private File n;
    private File o;
    private TextureView.SurfaceTextureListener p;

    class a implements fv {

        /* JADX INFO: renamed from: com.luck.picture.lib.camera.CustomCameraView$a$a, reason: collision with other inner class name */
        class C0494a implements OnVideoSavedCallback {

            /* JADX INFO: renamed from: com.luck.picture.lib.camera.CustomCameraView$a$a$a, reason: collision with other inner class name */
            class C0495a extends PictureThreadUtils.d<Boolean> {
                C0495a() {
                }

                @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
                /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
                public Boolean d() {
                    return Boolean.valueOf(l8.b(CustomCameraView.this.getContext(), CustomCameraView.this.n, Uri.parse(CustomCameraView.this.f13070b.U0)));
                }

                @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public void i(Boolean bool) {
                    PictureThreadUtils.e(PictureThreadUtils.j());
                }
            }

            C0494a() {
            }

            @Override // androidx.camera.view.video.OnVideoSavedCallback
            public void onError(int i, @NonNull String str, @Nullable Throwable th) {
                if (CustomCameraView.this.f13071c != null) {
                    CustomCameraView.this.f13071c.onError(i, str, th);
                }
            }

            @Override // androidx.camera.view.video.OnVideoSavedCallback
            public void onVideoSaved(@NonNull OutputFileResults outputFileResults) {
                if (CustomCameraView.this.m < 1500 && CustomCameraView.this.n.exists() && CustomCameraView.this.n.delete()) {
                    return;
                }
                if (md3.a() && jv2.e(CustomCameraView.this.f13070b.U0)) {
                    PictureThreadUtils.h(new C0495a());
                }
                CustomCameraView.this.l.setVisibility(0);
                CustomCameraView.this.f.setVisibility(4);
                if (!CustomCameraView.this.l.isAvailable()) {
                    CustomCameraView.this.l.setSurfaceTextureListener(CustomCameraView.this.p);
                } else {
                    CustomCameraView customCameraView = CustomCameraView.this;
                    customCameraView.J(customCameraView.n);
                }
            }
        }

        a() {
        }

        @Override // defpackage.fv
        public void a(float f) {
        }

        @Override // defpackage.fv
        public void b(long j) {
            CustomCameraView.this.m = j;
            CustomCameraView.this.h.setVisibility(0);
            CustomCameraView.this.i.setVisibility(0);
            CustomCameraView.this.j.r();
            CustomCameraView.this.j.setTextWithAnimation(CustomCameraView.this.getContext().getString(R.string.picture_recording_time_is_short));
            CustomCameraView.this.f.stopRecording();
        }

        @Override // defpackage.fv
        public void c() {
            CustomCameraView.this.h.setVisibility(4);
            CustomCameraView.this.i.setVisibility(4);
            CustomCameraView.this.f.setCaptureMode(CameraView.CaptureMode.VIDEO);
            CustomCameraView customCameraView = CustomCameraView.this;
            customCameraView.n = customCameraView.z();
            CustomCameraView.this.f.startRecording(CustomCameraView.this.n, ContextCompat.getMainExecutor(CustomCameraView.this.getContext()), new C0494a());
        }

        @Override // defpackage.fv
        public void d() {
            if (CustomCameraView.this.f13071c != null) {
                CustomCameraView.this.f13071c.onError(0, "An unknown error", null);
            }
        }

        @Override // defpackage.fv
        public void e(long j) {
            CustomCameraView.this.m = j;
            CustomCameraView.this.f.stopRecording();
        }

        @Override // defpackage.fv
        public void f() {
            CustomCameraView.this.h.setVisibility(4);
            CustomCameraView.this.i.setVisibility(4);
            CustomCameraView.this.f.setCaptureMode(CameraView.CaptureMode.IMAGE);
            File fileY = CustomCameraView.this.y();
            if (fileY == null) {
                return;
            }
            CustomCameraView.this.o = fileY;
            CustomCameraView.this.f.takePicture(new ImageCapture.OutputFileOptions.Builder(CustomCameraView.this.o).build(), ContextCompat.getMainExecutor(CustomCameraView.this.getContext()), new d(CustomCameraView.this.getContext(), CustomCameraView.this.f13070b, fileY, CustomCameraView.this.g, CustomCameraView.this.j, CustomCameraView.this.e, CustomCameraView.this.f13071c));
        }
    }

    class b implements t14 {
        b() {
        }

        @Override // defpackage.t14
        public void a() {
            if (CustomCameraView.this.f.getCaptureMode() == CameraView.CaptureMode.VIDEO) {
                if (CustomCameraView.this.n == null) {
                    return;
                }
                CustomCameraView.this.K();
                if (CustomCameraView.this.f13071c == null && CustomCameraView.this.n.exists()) {
                    return;
                }
                CustomCameraView.this.f13071c.a(CustomCameraView.this.n);
                return;
            }
            if (CustomCameraView.this.o == null || !CustomCameraView.this.o.exists()) {
                return;
            }
            CustomCameraView.this.g.setVisibility(4);
            if (CustomCameraView.this.f13071c != null) {
                CustomCameraView.this.f13071c.b(CustomCameraView.this.o);
            }
        }

        @Override // defpackage.t14
        public void cancel() {
            CustomCameraView.this.K();
            CustomCameraView.this.H();
        }
    }

    class c implements TextureView.SurfaceTextureListener {
        c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            CustomCameraView customCameraView = CustomCameraView.this;
            customCameraView.J(customCameraView.n);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    private static class d implements ImageCapture.OnImageSavedCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<Context> f13076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<PictureSelectionConfig> f13077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<File> f13078c;
        private WeakReference<ImageView> d;
        private WeakReference<CaptureLayout> e;
        private WeakReference<vh1> f;
        private WeakReference<dt> g;

        class a extends PictureThreadUtils.d<Boolean> {
            a() {
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Boolean d() {
                return Boolean.valueOf(l8.b((Context) d.this.f13076a.get(), (File) d.this.f13078c.get(), Uri.parse(((PictureSelectionConfig) d.this.f13077b.get()).U0)));
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void i(Boolean bool) {
                PictureThreadUtils.e(PictureThreadUtils.j());
            }
        }

        public d(Context context, PictureSelectionConfig pictureSelectionConfig, File file, ImageView imageView, CaptureLayout captureLayout, vh1 vh1Var, dt dtVar) {
            this.f13076a = new WeakReference<>(context);
            this.f13077b = new WeakReference<>(pictureSelectionConfig);
            this.f13078c = new WeakReference<>(file);
            this.d = new WeakReference<>(imageView);
            this.e = new WeakReference<>(captureLayout);
            this.f = new WeakReference<>(vh1Var);
            this.g = new WeakReference<>(dtVar);
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        public void onError(@NonNull ImageCaptureException imageCaptureException) {
            if (this.g.get() != null) {
                this.g.get().onError(imageCaptureException.getImageCaptureError(), imageCaptureException.getMessage(), imageCaptureException.getCause());
            }
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        public void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults) {
            if (this.f13077b.get() != null && md3.a() && jv2.e(this.f13077b.get().U0)) {
                PictureThreadUtils.h(new a());
            }
            if (this.f.get() != null && this.f13078c.get() != null && this.d.get() != null) {
                this.f.get().a(this.f13078c.get(), this.d.get());
            }
            if (this.d.get() != null) {
                this.d.get().setVisibility(0);
            }
            if (this.e.get() != null) {
                this.e.get().t();
            }
        }
    }

    public CustomCameraView(Context context) {
        this(context, null);
    }

    private Uri A(int i) {
        return i == jv2.s() ? q62.c(getContext(), this.f13070b.e) : q62.a(getContext(), this.f13070b.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(View view) {
        int i = this.f13069a + 1;
        this.f13069a = i;
        if (i > 35) {
            this.f13069a = 33;
        }
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(View view) {
        this.f.toggleCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        ix ixVar = this.d;
        if (ixVar != null) {
            ixVar.onClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        float videoWidth = (mediaPlayer.getVideoWidth() * 1.0f) / mediaPlayer.getVideoHeight();
        int width = this.l.getWidth();
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        layoutParams.height = (int) (width / videoWidth);
        this.l.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (this.f.getCaptureMode() == CameraView.CaptureMode.VIDEO) {
            if (this.f.isRecording()) {
                this.f.stopRecording();
            }
            File file = this.n;
            if (file != null && file.exists()) {
                this.n.delete();
                if (md3.a() && jv2.e(this.f13070b.U0)) {
                    getContext().getContentResolver().delete(Uri.parse(this.f13070b.U0), null, null);
                } else {
                    new com.luck.picture.lib.a(getContext(), this.n.getAbsolutePath());
                }
            }
        } else {
            this.g.setVisibility(4);
            File file2 = this.o;
            if (file2 != null && file2.exists()) {
                this.o.delete();
                if (md3.a() && jv2.e(this.f13070b.U0)) {
                    getContext().getContentResolver().delete(Uri.parse(this.f13070b.U0), null, null);
                } else {
                    new com.luck.picture.lib.a(getContext(), this.o.getAbsolutePath());
                }
            }
        }
        this.h.setVisibility(0);
        this.i.setVisibility(0);
        this.f.setVisibility(0);
        this.j.r();
    }

    private void I() {
        switch (this.f13069a) {
            case 33:
                this.i.setImageResource(R.drawable.picture_ic_flash_auto);
                this.f.setFlash(0);
                break;
            case 34:
                this.i.setImageResource(R.drawable.picture_ic_flash_on);
                this.f.setFlash(1);
                break;
            case 35:
                this.i.setImageResource(R.drawable.picture_ic_flash_off);
                this.f.setFlash(2);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(File file) {
        try {
            if (this.k == null) {
                this.k = new MediaPlayer();
            }
            this.k.setDataSource(file.getAbsolutePath());
            this.k.setSurface(new Surface(this.l.getSurfaceTexture()));
            this.k.setLooping(true);
            this.k.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: r60
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.f25814a.G(mediaPlayer);
                }
            });
            this.k.prepareAsync();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        MediaPlayer mediaPlayer = this.k;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.k.release();
            this.k = null;
        }
        this.l.setVisibility(8);
    }

    public void B() {
        setWillNotDraw(false);
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.picture_color_black));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.picture_camera_view, this);
        CameraView cameraView = (CameraView) viewInflate.findViewById(R.id.cameraView);
        this.f = cameraView;
        cameraView.enableTorch(true);
        this.l = (TextureView) viewInflate.findViewById(R.id.video_play_preview);
        this.g = (ImageView) viewInflate.findViewById(R.id.image_preview);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image_switch);
        this.h = imageView;
        imageView.setImageResource(R.drawable.picture_ic_camera);
        this.i = (ImageView) viewInflate.findViewById(R.id.image_flash);
        I();
        this.i.setOnClickListener(new View.OnClickListener() { // from class: o60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24742a.C(view);
            }
        });
        CaptureLayout captureLayout = (CaptureLayout) viewInflate.findViewById(R.id.capture_layout);
        this.j = captureLayout;
        captureLayout.setDuration(by.f18323b);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: p60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25130a.D(view);
            }
        });
        this.j.setCaptureListener(new a());
        this.j.setTypeListener(new b());
        this.j.setLeftClickListener(new ix() { // from class: q60
            @Override // defpackage.ix
            public final void onClick() {
                this.f25464a.E();
            }
        });
    }

    public CameraView getCameraView() {
        return this.f;
    }

    public CaptureLayout getCaptureLayout() {
        return this.j;
    }

    public void setBindToLifecycle(LifecycleOwner lifecycleOwner) {
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0) {
            this.f.bindToLifecycle(lifecycleOwner);
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: s60
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    CustomCameraView.F(lifecycleOwner2, event);
                }
            });
        }
    }

    public void setCameraListener(dt dtVar) {
        this.f13071c = dtVar;
    }

    public void setImageCallbackListener(vh1 vh1Var) {
        this.e = vh1Var;
    }

    public void setOnClickListener(ix ixVar) {
        this.d = ixVar;
    }

    public void setPictureSelectionConfig(PictureSelectionConfig pictureSelectionConfig) {
        this.f13070b = pictureSelectionConfig;
    }

    public void setRecordVideoMaxTime(int i) {
        this.j.setDuration(i * 1000);
    }

    public void setRecordVideoMinTime(int i) {
        this.j.setMinDuration(i * 1000);
    }

    public File y() {
        String strD;
        String str;
        if (md3.a()) {
            File file = new File(cv2.m(getContext()));
            if (!file.exists()) {
                file.mkdirs();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f13070b.D0);
            String strReplaceAll = this.f13070b.e.startsWith("image/") ? this.f13070b.e.replaceAll("image/", ".") : ".jpeg";
            if (zIsEmpty) {
                str = c90.d("IMG_") + strReplaceAll;
            } else {
                str = this.f13070b.D0;
            }
            File file2 = new File(file, str);
            Uri uriA = A(jv2.q());
            if (uriA != null) {
                this.f13070b.U0 = uriA.toString();
            }
            return file2;
        }
        if (TextUtils.isEmpty(this.f13070b.D0)) {
            strD = "";
        } else {
            boolean zM = jv2.m(this.f13070b.D0);
            PictureSelectionConfig pictureSelectionConfig = this.f13070b;
            pictureSelectionConfig.D0 = !zM ? jq3.e(pictureSelectionConfig.D0, ".jpeg") : pictureSelectionConfig.D0;
            PictureSelectionConfig pictureSelectionConfig2 = this.f13070b;
            boolean z = pictureSelectionConfig2.f13111b;
            strD = pictureSelectionConfig2.D0;
            if (!z) {
                strD = jq3.d(strD);
            }
        }
        Context context = getContext();
        int iQ = jv2.q();
        PictureSelectionConfig pictureSelectionConfig3 = this.f13070b;
        File fileF = cv2.f(context, iQ, strD, pictureSelectionConfig3.e, pictureSelectionConfig3.S0);
        this.f13070b.U0 = fileF.getAbsolutePath();
        return fileF;
    }

    public File z() {
        String strD;
        String str;
        if (md3.a()) {
            File file = new File(cv2.p(getContext()));
            if (!file.exists()) {
                file.mkdirs();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f13070b.D0);
            String strReplaceAll = this.f13070b.e.startsWith("video/") ? this.f13070b.e.replaceAll("video/", ".") : ".mp4";
            if (zIsEmpty) {
                str = c90.d("VID_") + strReplaceAll;
            } else {
                str = this.f13070b.D0;
            }
            File file2 = new File(file, str);
            Uri uriA = A(jv2.s());
            if (uriA != null) {
                this.f13070b.U0 = uriA.toString();
            }
            return file2;
        }
        if (TextUtils.isEmpty(this.f13070b.D0)) {
            strD = "";
        } else {
            boolean zM = jv2.m(this.f13070b.D0);
            PictureSelectionConfig pictureSelectionConfig = this.f13070b;
            pictureSelectionConfig.D0 = !zM ? jq3.e(pictureSelectionConfig.D0, ".mp4") : pictureSelectionConfig.D0;
            PictureSelectionConfig pictureSelectionConfig2 = this.f13070b;
            boolean z = pictureSelectionConfig2.f13111b;
            strD = pictureSelectionConfig2.D0;
            if (!z) {
                strD = jq3.d(strD);
            }
        }
        Context context = getContext();
        int iS = jv2.s();
        PictureSelectionConfig pictureSelectionConfig3 = this.f13070b;
        File fileF = cv2.f(context, iS, strD, pictureSelectionConfig3.e, pictureSelectionConfig3.S0);
        this.f13070b.U0 = fileF.getAbsolutePath();
        return fileF;
    }

    public CustomCameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomCameraView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13069a = 35;
        this.m = 0L;
        this.p = new c();
        B();
    }
}
