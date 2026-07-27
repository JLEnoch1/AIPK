package com.mob.tools.network;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class StringPart extends HTTPPart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f13938a = new StringBuilder();

    @Override // com.mob.tools.network.HTTPPart
    protected InputStream a() throws Throwable {
        return new ByteArrayInputStream(this.f13938a.toString().getBytes("utf-8"));
    }

    public StringPart append(String str) {
        this.f13938a.append(str);
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    protected long b() throws Throwable {
        return this.f13938a.toString().getBytes("utf-8").length;
    }

    public String toString() {
        return this.f13938a.toString();
    }
}
