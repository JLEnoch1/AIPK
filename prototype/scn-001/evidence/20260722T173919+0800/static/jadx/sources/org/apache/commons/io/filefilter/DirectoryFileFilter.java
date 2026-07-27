package org.apache.commons.io.filefilter;

import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class DirectoryFileFilter extends v implements Serializable {
    public static final tf1 DIRECTORY;
    public static final tf1 INSTANCE;
    private static final long serialVersionUID = -5148237843784525732L;

    static {
        DirectoryFileFilter directoryFileFilter = new DirectoryFileFilter();
        DIRECTORY = directoryFileFilter;
        INSTANCE = directoryFileFilter;
    }

    protected DirectoryFileFilter() {
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return file.isDirectory();
    }
}
