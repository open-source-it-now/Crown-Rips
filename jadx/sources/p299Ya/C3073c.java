package p299Ya;

import com.google.android.gms.common.api.Api;
import java.io.Serializable;
import java.util.Stack;

/* JADX INFO: renamed from: Ya.c */
/* JADX INFO: loaded from: classes.dex */
class C3073c implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private C3091u f10982a;

    /* JADX INFO: renamed from: b */
    private final int f10983b;

    /* JADX INFO: renamed from: c */
    private int f10984c;

    /* JADX INFO: renamed from: d */
    private int f10985d;

    /* JADX INFO: renamed from: e */
    private boolean f10986e = false;

    /* JADX INFO: renamed from: f */
    private boolean f10987f = false;

    C3073c(int i10) {
        this.f10983b = i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3073c clone() {
        C3073c c3073c = new C3073c(this.f10983b);
        c3073c.f10982a = this.f10982a;
        c3073c.f10984c = this.f10984c;
        c3073c.f10985d = this.f10985d;
        c3073c.f10986e = this.f10986e;
        c3073c.f10987f = this.f10987f;
        return c3073c;
    }

    /* JADX INFO: renamed from: b */
    int m11921b() {
        return (!this.f10986e || this.f10987f) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : this.f10984c;
    }

    /* JADX INFO: renamed from: c */
    int m11922c() {
        return this.f10985d;
    }

    /* JADX INFO: renamed from: d */
    public C3091u m11923d() {
        return this.f10982a;
    }

    /* JADX INFO: renamed from: e */
    void m11924e(int i10) {
        this.f10982a = null;
        this.f10984c = this.f10983b;
        this.f10985d = i10;
        this.f10986e = true;
        this.f10987f = false;
    }

    /* JADX INFO: renamed from: f */
    boolean m11925f() {
        return this.f10987f;
    }

    /* JADX INFO: renamed from: h */
    boolean m11926h() {
        return this.f10986e;
    }

    /* JADX INFO: renamed from: j */
    void m11927j(C3091u c3091u) {
        this.f10982a = c3091u;
        int iM12042a = c3091u.m12042a();
        this.f10984c = iM12042a;
        if (iM12042a == this.f10983b) {
            this.f10987f = true;
        }
    }

    /* JADX INFO: renamed from: k */
    void m11928k(Stack stack, C3081k c3081k, byte[] bArr, byte[] bArr2, C3080j c3080j) {
        if (c3080j == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f10987f || !this.f10986e) {
            throw new IllegalStateException("finished or not initialized");
        }
        C3080j c3080j2 = (C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(this.f10985d).m11970n(c3080j.m11962e()).m11971o(c3080j.m11963f()).m11995f(c3080j.m11988a())).m11968l();
        C3079i c3079i = (C3079i) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3080j2.m11989b())).m11997h(c3080j2.m11990c())).m11959n(this.f10985d).m11957l();
        C3077g c3077g = (C3077g) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3080j2.m11989b())).m11997h(c3080j2.m11990c())).m11946n(this.f10985d).m11943k();
        c3081k.m11980h(c3081k.m11979g(bArr2, c3080j2), bArr);
        C3091u c3091uM12044a = AbstractC3092v.m12044a(c3081k, c3081k.m11977e(c3080j2), c3079i);
        while (!stack.isEmpty() && ((C3091u) stack.peek()).m12042a() == c3091uM12044a.m12042a() && ((C3091u) stack.peek()).m12042a() != this.f10983b) {
            C3077g c3077g2 = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11945m(c3077g.m11938e()).m11946n((c3077g.m11939f() - 1) / 2).m11995f(c3077g.m11988a())).m11943k();
            C3091u c3091uM12045b = AbstractC3092v.m12045b(c3081k, (C3091u) stack.pop(), c3091uM12044a, c3077g2);
            C3091u c3091u = new C3091u(c3091uM12045b.m12042a() + 1, c3091uM12045b.m12043b());
            c3077g = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g2.m11989b())).m11997h(c3077g2.m11990c())).m11945m(c3077g2.m11938e() + 1).m11946n(c3077g2.m11939f()).m11995f(c3077g2.m11988a())).m11943k();
            c3091uM12044a = c3091u;
        }
        C3091u c3091u2 = this.f10982a;
        if (c3091u2 == null) {
            this.f10982a = c3091uM12044a;
        } else if (c3091u2.m12042a() == c3091uM12044a.m12042a()) {
            C3077g c3077g3 = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11945m(c3077g.m11938e()).m11946n((c3077g.m11939f() - 1) / 2).m11995f(c3077g.m11988a())).m11943k();
            c3091uM12044a = new C3091u(this.f10982a.m12042a() + 1, AbstractC3092v.m12045b(c3081k, this.f10982a, c3091uM12044a, c3077g3).m12043b());
            this.f10982a = c3091uM12044a;
        } else {
            stack.push(c3091uM12044a);
        }
        if (this.f10982a.m12042a() == this.f10983b) {
            this.f10987f = true;
        } else {
            this.f10984c = c3091uM12044a.m12042a();
            this.f10985d++;
        }
    }
}
