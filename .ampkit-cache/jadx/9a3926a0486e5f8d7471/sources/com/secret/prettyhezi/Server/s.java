package com.secret.prettyhezi.Server;

import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class s extends w {
    static final String keySavedPages = "keySavedPages";
    public a[] data;
    static final String keySavedPagesVersion = "keySavedPagesVersion";
    public static int savedPageVersion = g4.f.a().d(keySavedPagesVersion, 0);
    public static s pages = null;

    public static class a implements Serializable {
        public String content;
        public long id;
        public String name;
    }

    public static a GetItem(long j6) {
        s sVar = pages;
        if (sVar != null) {
            a[] aVarArr = sVar.data;
            if (aVarArr.length != 0) {
                for (a aVar : aVarArr) {
                    if (aVar.id == j6) {
                        return aVar;
                    }
                }
            }
        }
        return null;
    }

    public static int GetPageVersion() {
        if (savedPageVersion == 0) {
            savedPageVersion = g4.f.a().d(keySavedPagesVersion, 0);
        }
        return savedPageVersion;
    }

    public static void LoadPrevious() {
        SetPages(g4.f.a().i(keySavedPages, HttpUrl.FRAGMENT_ENCODE_SET));
    }

    public static void SavePages(int i6, String str) {
        SetPages(str);
        g4.f.a().o(keySavedPagesVersion, i6);
        g4.f.a().q(keySavedPages, str);
    }

    public static void SetPages(String str) {
        if (str.length() > 0) {
            pages = (s) com.secret.prettyhezi.f.d(str, s.class);
        }
    }
}
