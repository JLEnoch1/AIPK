package defpackage;

import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class kk1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static kk1 f23389b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<LocalMedia> f23390a = new ArrayList();

    public static kk1 b() {
        if (f23389b == null) {
            synchronized (kk1.class) {
                if (f23389b == null) {
                    f23389b = new kk1();
                }
            }
        }
        return f23389b;
    }

    public void a() {
        this.f23390a.clear();
    }

    public List<LocalMedia> c() {
        return this.f23390a;
    }

    public void d(List<LocalMedia> list) {
        this.f23390a = list;
    }
}
