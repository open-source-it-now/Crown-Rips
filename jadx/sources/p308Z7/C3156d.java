package p308Z7;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Z7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3156d {

    /* JADX INFO: renamed from: a */
    private C3153a f11239a;

    /* JADX INFO: renamed from: b */
    private WeakReference f11240b;

    /* JADX INFO: renamed from: c */
    private WeakReference f11241c;

    /* JADX INFO: renamed from: d */
    private boolean f11242d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1956O f11243e = AbstractC1958P.m7654a(C1995f0.m7740c());

    /* JADX INFO: renamed from: f */
    private final ReactMarker.MarkerListener f11244f = new ReactMarker.MarkerListener() { // from class: Z7.b
        @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
        public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
            C3156d.m12278f(this.f11236a, reactMarkerConstants, str, i10);
        }
    };

    /* JADX INFO: renamed from: Z7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f11245a;

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C3156d.this.new a(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f11245a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            C3156d.this.m12281c();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m12276d() {
        final C3157e c3157e;
        WeakReference weakReference = this.f11240b;
        if (weakReference == null || (c3157e = (C3157e) weakReference.get()) == null) {
            return;
        }
        C3153a c3153a = this.f11239a;
        if (c3153a == null || !c3153a.m12268b()) {
            m12279g(c3157e);
        } else {
            c3157e.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: Z7.c
                @Override // java.lang.Runnable
                public final void run() {
                    C3156d.m12277e(this.f11237a, c3157e);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m12277e(C3156d c3156d, C3157e c3157e) {
        c3156d.m12279g(c3157e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m12278f(C3156d c3156d, ReactMarkerConstants name, String str, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name == ReactMarkerConstants.RUN_JS_BUNDLE_END && c3156d.f11242d) {
            AbstractC2007k.m7755d(c3156d.f11243e, null, null, c3156d.new a(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m12279g(C3157e c3157e) {
        ViewParent parent = c3157e.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(c3157e);
        }
        this.f11240b = null;
        ReactMarker.removeListener(this.f11244f);
    }

    /* JADX INFO: renamed from: j */
    private final void m12280j(Activity activity) {
        C3153a c3153aM12273a = this.f11239a;
        if (c3153aM12273a == null) {
            c3153aM12273a = C3153a.f11229g.m12273a(null);
        }
        C3157e c3157e = new C3157e(activity, null, 0, 6, null);
        c3157e.m12291h(c3153aM12273a);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup != null) {
            viewGroup.addView(c3157e, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f11240b = new WeakReference(c3157e);
    }

    /* JADX INFO: renamed from: c */
    public final void m12281c() {
        if (this.f11242d) {
            m12276d();
            this.f11242d = false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12282h(ReloadScreenOptions reloadScreenOptions) {
        this.f11239a = C3153a.f11229g.m12273a(reloadScreenOptions);
    }

    /* JADX INFO: renamed from: i */
    public final void m12283i(Activity activity) {
        if (this.f11242d) {
            return;
        }
        ReactMarker.addListener(this.f11244f);
        if (activity == null) {
            WeakReference weakReference = this.f11241c;
            activity = weakReference != null ? (Activity) weakReference.get() : null;
        }
        if (activity == null) {
            return;
        }
        m12280j(activity);
        this.f11242d = true;
    }
}
