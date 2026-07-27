package com.secret.prettyhezi.Server;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class t extends j {
    public int am;
    public a[] ts;

    public static class a extends l {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f7322m;
    }

    public String[] images() {
        if (this.ts == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList(this.ts.length);
        for (a aVar : this.ts) {
            if (aVar.f7319p.isEmpty()) {
                break;
            }
            arrayList.add(aVar.f7319p);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
