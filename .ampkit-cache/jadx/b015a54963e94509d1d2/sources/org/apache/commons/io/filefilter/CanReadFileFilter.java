package org.apache.commons.io.filefilter;

import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class CanReadFileFilter extends v implements Serializable {
    public static final tf1 CANNOT_READ;
    public static final tf1 CAN_READ;
    public static final tf1 READ_ONLY;
    private static final long serialVersionUID = 3179904805251622989L;

    static {
        CanReadFileFilter canReadFileFilter = new CanReadFileFilter();
        CAN_READ = canReadFileFilter;
        CANNOT_READ = new NotFileFilter(canReadFileFilter);
        READ_ONLY = new AndFileFilter(canReadFileFilter, CanWriteFileFilter.CANNOT_WRITE);
    }

    protected CanReadFileFilter() {
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return file.canRead();
    }
}
