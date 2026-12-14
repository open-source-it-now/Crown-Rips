package p297Y8;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1390c0;
import p285X8.C2873k;
import p336b9.InterfaceC4030r;
import p449k9.C7922f;

/* JADX INFO: renamed from: Y8.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3031b0 extends AbstractC3022U {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3031b0(C2873k c10) {
        super(c10, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: C */
    protected void mo11678C(C7922f name, Collection result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: O */
    protected InterfaceC1390c0 mo11682O() {
        return null;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: Y */
    protected AbstractC3022U.a mo11685Y(InterfaceC4030r method, List methodTypeParameters, AbstractC0367S returnType, List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        return new AbstractC3022U.a(returnType, null, valueParameters, methodTypeParameters, false, CollectionsKt.m34527m());
    }
}
