package io.sentry.react;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC3714w;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.C7133e0;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC7193r;
import p381f4.AbstractC6457e;
import p381f4.InterfaceC6458f;

/* JADX INFO: renamed from: io.sentry.react.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7609s extends AbstractC3714w.k {

    /* JADX INFO: renamed from: a */
    private final C7133e0 f29668a;

    /* JADX INFO: renamed from: b */
    private final Runnable f29669b;

    /* JADX INFO: renamed from: c */
    private final ILogger f29670c;

    /* JADX INFO: renamed from: io.sentry.react.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC6458f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EventDispatcher f29671a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f29672b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Runnable f29673c;

        a(EventDispatcher eventDispatcher, View view, Runnable runnable) {
            this.f29671a = eventDispatcher;
            this.f29672b = view;
            this.f29673c = runnable;
        }

        @Override // p381f4.InterfaceC6458f
        /* JADX INFO: renamed from: a */
        public void mo27481a(AbstractC6457e abstractC6457e) {
            if ("com.swmansion.rnscreens.events.ScreenAppearEvent".equals(abstractC6457e.getClass().getCanonicalName())) {
                this.f29671a.mo21137c(this);
                ViewTreeObserverOnDrawListenerC7193r.m31326e(this.f29672b, this.f29673c, C7609s.this.f29668a);
            }
        }
    }

    public C7609s(C7133e0 c7133e0, Runnable runnable, ILogger iLogger) {
        this.f29668a = c7133e0;
        this.f29669b = runnable;
        this.f29670c = iLogger;
    }

    /* JADX INFO: renamed from: p */
    private static EventDispatcher m33098p(View view, int i10) {
        return C4837b0.m21110c(C4837b0.m21111d(view), i10);
    }

    @Override // androidx.fragment.app.AbstractC3714w.k
    /* JADX INFO: renamed from: m */
    public void mo16146m(AbstractC3714w abstractC3714w, Fragment fragment, View view, Bundle bundle) {
        if (!"com.swmansion.rnscreens.ScreenStackFragment".equals(fragment.getClass().getCanonicalName())) {
            this.f29670c.mo30530c(EnumC7422f3.DEBUG, "Fragment is not a ScreenStackFragment, won't listen for the first draw.", new Object[0]);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            this.f29670c.mo30530c(EnumC7422f3.WARNING, "Fragment view is not a ViewGroup, won't listen for the first draw.", new Object[0]);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() == 0) {
            this.f29670c.mo30530c(EnumC7422f3.WARNING, "Fragment view has no children, won't listen for the first draw.", new Object[0]);
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null || !(childAt.getContext() instanceof ReactContext)) {
            this.f29670c.mo30530c(EnumC7422f3.WARNING, "Fragment view has no ReactContext, won't listen for the first draw.", new Object[0]);
            return;
        }
        int id = childAt.getId();
        if (id == -1) {
            this.f29670c.mo30530c(EnumC7422f3.WARNING, "Screen has no id, won't listen for the first draw.", new Object[0]);
            return;
        }
        EventDispatcher eventDispatcherM33098p = m33098p(childAt, id);
        if (eventDispatcherM33098p == null) {
            this.f29670c.mo30530c(EnumC7422f3.WARNING, "Screen has no event dispatcher, won't listen for the first draw.", new Object[0]);
        } else {
            eventDispatcherM33098p.mo21135a(new a(eventDispatcherM33098p, view, this.f29669b));
        }
    }
}
