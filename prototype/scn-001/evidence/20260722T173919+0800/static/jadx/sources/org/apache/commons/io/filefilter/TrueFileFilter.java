package org.apache.commons.io.filefilter;

import defpackage.tf1;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class TrueFileFilter implements tf1, Serializable {
    public static final tf1 INSTANCE;
    public static final tf1 TRUE;
    private static final long serialVersionUID = 8782512160909720199L;

    static {
        TrueFileFilter trueFileFilter = new TrueFileFilter();
        TRUE = trueFileFilter;
        INSTANCE = trueFileFilter;
    }

    protected TrueFileFilter() {
    }

    @Override // defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return true;
    }

    @Override // defpackage.tf1, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return true;
    }
}
