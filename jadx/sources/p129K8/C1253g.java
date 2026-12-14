package p129K8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p105I8.C0995o;
import p105I8.InterfaceC0983c;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p165N8.InterfaceC1745b;
import p177O8.C1871k;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;

/* JADX INFO: renamed from: K8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1253g implements InterfaceC1745b {

    /* JADX INFO: renamed from: g */
    private static final C7922f f4125g;

    /* JADX INFO: renamed from: h */
    private static final C7918b f4126h;

    /* JADX INFO: renamed from: a */
    private final InterfaceC1367H f4127a;

    /* JADX INFO: renamed from: b */
    private final Function1 f4128b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0200i f4129c;

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ InterfaceC8071k[] f4123e = {C8010F.m34605h(new C8042x(C1253g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d */
    public static final a f4122d = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C7919c f4124f = C0995o.f3102A;

    /* JADX INFO: renamed from: K8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7918b m4709a() {
            return C1253g.f4126h;
        }

        private a() {
        }
    }

    static {
        C7920d c7920d = C0995o.a.f3192d;
        f4125g = c7920d.m34166j();
        f4126h = C7918b.f30495d.m34146c(c7920d.m34169m());
    }

    public C1253g(InterfaceC0205n storageManager, InterfaceC1367H moduleDescriptor, Function1 computeContainingDeclaration) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(computeContainingDeclaration, "computeContainingDeclaration");
        this.f4127a = moduleDescriptor;
        this.f4128b = computeContainingDeclaration;
        this.f4129c = storageManager.mo767d(new C1251e(this, storageManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC0983c m4703d(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        List listMo5192I = module.mo2262Z(f4124f).mo5192I();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo5192I) {
            if (obj instanceof InterfaceC0983c) {
                arrayList.add(obj);
            }
        }
        return (InterfaceC0983c) CollectionsKt.m34288j0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C1871k m4707h(C1253g c1253g, InterfaceC0205n interfaceC0205n) {
        C1871k c1871k = new C1871k((InterfaceC1409m) c1253g.f4128b.invoke(c1253g.f4127a), f4125g, EnumC1364E.ABSTRACT, EnumC1395f.INTERFACE, CollectionsKt.m34519e(c1253g.f4127a.mo2265o().m3781i()), InterfaceC1400h0.f4611a, false, interfaceC0205n);
        c1871k.m7254I0(new C1247a(interfaceC0205n, c1871k), AbstractC7953V.m34364e(), null);
        return c1871k;
    }

    /* JADX INFO: renamed from: i */
    private final C1871k m4708i() {
        return (C1871k) AbstractC0204m.m808a(this.f4129c, this, f4123e[0]);
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: a */
    public boolean mo4174a(C7919c packageFqName, C7922f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.m34617b(name, f4125g) && Intrinsics.m34617b(packageFqName, f4124f);
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: b */
    public InterfaceC1393e mo4175b(C7918b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (Intrinsics.m34617b(classId, f4126h)) {
            return m4708i();
        }
        return null;
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: c */
    public Collection mo4176c(C7919c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return Intrinsics.m34617b(packageFqName, f4124f) ? AbstractC7953V.m34363d(m4708i()) : AbstractC7953V.m34364e();
    }

    public /* synthetic */ C1253g(InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0205n, interfaceC1367H, (i10 & 4) != 0 ? C1252f.f4121a : function1);
    }
}
