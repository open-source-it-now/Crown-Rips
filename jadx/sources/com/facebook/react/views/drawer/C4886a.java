package com.facebook.react.views.drawer;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4801B;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p327b0.AbstractC3969a;
import p381f4.C6469q;

/* JADX INFO: renamed from: com.facebook.react.views.drawer.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4886a extends AbstractC3969a {

    /* JADX INFO: renamed from: c0 */
    public static final b f19398c0 = new b(null);

    /* JADX INFO: renamed from: W */
    private int f19399W;

    /* JADX INFO: renamed from: a0 */
    private int f19400a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f19401b0;

    /* JADX INFO: renamed from: com.facebook.react.views.drawer.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends C1622a {
        a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: f */
        public void mo6222f(View host, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.mo6222f(host, event);
            Object tag = host.getTag(AbstractC4683k.f18796h);
            if (tag instanceof C4801B.b) {
                event.setClassName(C4801B.b.f19157a.m20964d((C4801B.b) tag));
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View host, C1759i info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo6223g(host, info);
            C4801B.b.a aVar = C4801B.b.f19157a;
            C4801B.b bVarM20963c = aVar.m20963c(host);
            if (bVarM20963c != null) {
                info.m6923p0(aVar.m20964d(bVarM20963c));
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.drawer.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4886a(ReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f19399W = 8388611;
        this.f19400a0 = -1;
        AbstractC1618W.m6104i0(this, new a());
    }

    /* JADX INFO: renamed from: W */
    public final void m21297W() {
        m18060d(this.f19399W);
    }

    /* JADX INFO: renamed from: X */
    public final void m21298X() {
        m18048I(this.f19399W);
    }

    /* JADX INFO: renamed from: Y */
    public final void m21299Y() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.m34620e(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
            AbstractC3969a.f fVar = (AbstractC3969a.f) layoutParams;
            fVar.f16316a = this.f19399W;
            ((ViewGroup.MarginLayoutParams) fVar).width = this.f19400a0;
            childAt.setLayoutParams(fVar);
            childAt.setClickable(true);
        }
    }

    @Override // p327b0.AbstractC3969a, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            if (!super.onInterceptTouchEvent(ev)) {
                return false;
            }
            C6469q.m27514b(this, ev);
            this.f19401b0 = true;
            return true;
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3945G("ReactNative", "Error intercepting touch event.", e10);
            return false;
        }
    }

    @Override // p327b0.AbstractC3969a, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 1 && this.f19401b0) {
            C6469q.m27513a(this, ev);
            this.f19401b0 = false;
        }
        return super.onTouchEvent(ev);
    }

    public final void setDrawerPosition$ReactAndroid_release(int i10) {
        this.f19399W = i10;
        m21299Y();
    }

    public final void setDrawerWidth$ReactAndroid_release(int i10) {
        this.f19400a0 = i10;
        m21299Y();
    }
}
