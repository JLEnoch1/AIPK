package defpackage;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class y11<INFO> implements s40<INFO> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<s40<? super INFO>> f28263a = new ArrayList(2);

    private synchronized void i(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    @Override // defpackage.s40
    public void a(String str, @Nullable INFO info) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.a(str, info);
                }
            } catch (Exception e) {
                i("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // defpackage.s40
    public synchronized void b(String str, Throwable th) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.b(str, th);
                }
            } catch (Exception e) {
                i("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // defpackage.s40
    public synchronized void c(String str) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.c(str);
                }
            } catch (Exception e) {
                i("InternalListener exception in onRelease", e);
            }
        }
    }

    @Override // defpackage.s40
    public synchronized void d(String str, @Nullable INFO info, @Nullable Animatable animatable) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.d(str, info, animatable);
                }
            } catch (Exception e) {
                i("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // defpackage.s40
    public synchronized void e(String str, Object obj) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.e(str, obj);
                }
            } catch (Exception e) {
                i("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // defpackage.s40
    public void f(String str, Throwable th) {
        int size = this.f28263a.size();
        for (int i = 0; i < size; i++) {
            try {
                s40<? super INFO> s40Var = this.f28263a.get(i);
                if (s40Var != null) {
                    s40Var.f(str, th);
                }
            } catch (Exception e) {
                i("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    public synchronized void g(s40<? super INFO> s40Var) {
        this.f28263a.add(s40Var);
    }

    public synchronized void h() {
        this.f28263a.clear();
    }

    public synchronized void j(s40<? super INFO> s40Var) {
        int iIndexOf = this.f28263a.indexOf(s40Var);
        if (iIndexOf != -1) {
            this.f28263a.set(iIndexOf, null);
        }
    }
}
