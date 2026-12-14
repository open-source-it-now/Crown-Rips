package p105I8;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p034C9.AbstractC0367S;
import p034C9.C0370V;
import p034C9.C0396k0;
import p034C9.C0410r0;
import p130K9.AbstractC1272a;
import p141L8.AbstractC1433y;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p237T8.EnumC2380d;
import p449k9.C7918b;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: I8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0994n {

    /* JADX INFO: renamed from: a */
    private final C1372M f3091a;

    /* JADX INFO: renamed from: b */
    private final Lazy f3092b;

    /* JADX INFO: renamed from: c */
    private final a f3093c;

    /* JADX INFO: renamed from: d */
    private final a f3094d;

    /* JADX INFO: renamed from: e */
    private final a f3095e;

    /* JADX INFO: renamed from: f */
    private final a f3096f;

    /* JADX INFO: renamed from: g */
    private final a f3097g;

    /* JADX INFO: renamed from: h */
    private final a f3098h;

    /* JADX INFO: renamed from: i */
    private final a f3099i;

    /* JADX INFO: renamed from: j */
    private final a f3100j;

    /* JADX INFO: renamed from: l */
    static final /* synthetic */ InterfaceC8071k[] f3090l = {C8010F.m34605h(new C8042x(C0994n.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(C0994n.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0))};

    /* JADX INFO: renamed from: k */
    public static final b f3089k = new b(null);

    /* JADX INFO: renamed from: I8.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final int f3101a;

        public a(int i10) {
            this.f3101a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC1393e m3817a(C0994n types, InterfaceC8071k property) {
            Intrinsics.checkNotNullParameter(types, "types");
            Intrinsics.checkNotNullParameter(property, "property");
            return types.m3813c(AbstractC1272a.m4781a(property.getName()), this.f3101a);
        }
    }

    /* JADX INFO: renamed from: I8.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0367S m3818a(InterfaceC1367H module) {
            Intrinsics.checkNotNullParameter(module, "module");
            InterfaceC1393e interfaceC1393eM5290b = AbstractC1433y.m5290b(module, C0995o.a.f3231w0);
            if (interfaceC1393eM5290b == null) {
                return null;
            }
            C0410r0 c0410r0M1560k = C0410r0.f1427b.m1560k();
            List parameters = interfaceC1393eM5290b.mo240k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            Object objF0 = CollectionsKt.m34248F0(parameters);
            Intrinsics.checkNotNullExpressionValue(objF0, "single(...)");
            return C0370V.m1409h(c0410r0M1560k, interfaceC1393eM5290b, CollectionsKt.m34519e(new C0396k0((InterfaceC1410m0) objF0)));
        }

        private b() {
        }
    }

    public C0994n(InterfaceC1367H module, C1372M notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f3091a = notFoundClasses;
        this.f3092b = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0993m(module));
        this.f3093c = new a(1);
        this.f3094d = new a(1);
        this.f3095e = new a(1);
        this.f3096f = new a(2);
        this.f3097g = new a(3);
        this.f3098h = new a(1);
        this.f3099i = new a(2);
        this.f3100j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final InterfaceC1393e m3813c(String str, int i10) {
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        InterfaceC1399h interfaceC1399hMo153e = m3814e().mo153e(c7922fM34180f, EnumC2380d.FROM_REFLECTION);
        InterfaceC1393e interfaceC1393e = interfaceC1399hMo153e instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e : null;
        return interfaceC1393e == null ? this.f3091a.m5174d(new C7918b(C0995o.f3135x, c7922fM34180f), CollectionsKt.m34519e(Integer.valueOf(i10))) : interfaceC1393e;
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC9262k m3814e() {
        return (InterfaceC9262k) this.f3092b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC9262k m3815f(InterfaceC1367H interfaceC1367H) {
        return interfaceC1367H.mo2262Z(C0995o.f3135x).mo5194p();
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1393e m3816d() {
        return this.f3093c.m3817a(this, f3090l[0]);
    }
}
