package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: com.google.android.material.behavior.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5151a extends AbstractC5154d {
    C5151a() {
    }

    @Override // com.google.android.material.behavior.AbstractC5154d
    /* JADX INFO: renamed from: a */
    int mo22461a(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        return view.getMeasuredHeight() + marginLayoutParams.bottomMargin;
    }

    @Override // com.google.android.material.behavior.AbstractC5154d
    /* JADX INFO: renamed from: b */
    int mo22462b() {
        return 0;
    }

    @Override // com.google.android.material.behavior.AbstractC5154d
    /* JADX INFO: renamed from: c */
    int mo22463c() {
        return 1;
    }

    @Override // com.google.android.material.behavior.AbstractC5154d
    /* JADX INFO: renamed from: d */
    ViewPropertyAnimator mo22464d(View view, int i10) {
        return view.animate().translationY(i10);
    }

    @Override // com.google.android.material.behavior.AbstractC5154d
    /* JADX INFO: renamed from: e */
    void mo22465e(View view, int i10) {
        view.setTranslationY(i10);
    }
}
