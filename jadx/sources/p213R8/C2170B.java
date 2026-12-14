package p213R8;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4033u;
import p449k9.C7919c;

/* JADX INFO: renamed from: R8.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2170B extends AbstractC2197u implements InterfaceC4033u {

    /* JADX INFO: renamed from: a */
    private final C7919c f7338a;

    public C2170B(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f7338a = fqName;
    }

    @Override // p336b9.InterfaceC4033u
    /* JADX INFO: renamed from: A */
    public Collection mo8234A() {
        return CollectionsKt.m34527m();
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public InterfaceC4013a mo8235c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // p336b9.InterfaceC4033u
    /* JADX INFO: renamed from: d */
    public C7919c mo8236d() {
        return this.f7338a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2170B) && Intrinsics.m34617b(mo8236d(), ((C2170B) obj).mo8236d());
    }

    public int hashCode() {
        return mo8236d().hashCode();
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    @Override // p336b9.InterfaceC4033u
    /* JADX INFO: renamed from: r */
    public Collection mo8238r(Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt.m34527m();
    }

    public String toString() {
        return C2170B.class.getName() + ": " + mo8236d();
    }

    @Override // p336b9.InterfaceC4016d
    public List getAnnotations() {
        return CollectionsKt.m34527m();
    }
}
