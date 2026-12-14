package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import p363e0.C6095f;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3440n {

    /* JADX INFO: renamed from: a */
    private final TextView f12756a;

    /* JADX INFO: renamed from: b */
    private final C6095f f12757b;

    C3440n(TextView textView) {
        this.f12756a = textView;
        this.f12757b = new C6095f(textView, false);
    }

    /* JADX INFO: renamed from: a */
    InputFilter[] m13784a(InputFilter[] inputFilterArr) {
        return this.f12757b.m25836a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m13785b() {
        return this.f12757b.m25837b();
    }

    /* JADX INFO: renamed from: c */
    void m13786c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f12756a.getContext().obtainStyledAttributes(attributeSet, AbstractC6399j.f24561g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24631u0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24631u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m13788e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    void m13787d(boolean z10) {
        this.f12757b.m25838c(z10);
    }

    /* JADX INFO: renamed from: e */
    void m13788e(boolean z10) {
        this.f12757b.m25839d(z10);
    }

    /* JADX INFO: renamed from: f */
    public TransformationMethod m13789f(TransformationMethod transformationMethod) {
        return this.f12757b.m25840e(transformationMethod);
    }
}
