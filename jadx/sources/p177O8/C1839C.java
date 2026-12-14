package p177O8;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O8.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1839C implements InterfaceC1838B {

    /* JADX INFO: renamed from: a */
    private final List f6529a;

    /* JADX INFO: renamed from: b */
    private final Set f6530b;

    /* JADX INFO: renamed from: c */
    private final List f6531c;

    /* JADX INFO: renamed from: d */
    private final Set f6532d;

    public C1839C(List allDependencies, Set modulesWhoseInternalsAreVisible, List directExpectedByDependencies, Set allExpectedByDependencies) {
        Intrinsics.checkNotNullParameter(allDependencies, "allDependencies");
        Intrinsics.checkNotNullParameter(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.checkNotNullParameter(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.checkNotNullParameter(allExpectedByDependencies, "allExpectedByDependencies");
        this.f6529a = allDependencies;
        this.f6530b = modulesWhoseInternalsAreVisible;
        this.f6531c = directExpectedByDependencies;
        this.f6532d = allExpectedByDependencies;
    }

    @Override // p177O8.InterfaceC1838B
    /* JADX INFO: renamed from: a */
    public List mo7093a() {
        return this.f6529a;
    }

    @Override // p177O8.InterfaceC1838B
    /* JADX INFO: renamed from: b */
    public Set mo7094b() {
        return this.f6530b;
    }

    @Override // p177O8.InterfaceC1838B
    /* JADX INFO: renamed from: c */
    public List mo7095c() {
        return this.f6531c;
    }
}
