package defpackage;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class ui {
    private static final String i = "ui";
    private static final Collection<String> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26801c;
    private final Camera d;
    private Handler e;
    private int f = 1;
    private final Handler.Callback g;
    private final Camera.AutoFocusCallback h;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != ui.this.f) {
                return false;
            }
            ui.this.h();
            return true;
        }
    }

    class b implements Camera.AutoFocusCallback {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            ui.this.f26800b = false;
            ui.this.f();
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            ui.this.e.post(new Runnable() { // from class: vi
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27112a.b();
                }
            });
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public ui(Camera camera, CameraSettings cameraSettings) {
        a aVar = new a();
        this.g = aVar;
        this.h = new b();
        this.e = new Handler(aVar);
        this.d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z = cameraSettings.c() && j.contains(focusMode);
        this.f26801c = z;
        Log.i(i, "Current focus mode '" + focusMode + "'; use auto focus? " + z);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        if (!this.f26799a && !this.e.hasMessages(this.f)) {
            Handler handler = this.e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f), 2000L);
        }
    }

    private void g() {
        this.e.removeMessages(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!this.f26801c || this.f26799a || this.f26800b) {
            return;
        }
        try {
            this.d.autoFocus(this.h);
            this.f26800b = true;
        } catch (RuntimeException e) {
            Log.w(i, "Unexpected exception while focusing", e);
            f();
        }
    }

    public void i() {
        this.f26799a = false;
        h();
    }

    public void j() {
        this.f26799a = true;
        this.f26800b = false;
        g();
        if (this.f26801c) {
            try {
                this.d.cancelAutoFocus();
            } catch (RuntimeException e) {
                Log.w(i, "Unexpected exception while cancelling focusing", e);
            }
        }
    }
}
