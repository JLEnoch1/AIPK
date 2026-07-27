package com.taobao.accs.utl;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RomInfoCollector {
    protected RomInfoCollector mNextCollector;

    public static RomInfoCollector getCollector() {
        return new e();
    }

    public abstract String collect();
}
