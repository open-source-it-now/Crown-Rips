package p017B4;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p089H4.InterfaceC0860e;
import p101I4.C0952r;
import p101I4.C0956v;
import p137L4.InterfaceC1310a;
import p632z4.C9486c;
import p632z4.InterfaceC9492i;
import p632z4.InterfaceC9493j;

/* JADX INFO: renamed from: B4.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0170t implements InterfaceC0169s {

    /* JADX INFO: renamed from: e */
    private static volatile AbstractC0171u f619e;

    /* JADX INFO: renamed from: a */
    private final InterfaceC1310a f620a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1310a f621b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0860e f622c;

    /* JADX INFO: renamed from: d */
    private final C0952r f623d;

    C0170t(InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, InterfaceC0860e interfaceC0860e, C0952r c0952r, C0956v c0956v) {
        this.f620a = interfaceC1310a;
        this.f621b = interfaceC1310a2;
        this.f622c = interfaceC0860e;
        this.f623d = c0952r;
        c0956v.m3580c();
    }

    /* JADX INFO: renamed from: b */
    private AbstractC0159i m692b(AbstractC0164n abstractC0164n) {
        return AbstractC0159i.m666a().mo636i(this.f620a.mo4911a()).mo638k(this.f621b.mo4911a()).mo637j(abstractC0164n.mo643g()).mo635h(new C0158h(abstractC0164n.mo639b(), abstractC0164n.m682d())).mo634g(abstractC0164n.mo640c().mo40337a()).mo631d();
    }

    /* JADX INFO: renamed from: c */
    public static C0170t m693c() {
        AbstractC0171u abstractC0171u = f619e;
        if (abstractC0171u != null) {
            return abstractC0171u.mo660g();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: d */
    private static Set m694d(InterfaceC0156f interfaceC0156f) {
        return interfaceC0156f instanceof InterfaceC0157g ? Collections.unmodifiableSet(((InterfaceC0157g) interfaceC0156f).mo663a()) : Collections.singleton(C9486c.m40342b("proto"));
    }

    /* JADX INFO: renamed from: f */
    public static void m695f(Context context) {
        if (f619e == null) {
            synchronized (C0170t.class) {
                try {
                    if (f619e == null) {
                        f619e = C0155e.m657h().mo661a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p017B4.InterfaceC0169s
    /* JADX INFO: renamed from: a */
    public void mo691a(AbstractC0164n abstractC0164n, InterfaceC9493j interfaceC9493j) {
        this.f622c.mo3309a(abstractC0164n.mo642f().m685f(abstractC0164n.mo640c().mo40339c()), m692b(abstractC0164n), interfaceC9493j);
    }

    /* JADX INFO: renamed from: e */
    public C0952r m696e() {
        return this.f623d;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC9492i m697g(InterfaceC0156f interfaceC0156f) {
        return new C0166p(m694d(interfaceC0156f), AbstractC0165o.m683a().mo654b(interfaceC0156f.getName()).mo655c(interfaceC0156f.getExtras()).mo653a(), this);
    }
}
