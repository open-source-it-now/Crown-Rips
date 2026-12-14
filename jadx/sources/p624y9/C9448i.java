package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1400h0;
import p386f9.C6508c;
import p410h9.AbstractC6766a;
import p410h9.InterfaceC6769d;

/* JADX INFO: renamed from: y9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9448i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6769d f35370a;

    /* JADX INFO: renamed from: b */
    private final C6508c f35371b;

    /* JADX INFO: renamed from: c */
    private final AbstractC6766a f35372c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1400h0 f35373d;

    public C9448i(InterfaceC6769d nameResolver, C6508c classProto, AbstractC6766a metadataVersion, InterfaceC1400h0 sourceElement) {
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f35370a = nameResolver;
        this.f35371b = classProto;
        this.f35372c = metadataVersion;
        this.f35373d = sourceElement;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6769d m40171a() {
        return this.f35370a;
    }

    /* JADX INFO: renamed from: b */
    public final C6508c m40172b() {
        return this.f35371b;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC6766a m40173c() {
        return this.f35372c;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1400h0 m40174d() {
        return this.f35373d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9448i)) {
            return false;
        }
        C9448i c9448i = (C9448i) obj;
        return Intrinsics.m34617b(this.f35370a, c9448i.f35370a) && Intrinsics.m34617b(this.f35371b, c9448i.f35371b) && Intrinsics.m34617b(this.f35372c, c9448i.f35372c) && Intrinsics.m34617b(this.f35373d, c9448i.f35373d);
    }

    public int hashCode() {
        return (((((this.f35370a.hashCode() * 31) + this.f35371b.hashCode()) * 31) + this.f35372c.hashCode()) * 31) + this.f35373d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f35370a + ", classProto=" + this.f35371b + ", metadataVersion=" + this.f35372c + ", sourceElement=" + this.f35373d + ')';
    }
}
