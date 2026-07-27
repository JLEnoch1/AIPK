package com.netease.nimlib.search.model;

/* JADX INFO: loaded from: classes4.dex */
public class NIMIndexParamException extends NIMIndexException {
    private static final long serialVersionUID = 3374596591328907630L;

    public NIMIndexParamException(String str) {
        super(str);
    }

    @Override // com.netease.nimlib.search.model.NIMIndexException
    public boolean isBusy() {
        return false;
    }
}
