package p370e7;

import kotlin.jvm.internal.Intrinsics;
import p523q7.C8770b;

/* JADX INFO: renamed from: e7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6175g extends AbstractC6169a {

    /* JADX INFO: renamed from: g */
    private InterfaceC6179k f23557g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6175g(String name, C8770b[] desiredArgsTypes) {
        super(name, desiredArgsTypes);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desiredArgsTypes, "desiredArgsTypes");
        this.f23557g = EnumC6181m.DEFAULT;
    }

    /* JADX INFO: renamed from: m */
    protected final InterfaceC6179k m26484m() {
        return this.f23557g;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC6175g m26485n(EnumC6181m queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.f23557g = queue;
        return this;
    }
}
