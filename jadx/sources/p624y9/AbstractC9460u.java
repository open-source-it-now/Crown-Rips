package p624y9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0055M;
import p010A9.InterfaceC0080s;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1400h0;
import p386f9.C6518m;
import p386f9.C6519n;
import p386f9.C6521p;
import p386f9.C6522q;
import p410h9.AbstractC6766a;
import p410h9.C6770e;
import p449k9.C7918b;
import p449k9.C7919c;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: y9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9460u extends AbstractC9457r {

    /* JADX INFO: renamed from: n */
    private final AbstractC6766a f35419n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC0080s f35420o;

    /* JADX INFO: renamed from: p */
    private final C6770e f35421p;

    /* JADX INFO: renamed from: q */
    private final C9427M f35422q;

    /* JADX INFO: renamed from: r */
    private C6519n f35423r;

    /* JADX INFO: renamed from: s */
    private InterfaceC9262k f35424s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9460u(C7919c fqName, InterfaceC0205n storageManager, InterfaceC1367H module, C6519n proto, AbstractC6766a metadataVersion, InterfaceC0080s interfaceC0080s) {
        super(fqName, storageManager, module);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f35419n = metadataVersion;
        this.f35420o = interfaceC0080s;
        C6522q c6522qM28266P = proto.m28266P();
        Intrinsics.checkNotNullExpressionValue(c6522qM28266P, "getStrings(...)");
        C6521p c6521pM28265O = proto.m28265O();
        Intrinsics.checkNotNullExpressionValue(c6521pM28265O, "getQualifiedNames(...)");
        C6770e c6770e = new C6770e(c6522qM28266P, c6521pM28265O);
        this.f35421p = c6770e;
        this.f35422q = new C9427M(proto, c6770e, metadataVersion, new C9458s(this));
        this.f35423r = proto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final InterfaceC1400h0 m40231M0(AbstractC9460u abstractC9460u, C7918b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC0080s interfaceC0080s = abstractC9460u.f35420o;
        if (interfaceC0080s != null) {
            return interfaceC0080s;
        }
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final Collection m40232O0(AbstractC9460u abstractC9460u) {
        Collection collectionM40107b = abstractC9460u.mo40226E0().m40107b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM40107b) {
            C7918b c7918b = (C7918b) obj;
            if (!c7918b.m34143j() && !C9451l.f35375c.m40183a().contains(c7918b)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C7918b) it.next()).m34141h());
        }
        return arrayList2;
    }

    @Override // p624y9.AbstractC9457r
    /* JADX INFO: renamed from: J0 */
    public void mo40228J0(C9453n components) {
        Intrinsics.checkNotNullParameter(components, "components");
        C6519n c6519n = this.f35423r;
        if (c6519n == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f35423r = null;
        C6518m c6518mM28264N = c6519n.m28264N();
        Intrinsics.checkNotNullExpressionValue(c6518mM28264N, "getPackage(...)");
        this.f35424s = new C0055M(this, c6518mM28264N, this.f35421p, this.f35419n, this.f35420o, components, "scope of " + this, new C9459t(this));
    }

    @Override // p624y9.AbstractC9457r
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public C9427M mo40226E0() {
        return this.f35422q;
    }

    @Override // p141L8.InterfaceC1373N
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo4761p() {
        InterfaceC9262k interfaceC9262k = this.f35424s;
        if (interfaceC9262k != null) {
            return interfaceC9262k;
        }
        Intrinsics.m34635t("_memberScope");
        return null;
    }
}
