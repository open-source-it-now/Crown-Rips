package p101I4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p017B4.AbstractC0159i;
import p017B4.AbstractC0165o;
import p017B4.C0158h;
import p029C4.AbstractC0304f;
import p029C4.AbstractC0305g;
import p029C4.InterfaceC0303e;
import p029C4.InterfaceC0311m;
import p053E4.C0518a;
import p053E4.C0520c;
import p065F4.AbstractC0616a;
import p113J4.AbstractC1069k;
import p113J4.InterfaceC1061c;
import p113J4.InterfaceC1062d;
import p125K4.C1221a;
import p125K4.InterfaceC1222b;
import p137L4.InterfaceC1310a;
import p632z4.C9486c;

/* JADX INFO: renamed from: I4.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0952r {

    /* JADX INFO: renamed from: a */
    private final Context f2990a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0303e f2991b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1062d f2992c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0958x f2993d;

    /* JADX INFO: renamed from: e */
    private final Executor f2994e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1222b f2995f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1310a f2996g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1310a f2997h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1061c f2998i;

    public C0952r(Context context, InterfaceC0303e interfaceC0303e, InterfaceC1062d interfaceC1062d, InterfaceC0958x interfaceC0958x, Executor executor, InterfaceC1222b interfaceC1222b, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, InterfaceC1061c interfaceC1061c) {
        this.f2990a = context;
        this.f2991b = interfaceC0303e;
        this.f2992c = interfaceC1062d;
        this.f2993d = interfaceC0958x;
        this.f2994e = executor;
        this.f2995f = interfaceC1222b;
        this.f2996g = interfaceC1310a;
        this.f2997h = interfaceC1310a2;
        this.f2998i = interfaceC1061c;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m3563b(C0952r c0952r, Iterable iterable, AbstractC0165o abstractC0165o, long j10) {
        c0952r.f2992c.mo4068w1(iterable);
        c0952r.f2992c.mo4059a0(abstractC0165o, c0952r.f2996g.mo4911a() + j10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m3564c(C0952r c0952r) {
        c0952r.f2998i.mo4063g();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m3566e(C0952r c0952r, Iterable iterable) {
        c0952r.f2992c.mo4054G(iterable);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m3567f(C0952r c0952r, AbstractC0165o abstractC0165o, int i10) {
        c0952r.f2993d.mo3547a(abstractC0165o, i10 + 1);
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m3568g(C0952r c0952r, AbstractC0165o abstractC0165o, long j10) {
        c0952r.f2992c.mo4059a0(abstractC0165o, c0952r.f2996g.mo4911a() + j10);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m3569h(C0952r c0952r, Map map) {
        c0952r.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c0952r.f2998i.mo4065h(((Integer) entry.getValue()).intValue(), C0520c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m3570i(final C0952r c0952r, final AbstractC0165o abstractC0165o, final int i10, Runnable runnable) {
        c0952r.getClass();
        try {
            InterfaceC1222b interfaceC1222b = c0952r.f2995f;
            final InterfaceC1062d interfaceC1062d = c0952r.f2992c;
            Objects.requireNonNull(interfaceC1062d);
            interfaceC1222b.mo4061c(new InterfaceC1222b.a() { // from class: I4.i
                @Override // p125K4.InterfaceC1222b.a
                public final Object execute() {
                    return Integer.valueOf(interfaceC1062d.mo4062f());
                }
            });
            if (c0952r.m3572k()) {
                c0952r.m3573l(abstractC0165o, i10);
            } else {
                c0952r.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.j
                    @Override // p125K4.InterfaceC1222b.a
                    public final Object execute() {
                        return C0952r.m3567f(this.f2971a, abstractC0165o, i10);
                    }
                });
            }
        } catch (C1221a unused) {
            c0952r.f2993d.mo3547a(abstractC0165o, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: j */
    public AbstractC0159i m3571j(InterfaceC0311m interfaceC0311m) {
        InterfaceC1222b interfaceC1222b = this.f2995f;
        final InterfaceC1061c interfaceC1061c = this.f2998i;
        Objects.requireNonNull(interfaceC1061c);
        return interfaceC0311m.mo1167b(AbstractC0159i.m666a().mo636i(this.f2996g.mo4911a()).mo638k(this.f2997h.mo4911a()).mo637j("GDT_CLIENT_METRICS").mo635h(new C0158h(C9486c.m40342b("proto"), ((C0518a) interfaceC1222b.mo4061c(new InterfaceC1222b.a() { // from class: I4.h
            @Override // p125K4.InterfaceC1222b.a
            public final Object execute() {
                return interfaceC1061c.mo4066i();
            }
        })).m2080f())).mo631d());
    }

    /* JADX INFO: renamed from: k */
    boolean m3572k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f2990a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: l */
    public AbstractC0305g m3573l(final AbstractC0165o abstractC0165o, int i10) {
        AbstractC0305g abstractC0305gMo1166a;
        InterfaceC0311m interfaceC0311mMo1148a = this.f2991b.mo1148a(abstractC0165o.mo650b());
        AbstractC0305g abstractC0305gM1152e = AbstractC0305g.m1152e(0L);
        final long j10 = 0;
        while (((Boolean) this.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.k
            @Override // p125K4.InterfaceC1222b.a
            public final Object execute() {
                return Boolean.valueOf(this.f2974a.f2992c.mo4067j0(abstractC0165o));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.l
                @Override // p125K4.InterfaceC1222b.a
                public final Object execute() {
                    return this.f2976a.f2992c.mo4069z1(abstractC0165o);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return abstractC0305gM1152e;
            }
            if (interfaceC0311mMo1148a == null) {
                AbstractC0616a.m2528a("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC0165o);
                abstractC0305gMo1166a = AbstractC0305g.m1150a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC1069k) it.next()).mo4096b());
                }
                if (abstractC0165o.m684e()) {
                    arrayList.add(this.m3571j(interfaceC0311mMo1148a));
                }
                abstractC0305gMo1166a = interfaceC0311mMo1148a.mo1166a(AbstractC0304f.m1149a().mo1140b(arrayList).mo1141c(abstractC0165o.mo651c()).mo1139a());
            }
            abstractC0305gM1152e = abstractC0305gMo1166a;
            if (abstractC0305gM1152e.mo1143c() == AbstractC0305g.a.TRANSIENT_ERROR) {
                final C0952r c0952r = this;
                final AbstractC0165o abstractC0165o2 = abstractC0165o;
                this.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.m
                    @Override // p125K4.InterfaceC1222b.a
                    public final Object execute() {
                        return C0952r.m3563b(this.f2978a, iterable, abstractC0165o2, j10);
                    }
                });
                c0952r.f2993d.mo3548b(abstractC0165o2, i10 + 1, true);
                return abstractC0305gM1152e;
            }
            final C0952r c0952r2 = this;
            AbstractC0165o abstractC0165o3 = abstractC0165o;
            c0952r2.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.n
                @Override // p125K4.InterfaceC1222b.a
                public final Object execute() {
                    return C0952r.m3566e(this.f2982a, iterable);
                }
            });
            if (abstractC0305gM1152e.mo1143c() == AbstractC0305g.a.OK) {
                long jMax = Math.max(j10, abstractC0305gM1152e.mo1142b());
                if (abstractC0165o3.m684e()) {
                    c0952r2.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.o
                        @Override // p125K4.InterfaceC1222b.a
                        public final Object execute() {
                            return C0952r.m3564c(this.f2984a);
                        }
                    });
                }
                j10 = jMax;
            } else if (abstractC0305gM1152e.mo1143c() == AbstractC0305g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo629j = ((AbstractC1069k) it2.next()).mo4096b().mo629j();
                    if (map.containsKey(strMo629j)) {
                        map.put(strMo629j, Integer.valueOf(((Integer) map.get(strMo629j)).intValue() + 1));
                    } else {
                        map.put(strMo629j, 1);
                    }
                }
                c0952r2.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.p
                    @Override // p125K4.InterfaceC1222b.a
                    public final Object execute() {
                        return C0952r.m3569h(this.f2985a, map);
                    }
                });
            }
            this = c0952r2;
            abstractC0165o = abstractC0165o3;
        }
        final C0952r c0952r3 = this;
        final AbstractC0165o abstractC0165o4 = abstractC0165o;
        c0952r3.f2995f.mo4061c(new InterfaceC1222b.a() { // from class: I4.q
            @Override // p125K4.InterfaceC1222b.a
            public final Object execute() {
                return C0952r.m3568g(this.f2987a, abstractC0165o4, j10);
            }
        });
        return abstractC0305gM1152e;
    }

    /* JADX INFO: renamed from: m */
    public void m3574m(final AbstractC0165o abstractC0165o, final int i10, final Runnable runnable) {
        this.f2994e.execute(new Runnable() { // from class: I4.g
            @Override // java.lang.Runnable
            public final void run() {
                C0952r.m3570i(this.f2965a, abstractC0165o, i10, runnable);
            }
        });
    }
}
