package v4;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.secret.prettyhezi.R;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f14098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SwipeBackLayout f14099b;

    public a(Activity activity) {
        this.f14098a = activity;
    }

    public View a(int i6) {
        SwipeBackLayout swipeBackLayout = this.f14099b;
        if (swipeBackLayout != null) {
            return swipeBackLayout.findViewById(i6);
        }
        return null;
    }

    public SwipeBackLayout b() {
        return this.f14099b;
    }

    public void c() {
        this.f14098a.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f14098a.getWindow().getDecorView().setBackgroundDrawable(null);
        this.f14099b = (SwipeBackLayout) LayoutInflater.from(this.f14098a).inflate(R.layout.swipeback_layout, (ViewGroup) null);
    }

    public void d() {
        this.f14099b.p(this.f14098a);
    }
}
