package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8072l;

/* JADX INFO: renamed from: kotlin.jvm.internal.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8039u extends AbstractC8005A implements InterfaceC8072l {
    public AbstractC8039u() {
    }

    @Override // kotlin.jvm.internal.AbstractC8022d
    protected InterfaceC8063c computeReflected() {
        return C8010F.m34604g(this);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public AbstractC8039u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public InterfaceC8072l.a getGetter() {
        return ((InterfaceC8072l) getReflected()).getGetter();
    }
}
