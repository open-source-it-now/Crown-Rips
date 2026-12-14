package p440k0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7817d extends AbstractC7814a {
    /* JADX WARN: Multi-variable type inference failed */
    public C7817d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p440k0.AbstractC7814a
    /* JADX INFO: renamed from: a */
    public Object mo33953a(AbstractC7814a.b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m33954b().get(key);
    }

    /* JADX INFO: renamed from: c */
    public final void m33957c(AbstractC7814a.b key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m33954b().put(key, obj);
    }

    public C7817d(AbstractC7814a initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        m33954b().putAll(initialExtras.m33954b());
    }

    public /* synthetic */ C7817d(AbstractC7814a abstractC7814a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? AbstractC7814a.a.f30212b : abstractC7814a);
    }
}
