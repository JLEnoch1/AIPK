package com.netease.nimflutter.services;

import android.content.Context;
import com.netease.nimflutter.FLTService;
import com.netease.nimflutter.NimCore;
import com.netease.nimflutter.NimResult;
import com.netease.nimlib.sdk.media.record.AudioRecorder;
import com.netease.nimlib.sdk.media.record.IAudioRecordCallback;
import com.netease.nimlib.sdk.media.record.RecordType;
import defpackage.k14;
import defpackage.o40;
import defpackage.pn1;
import defpackage.rp;
import defpackage.s31;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTAudioRecorderService extends FLTService {
    private IAudioRecordCallback mAudioRecordCallback;
    private AudioRecorder mAudioRecorder;
    private int maxLength;
    private RecordType recordType;
    private final String serviceName;

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAudioRecorderService$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
        AnonymousClass1(Object obj) {
            super(2, obj, FLTAudioRecorderService.class, "startAudioRecord", "startAudioRecord(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
            return ((FLTAudioRecorderService) this.receiver).startAudioRecord(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAudioRecorderService$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass2(Object obj) {
            super(2, obj, FLTAudioRecorderService.class, "stopAudioRecord", "stopAudioRecord(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTAudioRecorderService) this.receiver).stopAudioRecord(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAudioRecorderService$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult>, Object> {
        AnonymousClass3(Object obj) {
            super(2, obj, FLTAudioRecorderService.class, "cancelAudioRecord", "cancelAudioRecord(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult> o40Var) {
            return ((FLTAudioRecorderService) this.receiver).cancelAudioRecord(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAudioRecorderService$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Boolean>>, Object> {
        AnonymousClass4(Object obj) {
            super(2, obj, FLTAudioRecorderService.class, "isAudioRecord", "isAudioRecord(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
            return ((FLTAudioRecorderService) this.receiver).isAudioRecord(map, o40Var);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimflutter.services.FLTAudioRecorderService$5, reason: invalid class name */
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements s31<Map<String, ?>, o40<? super NimResult<Integer>>, Object> {
        AnonymousClass5(Object obj) {
            super(2, obj, FLTAudioRecorderService.class, "getCurrentRecordAmplitude", "getCurrentRecordAmplitude(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.s31
        public final Object invoke(Map<String, ?> map, o40<? super NimResult<Integer>> o40Var) {
            return ((FLTAudioRecorderService) this.receiver).getCurrentRecordAmplitude(map, o40Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FLTAudioRecorderService(Context context, NimCore nimCore) {
        super(context, nimCore);
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.recordType = RecordType.AAC;
        this.maxLength = 120;
        IAudioRecordCallback iAudioRecordCallback = new IAudioRecordCallback() { // from class: com.netease.nimflutter.services.FLTAudioRecorderService$mAudioRecordCallback$1
            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordCancel() {
                this.this$0.notify("onRecordCancel", new LinkedHashMap());
            }

            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordFail() {
                this.this$0.notify("onRecordFail", new LinkedHashMap());
            }

            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordReachedMaxTime(int i) {
                new LinkedHashMap().put("maxDuration", Integer.valueOf(i));
                this.this$0.notify("onRecordReachedMaxTime", new LinkedHashMap());
                this.this$0.mAudioRecorder.handleEndRecord(true, i);
            }

            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordReady() {
                this.this$0.notify("onRecordReady", new LinkedHashMap());
            }

            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordStart(File file, RecordType recordType) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("filePath", file != null ? file.getPath() : null);
                linkedHashMap.put("recordType", recordType != null ? recordType.getFileSuffix() : null);
                this.this$0.notify("onRecordStart", linkedHashMap);
            }

            @Override // com.netease.nimlib.sdk.media.record.IAudioRecordCallback
            public void onRecordSuccess(File file, long j, RecordType recordType) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("filePath", file != null ? file.getPath() : null);
                linkedHashMap.put("recordType", recordType != null ? recordType.getFileSuffix() : null);
                linkedHashMap.put("fileSize", file != null ? Long.valueOf(file.length()) : null);
                linkedHashMap.put("duration", Long.valueOf(j));
                this.this$0.notify("onRecordSuccess", linkedHashMap);
            }
        };
        this.mAudioRecordCallback = iAudioRecordCallback;
        this.mAudioRecorder = new AudioRecorder(context, this.recordType, this.maxLength, iAudioRecordCallback);
        this.serviceName = "AudioRecorderService";
        registerFlutterMethodCalls(k14.a("startRecord", new AnonymousClass1(this)), k14.a("stopRecord", new AnonymousClass2(this)), k14.a("cancelRecord", new AnonymousClass3(this)), k14.a("isAudioRecording", new AnonymousClass4(this)), k14.a("getAmplitude", new AnonymousClass5(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cancelAudioRecord(Map<String, ?> map, o40<? super NimResult> o40Var) {
        this.mAudioRecorder.completeRecord(true);
        return NimResult.Companion.getSUCCESS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCurrentRecordAmplitude(Map<String, ?> map, o40<? super NimResult<Integer>> o40Var) {
        return new NimResult(0, rp.b(this.mAudioRecorder.getCurrentRecordMaxAmplitude()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isAudioRecord(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        return new NimResult(0, rp.a(this.mAudioRecorder.isRecording()), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notify(String str, Map<String, Object> map) {
        map.put("recordState", str);
        FLTService.notifyEvent$default(this, "onRecordStateChange", map, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object startAudioRecord(Map<String, ?> map, o40<? super NimResult<Boolean>> o40Var) {
        if (this.mAudioRecorder.isRecording()) {
            this.mAudioRecorder.completeRecord(true);
        }
        RecordType recordType = this.recordType;
        int iIntValue = this.maxLength;
        if (map.get("recordType") != null) {
            Object obj = map.get("recordType");
            pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
            recordType = ((Number) obj).intValue() == 0 ? RecordType.AAC : RecordType.AMR;
        }
        if (map.get("maxLength") != null) {
            Object obj2 = map.get("maxLength");
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
            iIntValue = ((Number) obj2).intValue();
        }
        if (recordType != this.recordType || iIntValue != this.maxLength) {
            this.mAudioRecorder.destroyAudioRecorder();
            this.recordType = recordType;
            this.maxLength = iIntValue;
            this.mAudioRecorder = new AudioRecorder(getApplicationContext(), this.recordType, this.maxLength, this.mAudioRecordCallback);
        }
        this.mAudioRecorder.startRecord();
        return new NimResult(0, rp.a(true), null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object stopAudioRecord(Map<String, ?> map, o40<? super NimResult> o40Var) {
        this.mAudioRecorder.completeRecord(false);
        return NimResult.Companion.getSUCCESS();
    }

    @Override // com.netease.nimflutter.FLTService
    public String getServiceName() {
        return this.serviceName;
    }
}
