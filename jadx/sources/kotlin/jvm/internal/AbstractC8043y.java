package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8074n;

/* JADX INFO: renamed from: kotlin.jvm.internal.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8043y extends AbstractC8005A implements InterfaceC8074n {
    public AbstractC8043y() {
    }

    @Override // kotlin.jvm.internal.AbstractC8022d
    protected InterfaceC8063c computeReflected() {
        return C8010F.m34606i(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return mo2652s(obj, obj2);
    }

    public AbstractC8043y(Class cls, String str, String str2, int i10) {
        super(AbstractC8022d.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public InterfaceC8074n.a getGetter() {
        return ((InterfaceC8074n) getReflected()).getGetter();
    }
}
