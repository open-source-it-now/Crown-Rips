package com.facebook.react.uimanager;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.react.uimanager.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4877y {

    /* JADX INFO: renamed from: a */
    public static final C4877y f19383a = new C4877y();

    private C4877y() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m21277a(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == 0 || mode2 == 0) {
            throw new IllegalStateException("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }
}
