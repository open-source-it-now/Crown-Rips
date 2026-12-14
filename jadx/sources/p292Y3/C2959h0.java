package p292Y3;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.lifecycle.AbstractC3749j;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.modules.i18nmanager.C4734a;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p088H3.InterfaceC0855a;
import p100I3.InterfaceC0934a;
import p124K3.C1212b;
import p304Z3.C3139n;

/* JADX INFO: renamed from: Y3.h0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2959h0 implements InterfaceC0934a {

    /* JADX INFO: renamed from: e */
    public static final a f10547e = new a(null);

    /* JADX INFO: renamed from: a */
    private final SurfaceHandlerBinding f10548a;

    /* JADX INFO: renamed from: b */
    private Context f10549b;

    /* JADX INFO: renamed from: c */
    private final AtomicReference f10550c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f10551d;

    /* JADX INFO: renamed from: Y3.h0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final boolean m11488e(Context context) {
            return C4734a.f18910a.m20693b().m20688d(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final float m11489f(Context context) {
            if (C1212b.m4556o()) {
                return context.getResources().getConfiguration().fontScale;
            }
            return 1.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final boolean m11490g(Context context) {
            return C4734a.f18910a.m20693b().m20690i(context);
        }

        /* JADX INFO: renamed from: d */
        public final C2959h0 m11491d(Context context, String moduleName, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            C2959h0 c2959h0 = new C2959h0(context, moduleName, bundle);
            c2959h0.m11472d(new C2961i0(context, c2959h0));
            return c2959h0;
        }

        private a() {
        }
    }

    public C2959h0(SurfaceHandlerBinding surfaceHandler, Context context) {
        Intrinsics.checkNotNullParameter(surfaceHandler, "surfaceHandler");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10548a = surfaceHandler;
        this.f10549b = context;
        this.f10550c = new AtomicReference(null);
        this.f10551d = new AtomicReference(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m11470f(C2959h0 c2959h0) {
        C2961i0 c2961i0Mo3536a = c2959h0.mo3536a();
        if (c2961i0Mo3536a != null) {
            c2961i0Mo3536a.removeAllViews();
            c2961i0Mo3536a.setId(-1);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11471c(InterfaceC5016x host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (!(host instanceof ReactHostImpl)) {
            throw new IllegalArgumentException("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
        }
        if (!AbstractC3749j.m16272a(this.f10551d, null, host)) {
            throw new IllegalStateException("This surface is already attached to a host!");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11472d(C2961i0 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!AbstractC3749j.m16272a(this.f10550c, null, view)) {
            throw new IllegalStateException("Trying to call ReactSurface.attachView(), but the view is already attached.");
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f10549b = context;
    }

    /* JADX INFO: renamed from: e */
    public void m11473e() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: Y3.g0
            @Override // java.lang.Runnable
            public final void run() {
                C2959h0.m11470f(this.f10545a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m11474g() {
        this.f10551d.set(null);
    }

    /* JADX INFO: renamed from: h */
    public Context m11475h() {
        return this.f10549b;
    }

    /* JADX INFO: renamed from: i */
    public final EventDispatcher m11476i() {
        ReactHostImpl reactHostImplM11478k = m11478k();
        if (reactHostImplM11478k != null) {
            return reactHostImplM11478k.m20853H0();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public String m11477j() {
        return this.f10548a.m20488a();
    }

    /* JADX INFO: renamed from: k */
    public final ReactHostImpl m11478k() {
        return (ReactHostImpl) this.f10551d.get();
    }

    /* JADX INFO: renamed from: l */
    public final SurfaceHandlerBinding m11479l() {
        return this.f10548a;
    }

    /* JADX INFO: renamed from: m */
    public int m11480m() {
        return this.f10548a.m20489d();
    }

    @Override // p100I3.InterfaceC0934a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C2961i0 mo3536a() {
        return (C2961i0) this.f10550c.get();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11482o() {
        return m11478k() != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m11483p() {
        return this.f10548a.m20490e();
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m11484q(int i10, int i11, int i12, int i13) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.f10548a;
        a aVar = f10547e;
        surfaceHandlerBinding.m20491f(i10, i11, i12, i13, aVar.m11488e(m11475h()), aVar.m11490g(m11475h()), m11475h().getResources().getDisplayMetrics().density, aVar.m11489f(m11475h()));
    }

    @Override // p100I3.InterfaceC0934a
    public InterfaceC0855a start() {
        if (this.f10550c.get() == null) {
            return C3139n.f11180g.m12233q(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
        }
        ReactHostImpl reactHostImplM11478k = m11478k();
        return reactHostImplM11478k == null ? C3139n.f11180g.m12233q(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached.")) : reactHostImplM11478k.m20861P1(this);
    }

    @Override // p100I3.InterfaceC0934a
    public InterfaceC0855a stop() {
        ReactHostImpl reactHostImplM11478k = m11478k();
        return reactHostImplM11478k == null ? C3139n.f11180g.m12233q(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached.")) : reactHostImplM11478k.m20862S1(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2959h0(Context context, String moduleName, Bundle bundle) {
        NativeMap nativeMap;
        this(new SurfaceHandlerBinding(moduleName), context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (bundle != null) {
            Object objFromBundle = Arguments.fromBundle(bundle);
            Intrinsics.m34620e(objFromBundle, "null cannot be cast to non-null type com.facebook.react.bridge.NativeMap");
            nativeMap = (NativeMap) objFromBundle;
        } else {
            nativeMap = null;
        }
        this.f10548a.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        SurfaceHandlerBinding surfaceHandlerBinding = this.f10548a;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
        a aVar = f10547e;
        surfaceHandlerBinding.m20491f(iMakeMeasureSpec, iMakeMeasureSpec2, 0, 0, aVar.m11488e(context), aVar.m11490g(context), displayMetrics.density, aVar.m11489f(context));
    }
}
