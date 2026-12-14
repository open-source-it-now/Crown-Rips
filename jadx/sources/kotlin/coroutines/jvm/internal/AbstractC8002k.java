package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.InterfaceC8027i;
import kotlin.jvm.internal.Intrinsics;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8002k extends AbstractC8001j implements InterfaceC8027i {

    /* JADX INFO: renamed from: a */
    private final int f30717a;

    public AbstractC8002k(int i10, InterfaceC8486c interfaceC8486c) {
        super(interfaceC8486c);
        this.f30717a = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC8027i
    public int getArity() {
        return this.f30717a;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM34607j = C8010F.m34607j(this);
        Intrinsics.checkNotNullExpressionValue(strM34607j, "renderLambdaToString(...)");
        return strM34607j;
    }
}
