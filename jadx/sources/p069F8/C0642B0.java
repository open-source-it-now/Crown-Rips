package p069F8;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8072l;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: F8.B0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0642B0 extends AbstractC0660K0 implements InterfaceC8072l {

    /* JADX INFO: renamed from: u */
    private final Lazy f2176u;

    /* JADX INFO: renamed from: v */
    private final Lazy f2177v;

    /* JADX INFO: renamed from: F8.B0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.c implements InterfaceC8072l.a {

        /* JADX INFO: renamed from: p */
        private final C0642B0 f2178p;

        public a(C0642B0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2178p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public C0642B0 mo2639b() {
            return this.f2178p;
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return mo2639b().get();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0642B0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2176u = AbstractC8202g.m35229b(enumC8205j, new C0752z0(this));
        this.f2177v = AbstractC8202g.m35229b(enumC8205j, new C0640A0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final a m2632k0(C0642B0 c0642b0) {
        return new a(c0642b0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Object m2635n0(C0642B0 c0642b0) {
        return c0642b0.m2660f0(c0642b0.m2658d0(), null, null);
    }

    @Override // kotlin.reflect.InterfaceC8072l
    public Object get() {
        return mo2636h0().call(new Object[0]);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    @Override // p069F8.AbstractC0660K0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public a mo2636h0() {
        return (a) this.f2176u.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0642B0(AbstractC0700d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2176u = AbstractC8202g.m35229b(enumC8205j, new C0752z0(this));
        this.f2177v = AbstractC8202g.m35229b(enumC8205j, new C0640A0(this));
    }
}
