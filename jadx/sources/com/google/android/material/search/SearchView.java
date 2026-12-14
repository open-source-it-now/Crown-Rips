package com.google.android.material.search;

import android.content.Context;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SearchView extends FrameLayout {

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Behavior extends CoordinatorLayout.AbstractC3526b {
        public Behavior() {
        }

        /* JADX INFO: renamed from: E */
        public boolean m23282E(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ boolean mo14382h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC3267b.m12643a(view);
            return m23282E(coordinatorLayout, null, view2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }
}
