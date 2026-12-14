package p240U;

import kotlin.jvm.internal.Intrinsics;
import p226S9.AbstractC2343w;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2334n;
import p462l8.C8206k;

/* JADX INFO: renamed from: U.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2431l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2334n f8483a;

    public C2431l() {
        C2416H c2416h = C2416H.f8303b;
        Intrinsics.m34620e(c2416h, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f8483a = AbstractC2343w.m9192a(c2416h);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2412D m9444a() {
        return (AbstractC2412D) this.f8483a.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2322b m9445b() {
        return this.f8483a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: c */
    public final AbstractC2412D m9446c(AbstractC2412D newState) {
        Object value;
        AbstractC2412D abstractC2412D;
        Intrinsics.checkNotNullParameter(newState, "newState");
        InterfaceC2334n interfaceC2334n = this.f8483a;
        do {
            value = interfaceC2334n.getValue();
            abstractC2412D = (AbstractC2412D) value;
            if (abstractC2412D instanceof C2443x ? true : Intrinsics.m34617b(abstractC2412D, C2416H.f8303b)) {
                abstractC2412D = newState;
            } else if (abstractC2412D instanceof C2425f) {
                if (newState.m9366a() > abstractC2412D.m9366a()) {
                    abstractC2412D = newState;
                }
            } else if (!(abstractC2412D instanceof C2437r)) {
                throw new C8206k();
            }
        } while (!interfaceC2334n.mo9136c(value, abstractC2412D));
        return abstractC2412D;
    }
}
