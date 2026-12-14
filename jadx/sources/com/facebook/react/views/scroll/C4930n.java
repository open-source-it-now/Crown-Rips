package com.facebook.react.views.scroll;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.support.v4.media.session.AbstractC3267b;
import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.ScrollEndedListeners;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4805D;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4930n {

    /* JADX INFO: renamed from: c */
    private static final boolean f19677c = false;

    /* JADX INFO: renamed from: g */
    private static boolean f19681g;

    /* JADX INFO: renamed from: a */
    public static final C4930n f19675a = new C4930n();

    /* JADX INFO: renamed from: b */
    private static final String f19676b = ViewGroupOnHierarchyChangeListenerC4927k.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private static final CopyOnWriteArrayList f19678d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e */
    private static final CopyOnWriteArrayList f19679e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    private static int f19680f = 250;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo21451a(int i10, int i11);

        ValueAnimator getFlingAnimator();
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        long getLastScrollDispatchTime();

        int getScrollEventThrottle();

        void setLastScrollDispatchTime(long j10);
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        g getReactScrollViewScrollState();

        void setReactScrollViewScrollState(g gVar);
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: b */
        void mo21452b(int i10, int i11);

        /* JADX INFO: renamed from: d */
        void mo21453d(int i10, int i11);
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        InterfaceC4830W getStateWrapper();
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f extends OverScroller {

        /* JADX INFO: renamed from: a */
        private int f19682a;

        public f(Context context) {
            super(context);
            this.f19682a = 250;
        }

        /* JADX INFO: renamed from: a */
        public final int m21587a() {
            super.startScroll(0, 0, 0, 0);
            return this.f19682a;
        }

        @Override // android.widget.OverScroller
        public void startScroll(int i10, int i11, int i12, int i13, int i14) {
            this.f19682a = i14;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g {

        /* JADX INFO: renamed from: a */
        private final Point f19683a;

        /* JADX INFO: renamed from: b */
        private int f19684b;

        /* JADX INFO: renamed from: c */
        private int f19685c;

        /* JADX INFO: renamed from: d */
        private final Point f19686d;

        /* JADX INFO: renamed from: e */
        private boolean f19687e;

        /* JADX INFO: renamed from: f */
        private boolean f19688f;

        /* JADX INFO: renamed from: g */
        private float f19689g;

        /* JADX INFO: renamed from: h */
        private boolean f19690h;

        public g() {
            this(null, 0, 0, null, false, false, 0.0f, false, JfifUtil.MARKER_FIRST_BYTE, null);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ g m21588b(g gVar, Point point, int i10, int i11, Point point2, boolean z10, boolean z11, float f10, boolean z12, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                point = gVar.f19683a;
            }
            if ((i12 & 2) != 0) {
                i10 = gVar.f19684b;
            }
            if ((i12 & 4) != 0) {
                i11 = gVar.f19685c;
            }
            if ((i12 & 8) != 0) {
                point2 = gVar.f19686d;
            }
            if ((i12 & 16) != 0) {
                z10 = gVar.f19687e;
            }
            if ((i12 & 32) != 0) {
                z11 = gVar.f19688f;
            }
            if ((i12 & 64) != 0) {
                f10 = gVar.f19689g;
            }
            if ((i12 & 128) != 0) {
                z12 = gVar.f19690h;
            }
            float f11 = f10;
            boolean z13 = z12;
            boolean z14 = z10;
            boolean z15 = z11;
            return gVar.m21589a(point, i10, i11, point2, z14, z15, f11, z13);
        }

        /* JADX INFO: renamed from: a */
        public final g m21589a(Point finalAnimatedPositionScroll, int i10, int i11, Point lastStateUpdateScroll, boolean z10, boolean z11, float f10, boolean z12) {
            Intrinsics.checkNotNullParameter(finalAnimatedPositionScroll, "finalAnimatedPositionScroll");
            Intrinsics.checkNotNullParameter(lastStateUpdateScroll, "lastStateUpdateScroll");
            return new g(finalAnimatedPositionScroll, i10, i11, lastStateUpdateScroll, z10, z11, f10, z12);
        }

        /* JADX INFO: renamed from: c */
        public final float m21590c() {
            return this.f19689g;
        }

        /* JADX INFO: renamed from: d */
        public final Point m21591d() {
            return this.f19683a;
        }

        /* JADX INFO: renamed from: e */
        public final Point m21592e() {
            return this.f19686d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.m34617b(this.f19683a, gVar.f19683a) && this.f19684b == gVar.f19684b && this.f19685c == gVar.f19685c && Intrinsics.m34617b(this.f19686d, gVar.f19686d) && this.f19687e == gVar.f19687e && this.f19688f == gVar.f19688f && Float.compare(this.f19689g, gVar.f19689g) == 0 && this.f19690h == gVar.f19690h;
        }

        /* JADX INFO: renamed from: f */
        public final int m21593f() {
            return this.f19685c;
        }

        /* JADX INFO: renamed from: g */
        public final int m21594g() {
            return this.f19684b;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m21595h() {
            return this.f19687e;
        }

        public int hashCode() {
            return (((((((((((((this.f19683a.hashCode() * 31) + Integer.hashCode(this.f19684b)) * 31) + Integer.hashCode(this.f19685c)) * 31) + this.f19686d.hashCode()) * 31) + Boolean.hashCode(this.f19687e)) * 31) + Boolean.hashCode(this.f19688f)) * 31) + Float.hashCode(this.f19689g)) * 31) + Boolean.hashCode(this.f19690h);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m21596i() {
            return this.f19688f;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m21597j() {
            return this.f19690h;
        }

        /* JADX INFO: renamed from: k */
        public final void m21598k(boolean z10) {
            this.f19687e = z10;
        }

        /* JADX INFO: renamed from: l */
        public final void m21599l(float f10) {
            this.f19689g = f10;
        }

        /* JADX INFO: renamed from: m */
        public final g m21600m(int i10, int i11) {
            this.f19683a.set(i10, i11);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final void m21601n(boolean z10) {
            this.f19688f = z10;
        }

        /* JADX INFO: renamed from: o */
        public final g m21602o(int i10, int i11) {
            this.f19686d.set(i10, i11);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public final void m21603p(int i10) {
            this.f19685c = i10;
        }

        /* JADX INFO: renamed from: q */
        public final void m21604q(int i10) {
            this.f19684b = i10;
        }

        /* JADX INFO: renamed from: r */
        public final void m21605r(boolean z10) {
            this.f19690h = z10;
        }

        public String toString() {
            return "ReactScrollViewScrollState(finalAnimatedPositionScroll=" + this.f19683a + ", scrollAwayPaddingTop=" + this.f19684b + ", scrollAwayPaddingBottom=" + this.f19685c + ", lastStateUpdateScroll=" + this.f19686d + ", isCanceled=" + this.f19687e + ", isFinished=" + this.f19688f + ", decelerationRate=" + this.f19689g + ", isUpdatedByScroll=" + this.f19690h + ")";
        }

        public g(Point finalAnimatedPositionScroll, int i10, int i11, Point lastStateUpdateScroll, boolean z10, boolean z11, float f10, boolean z12) {
            Intrinsics.checkNotNullParameter(finalAnimatedPositionScroll, "finalAnimatedPositionScroll");
            Intrinsics.checkNotNullParameter(lastStateUpdateScroll, "lastStateUpdateScroll");
            this.f19683a = finalAnimatedPositionScroll;
            this.f19684b = i10;
            this.f19685c = i11;
            this.f19686d = lastStateUpdateScroll;
            this.f19687e = z10;
            this.f19688f = z11;
            this.f19689g = f10;
            this.f19690h = z12;
        }

        public /* synthetic */ g(Point point, int i10, int i11, Point point2, boolean z10, boolean z11, float f10, boolean z12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? new Point() : point, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? new Point(-1, -1) : point2, (i12 & 16) != 0 ? false : z10, (i12 & 32) != 0 ? true : z11, (i12 & 64) != 0 ? 0.985f : f10, (i12 & 128) != 0 ? false : z12);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f19691a;

        h(ViewGroup viewGroup) {
            this.f19691a = viewGroup;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            C4930n.m21572j(this.f19691a);
            animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            C4930n.m21572j(this.f19691a);
            animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.n$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f19692a;

        i(ViewGroup viewGroup) {
            this.f19692a = viewGroup;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            ((c) this.f19692a).getReactScrollViewScrollState().m21598k(true);
            C4930n.m21578p(this.f19692a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            ((c) this.f19692a).getReactScrollViewScrollState().m21601n(true);
            C4930n.m21578p(this.f19692a);
            C4930n.m21583v(this.f19692a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            g reactScrollViewScrollState = ((c) this.f19692a).getReactScrollViewScrollState();
            reactScrollViewScrollState.m21598k(false);
            reactScrollViewScrollState.m21601n(false);
        }
    }

    private C4930n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m21563a(ViewGroup viewGroup) {
        ((a) viewGroup).getFlingAnimator().addListener(new h(viewGroup));
    }

    /* JADX INFO: renamed from: b */
    public static final void m21564b(ViewGroup scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Iterator it = f19679e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC3267b.m12643a(((WeakReference) it.next()).get());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m21565c(ViewGroup scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Iterator it = f19678d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC3267b.m12643a(((WeakReference) it.next()).get());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m21566d(ViewGroup viewGroup) {
        f19675a.m21569g(viewGroup, EnumC4932p.BEGIN_DRAG);
    }

    /* JADX INFO: renamed from: e */
    public static final void m21567e(ViewGroup viewGroup, float f10, float f11) {
        f19675a.m21570h(viewGroup, EnumC4932p.END_DRAG, f10, f11);
    }

    /* JADX INFO: renamed from: f */
    public static final void m21568f(ViewGroup viewGroup, float f10, float f11) {
        f19675a.m21570h(viewGroup, EnumC4932p.SCROLL, f10, f11);
    }

    /* JADX INFO: renamed from: g */
    private final void m21569g(ViewGroup viewGroup, EnumC4932p enumC4932p) {
        m21570h(viewGroup, enumC4932p, 0.0f, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private final void m21570h(ViewGroup viewGroup, EnumC4932p enumC4932p, float f10, float f11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (enumC4932p == EnumC4932p.SCROLL) {
            b bVar = (b) viewGroup;
            if (bVar.getScrollEventThrottle() >= Math.max(17L, jCurrentTimeMillis - bVar.getLastScrollDispatchTime())) {
                return;
            }
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        Iterator it = CollectionsKt.m34262T0(f19678d).iterator();
        while (it.hasNext()) {
            AbstractC3267b.m12643a(((WeakReference) it.next()).get());
        }
        Context context = viewGroup.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int iM21112e = C4837b0.m21112e(reactContext);
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b != null) {
            eventDispatcherM21109b.mo21136b(C4931o.f19693s.m21611a(iM21112e, viewGroup.getId(), enumC4932p, viewGroup.getScrollX(), viewGroup.getScrollY(), f10, f11, childAt.getWidth(), childAt.getHeight(), viewGroup.getWidth(), viewGroup.getHeight()));
            if (enumC4932p == EnumC4932p.SCROLL) {
                ((b) viewGroup).setLastScrollDispatchTime(jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m21571i(ViewGroup viewGroup, int i10, int i11) {
        f19675a.m21570h(viewGroup, EnumC4932p.MOMENTUM_BEGIN, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static final void m21572j(ViewGroup viewGroup) {
        f19675a.m21569g(viewGroup, EnumC4932p.MOMENTUM_END);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final View m21573k(ViewGroup host, View focused, int i10) {
        FabricUIManager fabricUIManager;
        Integer numFindNextFocusableElement;
        int iIntValue;
        int[] relativeAncestorList;
        Set setU0;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(focused, "focused");
        if (!(host instanceof InterfaceC4805D)) {
            return null;
        }
        Context context = host.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        UIManager uIManagerM21114g = C4837b0.m21114g((ReactContext) context, 2);
        if (uIManagerM21114g == null || (numFindNextFocusableElement = (fabricUIManager = (FabricUIManager) uIManagerM21114g).findNextFocusableElement(host.getId(), focused.getId(), i10)) == null || (relativeAncestorList = fabricUIManager.getRelativeAncestorList(host.getChildAt(0).getId(), (iIntValue = numFindNextFocusableElement.intValue()))) == null || (setU0 = AbstractC7967j.m34473U0(relativeAncestorList)) == null) {
            return null;
        }
        setU0.add(numFindNextFocusableElement);
        ((InterfaceC4805D) host).mo20990c(setU0);
        return host.findViewById(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static final void m21574l(ViewGroup viewGroup) {
        g reactScrollViewScrollState = ((c) viewGroup).getReactScrollViewScrollState();
        int iM21594g = reactScrollViewScrollState.m21594g();
        int iM21593f = reactScrollViewScrollState.m21593f();
        Point pointM21592e = reactScrollViewScrollState.m21592e();
        int i10 = pointM21592e.x;
        int i11 = pointM21592e.y;
        if (f19677c) {
            AbstractC1026a.m3967r(f19676b, "updateFabricScrollState[%d] scrollX %d scrollY %d", Integer.valueOf(viewGroup.getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        InterfaceC4830W stateWrapper = ((e) viewGroup).getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", C4878z.m21279g(i10));
            writableNativeMap.putDouble("contentOffsetTop", C4878z.m21279g(i11));
            writableNativeMap.putDouble("scrollAwayPaddingTop", C4878z.m21279g(iM21594g));
            writableNativeMap.putDouble("scrollAwayPaddingBottom", C4878z.m21279g(iM21593f));
            stateWrapper.updateState(writableNativeMap);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final int m21575m(Context context) {
        if (!f19681g) {
            f19681g = true;
            try {
                f19680f = new f(context).m21587a();
            } catch (Throwable unused) {
            }
        }
        return f19680f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static final int m21576n(ViewGroup viewGroup, int i10, int i11, int i12) {
        g reactScrollViewScrollState = ((c) viewGroup).getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.m21596i() || (reactScrollViewScrollState.m21595h() && ((i12 != 0 ? i12 / Math.abs(i12) : 0) * (i11 - i10) > 0))) ? i11 : i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final void m21577o(ViewGroup viewGroup, InterfaceC4830W stateWrapper) {
        ReadableNativeMap stateData;
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        c cVar = (c) viewGroup;
        if (cVar.getReactScrollViewScrollState().m21597j() || (stateData = stateWrapper.getStateData()) == null) {
            return;
        }
        int iM21280h = (int) C4878z.m21280h(stateData.getDouble("contentOffsetLeft"));
        int iM21280h2 = (int) C4878z.m21280h(stateData.getDouble("contentOffsetTop"));
        g gVarM21588b = g.m21588b(cVar.getReactScrollViewScrollState(), null, (int) C4878z.m21280h(stateData.getDouble("scrollAwayPaddingTop")), (int) C4878z.m21280h(stateData.getDouble("scrollAwayPaddingBottom")), null, false, false, 0.0f, false, 249, null);
        gVarM21588b.m21602o(iM21280h, iM21280h2);
        cVar.setReactScrollViewScrollState(gVarM21588b);
    }

    /* JADX INFO: renamed from: p */
    public static final void m21578p(ViewGroup scrollView) {
        ScrollEndedListeners scrollEndedListeners;
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Context context = scrollView.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (scrollEndedListeners = reactContext.getScrollEndedListeners()) == null) {
            return;
        }
        scrollEndedListeners.notifyScrollEnded(scrollView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
    
        if (r3.equals("auto") != false) goto L25;
     */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m21579q(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1414557169) {
                if (iHashCode != 3005871) {
                    if (iHashCode == 104712844 && str.equals("never")) {
                        return 2;
                    }
                }
            } else if (str.equals("always")) {
                return 0;
            }
            AbstractC1026a.m3944F("ReactNative", "wrong overScrollMode: " + str);
            return 1;
        }
        return 1;
    }

    /* JADX INFO: renamed from: r */
    public static final int m21580r(String str) {
        if (str == null) {
            return 0;
        }
        if (StringsKt.m35022w("start", str, true)) {
            return 1;
        }
        if (StringsKt.m35022w("center", str, true)) {
            return 2;
        }
        if (Intrinsics.m34617b("end", str)) {
            return 3;
        }
        AbstractC1026a.m3944F("ReactNative", "wrong snap alignment value: " + str);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static final Point m21581s(ViewGroup viewGroup, int i10, int i11, int i12, int i13) {
        g reactScrollViewScrollState = ((c) viewGroup).getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(viewGroup.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.m21590c());
        int width = (viewGroup.getWidth() - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd();
        int height = (viewGroup.getHeight() - viewGroup.getPaddingBottom()) - viewGroup.getPaddingTop();
        Point pointM21591d = reactScrollViewScrollState.m21591d();
        overScroller.fling(m21576n(viewGroup, viewGroup.getScrollX(), pointM21591d.x, i10), m21576n(viewGroup, viewGroup.getScrollY(), pointM21591d.y, i11), i10, i11, 0, i12, 0, i13, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static final void m21582u(ViewGroup viewGroup, int i10, int i11) {
        if (f19677c) {
            AbstractC1026a.m3967r(f19676b, "smoothScrollTo[%d] x %d y %d", Integer.valueOf(viewGroup.getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        a aVar = (a) viewGroup;
        ValueAnimator flingAnimator = aVar.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            f19675a.m21585t(viewGroup);
        }
        ((c) viewGroup).getReactScrollViewScrollState().m21600m(i10, i11);
        int scrollX = viewGroup.getScrollX();
        int scrollY = viewGroup.getScrollY();
        if (scrollX != i10) {
            aVar.mo21451a(scrollX, i10);
        }
        if (scrollY != i11) {
            aVar.mo21451a(scrollY, i11);
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m21583v(ViewGroup viewGroup) {
        f19675a.m21586w(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
    }

    /* JADX INFO: renamed from: x */
    public static final void m21584x(ViewGroup viewGroup, float f10, float f11) {
        f19675a.m21586w(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
        m21568f(viewGroup, f10, f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m21585t(ViewGroup viewGroup) {
        ((a) viewGroup).getFlingAnimator().addListener(new i(viewGroup));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final void m21586w(ViewGroup viewGroup, int i10, int i11) {
        if (f19677c) {
            AbstractC1026a.m3967r(f19676b, "updateFabricScrollState[%d] scrollX %d scrollY %d", Integer.valueOf(viewGroup.getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (((e) viewGroup).getStateWrapper() == null) {
            return;
        }
        g reactScrollViewScrollState = ((c) viewGroup).getReactScrollViewScrollState();
        reactScrollViewScrollState.m21605r(true);
        if (reactScrollViewScrollState.m21592e().equals(i10, i11)) {
            return;
        }
        reactScrollViewScrollState.m21602o(i10, i11);
        m21574l(viewGroup);
    }
}
