package com.mob.tools.network;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class MultiPart extends HTTPPart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<HTTPPart> f13909a = new ArrayList<>();

    @Override // com.mob.tools.network.HTTPPart
    protected InputStream a() throws Throwable {
        MultiPartInputStream multiPartInputStream = new MultiPartInputStream();
        Iterator<HTTPPart> it = this.f13909a.iterator();
        while (it.hasNext()) {
            multiPartInputStream.addInputStream(it.next().a());
        }
        return multiPartInputStream;
    }

    public MultiPart append(HTTPPart hTTPPart) throws Throwable {
        this.f13909a.add(hTTPPart);
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    protected long b() throws Throwable {
        Iterator<HTTPPart> it = this.f13909a.iterator();
        long jB = 0;
        while (it.hasNext()) {
            jB += it.next().b();
        }
        return jB;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<HTTPPart> it = this.f13909a.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        return sb.toString();
    }
}
