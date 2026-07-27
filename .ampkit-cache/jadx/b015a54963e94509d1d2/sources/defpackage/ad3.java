package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import com.fluttercandies.photo_manager.core.utils.AndroidQDBUtils;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.k;
import kotlin.text.p;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(29)
public final class ad3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1246a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final File b(Context context, of ofVar, boolean z) {
        return new File(context.getCacheDir(), "pm_" + ofVar.e() + (z ? "_o" : "") + '_' + ofVar.b());
    }

    public final void a(Context context) {
        File[] fileArrListFiles;
        List<File> listQ;
        pn1.f(context, f.X);
        File cacheDir = context.getCacheDir();
        if (cacheDir == null || (fileArrListFiles = cacheDir.listFiles()) == null || (listQ = k.q(fileArrListFiles)) == null) {
            return;
        }
        for (File file : listQ) {
            String name = file.getName();
            pn1.e(name, "file.name");
            if (p.z(name, "pm_", false, 2, null)) {
                file.delete();
            }
        }
    }

    public final File c(Context context, of ofVar, boolean z) {
        pn1.f(context, f.X);
        pn1.f(ofVar, "assetEntity");
        long jE = ofVar.e();
        File fileB = b(context, ofVar, z);
        if (fileB.exists()) {
            return fileB;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriQ = AndroidQDBUtils.f9175b.q(jE, ofVar.getType(), z);
        if (pn1.a(uriQ, Uri.EMPTY)) {
            return null;
        }
        try {
            qz1.d("Caching " + jE + " [origin: " + z + "] into " + fileB.getAbsolutePath());
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriQ);
            FileOutputStream fileOutputStream = new FileOutputStream(fileB);
            if (inputStreamOpenInputStream != null) {
                try {
                    try {
                        jr.b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                        wx.a(inputStreamOpenInputStream, null);
                    } finally {
                    }
                } finally {
                }
            }
            wx.a(fileOutputStream, null);
            return fileB;
        } catch (Exception e) {
            qz1.c("Caching " + jE + " [origin: " + z + "] error", e);
            return null;
        }
    }
}
