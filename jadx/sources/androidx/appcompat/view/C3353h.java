package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p156N.AbstractC1637h0;
import p156N.C1633f0;
import p156N.InterfaceC1635g0;

/* JADX INFO: renamed from: androidx.appcompat.view.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3353h {

    /* JADX INFO: renamed from: c */
    private Interpolator f12040c;

    /* JADX INFO: renamed from: d */
    InterfaceC1635g0 f12041d;

    /* JADX INFO: renamed from: e */
    private boolean f12042e;

    /* JADX INFO: renamed from: b */
    private long f12039b = -1;

    /* JADX INFO: renamed from: f */
    private final AbstractC1637h0 f12043f = new a();

    /* JADX INFO: renamed from: a */
    final ArrayList f12038a = new ArrayList();

    /* JADX INFO: renamed from: androidx.appcompat.view.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC1637h0 {

        /* JADX INFO: renamed from: a */
        private boolean f12044a = false;

        /* JADX INFO: renamed from: b */
        private int f12045b = 0;

        a() {
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            int i10 = this.f12045b + 1;
            this.f12045b = i10;
            if (i10 == C3353h.this.f12038a.size()) {
                InterfaceC1635g0 interfaceC1635g0 = C3353h.this.f12041d;
                if (interfaceC1635g0 != null) {
                    interfaceC1635g0.mo6293b(null);
                }
                m13088d();
            }
        }

        @Override // p156N.AbstractC1637h0, p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: c */
        public void mo6294c(View view) {
            if (this.f12044a) {
                return;
            }
            this.f12044a = true;
            InterfaceC1635g0 interfaceC1635g0 = C3353h.this.f12041d;
            if (interfaceC1635g0 != null) {
                interfaceC1635g0.mo6294c(null);
            }
        }

        /* JADX INFO: renamed from: d */
        void m13088d() {
            this.f12045b = 0;
            this.f12044a = false;
            C3353h.this.m13081b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13080a() {
        if (this.f12042e) {
            Iterator it = this.f12038a.iterator();
            while (it.hasNext()) {
                ((C1633f0) it.next()).m6282c();
            }
            this.f12042e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    void m13081b() {
        this.f12042e = false;
    }

    /* JADX INFO: renamed from: c */
    public C3353h m13082c(C1633f0 c1633f0) {
        if (!this.f12042e) {
            this.f12038a.add(c1633f0);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C3353h m13083d(C1633f0 c1633f0, C1633f0 c1633f1) {
        this.f12038a.add(c1633f0);
        c1633f1.m6287i(c1633f0.m6283d());
        this.f12038a.add(c1633f1);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C3353h m13084e(long j10) {
        if (!this.f12042e) {
            this.f12039b = j10;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C3353h m13085f(Interpolator interpolator) {
        if (!this.f12042e) {
            this.f12040c = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C3353h m13086g(InterfaceC1635g0 interfaceC1635g0) {
        if (!this.f12042e) {
            this.f12041d = interfaceC1635g0;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m13087h() {
        if (this.f12042e) {
            return;
        }
        for (C1633f0 c1633f0 : this.f12038a) {
            long j10 = this.f12039b;
            if (j10 >= 0) {
                c1633f0.m6284e(j10);
            }
            Interpolator interpolator = this.f12040c;
            if (interpolator != null) {
                c1633f0.m6285f(interpolator);
            }
            if (this.f12041d != null) {
                c1633f0.m6286g(this.f12043f);
            }
            c1633f0.m6289k();
        }
        this.f12042e = true;
    }
}
