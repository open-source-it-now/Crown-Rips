package p213R8;

import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4027o;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2200x extends AbstractC2184h implements InterfaceC4027o {

    /* JADX INFO: renamed from: c */
    private final Object f7396c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2200x(C7922f c7922f, Object value) {
        super(c7922f, null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f7396c = value;
    }

    @Override // p336b9.InterfaceC4027o
    public Object getValue() {
        return this.f7396c;
    }
}
