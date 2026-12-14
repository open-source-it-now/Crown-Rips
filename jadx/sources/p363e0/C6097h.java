package p363e0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.C3650e;

/* JADX INFO: renamed from: e0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C6097h implements TransformationMethod {

    /* JADX INFO: renamed from: a */
    private final TransformationMethod f23065a;

    C6097h(TransformationMethod transformationMethod) {
        this.f23065a = transformationMethod;
    }

    /* JADX INFO: renamed from: a */
    public TransformationMethod m25859a() {
        return this.f23065a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f23065a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C3650e.m15637c().m15645e() != 1) ? charSequence : C3650e.m15637c().m15650p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f23065a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
