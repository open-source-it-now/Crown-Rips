package io.sentry.react;

import android.app.Activity;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.SimpleViewManager;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7529p2;
import io.sentry.android.core.C7102T0;
import io.sentry.android.core.C7133e0;
import io.sentry.android.core.C7245z;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC7193r;
import io.sentry.react.utils.AbstractC7612a;
import java.util.Objects;
import p342c4.InterfaceC4073a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class RNSentryOnDrawReporterManager extends SimpleViewManager<C7587a> {
    public static final String REACT_CLASS = "RNSentryOnDrawReporter";
    public static final String TTFD_PREFIX = "ttfd-";
    public static final String TTID_PREFIX = "ttid-";
    private final ReactApplicationContext mCallerContext;

    /* JADX INFO: renamed from: io.sentry.react.RNSentryOnDrawReporterManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C7587a extends View {

        /* JADX INFO: renamed from: n */
        private static final ILogger f29613n = new C7245z("RNSentryOnDrawReporterView");

        /* JADX INFO: renamed from: a */
        private final ReactApplicationContext f29614a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7529p2 f29615b;

        /* JADX INFO: renamed from: c */
        private final C7133e0 f29616c;

        /* JADX INFO: renamed from: d */
        private boolean f29617d;

        /* JADX INFO: renamed from: e */
        private boolean f29618e;

        /* JADX INFO: renamed from: f */
        private boolean f29619f;

        /* JADX INFO: renamed from: i */
        private String f29620i;

        public C7587a(ReactApplicationContext reactApplicationContext, C7133e0 c7133e0) {
            super(reactApplicationContext);
            this.f29615b = new C7102T0();
            this.f29617d = false;
            this.f29618e = false;
            this.f29619f = false;
            this.f29620i = null;
            this.f29614a = reactApplicationContext;
            this.f29616c = c7133e0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m33000b() {
            Double dValueOf = Double.valueOf(this.f29615b.now().mo31898f() / 1.0E9d);
            if (this.f29620i == null) {
                f29613n.mo30530c(EnumC7422f3.ERROR, "[TimeToDisplay] parentSpanId removed before frame was rendered.", new Object[0]);
                return;
            }
            if (this.f29617d) {
                AbstractC7614w.m33109e(RNSentryOnDrawReporterManager.TTID_PREFIX + this.f29620i, dValueOf);
                return;
            }
            if (!this.f29618e) {
                f29613n.mo30530c(EnumC7422f3.DEBUG, "[TimeToDisplay] display type removed before frame was rendered.", new Object[0]);
                return;
            }
            AbstractC7614w.m33109e(RNSentryOnDrawReporterManager.TTFD_PREFIX + this.f29620i, dValueOf);
        }

        /* JADX INFO: renamed from: c */
        private void m33001c() {
            if (this.f29620i == null) {
                return;
            }
            if (this.f29619f) {
                f29613n.mo30530c(EnumC7422f3.DEBUG, "[TimeToDisplay] Already recorded time to display for spanId: " + this.f29620i, new Object[0]);
                return;
            }
            if (this.f29617d) {
                f29613n.mo30530c(EnumC7422f3.DEBUG, "[TimeToDisplay] Register initial display event emitter.", new Object[0]);
            } else {
                if (!this.f29618e) {
                    f29613n.mo30530c(EnumC7422f3.DEBUG, "[TimeToDisplay] Not ready, missing displayType prop.", new Object[0]);
                    return;
                }
                f29613n.mo30530c(EnumC7422f3.DEBUG, "[TimeToDisplay] Register full display event emitter.", new Object[0]);
            }
            if (this.f29616c == null) {
                f29613n.mo30530c(EnumC7422f3.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, buildInfo is null.", new Object[0]);
                return;
            }
            ReactApplicationContext reactApplicationContext = this.f29614a;
            if (reactApplicationContext == null) {
                f29613n.mo30530c(EnumC7422f3.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, reactContext is null.", new Object[0]);
                return;
            }
            ILogger iLogger = f29613n;
            Activity activityM33104a = AbstractC7612a.m33104a(reactApplicationContext, iLogger);
            if (activityM33104a == null) {
                iLogger.mo30530c(EnumC7422f3.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, activity is null.", new Object[0]);
            } else {
                this.f29619f = true;
                m33002d(activityM33104a, new Runnable() { // from class: io.sentry.react.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29659a.m33000b();
                    }
                }, this.f29616c);
            }
        }

        /* JADX INFO: renamed from: d */
        protected void m33002d(Activity activity, Runnable runnable, C7133e0 c7133e0) {
            ViewTreeObserverOnDrawListenerC7193r.m31325d(activity, runnable, c7133e0);
        }

        public void setFullDisplay(boolean z10) {
            if (z10 != this.f29618e) {
                this.f29618e = z10;
                m33001c();
            }
        }

        public void setInitialDisplay(boolean z10) {
            if (z10 != this.f29617d) {
                this.f29617d = z10;
                m33001c();
            }
        }

        public void setParentSpanId(String str) {
            if (Objects.equals(str, this.f29620i)) {
                return;
            }
            this.f29620i = str;
            this.f29619f = false;
            m33001c();
        }
    }

    public RNSentryOnDrawReporterManager(ReactApplicationContext reactApplicationContext) {
        this.mCallerContext = reactApplicationContext;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC4073a(defaultBoolean = false, name = "fullDisplay")
    public void setFullDisplay(C7587a c7587a, boolean z10) {
        c7587a.setFullDisplay(z10);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "initialDisplay")
    public void setInitialDisplay(C7587a c7587a, boolean z10) {
        c7587a.setInitialDisplay(z10);
    }

    @InterfaceC4073a(name = "parentSpanId")
    public void setParentSpanId(C7587a c7587a, String str) {
        c7587a.setParentSpanId(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C7587a createViewInstance(C4831X c4831x) {
        return new C7587a(this.mCallerContext, new C7133e0(new C7245z()));
    }
}
