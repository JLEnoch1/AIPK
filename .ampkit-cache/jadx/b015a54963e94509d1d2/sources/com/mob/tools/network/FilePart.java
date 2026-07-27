package com.mob.tools.network;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class FilePart extends HTTPPart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f13904a;

    @Override // com.mob.tools.network.HTTPPart
    protected InputStream a() throws Throwable {
        return new FileInputStream(this.f13904a);
    }

    @Override // com.mob.tools.network.HTTPPart
    protected long b() throws Throwable {
        return this.f13904a.length();
    }

    public void setFile(File file) {
        this.f13904a = file;
    }

    public String toString() {
        return this.f13904a.toString();
    }

    public void setFile(String str) {
        this.f13904a = new File(str);
    }
}
