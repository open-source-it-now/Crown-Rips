package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p185P4.C1913d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: b */
    private final C1913d f21443b;

    /* JADX INFO: renamed from: c */
    private final C1913d f21444c;

    public FabTransformationScrimBehavior() {
        this.f21443b = new C1913d(75L, 150L);
        this.f21444c = new C1913d(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: D */
    public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo14374D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: e */
    public boolean mo14379e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return false;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21443b = new C1913d(75L, 150L);
        this.f21444c = new C1913d(0L, 150L);
    }
}
