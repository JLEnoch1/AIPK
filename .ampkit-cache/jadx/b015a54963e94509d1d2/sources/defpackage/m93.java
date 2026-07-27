package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class m93 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WindowManager f24132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OrientationEventListener f24133c;
    private l93 d;

    class a extends OrientationEventListener {
        a(Context context, int i) {
            super(context, i);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int rotation;
            WindowManager windowManager = m93.this.f24132b;
            l93 l93Var = m93.this.d;
            if (m93.this.f24132b == null || l93Var == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == m93.this.f24131a) {
                return;
            }
            m93.this.f24131a = rotation;
            l93Var.a(rotation);
        }
    }

    public void e(Context context, l93 l93Var) {
        f();
        Context applicationContext = context.getApplicationContext();
        this.d = l93Var;
        this.f24132b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.f24133c = aVar;
        aVar.enable();
        this.f24131a = this.f24132b.getDefaultDisplay().getRotation();
    }

    public void f() {
        OrientationEventListener orientationEventListener = this.f24133c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f24133c = null;
        this.f24132b = null;
        this.d = null;
    }
}
