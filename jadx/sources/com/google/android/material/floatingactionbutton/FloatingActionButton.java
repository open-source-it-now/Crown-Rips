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
import com.google.android.material.internal.AbstractC5229o;
import java.util.List;
import p173O4.AbstractC1794j;
import p305Z4.InterfaceC3141a;
import p395g5.InterfaceC6678o;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FloatingActionButton extends AbstractC5229o implements InterfaceC3141a, InterfaceC6678o {

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: E */
        public /* bridge */ /* synthetic */ boolean mo23138E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo23138E(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo23139I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo23139I(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: J */
        public /* bridge */ /* synthetic */ boolean mo23140J(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            return super.mo23140J(coordinatorLayout, floatingActionButton, i10);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ void mo14381g(CoordinatorLayout.C3529e c3529e) {
            super.mo14381g(c3529e);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC3526b {

        /* JADX INFO: renamed from: a */
        private boolean f20937a;

        public BaseBehavior() {
            this.f20937a = true;
        }

        /* JADX INFO: renamed from: F */
        private boolean m23134F(View view, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: G */
        private static boolean m23135G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3529e) {
                return ((CoordinatorLayout.C3529e) layoutParams).m14408e() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: H */
        private void m23136H(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            throw null;
        }

        /* JADX INFO: renamed from: K */
        private boolean m23137K(View view, FloatingActionButton floatingActionButton) {
            if (m23134F(view, floatingActionButton)) {
                return false;
            }
            throw null;
        }

        /* JADX INFO: renamed from: E */
        public boolean mo23138E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            throw null;
        }

        /* JADX INFO: renamed from: I */
        public boolean mo23139I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (!m23135G(view)) {
                return false;
            }
            m23137K(view, floatingActionButton);
            return false;
        }

        /* JADX INFO: renamed from: J */
        public boolean mo23140J(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            List listM14365q = coordinatorLayout.m14365q(floatingActionButton);
            int size = listM14365q.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) listM14365q.get(i11);
                if (m23135G(view) && m23137K(view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m14354G(floatingActionButton, i10);
            m23136H(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo14376b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            AbstractC3267b.m12643a(view);
            return mo23138E(coordinatorLayout, null, rect);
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
            return mo23139I(coordinatorLayout, null, view2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            AbstractC3267b.m12643a(view);
            return mo23140J(coordinatorLayout, null, i10);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6196O0);
            this.f20937a = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6202P0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
