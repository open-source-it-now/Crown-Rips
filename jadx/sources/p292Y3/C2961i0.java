package p292Y3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.C4490Q;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.C4866q;
import com.facebook.react.uimanager.C4868r;
import com.facebook.react.uimanager.C4870s;
import com.facebook.react.uimanager.C4872t;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p593w4.C9295a;

/* JADX INFO: renamed from: Y3.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2961i0 extends C4490Q {

    /* JADX INFO: renamed from: G */
    private static final a f10555G = new a(null);

    /* JADX INFO: renamed from: A */
    private final C4872t f10556A;

    /* JADX INFO: renamed from: B */
    private C4870s f10557B;

    /* JADX INFO: renamed from: C */
    private C4868r f10558C;

    /* JADX INFO: renamed from: D */
    private boolean f10559D;

    /* JADX INFO: renamed from: E */
    private int f10560E;

    /* JADX INFO: renamed from: F */
    private int f10561F;

    /* JADX INFO: renamed from: z */
    private final C2959h0 f10562z;

    /* JADX INFO: renamed from: Y3.i0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2961i0(Context context, C2959h0 surface) {
        super(context);
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.f10562z = surface;
        this.f10556A = new C4872t(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f10557B = new C4870s(this);
        }
        if (C1212b.m4559r()) {
            this.f10558C = new C4868r();
        }
    }

    private final Point getViewportOffset() {
        C1669x0 c1669x0M6064D;
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn() && (c1669x0M6064D = AbstractC1618W.m6064D(this)) != null) {
            C0226e c0226eM6400f = c1669x0M6064D.m6400f(C1669x0.o.m6461g() | C1669x0.o.m6456b());
            Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
            iArr[0] = iArr[0] - c0226eM6400f.f886a;
            iArr[1] = iArr[1] - c0226eM6400f.f887b;
        }
        return new Point(iArr[0], iArr[1]);
    }

    @Override // com.facebook.react.C4490Q, com.facebook.react.uimanager.InterfaceC4821T
    /* JADX INFO: renamed from: a */
    public void mo11492a(View view, MotionEvent ev) {
        C4870s c4870s;
        Intrinsics.checkNotNullParameter(ev, "ev");
        EventDispatcher eventDispatcherM11476i = this.f10562z.m11476i();
        if (eventDispatcherM11476i == null) {
            return;
        }
        C4872t c4872t = this.f10556A;
        ReactHostImpl reactHostImplM11478k = this.f10562z.m11478k();
        c4872t.m21239f(ev, eventDispatcherM11476i, reactHostImplM11478k != null ? reactHostImplM11478k.mo20873j() : null);
        if (view == null || (c4870s = this.f10557B) == null) {
            return;
        }
        c4870s.m21232p(view, ev, eventDispatcherM11476i);
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: d */
    protected void mo11493d(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f10558C == null) {
            if (C1212b.m4559r()) {
                AbstractC1026a.m3944F("ReactSurfaceView", "Unable to dispatch key events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        EventDispatcher eventDispatcherM11476i = this.f10562z.m11476i();
        if (eventDispatcherM11476i == null) {
            AbstractC1026a.m3944F("ReactSurfaceView", "Unable to dispatch key events to JS as the React instance has not been attached");
            return;
        }
        C4868r c4868r = this.f10558C;
        if (c4868r != null) {
            c4868r.m21211b(event, eventDispatcherM11476i, this.f10562z.m11480m());
        }
    }

    @Override // com.facebook.react.C4490Q, com.facebook.react.uimanager.InterfaceC4821T
    /* JADX INFO: renamed from: e */
    public void mo11494e(View childView, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(ev, "ev");
        EventDispatcher eventDispatcherM11476i = this.f10562z.m11476i();
        if (eventDispatcherM11476i == null) {
            return;
        }
        this.f10556A.m21238e(ev, eventDispatcherM11476i);
        C4870s c4870s = this.f10557B;
        if (c4870s != null) {
            c4870s.m21231o();
        }
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: f */
    protected void mo11495f(MotionEvent event, boolean z10) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f10557B == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                AbstractC1026a.m3944F("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        EventDispatcher eventDispatcherM11476i = this.f10562z.m11476i();
        if (eventDispatcherM11476i == null) {
            AbstractC1026a.m3944F("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
            return;
        }
        C4870s c4870s = this.f10557B;
        if (c4870s != null) {
            c4870s.m21230k(event, eventDispatcherM11476i, z10);
        }
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: g */
    protected void mo11496g(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventDispatcher eventDispatcherM11476i = this.f10562z.m11476i();
        if (eventDispatcherM11476i == null) {
            AbstractC1026a.m3944F("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
            return;
        }
        C4872t c4872t = this.f10556A;
        ReactHostImpl reactHostImplM11478k = this.f10562z.m11478k();
        c4872t.m21237c(event, eventDispatcherM11476i, reactHostImplM11478k != null ? reactHostImplM11478k.mo20873j() : null);
    }

    @Override // com.facebook.react.C4490Q
    public ReactContext getCurrentReactContext() {
        ReactHostImpl reactHostImplM11478k;
        if (!this.f10562z.m11482o() || (reactHostImplM11478k = this.f10562z.m11478k()) == null) {
            return null;
        }
        return reactHostImplM11478k.mo20873j();
    }

    @Override // com.facebook.react.C4490Q, com.facebook.react.uimanager.InterfaceC4811J
    public String getJSModuleName() {
        return this.f10562z.m11477j();
    }

    public final C2959h0 getSurface$ReactAndroid_release() {
        return this.f10562z;
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: h */
    public void mo11497h(Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        String string = Objects.toString(t10.getMessage(), "");
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C4866q c4866q = new C4866q(string, this, t10);
        ReactHostImpl reactHostImplM11478k = this.f10562z.m11478k();
        if (reactHostImplM11478k == null) {
            throw c4866q;
        }
        reactHostImplM11478k.m20885w1(c4866q);
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: i */
    public boolean mo11498i() {
        if (!this.f10562z.m11482o()) {
            return false;
        }
        ReactHostImpl reactHostImplM11478k = this.f10562z.m11478k();
        return (reactHostImplM11478k != null ? reactHostImplM11478k.mo20873j() : null) != null;
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: j */
    public boolean mo11499j() {
        ReactHostImpl reactHostImplM11478k;
        return this.f10562z.m11482o() && (reactHostImplM11478k = this.f10562z.m11478k()) != null && reactHostImplM11478k.m20887y1();
    }

    @Override // com.facebook.react.C4490Q
    /* JADX INFO: renamed from: o */
    public boolean mo11500o() {
        return this.f10562z.m11482o();
    }

    @Override // com.facebook.react.C4490Q, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        C4868r c4868r;
        super.onFocusChanged(z10, i10, rect);
        if (C1212b.m4559r()) {
            if (!z10) {
                C4868r c4868r2 = this.f10558C;
                if (c4868r2 != null) {
                    c4868r2.m21210a();
                    return;
                }
                return;
            }
            View focusedChild = getFocusedChild();
            Integer numValueOf = focusedChild != null ? Integer.valueOf(focusedChild.getId()) : null;
            if (numValueOf == null || (c4868r = this.f10558C) == null) {
                return;
            }
            c4868r.m21212c(numValueOf.intValue());
        }
    }

    @Override // com.facebook.react.C4490Q, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f10559D && z10) {
            Point viewportOffset = getViewportOffset();
            this.f10562z.m11484q(this.f10560E, this.f10561F, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // com.facebook.react.C4490Q, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int size;
        int size2;
        C9295a.m39818b(0L, "ReactSurfaceView.onMeasure");
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
            }
            size = iMax;
        } else {
            size = View.MeasureSpec.getSize(i10);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int iMax2 = 0;
            for (int i13 = 0; i13 < childCount2; i13++) {
                View childAt2 = getChildAt(i13);
                iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
            }
            size2 = iMax2;
        } else {
            size2 = View.MeasureSpec.getSize(i11);
        }
        setMeasuredDimension(size, size2);
        this.f10559D = true;
        this.f10560E = i10;
        this.f10561F = i11;
        Point viewportOffset = getViewportOffset();
        this.f10562z.m11484q(i10, i11, viewportOffset.x, viewportOffset.y);
        C9295a.m39822f(0L);
    }

    @Override // com.facebook.react.C4490Q, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        C4868r c4868r;
        super.requestChildFocus(view, view2);
        if (C1212b.m4559r()) {
            Integer numValueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
            if (numValueOf == null || (c4868r = this.f10558C) == null) {
                return;
            }
            c4868r.m21212c(numValueOf.intValue());
        }
    }

    @Override // com.facebook.react.C4490Q, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }
}
