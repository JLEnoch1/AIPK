package com.baidu.idl.main.facesdk.utils;

import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes.dex */
public class SafeZipEntry extends ZipEntry {
    public SafeZipEntry(String str) {
        super(str);
    }

    @Override // java.util.zip.ZipEntry
    public String getName() {
        String name = super.getName();
        if (name.contains("../")) {
            throw new RuntimeException("invalid name contains ../");
        }
        return name;
    }

    public SafeZipEntry(ZipEntry zipEntry) {
        super(zipEntry);
    }
}
