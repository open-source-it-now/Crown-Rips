package p624y9;

import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1379U;
import p154M9.AbstractC1559a;
import p449k9.C7919c;

/* JADX INFO: renamed from: y9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9442c implements InterfaceC1379U {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0205n f35356a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC9415A f35357b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1367H f35358c;

    /* JADX INFO: renamed from: d */
    protected C9453n f35359d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0199h f35360e;

    public AbstractC9442c(InterfaceC0205n storageManager, InterfaceC9415A finder, InterfaceC1367H moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.f35356a = storageManager;
        this.f35357b = finder;
        this.f35358c = moduleDescriptor;
        this.f35360e = storageManager.mo772i(new C9441b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC1373N m40155f(AbstractC9442c abstractC9442c, C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        AbstractC9457r abstractC9457rMo4768e = abstractC9442c.mo4768e(fqName);
        if (abstractC9457rMo4768e == null) {
            return null;
        }
        abstractC9457rMo4768e.mo40228J0(abstractC9442c.m40156g());
        return abstractC9457rMo4768e;
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: a */
    public boolean mo5187a(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (this.f35360e.mo798o(fqName) ? (InterfaceC1373N) this.f35360e.invoke(fqName) : mo4768e(fqName)) == null;
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: b */
    public List mo5181b(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return CollectionsKt.m34531q(this.f35360e.invoke(fqName));
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: c */
    public void mo5188c(C7919c fqName, Collection packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        AbstractC1559a.m5851a(packageFragments, this.f35360e.invoke(fqName));
    }

    /* JADX INFO: renamed from: e */
    protected abstract AbstractC9457r mo4768e(C7919c c7919c);

    /* JADX INFO: renamed from: g */
    protected final C9453n m40156g() {
        C9453n c9453n = this.f35359d;
        if (c9453n != null) {
            return c9453n;
        }
        Intrinsics.m34635t("components");
        return null;
    }

    /* JADX INFO: renamed from: h */
    protected final InterfaceC9415A m40157h() {
        return this.f35357b;
    }

    /* JADX INFO: renamed from: i */
    protected final InterfaceC1367H m40158i() {
        return this.f35358c;
    }

    /* JADX INFO: renamed from: j */
    protected final InterfaceC0205n m40159j() {
        return this.f35356a;
    }

    /* JADX INFO: renamed from: k */
    protected final void m40160k(C9453n c9453n) {
        Intrinsics.checkNotNullParameter(c9453n, "<set-?>");
        this.f35359d = c9453n;
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: r */
    public Collection mo5182r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return AbstractC7953V.m34364e();
    }
}
