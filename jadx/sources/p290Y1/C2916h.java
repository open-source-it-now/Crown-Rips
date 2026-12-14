package p290Y1;

import android.content.res.Resources;
import java.util.concurrent.Executor;
import p098I1.C0919f;
import p098I1.InterfaceC0927n;
import p123K2.InterfaceC1208x;
import p195Q2.InterfaceC2065a;
import p329b2.AbstractC3979a;

/* JADX INFO: renamed from: Y1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2916h {

    /* JADX INFO: renamed from: a */
    private Resources f10463a;

    /* JADX INFO: renamed from: b */
    private AbstractC3979a f10464b;

    /* JADX INFO: renamed from: c */
    private InterfaceC2065a f10465c;

    /* JADX INFO: renamed from: d */
    private InterfaceC2065a f10466d;

    /* JADX INFO: renamed from: e */
    private Executor f10467e;

    /* JADX INFO: renamed from: f */
    private InterfaceC1208x f10468f;

    /* JADX INFO: renamed from: g */
    private C0919f f10469g;

    /* JADX INFO: renamed from: h */
    private InterfaceC0927n f10470h;

    /* JADX INFO: renamed from: a */
    public void m11434a(Resources resources, AbstractC3979a abstractC3979a, InterfaceC2065a interfaceC2065a, InterfaceC2065a interfaceC2065a2, Executor executor, InterfaceC1208x interfaceC1208x, C0919f c0919f, InterfaceC0927n interfaceC0927n) {
        this.f10463a = resources;
        this.f10464b = abstractC3979a;
        this.f10465c = interfaceC2065a;
        this.f10466d = interfaceC2065a2;
        this.f10467e = executor;
        this.f10468f = interfaceC1208x;
        this.f10469g = c0919f;
        this.f10470h = interfaceC0927n;
    }

    /* JADX INFO: renamed from: b */
    protected C2913e m11435b(Resources resources, AbstractC3979a abstractC3979a, InterfaceC2065a interfaceC2065a, InterfaceC2065a interfaceC2065a2, Executor executor, InterfaceC1208x interfaceC1208x, C0919f c0919f) {
        return new C2913e(resources, abstractC3979a, interfaceC2065a, interfaceC2065a2, executor, interfaceC1208x, c0919f);
    }

    /* JADX INFO: renamed from: c */
    public C2913e m11436c() {
        C2913e c2913eM11435b = m11435b(this.f10463a, this.f10464b, this.f10465c, this.f10466d, this.f10467e, this.f10468f, this.f10469g);
        InterfaceC0927n interfaceC0927n = this.f10470h;
        if (interfaceC0927n != null) {
            c2913eM11435b.m11398A0(((Boolean) interfaceC0927n.get()).booleanValue());
        }
        return c2913eM11435b;
    }
}
