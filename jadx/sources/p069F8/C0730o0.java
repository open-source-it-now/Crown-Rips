package p069F8;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8068h;
import kotlin.reflect.InterfaceC8074n;
import p045D8.C0462a;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: F8.o0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0730o0 extends C0654H0 implements InterfaceC8074n, InterfaceC8068h {

    /* JADX INFO: renamed from: w */
    private final Lazy f2354w;

    /* JADX INFO: renamed from: F8.o0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.d implements InterfaceC8068h.a, InterfaceC9350n {

        /* JADX INFO: renamed from: p */
        private final C0730o0 f2355p;

        public a(C0730o0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2355p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public C0730o0 mo2639b() {
            return this.f2355p;
        }

        /* JADX INFO: renamed from: h0 */
        public void m2946h0(Object obj, Object obj2, Object obj3) throws C0462a {
            mo2639b().m2944s0(obj, obj2, obj3);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) throws C0462a {
            m2946h0(obj, obj2, obj3);
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0730o0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f2354w = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0728n0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final a m2941p0(C0730o0 c0730o0) {
        return new a(c0730o0);
    }

    @Override // kotlin.reflect.InterfaceC8068h
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public a mo2913g() {
        return (a) this.f2354w.getValue();
    }

    /* JADX INFO: renamed from: s0 */
    public void m2944s0(Object obj, Object obj2, Object obj3) throws C0462a {
        mo2913g().call(obj, obj2, obj3);
    }
}
