package com.example.autofill;

import android.R;
import android.annotation.TargetApi;
import android.app.assist.AssistStructure;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.preference.PreferenceManager;
import android.service.autofill.AutofillService;
import android.service.autofill.Dataset;
import android.service.autofill.FillCallback;
import android.service.autofill.FillContext;
import android.service.autofill.FillRequest;
import android.service.autofill.FillResponse;
import android.service.autofill.SaveCallback;
import android.service.autofill.SaveInfo;
import android.service.autofill.SaveRequest;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.widget.RemoteViews;
import com.sun.jna.Callback;
import defpackage.am1;
import defpackage.pn1;
import defpackage.z33;
import java.util.Collection;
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
    */
    private final void a(AssistStructure.ViewNode viewNode) {
        boolean z;
        String[] autofillHints;
        CharSequence text;
        String[] autofillHints2 = viewNode.getAutofillHints();
        if (autofillHints2 != null) {
            z = (autofillHints2.length == 0) ^ true;
        }
        if (z && (autofillHints = viewNode.getAutofillHints()) != null) {
            for (String str : autofillHints) {
                if (this.f8948c && (text = viewNode.getText()) != null) {
                    SharedPreferences sharedPreferences = this.f8947b;
                    if (sharedPreferences == null) {
                        pn1.x("sp");
                        sharedPreferences = null;
                    }
                    sharedPreferences.edit().putString(str, text.toString()).commit();
                }
                AutofillId autofillId = viewNode.getAutofillId();
                if (autofillId != null) {
                    this.f8946a.put(str, autofillId);
                }
            }
        }
        if (viewNode.getChildCount() > 0) {
            Iterator<Integer> it = z33.i(0, viewNode.getChildCount()).iterator();
            while (it.hasNext()) {
                AssistStructure.ViewNode childAt = viewNode.getChildAt(((am1) it).nextInt());
                pn1.e(childAt, "node.getChildAt(it)");
                a(childAt);
            }
        }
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
    */
    public void onFillRequest(FillRequest fillRequest, CancellationSignal cancellationSignal, FillCallback fillCallback) {
        boolean z;
        pn1.f(fillRequest, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST);
        pn1.f(cancellationSignal, "cancellationSignal");
        pn1.f(fillCallback, Callback.METHOD_NAME);
        this.f8948c = false;
        List fillContexts = fillRequest.getFillContexts();
        pn1.e(fillContexts, "request.fillContexts");
        AssistStructure structure = ((FillContext) CollectionsKt___CollectionsKt.W(fillContexts)).getStructure();
        pn1.e(structure, "request.fillContexts.last().structure");
        b(structure);
        Dataset.Builder builder = new Dataset.Builder();
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.simple_list_item_1);
        remoteViews.setTextViewText(R.id.text1, "zcyAutoFill");
        AutofillId autofillId = this.f8946a.get("username");
        boolean z2 = true;
        if (autofillId == null) {
            z = false;
        } else {
            SharedPreferences sharedPreferences = this.f8947b;
            if (sharedPreferences == null) {
                pn1.x("sp");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("username", null);
            if (string != null) {
                builder.setValue(autofillId, AutofillValue.forText(string), remoteViews);
                z = true;
            }
        }
        AutofillId autofillId2 = this.f8946a.get("password");
        if (autofillId2 != null) {
            SharedPreferences sharedPreferences2 = this.f8947b;
            if (sharedPreferences2 == null) {
                pn1.x("sp");
                sharedPreferences2 = null;
            }
            String string2 = sharedPreferences2.getString("password", null);
            if (string2 != null) {
                builder.setValue(autofillId2, AutofillValue.forText(string2), remoteViews);
            } else {
                z2 = z;
            }
            z = z2;
        }
        if (!z) {
            Collection<AutofillId> collectionValues = this.f8946a.values();
            pn1.e(collectionValues, "fillId.values");
            builder.setValue((AutofillId) CollectionsKt___CollectionsKt.V(collectionValues), AutofillValue.forText(""));
        }
        Dataset datasetBuild = builder.build();
        pn1.e(datasetBuild, "Builder().apply {\n      …      }\n        }.build()");
        FillResponse.Builder builder2 = new FillResponse.Builder();
        Collection<AutofillId> collectionValues2 = this.f8946a.values();
        pn1.e(collectionValues2, "fillId.values");
        FillResponse fillResponseBuild = builder2.setSaveInfo(new SaveInfo.Builder(9, (AutofillId[]) collectionValues2.toArray(new AutofillId[0])).build()).addDataset(datasetBuild).build();
        pn1.e(fillResponseBuild, "Builder()\n            //…dDataset(dataset).build()");
        fillCallback.onSuccess(fillResponseBuild);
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
