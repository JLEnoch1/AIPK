package com.example.autofill;

import android.annotation.TargetApi;
import android.app.assist.AssistStructure;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.service.autofill.AutofillService;
import android.service.autofill.FillContext;
import android.service.autofill.SaveCallback;
import android.service.autofill.SaveRequest;
import android.view.autofill.AutofillId;
import com.sun.jna.Callback;
import defpackage.am1;
import defpackage.pn1;
import defpackage.z33;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(26)
public class ZcyAutofillService extends AutofillService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, AutofillId> f8946a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f8947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8948c;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.app.assist.AssistStructure.ViewNode r8) {
        /*
            r7 = this;
            java.lang.String[] r0 = defpackage.nh4.a(r8)
            r1 = 0
            if (r0 == 0) goto L12
            int r0 = r0.length
            r2 = 1
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            r0 = r0 ^ r2
            if (r0 != r2) goto L12
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 == 0) goto L52
            java.lang.String[] r0 = defpackage.nh4.a(r8)
            if (r0 == 0) goto L52
            int r2 = r0.length
            r3 = 0
        L1d:
            if (r3 >= r2) goto L52
            r4 = r0[r3]
            boolean r5 = r7.f8948c
            if (r5 == 0) goto L44
            java.lang.CharSequence r5 = defpackage.oh4.a(r8)
            if (r5 == 0) goto L44
            android.content.SharedPreferences r6 = r7.f8947b
            if (r6 != 0) goto L35
            java.lang.String r6 = "sp"
            defpackage.pn1.x(r6)
            r6 = 0
        L35:
            android.content.SharedPreferences$Editor r6 = r6.edit()
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences$Editor r5 = r6.putString(r4, r5)
            r5.commit()
        L44:
            android.view.autofill.AutofillId r5 = defpackage.ph4.a(r8)
            if (r5 == 0) goto L4f
            java.util.HashMap<java.lang.String, android.view.autofill.AutofillId> r6 = r7.f8946a
            r6.put(r4, r5)
        L4f:
            int r3 = r3 + 1
            goto L1d
        L52:
            int r0 = defpackage.qh4.a(r8)
            if (r0 <= 0) goto L7e
            int r0 = defpackage.qh4.a(r8)
            em1 r0 = defpackage.x33.i(r1, r0)
            java.util.Iterator r0 = r0.iterator()
        L64:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7e
            r1 = r0
            am1 r1 = (defpackage.am1) r1
            int r1 = r1.nextInt()
            android.app.assist.AssistStructure$ViewNode r1 = defpackage.sh4.a(r8, r1)
            java.lang.String r2 = "node.getChildAt(it)"
            defpackage.pn1.e(r1, r2)
            r7.a(r1)
            goto L64
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.autofill.ZcyAutofillService.a(android.app.assist.AssistStructure$ViewNode):void");
    }

    private final void b(AssistStructure assistStructure) {
        Iterator<Integer> it = z33.i(0, assistStructure.getWindowNodeCount()).iterator();
        while (it.hasNext()) {
            AssistStructure.ViewNode rootViewNode = assistStructure.getWindowNodeAt(((am1) it).nextInt()).getRootViewNode();
            pn1.e(rootViewNode, "node");
            a(rootViewNode);
        }
    }

    @Override // android.service.autofill.AutofillService, android.app.Service
    public void onCreate() {
        super.onCreate();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        pn1.e(defaultSharedPreferences, "getDefaultSharedPreferences(baseContext)");
        this.f8947b = defaultSharedPreferences;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006d  */
    @Override // android.service.autofill.AutofillService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFillRequest(android.service.autofill.FillRequest r9, android.os.CancellationSignal r10, android.service.autofill.FillCallback r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.autofill.ZcyAutofillService.onFillRequest(android.service.autofill.FillRequest, android.os.CancellationSignal, android.service.autofill.FillCallback):void");
    }

    @Override // android.service.autofill.AutofillService
    public void onSaveRequest(SaveRequest saveRequest, SaveCallback saveCallback) {
        pn1.f(saveRequest, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST);
        pn1.f(saveCallback, Callback.METHOD_NAME);
        this.f8948c = true;
        List fillContexts = saveRequest.getFillContexts();
        pn1.e(fillContexts, "request.fillContexts");
        AssistStructure structure = ((FillContext) CollectionsKt___CollectionsKt.W(fillContexts)).getStructure();
        pn1.e(structure, "request.fillContexts.last().structure");
        b(structure);
        saveCallback.onSuccess();
    }
}
