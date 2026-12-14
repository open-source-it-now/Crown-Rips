package p381f4;

import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: f4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6454b implements EventDispatcher {

    /* JADX INFO: renamed from: a */
    public static final C6454b f24902a = new C6454b();

    private C6454b() {
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: a */
    public void mo21135a(InterfaceC6458f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: b */
    public void mo21136b(AbstractC6457e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC1026a.m3951b("BlackHoleEventDispatcher", "Trying to emit event to JS, but the React instance isn't ready. Event: " + event.mo4910j());
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* JADX INFO: renamed from: c */
    public void mo21137c(InterfaceC6458f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
