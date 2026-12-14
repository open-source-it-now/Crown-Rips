package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.views.view.C5007f;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4922f implements UIManagerListener {

    /* JADX INFO: renamed from: a */
    private final ViewGroup f19510a;

    /* JADX INFO: renamed from: b */
    private final boolean f19511b;

    /* JADX INFO: renamed from: c */
    private a f19512c;

    /* JADX INFO: renamed from: d */
    private WeakReference f19513d;

    /* JADX INFO: renamed from: e */
    private Rect f19514e;

    /* JADX INFO: renamed from: f */
    private boolean f19515f;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final C9580a f19516c = new C9580a(null);

        /* JADX INFO: renamed from: a */
        private final int f19517a;

        /* JADX INFO: renamed from: b */
        private final Integer f19518b;

        /* JADX INFO: renamed from: com.facebook.react.views.scroll.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9580a {
            public /* synthetic */ C9580a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m21408a(ReadableMap value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new a(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null);
            }

            private C9580a() {
            }
        }

        public a(int i10, Integer num) {
            this.f19517a = i10;
            this.f19518b = num;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m21406a() {
            return this.f19518b;
        }

        /* JADX INFO: renamed from: b */
        public final int m21407b() {
            return this.f19517a;
        }
    }

    public C4922f(ViewGroup viewGroup, boolean z10) {
        this.f19510a = viewGroup;
        this.f19511b = z10;
    }

    /* JADX INFO: renamed from: b */
    private final void m21398b() {
        ViewGroup viewGroup;
        C5007f c5007fM21399c;
        float y10;
        int height;
        a aVar = this.f19512c;
        if (aVar == null || (viewGroup = this.f19510a) == null || (c5007fM21399c = m21399c()) == null) {
            return;
        }
        int scrollX = this.f19511b ? viewGroup.getScrollX() : viewGroup.getScrollY();
        int childCount = c5007fM21399c.getChildCount();
        for (int iM21407b = aVar.m21407b(); iM21407b < childCount; iM21407b++) {
            View childAt = c5007fM21399c.getChildAt(iM21407b);
            if (this.f19511b) {
                y10 = childAt.getX();
                height = childAt.getWidth();
            } else {
                y10 = childAt.getY();
                height = childAt.getHeight();
            }
            if (y10 + height > scrollX || iM21407b == c5007fM21399c.getChildCount() - 1) {
                this.f19513d = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.f19514e = rect;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final C5007f m21399c() {
        ViewGroup viewGroup = this.f19510a;
        return (C5007f) (viewGroup != null ? viewGroup.getChildAt(0) : null);
    }

    /* JADX INFO: renamed from: d */
    private final UIManager m21400d() {
        ViewGroup viewGroup = this.f19510a;
        ReactContext reactContext = (ReactContext) (viewGroup != null ? viewGroup.getContext() : null);
        if (reactContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UIManager uIManagerM21114g = C4837b0.m21114g(reactContext, 2);
        if (uIManagerM21114g != null) {
            return uIManagerM21114g;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private final void m21401h() {
        WeakReference weakReference;
        Rect rect;
        View view;
        ViewGroup viewGroup;
        a aVar = this.f19512c;
        if (aVar == null || (weakReference = this.f19513d) == null || (rect = this.f19514e) == null || (view = (View) weakReference.get()) == null || (viewGroup = this.f19510a) == 0) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        if (this.f19511b) {
            int i10 = rect2.left - rect.left;
            if (i10 != 0) {
                int scrollX = viewGroup.getScrollX();
                C4930n.d dVar = (C4930n.d) viewGroup;
                dVar.mo21452b(i10 + scrollX, viewGroup.getScrollY());
                this.f19514e = rect2;
                if (aVar.m21406a() == null || scrollX > aVar.m21406a().intValue()) {
                    return;
                }
                dVar.mo21453d(0, viewGroup.getScrollY());
                return;
            }
            return;
        }
        int i11 = rect2.top - rect.top;
        if (i11 != 0) {
            int scrollY = viewGroup.getScrollY();
            C4930n.d dVar2 = (C4930n.d) viewGroup;
            dVar2.mo21452b(viewGroup.getScrollX(), i11 + scrollY);
            this.f19514e = rect2;
            if (aVar.m21406a() == null || scrollY > aVar.m21406a().intValue()) {
                return;
            }
            dVar2.mo21453d(viewGroup.getScrollX(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m21402i(C4922f c4922f) {
        c4922f.m21398b();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        m21401h();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    /* JADX INFO: renamed from: e */
    public final void m21403e(a aVar) {
        this.f19512c = aVar;
    }

    /* JADX INFO: renamed from: f */
    public final void m21404f() {
        if (this.f19515f) {
            return;
        }
        this.f19515f = true;
        m21400d().addUIManagerEventListener(this);
    }

    /* JADX INFO: renamed from: g */
    public final void m21405g() {
        if (this.f19515f) {
            this.f19515f = false;
            m21400d().removeUIManagerEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.views.scroll.e
            @Override // java.lang.Runnable
            public final void run() {
                C4922f.m21402i(this.f19509a);
            }
        });
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        m21398b();
    }
}
