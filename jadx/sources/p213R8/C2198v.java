package p213R8;

import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4025m;
import p449k9.C7918b;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2198v extends AbstractC2184h implements InterfaceC4025m {

    /* JADX INFO: renamed from: c */
    private final Enum f7394c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198v(C7922f c7922f, Enum value) {
        super(c7922f, null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f7394c = value;
    }

    @Override // p336b9.InterfaceC4025m
    /* JADX INFO: renamed from: b */
    public C7918b mo8341b() {
        Class<?> enclosingClass = this.f7394c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        Intrinsics.m34619d(enclosingClass);
        return AbstractC2182f.m8276e(enclosingClass);
    }

    @Override // p336b9.InterfaceC4025m
    /* JADX INFO: renamed from: d */
    public C7922f mo8342d() {
        return C7922f.m34180f(this.f7394c.name());
    }
}
