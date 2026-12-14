package p624y9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6507b;
import p386f9.C6510e;
import p386f9.C6513h;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6525t;
import p386f9.C6527v;
import p410h9.InterfaceC6769d;
import p474m9.AbstractC8296i;
import p474m9.InterfaceC8303p;
import p611x9.AbstractC9357a;

/* JADX INFO: renamed from: y9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9440a implements InterfaceC9447h {

    /* JADX INFO: renamed from: a */
    private final AbstractC9357a f35353a;

    /* JADX INFO: renamed from: y9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35354a;

        static {
            int[] iArr = new int[EnumC9443d.values().length];
            try {
                iArr[EnumC9443d.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9443d.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9443d.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35354a = iArr;
        }
    }

    public AbstractC9440a(AbstractC9357a protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f35353a = protocol;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: a */
    public List mo25687a(AbstractC9428N container, InterfaceC8303p proto, EnumC9443d kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        List listM = null;
        if (proto instanceof C6515j) {
            AbstractC8296i.f fVarM39893g = this.f35353a.m39893g();
            if (fVarM39893g != null) {
                listM = (List) ((C6515j) proto).m35711v(fVarM39893g);
            }
        } else {
            if (!(proto instanceof C6520o)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f35354a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            AbstractC8296i.f fVarM39898l = this.f35353a.m39898l();
            if (fVarM39898l != null) {
                listM = (List) ((C6520o) proto).m35711v(fVarM39898l);
            }
        }
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: c */
    public List mo25688c(AbstractC9428N container, C6520o proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        AbstractC8296i.f fVarM39897k = this.f35353a.m39897k();
        List listM = fVarM39897k != null ? (List) proto.m35711v(fVarM39897k) : null;
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: e */
    public List mo25689e(AbstractC9428N container, C6520o proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        AbstractC8296i.f fVarM39896j = this.f35353a.m39896j();
        List listM = fVarM39896j != null ? (List) proto.m35711v(fVarM39896j) : null;
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: f */
    public List mo25690f(AbstractC9428N container, C6513h proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        List listM = (List) proto.m35711v(this.f35353a.m39890d());
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: h */
    public List mo25692h(AbstractC9428N container, InterfaceC8303p proto, EnumC9443d kind) {
        List listM;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof C6510e) {
            listM = (List) ((C6510e) proto).m35711v(this.f35353a.m39889c());
        } else if (proto instanceof C6515j) {
            listM = (List) ((C6515j) proto).m35711v(this.f35353a.m39892f());
        } else {
            if (!(proto instanceof C6520o)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f35354a[kind.ordinal()];
            if (i10 == 1) {
                listM = (List) ((C6520o) proto).m35711v(this.f35353a.m39895i());
            } else if (i10 == 2) {
                listM = (List) ((C6520o) proto).m35711v(this.f35353a.m39899m());
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listM = (List) ((C6520o) proto).m35711v(this.f35353a.m39900n());
            }
        }
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: i */
    public List mo25693i(C6525t proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        List listM = (List) proto.m35711v(this.f35353a.m39902p());
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: j */
    public List mo25694j(C6523r proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        List listM = (List) proto.m35711v(this.f35353a.m39901o());
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: k */
    public List mo25695k(AbstractC9428N.a container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List listM = (List) container.m40113f().m35711v(this.f35353a.m39887a());
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: l */
    public List mo25696l(AbstractC9428N container, InterfaceC8303p callableProto, EnumC9443d kind, int i10, C6527v proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        List listM = (List) proto.m35711v(this.f35353a.m39894h());
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(mo25691g((C6507b) it.next(), container.m40109b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    protected final AbstractC9357a m40153m() {
        return this.f35353a;
    }
}
