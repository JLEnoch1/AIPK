package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.fluttercandies.photo_manager.core.utils.AndroidQDBUtils;
import com.fluttercandies.photo_manager.core.utils.DBUtils;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class au2 {
    public static final a d = new a(null);
    private static final ExecutorService e = Executors.newFixedThreadPool(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<m41<Bitmap>> f1915c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public au2(Context context) {
        pn1.f(context, f.X);
        this.f1913a = context;
        this.f1915c = new ArrayList<>();
    }

    private final IDBUtils n() {
        return (this.f1914b || Build.VERSION.SDK_INT < 29) ? DBUtils.f9177b : AndroidQDBUtils.f9175b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(m41 m41Var) throws ExecutionException, InterruptedException {
        pn1.f(m41Var, "$cacheFuture");
        if (m41Var.isCancelled()) {
            return;
        }
        m41Var.get();
    }

    public final of A(String str, String str2, String str3, String str4) {
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(str2, "title");
        pn1.f(str3, IBaseDBOperator.ORDER_BY_DESC);
        if (new File(str).exists()) {
            return n().A(this.f1913a, str, str2, str3, str4);
        }
        return null;
    }

    public final void B(boolean z) {
        this.f1914b = z;
    }

    public final void b(String str, o83 o83Var) {
        pn1.f(str, "id");
        pn1.f(o83Var, "resultHandler");
        o83Var.i(Boolean.valueOf(n().a(this.f1913a, str)));
    }

    public final void c() {
        List listI0 = CollectionsKt___CollectionsKt.i0(this.f1915c);
        this.f1915c.clear();
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            com.bumptech.glide.a.t(this.f1913a).e((m41) it.next());
        }
    }

    public final void d() {
        jx3.f23187a.a(this.f1913a);
        n().s(this.f1913a);
    }

    public final void e(String str, String str2, o83 o83Var) {
        pn1.f(str, "assetId");
        pn1.f(str2, "galleryId");
        pn1.f(o83Var, "resultHandler");
        try {
            of ofVarN = n().n(this.f1913a, str, str2);
            if (ofVarN == null) {
                o83Var.i(null);
            } else {
                o83Var.i(u40.f26706a.a(ofVarN));
            }
        } catch (Exception e2) {
            qz1.b(e2);
            o83Var.i(null);
        }
    }

    public final of f(String str) {
        pn1.f(str, "id");
        return IDBUtils.DefaultImpls.f(n(), this.f1913a, str, false, 4, null);
    }

    public final qf g(String str, int i, xw0 xw0Var) {
        pn1.f(str, "id");
        pn1.f(xw0Var, "option");
        if (!pn1.a(str, "isAll")) {
            qf qfVarF = n().f(this.f1913a, str, i, xw0Var);
            if (qfVarF != null && xw0Var.a()) {
                n().j(this.f1913a, qfVarF);
            }
            return qfVarF;
        }
        List<qf> listD = n().D(this.f1913a, i, xw0Var);
        if (listD.isEmpty()) {
            return null;
        }
        Iterator<qf> it = listD.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += it.next().a();
        }
        qf qfVar = new qf("isAll", "Recent", iA, i, true, null, 32, null);
        if (!xw0Var.a()) {
            return qfVar;
        }
        n().j(this.f1913a, qfVar);
        return qfVar;
    }

    public final void h(o83 o83Var, xw0 xw0Var, int i) {
        pn1.f(o83Var, "resultHandler");
        pn1.f(xw0Var, "option");
        o83Var.i(Integer.valueOf(n().p(this.f1913a, xw0Var, i)));
    }

    public final List<of> i(String str, int i, int i2, int i3, xw0 xw0Var) {
        pn1.f(str, "id");
        pn1.f(xw0Var, "option");
        if (pn1.a(str, "isAll")) {
            str = "";
        }
        return n().g(this.f1913a, str, i2, i3, i, xw0Var);
    }

    public final List<of> j(String str, int i, int i2, int i3, xw0 xw0Var) {
        pn1.f(str, "galleryId");
        pn1.f(xw0Var, "option");
        if (pn1.a(str, "isAll")) {
            str = "";
        }
        return n().E(this.f1913a, str, i2, i3, i, xw0Var);
    }

    public final List<qf> k(int i, boolean z, boolean z2, xw0 xw0Var) {
        pn1.f(xw0Var, "option");
        if (z2) {
            return n().u(this.f1913a, i, xw0Var);
        }
        List<qf> listD = n().D(this.f1913a, i, xw0Var);
        if (!z) {
            return listD;
        }
        Iterator<qf> it = listD.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return CollectionsKt___CollectionsKt.a0(n.e(new qf("isAll", "Recent", iA, i, true, null, 32, null)), listD);
    }

    public final void l(o83 o83Var, xw0 xw0Var, int i, int i2, int i3) {
        pn1.f(o83Var, "resultHandler");
        pn1.f(xw0Var, "option");
        o83Var.i(u40.f26706a.b(n().i(this.f1913a, xw0Var, i, i2, i3)));
    }

    public final void m(o83 o83Var) {
        pn1.f(o83Var, "resultHandler");
        o83Var.i(n().r(this.f1913a));
    }

    public final void o(String str, boolean z, o83 o83Var) {
        pn1.f(str, "id");
        pn1.f(o83Var, "resultHandler");
        o83Var.i(n().z(this.f1913a, str, z));
    }

    public final Map<String, Double> p(String str) {
        pn1.f(str, "id");
        ExifInterface exifInterfaceB = n().B(this.f1913a, str);
        double[] latLong = exifInterfaceB != null ? exifInterfaceB.getLatLong() : null;
        return latLong == null ? b0.k(k14.a("lat", Double.valueOf(0.0d)), k14.a("lng", Double.valueOf(0.0d))) : b0.k(k14.a("lat", Double.valueOf(latLong[0])), k14.a("lng", Double.valueOf(latLong[1])));
    }

    public final String q(long j, int i) {
        return n().F(this.f1913a, j, i);
    }

    public final void r(String str, o83 o83Var, boolean z) {
        pn1.f(str, "id");
        pn1.f(o83Var, "resultHandler");
        of ofVarF = IDBUtils.DefaultImpls.f(n(), this.f1913a, str, false, 4, null);
        if (ofVarF == null) {
            o83.l(o83Var, "The asset not found", null, null, 6, null);
            return;
        }
        try {
            o83Var.i(n().x(this.f1913a, ofVarF, z));
        } catch (Exception e2) {
            n().v(this.f1913a, str);
            o83Var.k("202", "get originBytes error", e2);
        }
    }

    public final void s(String str, cx3 cx3Var, o83 o83Var) {
        pn1.f(str, "id");
        pn1.f(cx3Var, "option");
        pn1.f(o83Var, "resultHandler");
        int iE = cx3Var.e();
        int iC = cx3Var.c();
        int iD = cx3Var.d();
        Bitmap.CompressFormat compressFormatA = cx3Var.a();
        long jB = cx3Var.b();
        try {
            of ofVarF = IDBUtils.DefaultImpls.f(n(), this.f1913a, str, false, 4, null);
            if (ofVarF == null) {
                o83.l(o83Var, "The asset not found!", null, null, 6, null);
            } else {
                jx3.f23187a.b(this.f1913a, ofVarF, cx3Var.e(), cx3Var.c(), compressFormatA, iD, jB, o83Var.e());
            }
        } catch (Exception e2) {
            Log.e("PhotoManager", "get " + str + " thumbnail error, width : " + iE + ", height: " + iC, e2);
            n().v(this.f1913a, str);
            o83Var.k("201", "get thumb error", e2);
        }
    }

    public final Uri t(String str) {
        pn1.f(str, "id");
        of ofVarF = IDBUtils.DefaultImpls.f(n(), this.f1913a, str, false, 4, null);
        if (ofVarF != null) {
            return ofVarF.m();
        }
        return null;
    }

    public final void u(String str, String str2, o83 o83Var) {
        pn1.f(str, "assetId");
        pn1.f(str2, "albumId");
        pn1.f(o83Var, "resultHandler");
        try {
            of ofVarC = n().C(this.f1913a, str, str2);
            if (ofVarC == null) {
                o83Var.i(null);
            } else {
                o83Var.i(u40.f26706a.a(ofVarC));
            }
        } catch (Exception e2) {
            qz1.b(e2);
            o83Var.i(null);
        }
    }

    public final void v(o83 o83Var) {
        pn1.f(o83Var, "resultHandler");
        o83Var.i(Boolean.valueOf(n().d(this.f1913a)));
    }

    public final void w(List<String> list, cx3 cx3Var, o83 o83Var) {
        pn1.f(list, MemberChangeAttachment.TAG_ACCOUNTS);
        pn1.f(cx3Var, "option");
        pn1.f(o83Var, "resultHandler");
        Iterator<String> it = n().m(this.f1913a, list).iterator();
        while (it.hasNext()) {
            this.f1915c.add(jx3.f23187a.c(this.f1913a, it.next(), cx3Var));
        }
        o83Var.i(1);
        for (final m41 m41Var : CollectionsKt___CollectionsKt.i0(this.f1915c)) {
            e.execute(new Runnable() { // from class: zt2
                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    au2.x(m41Var);
                }
            });
        }
    }

    public final of y(String str, String str2, String str3, String str4) {
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(str2, "title");
        pn1.f(str3, "description");
        return n().l(this.f1913a, str, str2, str3, str4);
    }

    public final of z(byte[] bArr, String str, String str2, String str3) {
        pn1.f(bArr, "image");
        pn1.f(str, "title");
        pn1.f(str2, "description");
        return n().e(this.f1913a, bArr, str, str2, str3);
    }
}
