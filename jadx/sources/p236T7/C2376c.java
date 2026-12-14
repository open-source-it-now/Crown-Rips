package p236T7;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p335b8.C4002b;

/* JADX INFO: renamed from: T7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2376c implements InterfaceC2374a {

    /* JADX INFO: renamed from: a */
    private final C2766g f8157a;

    /* JADX INFO: renamed from: b */
    private WeakReference f8158b;

    public C2376c(C2766g logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f8157a = logger;
    }

    @Override // p236T7.InterfaceC2374a
    /* JADX INFO: renamed from: a */
    public void mo9305a(WeakReference weakReference) {
        this.f8158b = weakReference;
    }

    @Override // p236T7.InterfaceC2374a
    /* JADX INFO: renamed from: b */
    public void mo9306b(C4002b context) {
        InterfaceC2375b interfaceC2375b;
        Intrinsics.checkNotNullParameter(context, "context");
        C2766g.m10724e(this.f8157a, "Sending state machine context to observer", null, 2, null);
        WeakReference weakReferenceM9308c = m9308c();
        if (weakReferenceM9308c == null || (interfaceC2375b = (InterfaceC2375b) weakReferenceM9308c.get()) == null) {
            this.f8157a.m10731c("Unable to send state machine context to observer, no observer", EnumC2761b.JSRuntimeError);
            return;
        }
        try {
            interfaceC2375b.mo9307b(context);
            C2766g.m10724e(this.f8157a, "Sent state machine context to observer", null, 2, null);
        } catch (Exception e10) {
            this.f8157a.m10733f("Could not send state machine context to observer", e10, EnumC2761b.JSRuntimeError);
        }
    }

    /* JADX INFO: renamed from: c */
    public WeakReference m9308c() {
        return this.f8158b;
    }
}
