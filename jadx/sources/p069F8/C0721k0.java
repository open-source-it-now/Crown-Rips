package p069F8;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8068h;
import kotlin.reflect.InterfaceC8072l;
import p045D8.C0462a;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: F8.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0721k0 extends C0642B0 implements InterfaceC8072l, InterfaceC8068h {

    /* JADX INFO: renamed from: w */
    private final Lazy f2335w;

    /* JADX INFO: renamed from: F8.k0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.d implements InterfaceC8068h.a, Function1 {

        /* JADX INFO: renamed from: p */
        private final C0721k0 f2336p;

        public a(C0721k0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2336p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public C0721k0 mo2639b() {
            return this.f2336p;
        }

        /* JADX INFO: renamed from: h0 */
        public void m2917h0(Object obj) throws C0462a {
            mo2639b().m2915s0(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws C0462a {
            m2917h0(obj);
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0721k0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f2335w = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0718j0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final a m2911p0(C0721k0 c0721k0) {
        return new a(c0721k0);
    }

    @Override // kotlin.reflect.InterfaceC8068h
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public a mo2913g() {
        return (a) this.f2335w.getValue();
    }

    /* JADX INFO: renamed from: s0 */
    public void m2915s0(Object obj) throws C0462a {
        mo2913g().call(obj);
    }
}
