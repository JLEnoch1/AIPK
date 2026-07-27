package com.mob.commons.cc;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f13388a;

    interface a {
        Object a(String str, ArrayList<Object> arrayList);
    }

    public m(a aVar) {
        this.f13388a = aVar;
    }

    public Object a(String str, ArrayList<Object> arrayList) {
        a aVar = this.f13388a;
        if (aVar == null) {
            return null;
        }
        return aVar.a(str, arrayList);
    }
}
