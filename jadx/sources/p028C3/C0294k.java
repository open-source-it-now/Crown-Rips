package p028C3;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.inspector.TracingState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: C3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0294k implements InterfaceC0298o {

    /* JADX INFO: renamed from: h */
    public static final a f1148h = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC0284a f1149a;

    /* JADX INFO: renamed from: b */
    private final Function0 f1150b;

    /* JADX INFO: renamed from: c */
    private boolean f1151c;

    /* JADX INFO: renamed from: d */
    private C0297n f1152d;

    /* JADX INFO: renamed from: e */
    private TracingState f1153e;

    /* JADX INFO: renamed from: f */
    private int f1154f;

    /* JADX INFO: renamed from: g */
    private final Handler f1155g;

    /* JADX INFO: renamed from: C3.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: C3.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1156a;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1156a = iArr;
        }
    }

    /* JADX INFO: renamed from: C3.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class c extends AbstractC8029k implements Function0 {
        c(Object obj) {
            super(0, obj, C0294k.class, "handleRecordingButtonPress", "handleRecordingButtonPress()V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m1122b() {
            ((C0294k) this.receiver).m1110n();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1122b();
            return Unit.f30640a;
        }
    }

    public C0294k(InterfaceC0284a devHelper, Function0 onRequestOpenDevTools) {
        Intrinsics.checkNotNullParameter(devHelper, "devHelper");
        Intrinsics.checkNotNullParameter(onRequestOpenDevTools, "onRequestOpenDevTools");
        this.f1149a = devHelper;
        this.f1150b = onRequestOpenDevTools;
        this.f1153e = TracingState.ENABLED_IN_CDP_MODE;
        this.f1155g = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m1108k(C0294k c0294k) {
        C0297n c0297n = c0294k.f1152d;
        if (c0297n != null) {
            c0297n.m1133j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m1109m(C0294k c0294k) {
        Activity activityMo1099a = c0294k.f1149a.mo1099a();
        if (activityMo1099a == null) {
            return;
        }
        if (c0294k.f1152d == null) {
            c0294k.f1152d = new C0297n(activityMo1099a, new c(c0294k));
        }
        C0297n c0297n = c0294k.f1152d;
        if (c0297n != null) {
            c0297n.m1134k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m1110n() {
        int i10 = b.f1156a[this.f1153e.ordinal()];
        if (i10 == 1) {
            InterfaceC0286c interfaceC0286cMo1100d = this.f1149a.mo1100d();
            if (interfaceC0286cMo1100d == null || interfaceC0286cMo1100d.pauseAndAnalyzeBackgroundTrace()) {
                return;
            }
            this.f1150b.invoke();
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new C8206k();
            }
        } else {
            InterfaceC0286c interfaceC0286cMo1100d2 = this.f1149a.mo1100d();
            if (interfaceC0286cMo1100d2 != null) {
                interfaceC0286cMo1100d2.resumeBackgroundTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m1111p(C0294k c0294k) {
        C0297n c0297n = c0294k.f1152d;
        if (c0297n != null) {
            c0297n.m1135l(c0294k.f1154f);
        }
        C0297n c0297n2 = c0294k.f1152d;
        if (c0297n2 != null) {
            c0297n2.m1134k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m1112q(final C0294k c0294k) {
        c0294k.f1154f--;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: C3.j
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1113r(this.f1147a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m1113r(C0294k c0294k) {
        C0297n c0297n = c0294k.f1152d;
        if (c0297n != null) {
            c0297n.m1135l(c0294k.f1154f);
        }
        C0297n c0297n2 = c0294k.f1152d;
        if (c0297n2 != null) {
            c0297n2.m1134k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m1114s(C0294k c0294k, TracingState tracingState) {
        C0297n c0297n = c0294k.f1152d;
        if (c0297n != null) {
            c0297n.m1136m(tracingState);
        }
        C0297n c0297n2 = c0294k.f1152d;
        if (c0297n2 != null) {
            c0297n2.m1135l(c0294k.f1154f);
        }
        if (tracingState == TracingState.ENABLED_IN_CDP_MODE) {
            C0297n c0297n3 = c0294k.f1152d;
            if (c0297n3 != null) {
                c0297n3.m1133j();
                return;
            }
            return;
        }
        C0297n c0297n4 = c0294k.f1152d;
        if (c0297n4 != null) {
            c0297n4.m1134k();
        }
    }

    @Override // p028C3.InterfaceC0298o
    /* JADX INFO: renamed from: a */
    public void mo1115a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1154f++;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: C3.e
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1111p(this.f1141a);
            }
        });
        this.f1155g.postDelayed(new Runnable() { // from class: C3.f
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1112q(this.f1142a);
            }
        }, 20000L);
    }

    @Override // p028C3.InterfaceC0298o
    /* JADX INFO: renamed from: b */
    public void mo1116b(final TracingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f1153e = state;
        if (state != TracingState.DISABLED) {
            this.f1154f = 0;
            this.f1155g.removeCallbacksAndMessages(null);
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: C3.h
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1114s(this.f1144a, state);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m1117j() {
        this.f1151c = false;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: C3.g
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1108k(this.f1143a);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final void m1118l() {
        if (this.f1151c) {
            return;
        }
        this.f1151c = true;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: C3.i
            @Override // java.lang.Runnable
            public final void run() {
                C0294k.m1109m(this.f1146a);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1119o() {
        return this.f1151c;
    }

    /* JADX INFO: renamed from: t */
    public final void m1120t() {
        InterfaceC0286c interfaceC0286cMo1100d;
        if (this.f1151c && (interfaceC0286cMo1100d = this.f1149a.mo1100d()) != null) {
            interfaceC0286cMo1100d.resumeBackgroundTrace();
            mo1116b(interfaceC0286cMo1100d.getTracingState());
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m1121u() {
        InterfaceC0286c interfaceC0286cMo1100d;
        if (this.f1151c && (interfaceC0286cMo1100d = this.f1149a.mo1100d()) != null) {
            interfaceC0286cMo1100d.stopBackgroundTrace();
            mo1116b(interfaceC0286cMo1100d.getTracingState());
        }
    }
}
