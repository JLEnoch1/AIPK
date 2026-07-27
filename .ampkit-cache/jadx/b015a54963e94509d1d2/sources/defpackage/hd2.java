package defpackage;

import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class hd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ViewPager f21829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    r02 f21830b;

    public hd2(ViewPager viewPager) {
        this.f21829a = viewPager;
        b();
    }

    private void b() {
        this.f21830b = new r02(this.f21829a.getContext());
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this.f21829a, this.f21830b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public r02 a() {
        return this.f21830b;
    }
}
