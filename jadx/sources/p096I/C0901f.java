package p096I;

import android.p325os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: I.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0901f extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8486c f2903a;

    public C0901f(InterfaceC8486c interfaceC8486c) {
        super(false);
        this.f2903a = interfaceC8486c;
    }

    public void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            InterfaceC8486c interfaceC8486c = this.f2903a;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(th)));
        }
    }

    public void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f2903a.resumeWith(C8208m.m35233b(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
