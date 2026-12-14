package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8033o implements InterfaceC8027i, Serializable {
    private final int arity;

    public AbstractC8033o(int i10) {
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC8027i
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strM34608k = C8010F.m34608k(this);
        Intrinsics.checkNotNullExpressionValue(strM34608k, "renderLambdaToString(...)");
        return strM34608k;
    }
}
