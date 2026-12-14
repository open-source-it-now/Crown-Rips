package p329b2;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: renamed from: b2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3980b extends AbstractC3979a {

    /* JADX INFO: renamed from: b */
    private final Object f16469b = new Object();

    /* JADX INFO: renamed from: f */
    private final Runnable f16473f = new a();

    /* JADX INFO: renamed from: d */
    private ArrayList f16471d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private ArrayList f16472e = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final Handler f16470c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C3980b.this.f16469b) {
                ArrayList arrayList = C3980b.this.f16472e;
                C3980b c3980b = C3980b.this;
                c3980b.f16472e = c3980b.f16471d;
                C3980b.this.f16471d = arrayList;
            }
            int size = C3980b.this.f16472e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3979a.a) C3980b.this.f16472e.get(i10)).release();
            }
            C3980b.this.f16472e.clear();
        }
    }

    @Override // p329b2.AbstractC3979a
    /* JADX INFO: renamed from: a */
    public void mo18179a(AbstractC3979a.a aVar) {
        synchronized (this.f16469b) {
            this.f16471d.remove(aVar);
        }
    }

    @Override // p329b2.AbstractC3979a
    /* JADX INFO: renamed from: d */
    public void mo18180d(AbstractC3979a.a aVar) {
        if (!AbstractC3979a.m18178c()) {
            aVar.release();
            return;
        }
        synchronized (this.f16469b) {
            try {
                if (this.f16471d.contains(aVar)) {
                    return;
                }
                this.f16471d.add(aVar);
                boolean z10 = true;
                if (this.f16471d.size() != 1) {
                    z10 = false;
                }
                if (z10) {
                    this.f16470c.post(this.f16473f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
