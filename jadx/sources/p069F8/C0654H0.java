package p069F8;

import java.lang.reflect.Member;
import kotlin.Lazy;
import kotlin.jvm.internal.AbstractC8022d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8074n;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: F8.H0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0654H0 extends AbstractC0660K0 implements InterfaceC8074n {

    /* JADX INFO: renamed from: u */
    private final Lazy f2192u;

    /* JADX INFO: renamed from: v */
    private final Lazy f2193v;

    /* JADX INFO: renamed from: F8.H0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.c implements InterfaceC8074n.a {

        /* JADX INFO: renamed from: p */
        private final C0654H0 f2194p;

        public a(C0654H0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2194p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public C0654H0 mo2639b() {
            return this.f2194p;
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object obj, Object obj2) {
            return mo2639b().mo2652s(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0654H0(AbstractC0700d0 container, String name, String signature) {
        super(container, name, signature, AbstractC8022d.NO_RECEIVER);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2192u = AbstractC8202g.m35229b(enumC8205j, new C0650F0(this));
        this.f2193v = AbstractC8202g.m35229b(enumC8205j, new C0652G0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final a m2647k0(C0654H0 c0654h0) {
        return new a(c0654h0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Member m2650n0(C0654H0 c0654h0) {
        return c0654h0.m2658d0();
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return mo2652s(obj, obj2);
    }

    @Override // p069F8.AbstractC0660K0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public a mo2636h0() {
        return (a) this.f2192u.getValue();
    }

    @Override // kotlin.reflect.InterfaceC8074n
    /* JADX INFO: renamed from: s */
    public Object mo2652s(Object obj, Object obj2) {
        return mo2636h0().call(obj, obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0654H0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2192u = AbstractC8202g.m35229b(enumC8205j, new C0650F0(this));
        this.f2193v = AbstractC8202g.m35229b(enumC8205j, new C0652G0(this));
    }
}
