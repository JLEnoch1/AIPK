package defpackage;

import com.ss.android.socialbase.downloader.ae.cw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class uy4 implements df5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile uy4 f26936b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<df5> f26937a;

    class a implements ee5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cw f26939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ee5 f26940c;

        a(int i, cw cwVar, ee5 ee5Var) {
            this.f26938a = i;
            this.f26939b = cwVar;
            this.f26940c = ee5Var;
        }

        @Override // defpackage.ee5
        public void j() {
            uy4.this.c(this.f26939b, this.f26938a + 1, this.f26940c);
        }
    }

    private uy4() {
        ArrayList arrayList = new ArrayList();
        this.f26937a = arrayList;
        arrayList.add(new yk5());
        this.f26937a.add(new h95());
    }

    public static uy4 b() {
        if (f26936b == null) {
            synchronized (uy4.class) {
                if (f26936b == null) {
                    f26936b = new uy4();
                }
            }
        }
        return f26936b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(cw cwVar, int i, ee5 ee5Var) {
        if (i == this.f26937a.size() || i < 0) {
            ee5Var.j();
        } else {
            this.f26937a.get(i).a(cwVar, new a(i, cwVar, ee5Var));
        }
    }

    @Override // defpackage.df5
    public void a(cw cwVar, ee5 ee5Var) {
        if (cwVar != null && this.f26937a.size() != 0) {
            c(cwVar, 0, ee5Var);
        } else if (ee5Var != null) {
            ee5Var.j();
        }
    }
}
