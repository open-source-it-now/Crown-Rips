package p129K8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1367H;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p177O8.C1842F;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: K8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1257k extends AbstractC0989i {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ InterfaceC8071k[] f4135k = {C8010F.m34605h(new C8042x(C1257k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: h */
    private final a f4136h;

    /* JADX INFO: renamed from: i */
    private Function0 f4137i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0200i f4138j;

    /* JADX INFO: renamed from: K8.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f4143e = AbstractC8800a.m37687a(m4720a());
    }

    /* JADX INFO: renamed from: K8.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC1367H f4144a;

        /* JADX INFO: renamed from: b */
        private final boolean f4145b;

        public b(InterfaceC1367H ownerModuleDescriptor, boolean z10) {
            Intrinsics.checkNotNullParameter(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f4144a = ownerModuleDescriptor;
            this.f4145b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC1367H m4721a() {
            return this.f4144a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m4722b() {
            return this.f4145b;
        }
    }

    /* JADX INFO: renamed from: K8.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4146a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4146a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1257k(InterfaceC0205n storageManager, a kind) {
        super(storageManager);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f4136h = kind;
        this.f4138j = storageManager.mo767d(new C1254h(this, storageManager));
        int i10 = c.f4146a[kind.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                m3778f(false);
            } else {
                if (i10 != 3) {
                    throw new C8206k();
                }
                m3778f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static final C1267u m4713J0(C1257k c1257k, InterfaceC0205n interfaceC0205n) {
        C1842F c1842fM3789s = c1257k.m3789s();
        Intrinsics.checkNotNullExpressionValue(c1842fM3789s, "getBuiltInsModule(...)");
        return new C1267u(c1842fM3789s, interfaceC0205n, new C1256j(c1257k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final b m4714K0(C1257k c1257k) {
        Function0 function0 = c1257k.f4137i;
        if (function0 == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        b bVar = (b) function0.invoke();
        c1257k.f4137i = null;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final b m4715O0(InterfaceC1367H interfaceC1367H, boolean z10) {
        return new b(interfaceC1367H, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p105I8.AbstractC0989i
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List mo3793w() {
        Iterable iterableMo3793w = super.mo3793w();
        Intrinsics.checkNotNullExpressionValue(iterableMo3793w, "getClassDescriptorFactories(...)");
        InterfaceC0205n interfaceC0205nM3772V = m3772V();
        Intrinsics.checkNotNullExpressionValue(interfaceC0205nM3772V, "getStorageManager(...)");
        C1842F c1842fM3789s = m3789s();
        Intrinsics.checkNotNullExpressionValue(c1842fM3789s, "getBuiltInsModule(...)");
        return CollectionsKt.m34244B0(iterableMo3793w, new C1253g(interfaceC0205nM3772V, c1842fM3789s, null, 4, null));
    }

    /* JADX INFO: renamed from: M0 */
    public final C1267u m4717M0() {
        return (C1267u) AbstractC0204m.m808a(this.f4138j, this, f4135k[0]);
    }

    @Override // p105I8.AbstractC0989i
    /* JADX INFO: renamed from: N */
    protected InterfaceC1746c mo3768N() {
        return m4717M0();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m4718N0(InterfaceC1367H moduleDescriptor, boolean z10) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        m4719P0(new C1255i(moduleDescriptor, z10));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m4719P0(Function0 computation) {
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f4137i = computation;
    }

    @Override // p105I8.AbstractC0989i
    /* JADX INFO: renamed from: g */
    protected InterfaceC1744a mo3779g() {
        return m4717M0();
    }
}
