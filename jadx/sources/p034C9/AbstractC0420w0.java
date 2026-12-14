package p034C9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: C9.w0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0420w0 extends AbstractC0344E0 {

    /* JADX INFO: renamed from: c */
    public static final a f1456c = new a(null);

    /* JADX INFO: renamed from: C9.w0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: C9.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9517a extends AbstractC0420w0 {

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Map f1457d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ boolean f1458e;

            C9517a(Map map, boolean z10) {
                this.f1457d = map;
                this.f1458e = z10;
            }

            @Override // p034C9.AbstractC0344E0
            /* JADX INFO: renamed from: a */
            public boolean mo1273a() {
                return this.f1458e;
            }

            @Override // p034C9.AbstractC0344E0
            /* JADX INFO: renamed from: f */
            public boolean mo1277f() {
                return this.f1457d.isEmpty();
            }

            @Override // p034C9.AbstractC0420w0
            /* JADX INFO: renamed from: k */
            public InterfaceC0338B0 mo1492k(InterfaceC0418v0 key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (InterfaceC0338B0) this.f1457d.get(key);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ AbstractC0420w0 m1598e(a aVar, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.m1602d(map, z10);
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0344E0 m1599a(AbstractC0367S kotlinType) {
            Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
            return m1600b(kotlinType.mo1242L0(), kotlinType.mo1240J0());
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC0344E0 m1600b(InterfaceC0418v0 typeConstructor, List arguments) {
            Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            List parameters = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) CollectionsKt.m34301w0(parameters);
            if (interfaceC1410m0 == null || !interfaceC1410m0.mo5204k0()) {
                return new C0359M(parameters, arguments);
            }
            List parameters2 = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters2, 10));
            Iterator it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1410m0) it.next()).mo240k());
            }
            return m1598e(this, AbstractC7944L.m34342r(CollectionsKt.m34282d1(arrayList, arguments)), false, 2, null);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC0420w0 m1601c(Map map) {
            Intrinsics.checkNotNullParameter(map, "map");
            return m1598e(this, map, false, 2, null);
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC0420w0 m1602d(Map map, boolean z10) {
            Intrinsics.checkNotNullParameter(map, "map");
            return new C9517a(map, z10);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC0344E0 m1596i(InterfaceC0418v0 interfaceC0418v0, List list) {
        return f1456c.m1600b(interfaceC0418v0, list);
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC0420w0 m1597j(Map map) {
        return f1456c.m1601c(map);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: e */
    public InterfaceC0338B0 mo1276e(AbstractC0367S key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return mo1492k(key.mo1242L0());
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC0338B0 mo1492k(InterfaceC0418v0 interfaceC0418v0);
}
