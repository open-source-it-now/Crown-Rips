package p069F8;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8069i;
import p045D8.C0462a;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: F8.m0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0726m0 extends C0648E0 implements InterfaceC8069i {

    /* JADX INFO: renamed from: w */
    private final Lazy f2342w;

    /* JADX INFO: renamed from: F8.m0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.d implements InterfaceC8069i.a {

        /* JADX INFO: renamed from: p */
        private final C0726m0 f2343p;

        public a(C0726m0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2343p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public C0726m0 mo2639b() {
            return this.f2343p;
        }

        /* JADX INFO: renamed from: h0 */
        public void m2929h0(Object obj, Object obj2) throws C0462a {
            mo2639b().m2927s0(obj, obj2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C0462a {
            m2929h0(obj, obj2);
            return Unit.f30640a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0726m0(AbstractC0700d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f2342w = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0724l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final a m2924p0(C0726m0 c0726m0) {
        return new a(c0726m0);
    }

    @Override // kotlin.reflect.InterfaceC8069i, kotlin.reflect.InterfaceC8068h
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public a mo2913g() {
        return (a) this.f2342w.getValue();
    }

    /* JADX INFO: renamed from: s0 */
    public void m2927s0(Object obj, Object obj2) throws C0462a {
        mo2913g().call(obj, obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0726m0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f2342w = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0724l0(this));
    }
}
