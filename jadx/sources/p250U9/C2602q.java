package p250U9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: U9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2602q {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9189a = AtomicReferenceFieldUpdater.newUpdater(C2602q.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C2602q(boolean z10) {
        this._cur$volatile = new C2603r(8, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10108a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9189a;
        while (true) {
            C2603r c2603r = (C2603r) atomicReferenceFieldUpdater.get(this);
            int iM10120a = c2603r.m10120a(obj);
            if (iM10120a == 0) {
                return true;
            }
            if (iM10120a == 1) {
                AbstractC3507b.m14233a(f9189a, this, c2603r, c2603r.m10124l());
            } else if (iM10120a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10109b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9189a;
        while (true) {
            C2603r c2603r = (C2603r) atomicReferenceFieldUpdater.get(this);
            if (c2603r.m10121d()) {
                return;
            } else {
                AbstractC3507b.m14233a(f9189a, this, c2603r, c2603r.m10124l());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m10110c() {
        return ((C2603r) f9189a.get(this)).m10122g();
    }

    /* JADX INFO: renamed from: e */
    public final Object m10111e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9189a;
        while (true) {
            C2603r c2603r = (C2603r) atomicReferenceFieldUpdater.get(this);
            Object objM10125m = c2603r.m10125m();
            if (objM10125m != C2603r.f9193h) {
                return objM10125m;
            }
            AbstractC3507b.m14233a(f9189a, this, c2603r, c2603r.m10124l());
        }
    }
}
