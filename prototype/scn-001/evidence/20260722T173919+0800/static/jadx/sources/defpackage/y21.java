package defpackage;

import android.content.Context;
import com.facebook.drawee.backends.pipeline.b;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class y21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f28267a = y21.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static hw2 f28268b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f28269c = false;

    private y21() {
    }

    public static void a(Context context) {
        b(context, null, null);
    }

    public static void b(Context context, @Nullable uj1 uj1Var, @Nullable vl0 vl0Var) {
        if (z21.d()) {
            z21.a("Fresco#initialize");
        }
        if (f28269c) {
            su0.s(f28267a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f28269c = true;
        }
        try {
            if (z21.d()) {
                z21.a("Fresco.initialize->SoLoader.init");
            }
            SoLoader.d(context, 0);
            if (z21.d()) {
                z21.b();
            }
            Context applicationContext = context.getApplicationContext();
            if (uj1Var == null) {
                wj1.v(applicationContext);
            } else {
                wj1.u(uj1Var);
            }
            c(applicationContext, vl0Var);
            if (z21.d()) {
                z21.b();
            }
        } catch (IOException e) {
            if (z21.d()) {
                z21.b();
            }
            throw new RuntimeException("Could not initialize SoLoader", e);
        }
    }

    private static void c(Context context, @Nullable vl0 vl0Var) {
        if (z21.d()) {
            z21.a("Fresco.initializeDrawee");
        }
        hw2 hw2Var = new hw2(context, vl0Var);
        f28268b = hw2Var;
        SimpleDraweeView.i(hw2Var);
        if (z21.d()) {
            z21.b();
        }
    }

    public static b d() {
        return f28268b.get();
    }
}
