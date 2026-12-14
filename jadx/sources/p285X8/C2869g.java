package p285X8;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p022B9.InterfaceC0199h;
import p105I8.C0995o;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p261V8.C2726d;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4016d;
import p449k9.C7919c;

/* JADX INFO: renamed from: X8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2869g implements InterfaceC1548h {

    /* JADX INFO: renamed from: a */
    private final C2873k f10288a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4016d f10289b;

    /* JADX INFO: renamed from: c */
    private final boolean f10290c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0199h f10291d;

    public C2869g(C2873k c10, InterfaceC4016d annotationOwner, boolean z10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.f10288a = c10;
        this.f10289b = annotationOwner;
        this.f10290c = z10;
        this.f10291d = c10.m11226a().m11211u().mo772i(new C2868f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC1543c m11220d(C2869g c2869g, InterfaceC4013a annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        return C2726d.f9739a.m10622e(annotation, c2869g.f10288a, c2869g.f10290c);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c c7919c) {
        return InterfaceC1548h.b.m5839b(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: c */
    public InterfaceC1543c mo189c(C7919c fqName) {
        InterfaceC1543c interfaceC1543c;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        InterfaceC4013a interfaceC4013aMo8235c = this.f10289b.mo8235c(fqName);
        return (interfaceC4013aMo8235c == null || (interfaceC1543c = (InterfaceC1543c) this.f10291d.invoke(interfaceC4013aMo8235c)) == null) ? C2726d.f9739a.m10618a(fqName, this.f10289b, this.f10288a) : interfaceC1543c;
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        return this.f10289b.getAnnotations().isEmpty() && !this.f10289b.mo8237n();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return AbstractC8092j.m34811z(AbstractC8092j.m34798L(AbstractC8092j.m34795I(CollectionsKt.m34269X(this.f10289b.getAnnotations()), this.f10291d), C2726d.f9739a.m10618a(C0995o.a.f3234y, this.f10289b, this.f10288a))).iterator();
    }

    public /* synthetic */ C2869g(C2873k c2873k, InterfaceC4016d interfaceC4016d, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2873k, interfaceC4016d, (i10 & 4) != 0 ? false : z10);
    }
}
