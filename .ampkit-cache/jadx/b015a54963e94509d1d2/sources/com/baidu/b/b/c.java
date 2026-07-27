package com.baidu.b.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f3693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f3694b = new HashMap();

    public interface a {
        List a();
    }

    public c(a aVar) {
        this.f3693a = aVar;
        for (com.baidu.b.b.a aVar2 : aVar.a()) {
            this.f3694b.put(aVar2.a(), aVar2);
        }
    }

    public List a() {
        return new ArrayList(this.f3694b.values());
    }
}
