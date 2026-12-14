package com.google.android.material.transformation;

import android.content.Context;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p305Z4.InterfaceC3141a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: a */
    private int f21438a;

    public ExpandableBehavior() {
        this.f21438a = 0;
    }

    /* JADX INFO: renamed from: E */
    protected InterfaceC3141a m23752E(CoordinatorLayout coordinatorLayout, View view) {
        List listM14365q = coordinatorLayout.m14365q(view);
        int size = listM14365q.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) listM14365q.get(i10);
            if (mo14379e(coordinatorLayout, view, view2)) {
                AbstractC3267b.m12643a(view2);
                return null;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: e */
    public abstract boolean mo14379e(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: h */
    public boolean mo14382h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC3267b.m12643a(view2);
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (view.isLaidOut()) {
            return false;
        }
        m23752E(coordinatorLayout, view);
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21438a = 0;
    }
}
