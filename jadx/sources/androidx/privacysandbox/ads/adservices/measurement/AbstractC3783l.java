package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p096I.AbstractC0908m;
import p190P9.AbstractC1958P;
import p190P9.C2017p;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3783l extends AbstractC3773b {

    /* JADX INFO: renamed from: b */
    private final MeasurementManager f15022b;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f15023a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f15024b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC3783l f15025c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3784m abstractC3784m, AbstractC3783l abstractC3783l, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f15025c = abstractC3783l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(null, this.f15025c, interfaceC8486c);
            aVar.f15024b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f15023a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            throw null;
        }
    }

    public AbstractC3783l(MeasurementManager mMeasurementManager) {
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f15022b = mMeasurementManager;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ Object m16373h(AbstractC3783l abstractC3783l, AbstractC3772a abstractC3772a, InterfaceC8486c interfaceC8486c) {
        new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1).m7819E();
        abstractC3783l.m16380i();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ Object m16374j(AbstractC3783l abstractC3783l, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        abstractC3783l.m16380i().getMeasurementApiStatus(new ExecutorC3782k(), AbstractC0908m.m3461a(c2017p));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ Object m16375k(AbstractC3783l abstractC3783l, Uri uri, InputEvent inputEvent, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        abstractC3783l.m16380i().registerSource(uri, inputEvent, new ExecutorC3782k(), AbstractC0908m.m3461a(c2017p));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ Object m16376l(AbstractC3783l abstractC3783l, AbstractC3784m abstractC3784m, InterfaceC8486c interfaceC8486c) {
        Object objM7658e = AbstractC1958P.m7658e(new a(abstractC3784m, abstractC3783l, null), interfaceC8486c);
        return objM7658e == AbstractC8638b.m37196e() ? objM7658e : Unit.f30640a;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Object m16377m(AbstractC3783l abstractC3783l, Uri uri, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        abstractC3783l.m16380i().registerTrigger(uri, new ExecutorC3782k(), AbstractC0908m.m3461a(c2017p));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Object m16378n(AbstractC3783l abstractC3783l, AbstractC3785n abstractC3785n, InterfaceC8486c interfaceC8486c) {
        new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1).m7819E();
        abstractC3783l.m16380i();
        throw null;
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ Object m16379o(AbstractC3783l abstractC3783l, AbstractC3786o abstractC3786o, InterfaceC8486c interfaceC8486c) {
        new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1).m7819E();
        abstractC3783l.m16380i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: a */
    public Object mo16358a(AbstractC3772a abstractC3772a, InterfaceC8486c interfaceC8486c) {
        return m16373h(this, abstractC3772a, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: b */
    public Object mo16359b(InterfaceC8486c interfaceC8486c) {
        return m16374j(this, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: c */
    public Object mo16360c(Uri uri, InputEvent inputEvent, InterfaceC8486c interfaceC8486c) {
        return m16375k(this, uri, inputEvent, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: d */
    public Object mo16361d(AbstractC3784m abstractC3784m, InterfaceC8486c interfaceC8486c) {
        return m16376l(this, abstractC3784m, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: e */
    public Object mo16362e(Uri uri, InterfaceC8486c interfaceC8486c) {
        return m16377m(this, uri, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: f */
    public Object mo16363f(AbstractC3785n abstractC3785n, InterfaceC8486c interfaceC8486c) {
        return m16378n(this, abstractC3785n, interfaceC8486c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC3773b
    /* JADX INFO: renamed from: g */
    public Object mo16364g(AbstractC3786o abstractC3786o, InterfaceC8486c interfaceC8486c) {
        return m16379o(this, abstractC3786o, interfaceC8486c);
    }

    /* JADX INFO: renamed from: i */
    protected final MeasurementManager m16380i() {
        return this.f15022b;
    }
}
