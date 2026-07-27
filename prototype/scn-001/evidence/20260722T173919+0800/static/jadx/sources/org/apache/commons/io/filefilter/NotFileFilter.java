package org.apache.commons.io.filefilter;

import defpackage.tf1;
import defpackage.v;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class NotFileFilter extends v implements Serializable {
    private static final long serialVersionUID = 6131563330944994230L;
    private final tf1 filter;

    public NotFileFilter(tf1 tf1Var) {
        if (tf1Var == null) {
            throw new IllegalArgumentException("The filter must not be null");
        }
        this.filter = tf1Var;
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FileFilter
    public boolean accept(File file) {
        return !this.filter.accept(file);
    }

    @Override // defpackage.v
    public String toString() {
        return super.toString() + "(" + this.filter.toString() + ")";
    }

    @Override // defpackage.v, defpackage.tf1, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return !this.filter.accept(file, str);
    }
}
