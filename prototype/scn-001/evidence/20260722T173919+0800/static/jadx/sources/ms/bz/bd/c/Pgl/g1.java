package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import ms.bz.bd.c.Pgl.e1;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final HashSet f24322a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e1.pblb f24323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final e1.pgla f24324c;

    protected g1(e1.pblb pblbVar, pbld pbldVar) {
        this.f24323b = pblbVar;
        this.f24324c = pbldVar;
    }

    private void b(Context context, String str, String str2) {
        if (this.f24322a.contains(str)) {
            String.format(Locale.US, "%s already loaded previously!", str);
            return;
        }
        try {
            ((s1) this.f24323b).getClass();
            com.bytedance.sdk.openadsdk.l.m.j(str);
            this.f24322a.add(str);
            String.format(Locale.US, "%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            Object[] objArr = {Log.getStackTraceString(e)};
            Locale locale = Locale.US;
            String.format(locale, "Loading the library normally failed: %s", objArr);
            String.format(locale, "%s (%s) was not loaded normally, re-linking...", str, str2);
            ((s1) this.f24323b).getClass();
            String strMapLibraryName = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
            File file = str2 == null || str2.length() == 0 ? new File(xt.j(context, "lib", 0), strMapLibraryName) : new File(xt.j(context, "lib", 0), strMapLibraryName + "." + str2);
            if (!file.exists()) {
                File fileJ = xt.j(context, "lib", 0);
                ((s1) this.f24323b).getClass();
                String strMapLibraryName2 = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
                File file2 = str2 == null || str2.length() == 0 ? new File(xt.j(context, "lib", 0), strMapLibraryName2) : new File(xt.j(context, "lib", 0), strMapLibraryName2 + "." + str2);
                ((s1) this.f24323b).getClass();
                File[] fileArrListFiles = fileJ.listFiles(new f1((str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str)));
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        if (!file3.getAbsolutePath().equals(file2.getAbsolutePath())) {
                            file3.delete();
                        }
                    }
                }
                e1.pgla pglaVar = this.f24324c;
                String[] strArrA = ((s1) this.f24323b).a();
                ((s1) this.f24323b).getClass();
                ((pbld) pglaVar).b(context, strArrA, (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str), file, this);
            }
            e1.pblb pblbVar = this.f24323b;
            String absolutePath = file.getAbsolutePath();
            ((s1) pblbVar).getClass();
            System.load(absolutePath);
            this.f24322a.add(str);
            String.format(Locale.US, "%s (%s) was re-linked!", str, str2);
        }
    }

    public final void a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        String.format(Locale.US, "Beginning load of %s...", "Pglbizssdk_ml");
        b(context, "Pglbizssdk_ml", null);
    }
}
