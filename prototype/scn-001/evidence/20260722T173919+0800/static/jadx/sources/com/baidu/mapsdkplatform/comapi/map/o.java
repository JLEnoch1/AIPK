package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f5456a;

    o() {
    }

    void a(n nVar) {
        this.f5456a = nVar;
    }

    void b(n nVar) {
        this.f5456a = null;
    }

    void a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i = message.arg1;
        if (i != 12 && i != 101 && i != 102) {
            switch (i) {
            }
            return;
        }
        n nVar = this.f5456a;
        if (nVar != null) {
            nVar.a(i, message.arg2);
        }
    }
}
