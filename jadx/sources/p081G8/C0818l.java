package p081G8;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0818l implements InterfaceC0814h {

    /* JADX INFO: renamed from: a */
    public static final C0818l f2690a = new C0818l();

    private C0818l() {
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: a */
    public List mo3206a() {
        return CollectionsKt.m34527m();
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Member mo3207b() {
        return (Member) m3244d();
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: c */
    public boolean mo3208c() {
        return InterfaceC0814h.a.m3231b(this);
    }

    @Override // p081G8.InterfaceC0814h
    public Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    /* JADX INFO: renamed from: d */
    public Void m3244d() {
        return null;
    }

    @Override // p081G8.InterfaceC0814h
    public Type getReturnType() {
        Class TYPE = Void.TYPE;
        Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
        return TYPE;
    }
}
