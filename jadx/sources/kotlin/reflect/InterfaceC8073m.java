package kotlin.reflect;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlin.reflect.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8073m extends InterfaceC8071k, Function1 {

    /* JADX INFO: renamed from: kotlin.reflect.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a extends InterfaceC8071k.b, Function1 {
    }

    Object get(Object obj);

    Object getDelegate(Object obj);

    @Override // kotlin.reflect.InterfaceC8071k
    a getGetter();
}
