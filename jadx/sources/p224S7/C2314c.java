package p224S7;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p272W7.C2766g;
import p272W7.EnumC2761b;

/* JADX INFO: renamed from: S7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2314c {

    /* JADX INFO: renamed from: a */
    private final C2766g f7933a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f7934b;

    /* JADX INFO: renamed from: c */
    public Handler f7935c;

    /* JADX INFO: renamed from: d */
    private boolean f7936d;

    /* JADX INFO: renamed from: e */
    private final ReactMarker.MarkerListener f7937e;

    public C2314c(C2766g logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f7933a = logger;
        this.f7934b = new HandlerThread("expo-updates-error-recovery");
        this.f7937e = new ReactMarker.MarkerListener() { // from class: S7.a
            @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
            public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i10) {
                C2314c.m9059c(this.f7931a, reactMarkerConstants, str, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m9059c(C2314c c2314c, ReactMarkerConstants name, String str, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name == ReactMarkerConstants.CONTENT_APPEARED) {
            c2314c.m9066e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m9060f(C2314c c2314c) {
        c2314c.m9064p();
    }

    /* JADX INFO: renamed from: k */
    private final void m9061k() {
        ReactMarker.addListener(this.f7937e);
    }

    /* JADX INFO: renamed from: l */
    private final void m9062l(InterfaceC0145f interfaceC0145f) {
        this.f7936d = true;
    }

    /* JADX INFO: renamed from: o */
    private final void m9063o() {
        ReactMarker.removeListener(this.f7937e);
    }

    /* JADX INFO: renamed from: p */
    private final void m9064p() {
        this.f7936d = false;
    }

    /* JADX INFO: renamed from: d */
    public final Handler m9065d() {
        Handler handler = this.f7935c;
        if (handler != null) {
            return handler;
        }
        Intrinsics.m34635t("handler");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m9066e() {
        m9065d().sendMessage(m9065d().obtainMessage(1));
        m9063o();
        m9065d().postDelayed(new Runnable() { // from class: S7.b
            @Override // java.lang.Runnable
            public final void run() {
                C2314c.m9060f(this.f7932a);
            }
        }, 10000L);
    }

    /* JADX INFO: renamed from: g */
    public final void m9067g(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f7933a.m10733f("ErrorRecovery: exception encountered: " + exception.getLocalizedMessage(), exception, EnumC2761b.Unknown);
        m9065d().sendMessage(m9065d().obtainMessage(0, exception));
    }

    /* JADX INFO: renamed from: h */
    public final void m9068h(InterfaceC2315d delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (this.f7935c == null) {
            this.f7934b.start();
            Looper looper = this.f7934b.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            m9071m(new HandlerC2317f(looper, delegate, this.f7933a));
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9069i(InterfaceC2315d.a newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        C2766g.m10726k(this.f7933a, "ErrorRecovery: remote load status changed: " + newStatus, null, 2, null);
        m9065d().sendMessage(m9065d().obtainMessage(2, newStatus));
    }

    /* JADX INFO: renamed from: j */
    public final void m9070j(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (this.f7936d) {
            m9067g(exception);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m9071m(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.f7935c = handler;
    }

    /* JADX INFO: renamed from: n */
    public final void m9072n(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        m9061k();
        m9062l(devSupportManager);
    }
}
