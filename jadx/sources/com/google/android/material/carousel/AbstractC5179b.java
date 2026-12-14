package com.google.android.material.carousel;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.carousel.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5179b {

    /* JADX INFO: renamed from: a */
    final int f20654a;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5179b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CarouselLayoutManager f20655b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f20655b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: d */
        int mo22727d() {
            return this.f20655b.m16929b0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: e */
        int mo22728e() {
            return this.f20655b.m16943i0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: f */
        int mo22729f() {
            return this.f20655b.m16965s0() - this.f20655b.m16946j0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: g */
        int mo22730g() {
            return mo22731h();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: h */
        int mo22731h() {
            return 0;
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: i */
        public void mo22732i(View view, int i10, int i11) {
            int iMo22728e = mo22728e();
            this.f20655b.m16889D0(view, iMo22728e, i10, iMo22728e + m22734k(view), i11);
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: j */
        public void mo22733j(View view, Rect rect, float f10, float f11) {
            view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
        }

        /* JADX INFO: renamed from: k */
        int m22734k(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f20655b.m16924X(view) + ((ViewGroup.MarginLayoutParams) c3834q).leftMargin + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC5179b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CarouselLayoutManager f20656b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f20656b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: d */
        int mo22727d() {
            return this.f20656b.m16929b0() - this.f20656b.m16941h0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: e */
        int mo22728e() {
            return 0;
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: f */
        int mo22729f() {
            return this.f20656b.m16965s0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: g */
        int mo22730g() {
            return this.f20656b.m22709F2() ? mo22729f() : mo22728e();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: h */
        int mo22731h() {
            return this.f20656b.m16948k0();
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: i */
        public void mo22732i(View view, int i10, int i11) {
            int iMo22731h = mo22731h();
            this.f20656b.m16889D0(view, i10, iMo22731h, i11, iMo22731h + m22735k(view));
        }

        @Override // com.google.android.material.carousel.AbstractC5179b
        /* JADX INFO: renamed from: j */
        public void mo22733j(View view, Rect rect, float f10, float f11) {
            view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
        }

        /* JADX INFO: renamed from: k */
        int m22735k(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f20656b.m16923W(view) + ((ViewGroup.MarginLayoutParams) c3834q).topMargin + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin;
        }
    }

    /* synthetic */ AbstractC5179b(int i10, a aVar) {
        this(i10);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5179b m22724a(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: b */
    static AbstractC5179b m22725b(CarouselLayoutManager carouselLayoutManager, int i10) {
        if (i10 == 0) {
            return m22724a(carouselLayoutManager);
        }
        if (i10 == 1) {
            return m22726c(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5179b m22726c(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: d */
    abstract int mo22727d();

    /* JADX INFO: renamed from: e */
    abstract int mo22728e();

    /* JADX INFO: renamed from: f */
    abstract int mo22729f();

    /* JADX INFO: renamed from: g */
    abstract int mo22730g();

    /* JADX INFO: renamed from: h */
    abstract int mo22731h();

    /* JADX INFO: renamed from: i */
    abstract void mo22732i(View view, int i10, int i11);

    /* JADX INFO: renamed from: j */
    abstract void mo22733j(View view, Rect rect, float f10, float f11);

    private AbstractC5179b(int i10) {
        this.f20654a = i10;
    }
}
