package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.List;
import p072G.AbstractC0760a;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1794j;
import p204R.AbstractC2105a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AppBarLayout extends LinearLayout {

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class BaseBehavior<T extends AppBarLayout> extends AbstractC5140a {

        /* JADX INFO: renamed from: k */
        private int f20351k;

        /* JADX INFO: renamed from: l */
        private int f20352l;

        /* JADX INFO: renamed from: m */
        private C5139b f20353m;

        /* JADX INFO: renamed from: n */
        private WeakReference f20354n;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C5138a extends C1622a {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ CoordinatorLayout f20355d;

            C5138a(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f20355d = coordinatorLayout;
            }

            @Override // p156N.C1622a
            /* JADX INFO: renamed from: g */
            public void mo6223g(View view, C1759i c1759i) {
                super.mo6223g(view, c1759i);
                c1759i.m6923p0(ScrollView.class.getName());
                throw null;
            }

            @Override // p156N.C1622a
            /* JADX INFO: renamed from: j */
            public boolean mo6226j(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    throw null;
                }
                if (i10 != 8192) {
                    return super.mo6226j(view, i10, bundle);
                }
                if (BaseBehavior.this.mo22369L() == 0) {
                    return false;
                }
                if (BaseBehavior.this.m22364U(this.f20355d).canScrollVertically(-1)) {
                    throw null;
                }
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        protected static class C5139b extends AbstractC2105a {
            public static final Parcelable.Creator<C5139b> CREATOR = new a();

            /* JADX INFO: renamed from: c */
            boolean f20357c;

            /* JADX INFO: renamed from: d */
            boolean f20358d;

            /* JADX INFO: renamed from: e */
            int f20359e;

            /* JADX INFO: renamed from: f */
            float f20360f;

            /* JADX INFO: renamed from: i */
            boolean f20361i;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public C5139b createFromParcel(Parcel parcel) {
                    return new C5139b(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public C5139b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C5139b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public C5139b[] newArray(int i10) {
                    return new C5139b[i10];
                }
            }

            public C5139b(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f20357c = parcel.readByte() != 0;
                this.f20358d = parcel.readByte() != 0;
                this.f20359e = parcel.readInt();
                this.f20360f = parcel.readFloat();
                this.f20361i = parcel.readByte() != 0;
            }

            @Override // p204R.AbstractC2105a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f20357c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f20358d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f20359e);
                parcel.writeFloat(this.f20360f);
                parcel.writeByte(this.f20361i ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        /* JADX INFO: renamed from: S */
        private void m22363S(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            if (AbstractC1618W.m6071K(coordinatorLayout)) {
                return;
            }
            AbstractC1618W.m6104i0(coordinatorLayout, new C5138a(appBarLayout, coordinatorLayout));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public View m22364U(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.C3529e) childAt.getLayoutParams()).m14408e() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: j0 */
        private void m22365j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            throw null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: A */
        public /* bridge */ /* synthetic */ boolean mo14371A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            AbstractC3267b.m12643a(view);
            return mo22382e0(coordinatorLayout, null, view2, view3, i10, i11);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: C */
        public /* bridge */ /* synthetic */ void mo14373C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            AbstractC3267b.m12643a(view);
            mo22383f0(coordinatorLayout, null, view2, i10);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: G */
        /* bridge */ /* synthetic */ boolean mo22366G(View view) {
            AbstractC3267b.m12643a(view);
            return m22372T(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: J */
        /* bridge */ /* synthetic */ int mo22367J(View view) {
            AbstractC3267b.m12643a(view);
            return m22373V(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: K */
        /* bridge */ /* synthetic */ int mo22368K(View view) {
            AbstractC3267b.m12643a(view);
            return m22374W(null);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: L */
        int mo22369L() {
            return mo22390E() + this.f20351k;
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: M */
        /* bridge */ /* synthetic */ void mo22370M(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC3267b.m12643a(view);
            m22375X(coordinatorLayout, null);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a
        /* JADX INFO: renamed from: P */
        /* bridge */ /* synthetic */ int mo22371P(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            AbstractC3267b.m12643a(view);
            return m22386i0(coordinatorLayout, null, i10, i11, i12);
        }

        /* JADX INFO: renamed from: T */
        boolean m22372T(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f20354n;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: renamed from: V */
        int m22373V(AppBarLayout appBarLayout) {
            throw null;
        }

        /* JADX INFO: renamed from: W */
        int m22374W(AppBarLayout appBarLayout) {
            throw null;
        }

        /* JADX INFO: renamed from: X */
        void m22375X(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m22365j0(coordinatorLayout, appBarLayout);
            throw null;
        }

        /* JADX INFO: renamed from: Y */
        public boolean mo22376Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            super.mo14386l(coordinatorLayout, appBarLayout, i10);
            throw null;
        }

        /* JADX INFO: renamed from: Z */
        public boolean mo22377Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            throw null;
        }

        /* JADX INFO: renamed from: a0 */
        public void mo22378a0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            if (i11 != 0 && i11 >= 0) {
                throw null;
            }
            throw null;
        }

        /* JADX INFO: renamed from: b0 */
        public void mo22379b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            if (i13 < 0) {
                throw null;
            }
            if (i13 == 0) {
                m22363S(coordinatorLayout, appBarLayout);
            }
        }

        /* JADX INFO: renamed from: c0 */
        public void mo22380c0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof C5139b) {
                m22384g0((C5139b) parcelable, true);
                super.mo14398x(coordinatorLayout, appBarLayout, this.f20353m.m8120a());
            } else {
                super.mo14398x(coordinatorLayout, appBarLayout, parcelable);
                this.f20353m = null;
            }
        }

        /* JADX INFO: renamed from: d0 */
        public Parcelable mo22381d0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableMo14399y = super.mo14399y(coordinatorLayout, appBarLayout);
            C5139b c5139bM22385h0 = m22385h0(parcelableMo14399y, appBarLayout);
            return c5139bM22385h0 == null ? parcelableMo14399y : c5139bM22385h0;
        }

        /* JADX INFO: renamed from: e0 */
        public boolean mo22382e0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            if ((i10 & 2) != 0) {
                throw null;
            }
            this.f20354n = null;
            this.f20352l = i11;
            return false;
        }

        /* JADX INFO: renamed from: f0 */
        public void mo22383f0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            if (this.f20352l == 0 || i10 == 1) {
                m22365j0(coordinatorLayout, appBarLayout);
                throw null;
            }
            this.f20354n = new WeakReference(view);
        }

        /* JADX INFO: renamed from: g0 */
        void m22384g0(C5139b c5139b, boolean z10) {
            if (this.f20353m == null || z10) {
                this.f20353m = c5139b;
            }
        }

        /* JADX INFO: renamed from: h0 */
        C5139b m22385h0(Parcelable parcelable, AppBarLayout appBarLayout) {
            mo22390E();
            throw null;
        }

        /* JADX INFO: renamed from: i0 */
        int m22386i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12) {
            int iMo22369L = mo22369L();
            if (i11 == 0 || iMo22369L < i11 || iMo22369L > i12) {
                this.f20351k = 0;
            } else if (iMo22369L != AbstractC0760a.m2998b(i10, i11, i12)) {
                throw null;
            }
            m22363S(coordinatorLayout, appBarLayout);
            return 0;
        }

        @Override // com.google.android.material.appbar.AbstractC5142c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            AbstractC3267b.m12643a(view);
            return mo22376Y(coordinatorLayout, null, i10);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            AbstractC3267b.m12643a(view);
            return mo22377Z(coordinatorLayout, null, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ void mo14391q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            AbstractC3267b.m12643a(view);
            mo22378a0(coordinatorLayout, null, view2, i10, i11, iArr, i12);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: t */
        public /* bridge */ /* synthetic */ void mo14394t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            AbstractC3267b.m12643a(view);
            mo22379b0(coordinatorLayout, null, view2, i10, i11, i12, i13, i14, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: x */
        public /* bridge */ /* synthetic */ void mo14398x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            AbstractC3267b.m12643a(view);
            mo22380c0(coordinatorLayout, null, parcelable);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: y */
        public /* bridge */ /* synthetic */ Parcelable mo14399y(CoordinatorLayout coordinatorLayout, View view) {
            AbstractC3267b.m12643a(view);
            return mo22381d0(coordinatorLayout, null);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AbstractC5140a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: D */
        public /* bridge */ /* synthetic */ boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo14374D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AbstractC5142c
        /* JADX INFO: renamed from: E */
        public /* bridge */ /* synthetic */ int mo22390E() {
            return super.mo22390E();
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: Y */
        public /* bridge */ /* synthetic */ boolean mo22376Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.mo22376Y(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: Z */
        public /* bridge */ /* synthetic */ boolean mo22377Z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.mo22377Z(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: a0 */
        public /* bridge */ /* synthetic */ void mo22378a0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.mo22378a0(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: b0 */
        public /* bridge */ /* synthetic */ void mo22379b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.mo22379b0(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: c0 */
        public /* bridge */ /* synthetic */ void mo22380c0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo22380c0(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: d0 */
        public /* bridge */ /* synthetic */ Parcelable mo22381d0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo22381d0(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: e0 */
        public /* bridge */ /* synthetic */ boolean mo22382e0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.mo22382e0(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: f0 */
        public /* bridge */ /* synthetic */ void mo22383f0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.mo22383f0(coordinatorLayout, appBarLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.AbstractC5140a, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo14385k(coordinatorLayout, view, motionEvent);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class ScrollingViewBehavior extends AbstractC5141b {
        public ScrollingViewBehavior() {
        }

        /* JADX INFO: renamed from: P */
        private void m22391P(View view, View view2) {
            CoordinatorLayout.AbstractC3526b abstractC3526bM14408e = ((CoordinatorLayout.C3529e) view2.getLayoutParams()).m14408e();
            if (abstractC3526bM14408e instanceof BaseBehavior) {
                AbstractC1618W.m6080T(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC3526bM14408e).f20351k) + m22410K()) - m22409H(view2));
            }
        }

        @Override // com.google.android.material.appbar.AbstractC5141b
        /* JADX INFO: renamed from: G */
        /* bridge */ /* synthetic */ View mo22393G(List list) {
            m22396O(list);
            return null;
        }

        @Override // com.google.android.material.appbar.AbstractC5141b
        /* JADX INFO: renamed from: I */
        float mo22394I(View view) {
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.AbstractC5141b
        /* JADX INFO: renamed from: J */
        int mo22395J(View view) {
            return super.mo22395J(view);
        }

        /* JADX INFO: renamed from: O */
        AppBarLayout m22396O(List list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: e */
        public boolean mo14379e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: h */
        public boolean mo14382h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m22391P(view, view2);
            m22392Q(view, view2);
            return false;
        }

        @Override // com.google.android.material.appbar.AbstractC5142c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.mo14386l(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.AbstractC5141b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.mo14387m(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: w */
        public boolean mo14397w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            m22396O(coordinatorLayout.m14365q(view));
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6376p3);
            m22411M(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6383q3, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
        /* JADX INFO: renamed from: i */
        public void mo14383i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: Q */
        private void m22392Q(View view, View view2) {
        }
    }
}
