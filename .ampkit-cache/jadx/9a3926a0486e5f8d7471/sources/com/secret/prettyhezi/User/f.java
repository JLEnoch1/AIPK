package com.secret.prettyhezi.User;

import android.content.Intent;
import android.net.Uri;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;

/* JADX INFO: loaded from: classes.dex */
public class f extends x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Yclh4J3zF f7841g;

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.e f7843b;

        a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
            this.f7842a = yclh4J3zF;
            this.f7843b = eVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (this.f7842a.j(f.this)) {
                com.secret.prettyhezi.e eVar = this.f7843b;
                if (eVar != null) {
                    eVar.a(i6);
                }
                if (i6 == 1) {
                    f.this.f7841g.N0(AboLAWQcR.class);
                } else if (i6 == 2) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", this.f7842a.getPackageName(), null));
                    this.f7842a.startActivity(intent);
                }
            }
        }
    }

    public f(Yclh4J3zF yclh4J3zF, String str, com.secret.prettyhezi.e eVar) {
        super(yclh4J3zF);
        this.f7841g = yclh4J3zF;
        f(str);
        d(new String[]{yclh4J3zF.t0(R.string.ok), "帮助", "设置"}, new a(yclh4J3zF, eVar));
    }

    public static void j(Yclh4J3zF yclh4J3zF) {
        k(yclh4J3zF, null);
    }

    public static void k(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.e eVar) {
        l(yclh4J3zF, "无法获取存储权限，请在下次打开应用时允许，或在设置中打开该应用的权限", eVar);
    }

    public static void l(Yclh4J3zF yclh4J3zF, String str, com.secret.prettyhezi.e eVar) {
        yclh4J3zF.y(new f(yclh4J3zF, str, eVar), null, false);
    }
}
