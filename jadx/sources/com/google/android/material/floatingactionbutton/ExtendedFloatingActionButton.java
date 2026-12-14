package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import p173O4.AbstractC1794j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ExtendedFloatingActionButton extends MaterialButton {

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC3526b {

        /* JADX INFO: renamed from: a */
        private boolean f20935a;

        /* JADX INFO: renamed from: b */
        private boolean f20936b;

        public ExtendedFloatingActionButtonBehavior() {
            this.f20935a = false;
            this.f20936b = true;
        }

        /* JADX INFO: renamed from: F */
        private static boolean m23128F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3529e) {
                return ((CoordinatorLayout.C3529e) layoutParams).m14408e() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: I */
        private boolean m23129I(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: J */
        private boolean m23130J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (m23129I(view, extendedFloatingActionButton)) {
                throw null;
            }
            return false;
        }

        /* JADX INFO: renamed from: E */
        public boolean m23131E(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo14376b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        /* JADX INFO: renamed from: G */
        public boolean m23132G(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (!m23128F(view)) {
                return false;
            }
            m23130J(view, extendedFloatingActionButton);
            return false;
        }

        /* JADX INFO: renamed from: H */
        public boolean m23133H(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List listM14365q = coordinatorLayout.m14365q(extendedFloatingActionButton);
            int size = listM14365q.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) listM14365q.get(i11);
                if (m23128F(view) && m23130J(view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m14354G(extendedFloatingActionButton, i10);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo14376b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            AbstractC3267b.m12643a(view);
            return m23131E(coordinatorLayout, null, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: g */
        public void mo14381g(CoordinatorLayout.C3529e c3529e) {
            if (c3529e.f13852h == 0) {
                c3529e.f13852h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ boolean mo14382h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC3267b.m12643a(view);
            return m23132G(coordinatorLayout, null, view2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            AbstractC3267b.m12643a(view);
            return m23133H(coordinatorLayout, null, i10);
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6172K0);
            this.f20935a = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6178L0, false);
            this.f20936b = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6184M0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
