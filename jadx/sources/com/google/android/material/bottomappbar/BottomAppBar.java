package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1793i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomAppBar extends Toolbar {

    /* JADX INFO: renamed from: c0 */
    private static final int f20446c0 = AbstractC1793i.f6095g;

    /* JADX INFO: renamed from: d0 */
    private static final int f20447d0 = AbstractC1785a.f5928t;

    /* JADX INFO: renamed from: e0 */
    private static final int f20448e0 = AbstractC1785a.f5897A;

    /* JADX INFO: renamed from: R */
    static /* synthetic */ void m22466R(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: renamed from: S */
    static /* synthetic */ View m22467S(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static void m22469U(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.C3529e) view.getLayoutParams()).f13848d = 17;
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: p */
        private final Rect f20449p;

        /* JADX INFO: renamed from: q */
        private WeakReference f20450q;

        /* JADX INFO: renamed from: r */
        private int f20451r;

        /* JADX INFO: renamed from: s */
        private final View.OnLayoutChangeListener f20452s;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class ViewOnLayoutChangeListenerC5155a implements View.OnLayoutChangeListener {
            ViewOnLayoutChangeListenerC5155a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                AbstractC3267b.m12643a(Behavior.this.f20450q.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f20452s = new ViewOnLayoutChangeListenerC5155a();
            this.f20449p = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: A */
        public /* bridge */ /* synthetic */ boolean mo14371A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            AbstractC3267b.m12643a(view);
            return m22472U(coordinatorLayout, null, view2, view3, i10, i11);
        }

        /* JADX INFO: renamed from: T */
        public boolean m22471T(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f20450q = new WeakReference(bottomAppBar);
            View viewM22467S = BottomAppBar.m22467S(bottomAppBar);
            if (viewM22467S != null && !viewM22467S.isLaidOut()) {
                BottomAppBar.m22469U(bottomAppBar, viewM22467S);
                this.f20451r = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3529e) viewM22467S.getLayoutParams())).bottomMargin;
                viewM22467S.addOnLayoutChangeListener(this.f20452s);
                BottomAppBar.m22466R(bottomAppBar);
            }
            coordinatorLayout.m14354G(bottomAppBar, i10);
            return super.mo14386l(coordinatorLayout, bottomAppBar, i10);
        }

        /* JADX INFO: renamed from: U */
        public boolean m22472U(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            throw null;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            AbstractC3267b.m12643a(view);
            return m22471T(coordinatorLayout, null, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20452s = new ViewOnLayoutChangeListenerC5155a();
            this.f20449p = new Rect();
        }
    }
}
