package p525q9;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p449k9.C7918b;
import p462l8.C8206k;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: q9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8826s extends AbstractC8814g {

    /* JADX INFO: renamed from: b */
    public static final a f33005b = new a(null);

    /* JADX INFO: renamed from: q9.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC8814g m37733a(AbstractC0367S argumentType) {
            Intrinsics.checkNotNullParameter(argumentType, "argumentType");
            if (AbstractC0371W.m1420a(argumentType)) {
                return null;
            }
            int i10 = 0;
            AbstractC0367S type = argumentType;
            while (AbstractC0989i.m3729d0(type)) {
                type = ((InterfaceC0338B0) CollectionsKt.m34248F0(type.mo1240J0())).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                i10++;
            }
            InterfaceC1399h interfaceC1399hMo267q = type.mo1242L0().mo267q();
            if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
                C7918b c7918bM38596n = AbstractC9005e.m38596n(interfaceC1399hMo267q);
                return c7918bM38596n == null ? new C8826s(new b.a(argumentType)) : new C8826s(c7918bM38596n, i10);
            }
            if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
                return new C8826s(C7918b.f30495d.m34146c(C0995o.a.f3188b.m34169m()), 0);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: q9.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: q9.s$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final AbstractC0367S f33006a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC0367S type) {
                super(null);
                Intrinsics.checkNotNullParameter(type, "type");
                this.f33006a = type;
            }

            /* JADX INFO: renamed from: a */
            public final AbstractC0367S m37734a() {
                return this.f33006a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.m34617b(this.f33006a, ((a) obj).f33006a);
            }

            public int hashCode() {
                return this.f33006a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f33006a + ')';
            }
        }

        /* JADX INFO: renamed from: q9.s$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9638b extends b {

            /* JADX INFO: renamed from: a */
            private final C8813f f33007a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9638b(C8813f value) {
                super(null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f33007a = value;
            }

            /* JADX INFO: renamed from: a */
            public final int m37735a() {
                return this.f33007a.m37700c();
            }

            /* JADX INFO: renamed from: b */
            public final C7918b m37736b() {
                return this.f33007a.m37701d();
            }

            /* JADX INFO: renamed from: c */
            public final C8813f m37737c() {
                return this.f33007a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C9638b) && Intrinsics.m34617b(this.f33007a, ((C9638b) obj).f33007a);
            }

            public int hashCode() {
                return this.f33007a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f33007a + ')';
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8826s(b value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: a */
    public AbstractC0367S mo37692a(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        C0410r0 c0410r0M1560k = C0410r0.f1427b.m1560k();
        InterfaceC1393e interfaceC1393eM3759F = module.mo2265o().m3759F();
        Intrinsics.checkNotNullExpressionValue(interfaceC1393eM3759F, "getKClass(...)");
        return C0370V.m1409h(c0410r0M1560k, interfaceC1393eM3759F, CollectionsKt.m34519e(new C0342D0(m37732c(module))));
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC0367S m37732c(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        b bVar = (b) mo37702b();
        if (bVar instanceof b.a) {
            return ((b.a) mo37702b()).m37734a();
        }
        if (!(bVar instanceof b.C9638b)) {
            throw new C8206k();
        }
        C8813f c8813fM37737c = ((b.C9638b) mo37702b()).m37737c();
        C7918b c7918bM37698a = c8813fM37737c.m37698a();
        int iM37699b = c8813fM37737c.m37699b();
        InterfaceC1393e interfaceC1393eM5290b = AbstractC1433y.m5290b(module, c7918bM37698a);
        if (interfaceC1393eM5290b == null) {
            return C0564l.m2302d(EnumC0563k.f1924n, c7918bM37698a.toString(), String.valueOf(iM37699b));
        }
        AbstractC0382d0 abstractC0382d0Mo180s = interfaceC1393eM5290b.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        AbstractC0367S abstractC0367SM3401D = AbstractC0889d.m3401D(abstractC0382d0Mo180s);
        for (int i10 = 0; i10 < iM37699b; i10++) {
            abstractC0367SM3401D = module.mo2265o().m3785m(EnumC0362N0.INVARIANT, abstractC0367SM3401D);
            Intrinsics.checkNotNullExpressionValue(abstractC0367SM3401D, "getArrayType(...)");
        }
        return abstractC0367SM3401D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8826s(C8813f value) {
        this(new b.C9638b(value));
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8826s(C7918b classId, int i10) {
        this(new C8813f(classId, i10));
        Intrinsics.checkNotNullParameter(classId, "classId");
    }
}
