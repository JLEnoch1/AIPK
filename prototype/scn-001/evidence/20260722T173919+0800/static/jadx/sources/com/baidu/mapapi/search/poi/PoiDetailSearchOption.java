package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes.dex */
public class PoiDetailSearchOption {
    private boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5033a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5034b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5035c = "";
    private boolean d = false;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    public PoiDetailSearchOption extendAdcode(boolean z) {
        this.f5034b = z;
        return this;
    }

    public String getUid() {
        return this.f5033a;
    }

    public String getUids() {
        return this.f5035c;
    }

    public boolean isExtendAdcode() {
        return this.f5034b;
    }

    public boolean isSearchByUids() {
        return this.d;
    }

    public boolean isShowPhoto() {
        return this.e;
    }

    public PoiDetailSearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public PoiDetailSearchOption poiUid(String str) {
        this.d = false;
        this.f5033a = str;
        return this;
    }

    public PoiDetailSearchOption poiUids(String str) {
        this.d = true;
        this.f5035c = str;
        return this;
    }

    public PoiDetailSearchOption setShowPhoto(boolean z) {
        this.e = z;
        return this;
    }
}
