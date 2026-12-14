package p141L8;

import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0831j;
import p449k9.C7922f;

/* JADX INFO: renamed from: L8.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1360A extends AbstractC1420r0 {

    /* JADX INFO: renamed from: a */
    private final C7922f f4555a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0831j f4556b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1360A(C7922f underlyingPropertyName, InterfaceC0831j underlyingType) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyName, "underlyingPropertyName");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        this.f4555a = underlyingPropertyName;
        this.f4556b = underlyingType;
    }

    @Override // p141L8.AbstractC1420r0
    /* JADX INFO: renamed from: a */
    public boolean mo5160a(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.m34617b(this.f4555a, name);
    }

    /* JADX INFO: renamed from: c */
    public final C7922f m5161c() {
        return this.f4555a;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC0831j m5162d() {
        return this.f4556b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f4555a + ", underlyingType=" + this.f4556b + ')';
    }
}
