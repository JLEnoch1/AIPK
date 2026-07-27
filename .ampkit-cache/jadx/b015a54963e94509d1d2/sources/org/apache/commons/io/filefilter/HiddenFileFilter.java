package org.apache.commons.io.filefilter;

import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class HiddenFileFilter extends v implements Serializable {
    public static final tf1 HIDDEN;
    public static final tf1 VISIBLE;
    private static final long serialVersionUID = 8930842316112759062L;

    static {
        HiddenFileFilter hiddenFileFilter = new HiddenFileFilter();
        HIDDEN = hiddenFileFilter;
        VISIBLE = new NotFileFilter(hiddenFileFilter);
    }

    protected HiddenFileFilter() {
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return file.isHidden();
    }
}
