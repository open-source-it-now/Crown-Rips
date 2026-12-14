package p141L8;

import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7922f;

/* JADX INFO: renamed from: L8.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1368I extends AbstractC1420r0 {

    /* JADX INFO: renamed from: a */
    private final List f4566a;

    /* JADX INFO: renamed from: b */
    private final Map f4567b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1368I(List underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f4566a = underlyingPropertyNamesToTypes;
        this.f4567b = AbstractC7944L.m34342r(m5169c());
    }

    @Override // p141L8.AbstractC1420r0
    /* JADX INFO: renamed from: a */
    public boolean mo5160a(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f4567b.containsKey(name);
    }

    /* JADX INFO: renamed from: c */
    public List m5169c() {
        return this.f4566a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + m5169c() + ')';
    }
}
