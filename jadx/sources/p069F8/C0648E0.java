package p069F8;

import java.lang.reflect.Member;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8073m;
import p141L8.InterfaceC1384Z;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: F8.E0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0648E0 extends AbstractC0660K0 implements InterfaceC8073m {

    /* JADX INFO: renamed from: u */
    private final Lazy f2184u;

    /* JADX INFO: renamed from: v */
    private final Lazy f2185v;

    /* JADX INFO: renamed from: F8.E0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0660K0.c implements InterfaceC8073m.a {

        /* JADX INFO: renamed from: p */
        private final C0648E0 f2186p;

        public a(C0648E0 property) {
            Intrinsics.checkNotNullParameter(property, "property");
            this.f2186p = property;
        }

        @Override // kotlin.reflect.InterfaceC8071k.a
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public C0648E0 mo2639b() {
            return this.f2186p;
        }

        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            return mo2638a0().get(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0648E0(AbstractC0700d0 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2184u = AbstractC8202g.m35229b(enumC8205j, new C0644C0(this));
        this.f2185v = AbstractC8202g.m35229b(enumC8205j, new C0646D0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final a m2641k0(C0648E0 c0648e0) {
        return new a(c0648e0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Member m2644n0(C0648E0 c0648e0) {
        return c0648e0.m2658d0();
    }

    @Override // kotlin.reflect.InterfaceC8073m
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    @Override // kotlin.reflect.InterfaceC8073m
    public Object getDelegate(Object obj) {
        return m2660f0((Member) this.f2185v.getValue(), obj, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // p069F8.AbstractC0660K0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a mo2636h0() {
        return (a) this.f2184u.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0648E0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        super(container, descriptor);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2184u = AbstractC8202g.m35229b(enumC8205j, new C0644C0(this));
        this.f2185v = AbstractC8202g.m35229b(enumC8205j, new C0646D0(this));
    }
}
