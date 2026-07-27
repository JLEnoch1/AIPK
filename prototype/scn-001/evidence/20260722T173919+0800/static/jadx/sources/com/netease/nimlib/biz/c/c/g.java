package com.netease.nimlib.biz.c.c;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.biz.e.d.q;
import com.netease.nimlib.biz.k;
import com.netease.nimlib.o.m;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.c.i {
    private void b(@NonNull final com.netease.nimlib.b.a aVar, @NonNull final com.netease.nimlib.b.a aVar2) {
        final String strB = b(aVar);
        com.netease.nimlib.net.a.a.g.a().a(new com.netease.nimlib.net.a.a.e(aVar == null ? null : aVar.c(), strB, new com.netease.nimlib.net.a.a.f() { // from class: com.netease.nimlib.biz.c.c.g.2
            @Override // com.netease.nimlib.net.a.a.f
            public void onCancel(com.netease.nimlib.net.a.a.e eVar) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onExpire(com.netease.nimlib.net.a.a.e eVar, String str) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onFail(com.netease.nimlib.net.a.a.e eVar, String str) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onGetLength(com.netease.nimlib.net.a.a.e eVar, long j) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onOK(com.netease.nimlib.net.a.a.e eVar) {
                String strB2 = m.b(strB);
                if (strB2 == null || !strB2.equals(aVar.b())) {
                    File file = new File(strB);
                    if (file.exists()) {
                        file.delete();
                        return;
                    }
                    return;
                }
                File file2 = new File(g.this.b(aVar2));
                if (file2.exists()) {
                    file2.delete();
                }
                com.netease.nimlib.log.c.b.a.N("download local anti spam thesaurus success");
                k.a(aVar);
                g.this.a(aVar);
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onProgress(com.netease.nimlib.net.a.a.e eVar, long j) {
            }

            @Override // com.netease.nimlib.net.a.a.f
            public void onStart(com.netease.nimlib.net.a.a.e eVar) {
            }
        }));
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.b.a aVarA;
        if (aVar.q() != 17 || (aVarA = a(((q) aVar).a())) == null) {
            return;
        }
        com.netease.nimlib.b.a aVarA2 = k.a();
        if (a(aVarA, aVarA2)) {
            b(aVarA, aVarA2);
        } else {
            a(aVarA2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(com.netease.nimlib.b.a aVar) {
        if (aVar == null) {
            return null;
        }
        String str = "antispam_" + aVar.a();
        String str2 = com.netease.nimlib.a.f14195a;
        File filesDir = str2 == null ? com.netease.nimlib.c.b().getFilesDir() : new File(str2);
        if (filesDir == null) {
            return com.netease.nimlib.o.b.a.a().a(str, com.netease.nimlib.o.b.b.TYPE_FILE);
        }
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }
        String str3 = filesDir.getPath() + "/thesaurus/" + str;
        com.netease.nimlib.log.c.a.a.a(str3);
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.netease.nimlib.b.a aVar) {
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.biz.c.c.g.1
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.b.c.a(new File(g.this.b(aVar)));
            }
        });
    }

    private boolean a(@NonNull com.netease.nimlib.b.a aVar, @NonNull com.netease.nimlib.b.a aVar2) {
        if (aVar == null) {
            return false;
        }
        if (aVar2 == null) {
            return true;
        }
        if (aVar2.a() >= aVar.a() && TextUtils.equals(aVar2.b(), aVar.b())) {
            String strB = b(aVar2);
            if (new File(strB).exists() && m.b(strB).equals(aVar2.b())) {
                return false;
            }
            com.netease.nimlib.log.c.b.a.N("local anti spam thesaurus miss, start download");
            return true;
        }
        com.netease.nimlib.log.c.b.a.N("find newer local anti spam version, need download");
        return true;
    }

    private com.netease.nimlib.b.a a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        com.netease.nimlib.b.a aVar = new com.netease.nimlib.b.a();
        aVar.a(cVar.d(1));
        aVar.a(cVar.c(2));
        aVar.b(cVar.c(3));
        return aVar;
    }
}
