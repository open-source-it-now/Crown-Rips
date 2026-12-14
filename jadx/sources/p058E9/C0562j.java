package p058E9;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p105I8.AbstractC0989i;
import p105I8.C0987g;
import p141L8.InterfaceC1399h;

/* JADX INFO: renamed from: E9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0562j implements InterfaceC0418v0 {

    /* JADX INFO: renamed from: a */
    private final EnumC0563k f1862a;

    /* JADX INFO: renamed from: b */
    private final String[] f1863b;

    /* JADX INFO: renamed from: c */
    private final String f1864c;

    public C0562j(EnumC0563k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f1862a = kind;
        this.f1863b = formatParams;
        String strM2233b = EnumC0554b.ERROR_TYPE.m2233b();
        String strM2298b = kind.m2298b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM2298b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(strM2233b, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.f1864c = str2;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: a */
    public InterfaceC0418v0 mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC0563k m2295c() {
        return this.f1862a;
    }

    /* JADX INFO: renamed from: d */
    public final String m2296d(int i10) {
        return this.f1863b[i10];
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        return C0987g.f3053h.m3691a();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: p */
    public Collection mo1399p() {
        return CollectionsKt.m34527m();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: q */
    public InterfaceC1399h mo267q() {
        return C0564l.f1952a.m2310h();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: r */
    public boolean mo268r() {
        return false;
    }

    public String toString() {
        return this.f1864c;
    }
}
