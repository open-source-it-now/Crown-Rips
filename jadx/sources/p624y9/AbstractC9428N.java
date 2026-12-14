package p624y9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1400h0;
import p386f9.C6508c;
import p410h9.AbstractC6767b;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: y9.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9428N {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6769d f35314a;

    /* JADX INFO: renamed from: b */
    private final C6773h f35315b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1400h0 f35316c;

    /* JADX INFO: renamed from: y9.N$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC9428N {

        /* JADX INFO: renamed from: d */
        private final C6508c f35317d;

        /* JADX INFO: renamed from: e */
        private final a f35318e;

        /* JADX INFO: renamed from: f */
        private final C7918b f35319f;

        /* JADX INFO: renamed from: g */
        private final C6508c.c f35320g;

        /* JADX INFO: renamed from: h */
        private final boolean f35321h;

        /* JADX INFO: renamed from: i */
        private final boolean f35322i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6508c classProto, InterfaceC6769d nameResolver, C6773h typeTable, InterfaceC1400h0 interfaceC1400h0, a aVar) {
            super(nameResolver, typeTable, interfaceC1400h0, null);
            Intrinsics.checkNotNullParameter(classProto, "classProto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f35317d = classProto;
            this.f35318e = aVar;
            this.f35319f = AbstractC9426L.m40105a(nameResolver, classProto.m27837J0());
            C6508c.c cVar = (C6508c.c) AbstractC6767b.f26819f.mo29626d(classProto.m27836I0());
            this.f35320g = cVar == null ? C6508c.c.CLASS : cVar;
            Boolean boolMo29626d = AbstractC6767b.f26820g.mo29626d(classProto.m27836I0());
            Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
            this.f35321h = boolMo29626d.booleanValue();
            Boolean boolMo29626d2 = AbstractC6767b.f26821h.mo29626d(classProto.m27836I0());
            Intrinsics.checkNotNullExpressionValue(boolMo29626d2, "get(...)");
            this.f35322i = boolMo29626d2.booleanValue();
        }

        @Override // p624y9.AbstractC9428N
        /* JADX INFO: renamed from: a */
        public C7919c mo40108a() {
            return this.f35319f.m34135a();
        }

        /* JADX INFO: renamed from: e */
        public final C7918b m40112e() {
            return this.f35319f;
        }

        /* JADX INFO: renamed from: f */
        public final C6508c m40113f() {
            return this.f35317d;
        }

        /* JADX INFO: renamed from: g */
        public final C6508c.c m40114g() {
            return this.f35320g;
        }

        /* JADX INFO: renamed from: h */
        public final a m40115h() {
            return this.f35318e;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m40116i() {
            return this.f35321h;
        }
    }

    /* JADX INFO: renamed from: y9.N$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC9428N {

        /* JADX INFO: renamed from: d */
        private final C7919c f35323d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7919c fqName, InterfaceC6769d nameResolver, C6773h typeTable, InterfaceC1400h0 interfaceC1400h0) {
            super(nameResolver, typeTable, interfaceC1400h0, null);
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f35323d = fqName;
        }

        @Override // p624y9.AbstractC9428N
        /* JADX INFO: renamed from: a */
        public C7919c mo40108a() {
            return this.f35323d;
        }
    }

    public /* synthetic */ AbstractC9428N(InterfaceC6769d interfaceC6769d, C6773h c6773h, InterfaceC1400h0 interfaceC1400h0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6769d, c6773h, interfaceC1400h0);
    }

    /* JADX INFO: renamed from: a */
    public abstract C7919c mo40108a();

    /* JADX INFO: renamed from: b */
    public final InterfaceC6769d m40109b() {
        return this.f35314a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1400h0 m40110c() {
        return this.f35316c;
    }

    /* JADX INFO: renamed from: d */
    public final C6773h m40111d() {
        return this.f35315b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + mo40108a();
    }

    private AbstractC9428N(InterfaceC6769d interfaceC6769d, C6773h c6773h, InterfaceC1400h0 interfaceC1400h0) {
        this.f35314a = interfaceC6769d;
        this.f35315b = c6773h;
        this.f35316c = interfaceC1400h0;
    }
}
