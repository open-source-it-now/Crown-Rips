package p302Z1;

import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3267b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p182P1.InterfaceC1897b;
import p231T2.C2359c;
import p290Y1.C2913e;
import p315a2.C3200a;
import p315a2.C3201b;
import p416i2.InterfaceC6833b;
import p579v2.C9222j;
import p579v2.EnumC9217e;
import p579v2.EnumC9223k;
import p579v2.EnumC9226n;
import p579v2.InterfaceC9219g;
import p579v2.InterfaceC9221i;

/* JADX INFO: renamed from: Z1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3117a implements InterfaceC9221i {

    /* JADX INFO: renamed from: a */
    private final C2913e f11137a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1897b f11138b;

    /* JADX INFO: renamed from: c */
    private final C9222j f11139c = new C9222j(EnumC9223k.DRAWEE);

    /* JADX INFO: renamed from: d */
    private C3200a f11140d;

    /* JADX INFO: renamed from: e */
    private C3201b f11141e;

    /* JADX INFO: renamed from: f */
    private C2359c f11142f;

    /* JADX INFO: renamed from: g */
    private List f11143g;

    /* JADX INFO: renamed from: h */
    private boolean f11144h;

    public C3117a(InterfaceC1897b interfaceC1897b, C2913e c2913e) {
        this.f11138b = interfaceC1897b;
        this.f11137a = c2913e;
    }

    /* JADX INFO: renamed from: h */
    private void m12147h() {
        if (this.f11141e == null) {
            this.f11141e = new C3201b(this.f11138b, this.f11139c, this);
        }
        if (this.f11140d == null) {
            this.f11140d = new C3200a(this.f11138b, this.f11139c);
        }
        if (this.f11142f == null) {
            this.f11142f = new C2359c(this.f11140d);
        }
    }

    @Override // p579v2.InterfaceC9221i
    /* JADX INFO: renamed from: a */
    public void mo12148a(C9222j c9222j, EnumC9226n enumC9226n) {
        List list;
        if (!this.f11144h || (list = this.f11143g) == null || list.isEmpty()) {
            return;
        }
        c9222j.m39626S();
        Iterator it = this.f11143g.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    @Override // p579v2.InterfaceC9221i
    /* JADX INFO: renamed from: b */
    public void mo12149b(C9222j c9222j, EnumC9217e enumC9217e) {
        List list;
        c9222j.m39615H(enumC9217e);
        if (!this.f11144h || (list = this.f11143g) == null || list.isEmpty()) {
            return;
        }
        if (enumC9217e == EnumC9217e.SUCCESS) {
            m12151d();
        }
        c9222j.m39626S();
        Iterator it = this.f11143g.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12150c(InterfaceC9219g interfaceC9219g) {
        if (interfaceC9219g == null) {
            return;
        }
        if (this.f11143g == null) {
            this.f11143g = new CopyOnWriteArrayList();
        }
        this.f11143g.add(interfaceC9219g);
    }

    /* JADX INFO: renamed from: d */
    public void m12151d() {
        InterfaceC6833b interfaceC6833bMo18408e = this.f11137a.mo18408e();
        if (interfaceC6833bMo18408e == null || interfaceC6833bMo18408e.mo29084e() == null) {
            return;
        }
        Rect bounds = interfaceC6833bMo18408e.mo29084e().getBounds();
        this.f11139c.m39621N(bounds.width());
        this.f11139c.m39620M(bounds.height());
    }

    /* JADX INFO: renamed from: e */
    public void m12152e() {
        List list = this.f11143g;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m12153f() {
        m12152e();
        m12154g(false);
        this.f11139c.m39627w();
    }

    /* JADX INFO: renamed from: g */
    public void m12154g(boolean z10) {
        this.f11144h = z10;
        if (!z10) {
            C3201b c3201b = this.f11141e;
            if (c3201b != null) {
                this.f11137a.m18398S(c3201b);
            }
            C2359c c2359c = this.f11142f;
            if (c2359c != null) {
                this.f11137a.m11422y0(c2359c);
                return;
            }
            return;
        }
        m12147h();
        C3201b c3201b2 = this.f11141e;
        if (c3201b2 != null) {
            this.f11137a.m18414k(c3201b2);
        }
        C2359c c2359c2 = this.f11142f;
        if (c2359c2 != null) {
            this.f11137a.m11405i0(c2359c2);
        }
    }
}
