package com.google.common.io;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.xz2;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
enum Files$FilePredicate implements xz2<File> {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.io.Files$FilePredicate, defpackage.xz2
        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.io.Files$FilePredicate, defpackage.xz2
        public boolean apply(File file) {
            return file.isFile();
        }
    };

    @Override // defpackage.xz2
    @CanIgnoreReturnValue
    public abstract /* synthetic */ boolean apply(File file);

    /* synthetic */ Files$FilePredicate(a aVar) {
        this();
    }
}
