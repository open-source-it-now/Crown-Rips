package p034C9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: C9.n0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0402n0 {

    /* JADX INFO: renamed from: e */
    public static final a f1412e = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0402n0 f1413a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1408l0 f1414b;

    /* JADX INFO: renamed from: c */
    private final List f1415c;

    /* JADX INFO: renamed from: d */
    private final Map f1416d;

    /* JADX INFO: renamed from: C9.n0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0402n0 m1511a(C0402n0 c0402n0, InterfaceC1408l0 typeAliasDescriptor, List arguments) {
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List parameters = typeAliasDescriptor.mo240k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1410m0) it.next()).mo2263a());
            }
            return new C0402n0(c0402n0, typeAliasDescriptor, arguments, AbstractC7944L.m34342r(CollectionsKt.m34282d1(arrayList, arguments)), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C0402n0(C0402n0 c0402n0, InterfaceC1408l0 interfaceC1408l0, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0402n0, interfaceC1408l0, list, map);
    }

    /* JADX INFO: renamed from: a */
    public final List m1507a() {
        return this.f1415c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1408l0 m1508b() {
        return this.f1414b;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0338B0 m1509c(InterfaceC0418v0 constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        InterfaceC1399h interfaceC1399hMo267q = constructor.mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
            return (InterfaceC0338B0) this.f1416d.get(interfaceC1399hMo267q);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1510d(InterfaceC1408l0 descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (Intrinsics.m34617b(this.f1414b, descriptor)) {
            return true;
        }
        C0402n0 c0402n0 = this.f1413a;
        return c0402n0 != null ? c0402n0.m1510d(descriptor) : false;
    }

    private C0402n0(C0402n0 c0402n0, InterfaceC1408l0 interfaceC1408l0, List list, Map map) {
        this.f1413a = c0402n0;
        this.f1414b = interfaceC1408l0;
        this.f1415c = list;
        this.f1416d = map;
    }
}
