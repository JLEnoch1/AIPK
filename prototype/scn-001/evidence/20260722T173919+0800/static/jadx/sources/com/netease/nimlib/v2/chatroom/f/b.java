package com.netease.nimlib.v2.chatroom.f;

import android.text.TextUtils;
import com.netease.nimlib.biz.e.d.q;
import com.netease.nimlib.chatroom.b.e;
import com.netease.nimlib.net.a.a.f;
import com.netease.nimlib.net.a.a.g;
import com.netease.nimlib.o.m;
import com.netease.nimlib.sdk.v2.chatroom.V2NIMChatroomClient;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.v2.n.a f16994a;

    private void b(final com.netease.nimlib.b.a aVar, final com.netease.nimlib.b.a aVar2) {
        final String strB = b(aVar);
        g.a().a(new com.netease.nimlib.net.a.a.e(aVar == null ? null : aVar.c(), strB, new f() { // from class: com.netease.nimlib.v2.chatroom.f.b.2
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
                    try {
                        File file = new File(strB);
                        if (file.exists()) {
                            com.netease.nimlib.log.c.b.a.d("V2ChatroomSyncLocalAntiSpamHandler", "delete local anti spam thesaurus " + file.delete());
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomSyncLocalAntiSpamHandler", "1 delete local anti spam thesaurus failed", th);
                        return;
                    }
                }
                try {
                    File file2 = new File(b.this.b(aVar2));
                    if (file2.exists()) {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomSyncLocalAntiSpamHandler", "2 delete local anti spam thesaurus " + file2.delete());
                    }
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomSyncLocalAntiSpamHandler", "2 delete local anti spam thesaurus failed", th2);
                }
                com.netease.nimlib.log.c.b.a.N("download local anti spam thesaurus success");
                if (b.this.f16994a != null) {
                    b.this.f16994a.a(aVar);
                }
                b.this.a(aVar);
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
        com.netease.nimlib.v2.chatroom.a aVarE;
        if (aVar.q() != 17 || (aVarA = a(((q) aVar).a())) == null || (aVarE = e(aVar)) == null) {
            return;
        }
        com.netease.nimlib.v2.n.a aVarM = aVarE.m();
        this.f16994a = aVarM;
        if (aVarM == null) {
            return;
        }
        com.netease.nimlib.b.a aVarA2 = aVarM.a();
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
        File filesDir = str2 == null ? V2NIMChatroomClient.getContext().getFilesDir() : new File(str2);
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
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.f.b.1
            @Override // java.lang.Runnable
            public void run() {
                com.netease.nimlib.b.c.a(new File(b.this.b(aVar)));
            }
        });
    }

    private boolean a(com.netease.nimlib.b.a aVar, com.netease.nimlib.b.a aVar2) {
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
