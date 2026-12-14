package p243U2;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U2.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2486p implements InterfaceC2492v {

    /* JADX INFO: renamed from: a */
    private final Set f8728a = new HashSet();

    /* JADX INFO: renamed from: b */
    private final C2476f f8729b = new C2476f();

    /* JADX INFO: renamed from: b */
    private Object m9577b(Object obj) {
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            this.f8728a.remove(obj);
        }
        return obj;
    }

    @Override // p243U2.InterfaceC2492v
    public Object get(int i10) {
        return m9577b(this.f8729b.m9557a(i10));
    }

    @Override // p243U2.InterfaceC2492v
    public Object pop() {
        return m9577b(this.f8729b.m9559f());
    }

    @Override // p243U2.InterfaceC2492v
    public void put(Object obj) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f8728a.add(obj);
        }
        if (zAdd) {
            this.f8729b.m9558e(mo9549a(obj), obj);
        }
    }
}
