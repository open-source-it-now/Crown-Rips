package p010A9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1399h;
import p165N8.InterfaceC1745b;
import p225S8.AbstractC2320a;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p386f9.C6518m;
import p386f9.C6526u;
import p386f9.C6529x;
import p410h9.AbstractC6766a;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p586v9.C9255d;
import p624y9.C9453n;
import p624y9.C9455p;

/* JADX INFO: renamed from: A9.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0055M extends AbstractC0084w {

    /* JADX INFO: renamed from: g */
    private final InterfaceC1373N f274g;

    /* JADX INFO: renamed from: h */
    private final String f275h;

    /* JADX INFO: renamed from: i */
    private final C7919c f276i;

    public C0055M(InterfaceC1373N packageDescriptor, C6518m proto, InterfaceC6769d nameResolver, AbstractC6766a metadataVersion, InterfaceC0080s interfaceC0080s, C9453n components, String debugName, Function0 classNames) {
        Intrinsics.checkNotNullParameter(packageDescriptor, "packageDescriptor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        C6526u c6526uM28228W = proto.m28228W();
        Intrinsics.checkNotNullExpressionValue(c6526uM28228W, "getTypeTable(...)");
        C6773h c6773h = new C6773h(c6526uM28228W);
        C6774i.a aVar = C6774i.f26852b;
        C6529x c6529xM28229X = proto.m28229X();
        Intrinsics.checkNotNullExpressionValue(c6529xM28229X, "getVersionRequirementTable(...)");
        C9455p c9455pM40186a = components.m40186a(packageDescriptor, nameResolver, c6773h, aVar.m29670a(c6529xM28229X), metadataVersion, interfaceC0080s);
        List listM28221P = proto.m28221P();
        Intrinsics.checkNotNullExpressionValue(listM28221P, "getFunctionList(...)");
        List listM28224S = proto.m28224S();
        Intrinsics.checkNotNullExpressionValue(listM28224S, "getPropertyList(...)");
        List listM28227V = proto.m28227V();
        Intrinsics.checkNotNullExpressionValue(listM28227V, "getTypeAliasList(...)");
        super(c9455pM40186a, listM28221P, listM28224S, listM28227V, classNames);
        this.f274g = packageDescriptor;
        this.f275h = debugName;
        this.f276i = packageDescriptor.mo5180d();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Collection collectionM295m = m295m(kindFilter, nameFilter, EnumC2380d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterableM40197l = m296s().m40217c().m40197l();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableM40197l.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList, ((InterfaceC1745b) it.next()).mo4176c(this.f276i));
        }
        return CollectionsKt.m34245C0(collectionM295m, arrayList);
    }

    /* JADX INFO: renamed from: C */
    public void m152C(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        AbstractC2320a.m9101b(m296s().m40217c().m40201p(), location, this.f274g, name);
    }

    @Override // p010A9.AbstractC0084w, p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m152C(name, location);
        return super.mo153e(name, location);
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: j */
    protected void mo155j(Collection result, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: p */
    protected C7918b mo156p(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C7918b(this.f276i, name);
    }

    public String toString() {
        return this.f275h;
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: v */
    protected Set mo157v() {
        return AbstractC7953V.m34364e();
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: w */
    protected Set mo158w() {
        return AbstractC7953V.m34364e();
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: x */
    protected Set mo159x() {
        return AbstractC7953V.m34364e();
    }

    @Override // p010A9.AbstractC0084w
    /* JADX INFO: renamed from: z */
    protected boolean mo160z(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (super.mo160z(name)) {
            return true;
        }
        Iterable iterableM40197l = m296s().m40217c().m40197l();
        if ((iterableM40197l instanceof Collection) && ((Collection) iterableM40197l).isEmpty()) {
            return false;
        }
        Iterator it = iterableM40197l.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1745b) it.next()).mo4174a(this.f276i, name)) {
                return true;
            }
        }
        return false;
    }
}
