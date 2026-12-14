package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8073m;

/* JADX INFO: renamed from: kotlin.jvm.internal.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8041w extends AbstractC8005A implements InterfaceC8073m {
    public AbstractC8041w() {
    }

    @Override // kotlin.jvm.internal.AbstractC8022d
    protected InterfaceC8063c computeReflected() {
        return C8010F.m34605h(this);
    }

    @Override // kotlin.reflect.InterfaceC8073m
    public Object getDelegate(Object obj) {
        return ((InterfaceC8073m) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public AbstractC8041w(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.reflect.InterfaceC8071k
    /* JADX INFO: renamed from: getGetter */
    public InterfaceC8073m.a mo2636h0() {
        return ((InterfaceC8073m) getReflected()).mo2636h0();
    }
}
