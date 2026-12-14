package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: b */
    private final Rect f21439b;

    /* JADX INFO: renamed from: c */
    private final RectF f21440c;

    /* JADX INFO: renamed from: d */
    private final RectF f21441d;

    /* JADX INFO: renamed from: e */
    private final int[] f21442e;

    public FabTransformationBehavior() {
        this.f21439b = new Rect();
        this.f21440c = new RectF();
        this.f21441d = new RectF();
        this.f21442e = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: e */
    public boolean mo14379e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: g */
    public void mo14381g(CoordinatorLayout.C3529e c3529e) {
        if (c3529e.f13852h == 0) {
            c3529e.f13852h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21439b = new Rect();
        this.f21440c = new RectF();
        this.f21441d = new RectF();
        this.f21442e = new int[2];
    }
}
