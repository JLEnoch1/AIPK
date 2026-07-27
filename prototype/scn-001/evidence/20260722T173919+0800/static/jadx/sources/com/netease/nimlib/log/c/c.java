package com.netease.nimlib.log.c;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class c extends d {
    private com.netease.nimlib.log.a.a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.netease.nimlib.log.c.d, com.netease.nimlib.log.c.a
    /* JADX INFO: renamed from: a */
    public void b(boolean z) {
        String str;
        super.b(z);
        String str2 = this.f15381c;
        String str3 = File.separator;
        String strSubstring = str2.substring(0, str2.lastIndexOf(str3));
        String strD = com.netease.nimlib.log.c.a.a.d(this.f15381c);
        if (com.netease.nimlib.log.c.a.a.b(strD)) {
            str = strSubstring + str3 + com.netease.nimlib.log.c.a.a.e(strD) + "_mapped." + com.netease.nimlib.log.c.a.a.c(strD);
        } else {
            str = strSubstring + str3 + strD + "_mapped";
        }
        if (this.d == null) {
            this.d = new com.netease.nimlib.log.a.a();
        }
        this.d.a(str, str2);
    }

    @Override // com.netease.nimlib.log.c.d, com.netease.nimlib.log.c.a
    void c() {
        com.netease.nimlib.log.a.a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.netease.nimlib.log.c.d, com.netease.nimlib.log.c.a
    void a(String str) {
        com.netease.nimlib.log.a.a aVar = this.d;
        if (aVar != null) {
            aVar.a(str);
        }
    }
}
