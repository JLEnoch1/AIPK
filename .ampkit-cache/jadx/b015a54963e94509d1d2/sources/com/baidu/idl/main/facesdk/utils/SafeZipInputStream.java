package com.baidu.idl.main.facesdk.utils;

import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class SafeZipInputStream extends ZipInputStream {
    public SafeZipInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.util.zip.ZipInputStream
    protected ZipEntry createZipEntry(String str) {
        return new SafeZipEntry(str);
    }
}
