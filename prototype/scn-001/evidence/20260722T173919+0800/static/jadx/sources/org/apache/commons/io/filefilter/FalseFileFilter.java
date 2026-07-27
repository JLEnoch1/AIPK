package org.apache.commons.io.filefilter;

import defpackage.tf1;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class FalseFileFilter implements tf1, Serializable {
    public static final tf1 FALSE;
    public static final tf1 INSTANCE;
    private static final long serialVersionUID = 6210271677940926200L;

    static {
        FalseFileFilter falseFileFilter = new FalseFileFilter();
        FALSE = falseFileFilter;
        INSTANCE = falseFileFilter;
    }

    protected FalseFileFilter() {
    }

    @Override // defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return false;
    }

    @Override // defpackage.tf1, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return false;
    }
}
