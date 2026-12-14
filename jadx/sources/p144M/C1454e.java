package p144M;

import androidx.core.util.Pools$SimplePool;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1454e extends Pools$SimplePool {

    /* JADX INFO: renamed from: c */
    private final Object f4709c;

    public C1454e(int i10) {
        super(i10);
        this.f4709c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, p144M.InterfaceC1453d
    /* JADX INFO: renamed from: a */
    public boolean mo4846a(Object instance) {
        boolean zMo4846a;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f4709c) {
            zMo4846a = super.mo4846a(instance);
        }
        return zMo4846a;
    }

    @Override // androidx.core.util.Pools$SimplePool, p144M.InterfaceC1453d
    /* JADX INFO: renamed from: b */
    public Object mo4847b() {
        Object objMo4847b;
        synchronized (this.f4709c) {
            objMo4847b = super.mo4847b();
        }
        return objMo4847b;
    }
}
