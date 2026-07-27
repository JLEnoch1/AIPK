package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f893b;

    e0(TextView textView) {
        this.f892a = (TextView) d0.i.c(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f893b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManagerA = b0.a(this.f892a.getContext().getSystemService(TextClassificationManager.class));
        return textClassificationManagerA != null ? textClassificationManagerA.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f893b = textClassifier;
    }
}
