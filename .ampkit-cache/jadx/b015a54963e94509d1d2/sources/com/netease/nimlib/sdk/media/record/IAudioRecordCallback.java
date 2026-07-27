package com.netease.nimlib.sdk.media.record;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public interface IAudioRecordCallback {
    void onRecordCancel();

    void onRecordFail();

    void onRecordReachedMaxTime(int i);

    void onRecordReady();

    void onRecordStart(File file, RecordType recordType);

    void onRecordSuccess(File file, long j, RecordType recordType);
}
