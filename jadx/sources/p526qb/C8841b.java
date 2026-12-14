package p526qb;

import sb.AbstractC9009c;
import sb.C9007a;
import sb.C9008b;
import sb.C9014h;
import sb.C9015i;
import sb.C9017k;

/* JADX INFO: renamed from: qb.b */
/* JADX INFO: loaded from: classes.dex */
public class C8841b extends AbstractC8840a {

    /* JADX INFO: renamed from: c */
    private int f33029c;

    /* JADX INFO: renamed from: d */
    private int f33030d;

    /* JADX INFO: renamed from: e */
    private C9008b f33031e;

    /* JADX INFO: renamed from: f */
    private C9015i f33032f;

    /* JADX INFO: renamed from: i */
    private C9014h f33033i;

    /* JADX INFO: renamed from: n */
    private C9007a f33034n;

    /* JADX INFO: renamed from: o */
    private C9015i[] f33035o;

    public C8841b(int i10, int i11, C9008b c9008b, C9015i c9015i, C9007a c9007a, C9014h c9014h, String str) {
        super(true, str);
        this.f33029c = i10;
        this.f33030d = i11;
        this.f33031e = c9008b;
        this.f33032f = c9015i;
        this.f33034n = c9007a;
        this.f33033i = c9014h;
        this.f33035o = new C9017k(c9008b, c9015i).m38662c();
    }

    /* JADX INFO: renamed from: c */
    public C9008b m37758c() {
        return this.f33031e;
    }

    /* JADX INFO: renamed from: d */
    public C9015i m37759d() {
        return this.f33032f;
    }

    /* JADX INFO: renamed from: e */
    public int m37760e() {
        return this.f33030d;
    }

    /* JADX INFO: renamed from: f */
    public int m37761f() {
        return this.f33029c;
    }

    /* JADX INFO: renamed from: g */
    public C9014h m37762g() {
        return this.f33033i;
    }

    public C8841b(int i10, int i11, C9008b c9008b, C9015i c9015i, C9014h c9014h, String str) {
        this(i10, i11, c9008b, c9015i, AbstractC9009c.m38623a(c9008b, c9015i), c9014h, str);
    }
}
