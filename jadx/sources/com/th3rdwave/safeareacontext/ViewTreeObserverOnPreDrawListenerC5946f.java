package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.C5007f;
import kotlin.jvm.internal.Intrinsics;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewTreeObserverOnPreDrawListenerC5946f extends C5007f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: D */
    private InterfaceC9350n f22725D;

    /* JADX INFO: renamed from: E */
    private C5941a f22726E;

    /* JADX INFO: renamed from: F */
    private C5943c f22727F;

    public ViewTreeObserverOnPreDrawListenerC5946f(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: M */
    private final void m25381M() {
        C5941a c5941aM25388e;
        InterfaceC9350n interfaceC9350n = this.f22725D;
        if (interfaceC9350n == null || (c5941aM25388e = AbstractC5948h.m25388e(this)) == null) {
            return;
        }
        View rootView = getRootView();
        Intrinsics.m34620e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        C5943c c5943cM25384a = AbstractC5948h.m25384a((ViewGroup) rootView, this);
        if (c5943cM25384a == null) {
            return;
        }
        if (Intrinsics.m34617b(this.f22726E, c5941aM25388e) && Intrinsics.m34617b(this.f22727F, c5943cM25384a)) {
            return;
        }
        interfaceC9350n.mo741k(this, c5941aM25388e, c5943cM25384a);
        this.f22726E = c5941aM25388e;
        this.f22727F = c5943cM25384a;
    }

    @Override // com.facebook.react.views.view.C5007f, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        m25381M();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m25381M();
        return true;
    }

    public final void setOnInsetsChangeHandler(InterfaceC9350n interfaceC9350n) {
        this.f22725D = interfaceC9350n;
        m25381M();
    }
}
