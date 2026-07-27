package org.apache.commons.io.filefilter;

import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class EmptyFileFilter extends v implements Serializable {
    public static final tf1 EMPTY;
    public static final tf1 NOT_EMPTY;
    private static final long serialVersionUID = 3631422087512832211L;

    static {
        EmptyFileFilter emptyFileFilter = new EmptyFileFilter();
        EMPTY = emptyFileFilter;
        NOT_EMPTY = new NotFileFilter(emptyFileFilter);
    }

    protected EmptyFileFilter() {
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        if (!file.isDirectory()) {
            return file.length() == 0;
        }
        File[] fileArrListFiles = file.listFiles();
        return fileArrListFiles == null || fileArrListFiles.length == 0;
    }
}
