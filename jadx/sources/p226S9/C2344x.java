package p226S9;

import androidx.lifecycle.AbstractC3749j;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import p190P9.C2017p;
import p238T9.AbstractC2383c;
import p238T9.AbstractC2384d;
import p250U9.AbstractC2589d;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2344x extends AbstractC2384d {

    /* JADX INFO: renamed from: a */
    private final AtomicReference f8057a = new AtomicReference(null);

    @Override // p238T9.AbstractC2384d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo9184a(C2342v c2342v) {
        if (AbstractC2589d.m10061a(this.f8057a) != null) {
            return false;
        }
        AbstractC2589d.m10062b(this.f8057a, AbstractC2343w.f8055a);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m9198e(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        if (!AbstractC3749j.m16272a(this.f8057a, AbstractC2343w.f8055a, c2017p)) {
            C8208m.a aVar = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(Unit.f30640a));
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    @Override // p238T9.AbstractC2384d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC8486c[] mo9185b(C2342v c2342v) {
        AbstractC2589d.m10062b(this.f8057a, null);
        return AbstractC2383c.f8189a;
    }

    /* JADX INFO: renamed from: g */
    public final void m9200g() {
        AtomicReference atomicReference = this.f8057a;
        while (true) {
            Object objM10061a = AbstractC2589d.m10061a(atomicReference);
            if (objM10061a == null || objM10061a == AbstractC2343w.f8056b) {
                return;
            }
            if (objM10061a == AbstractC2343w.f8055a) {
                if (AbstractC3749j.m16272a(this.f8057a, objM10061a, AbstractC2343w.f8056b)) {
                    return;
                }
            } else if (AbstractC3749j.m16272a(this.f8057a, objM10061a, AbstractC2343w.f8055a)) {
                C8208m.a aVar = C8208m.f31136b;
                ((C2017p) objM10061a).resumeWith(C8208m.m35233b(Unit.f30640a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9201h() {
        Object andSet = this.f8057a.getAndSet(AbstractC2343w.f8055a);
        Intrinsics.m34619d(andSet);
        return andSet == AbstractC2343w.f8056b;
    }
}
