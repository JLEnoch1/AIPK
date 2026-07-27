package g4;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Server.x;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f10688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ArrayList f10689b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static com.secret.prettyhezi.controls.g f10690c = null;

    /* JADX INFO: renamed from: g4.a$a, reason: collision with other inner class name */
    class C0169a implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f10691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g.c f10692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f10694d;

        C0169a(Yclh4J3zF yclh4J3zF, g.c cVar, String str, String str2) {
            this.f10691a = yclh4J3zF;
            this.f10692b = cVar;
            this.f10693c = str;
            this.f10694d = str2;
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void a() {
            this.f10691a.j(a.f10690c);
            a.f10689b.remove(this.f10693c);
            if (a.f10689b.size() == 0) {
                this.f10692b.a();
            } else {
                a.e(this.f10691a, (String) a.f10689b.get(0), this.f10694d, this.f10692b);
            }
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void b() {
            this.f10691a.j(a.f10690c);
            this.f10692b.b();
        }
    }

    class b implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f10696b;

        b(String str, Yclh4J3zF yclh4J3zF) {
            this.f10695a = str;
            this.f10696b = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void a() {
            this.f10696b.z("Failed to download");
            this.f10696b.finish();
        }

        @Override // com.secret.prettyhezi.controls.g.c
        public void b() {
            a.b(this.f10695a);
        }
    }

    public static void a(Yclh4J3zF yclh4J3zF, String str, g.c cVar) {
        String strLatestApk = com.secret.prettyhezi.Server.g.latestApk();
        x xVarN = MainApplication.f6868r.n(6);
        String strSubstring = strLatestApk.substring(strLatestApk.indexOf("/", strLatestApk.startsWith("http") ? strLatestApk.indexOf("//") + 2 : 0));
        g.b bVar = xVarN.f7332d;
        if (bVar != null) {
            String str2 = bVar.api_url;
            if (!str2.startsWith("http")) {
                str2 = "http://" + str2;
            }
            f10689b.add(str2 + strSubstring);
        }
        Iterator it = xVarN.f7330b.iterator();
        while (it.hasNext()) {
            String str3 = ((g.b) it.next()).api_url;
            if (!str3.startsWith("http")) {
                str3 = "http://" + str3;
            }
            String str4 = str3 + strSubstring;
            if (!f10689b.contains(str4)) {
                f10689b.add(str4);
            }
        }
        e(yclh4J3zF, (String) f10689b.get(0), str, cVar);
    }

    public static void b(String str) {
        Uri uriFromFile;
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.e(h.j(), "com.secret.prettyhezi.fileprovider", new File(str));
            intent.addFlags(1);
        } else {
            uriFromFile = Uri.fromFile(new File(str));
        }
        intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
        h.j().startActivity(intent);
    }

    public static String c() {
        String str = f10688a;
        if (str != null) {
            return str;
        }
        try {
            PackageInfo packageInfo = h.j() != null ? h.j().getPackageManager().getPackageInfo(h.j().getPackageName(), 0) : null;
            if (packageInfo != null) {
                String str2 = packageInfo.versionName;
                f10688a = str2;
                return str2;
            }
        } catch (Exception unused) {
        }
        return HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public static void d(Yclh4J3zF yclh4J3zF) {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("download");
        String string = sb.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdir();
        }
        String str2 = string + str + "beauty_box_latest.apk";
        a(yclh4J3zF, str2, new b(str2, yclh4J3zF));
    }

    static void e(Yclh4J3zF yclh4J3zF, String str, String str2, g.c cVar) {
        com.secret.prettyhezi.controls.g gVar = new com.secret.prettyhezi.controls.g(yclh4J3zF, str, str2, new C0169a(yclh4J3zF, cVar, str, str2));
        f10690c = gVar;
        yclh4J3zF.y(gVar, null, false);
    }
}
