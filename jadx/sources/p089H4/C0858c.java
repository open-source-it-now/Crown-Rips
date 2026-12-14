package p089H4;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p017B4.AbstractC0159i;
import p017B4.AbstractC0165o;
import p017B4.C0170t;
import p029C4.InterfaceC0303e;
import p029C4.InterfaceC0311m;
import p101I4.InterfaceC0958x;
import p113J4.InterfaceC1062d;
import p125K4.InterfaceC1222b;
import p632z4.InterfaceC9493j;

/* JADX INFO: renamed from: H4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0858c implements InterfaceC0860e {

    /* JADX INFO: renamed from: f */
    private static final Logger f2752f = Logger.getLogger(C0170t.class.getName());

    /* JADX INFO: renamed from: a */
    private final InterfaceC0958x f2753a;

    /* JADX INFO: renamed from: b */
    private final Executor f2754b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0303e f2755c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1062d f2756d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1222b f2757e;

    public C0858c(Executor executor, InterfaceC0303e interfaceC0303e, InterfaceC0958x interfaceC0958x, InterfaceC1062d interfaceC1062d, InterfaceC1222b interfaceC1222b) {
        this.f2754b = executor;
        this.f2755c = interfaceC0303e;
        this.f2753a = interfaceC0958x;
        this.f2756d = interfaceC1062d;
        this.f2757e = interfaceC1222b;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m3307b(C0858c c0858c, AbstractC0165o abstractC0165o, AbstractC0159i abstractC0159i) {
        c0858c.f2756d.mo4057W(abstractC0165o, abstractC0159i);
        c0858c.f2753a.mo3547a(abstractC0165o, 1);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m3308c(final C0858c c0858c, final AbstractC0165o abstractC0165o, InterfaceC9493j interfaceC9493j, AbstractC0159i abstractC0159i) {
        c0858c.getClass();
        try {
            InterfaceC0311m interfaceC0311mMo1148a = c0858c.f2755c.mo1148a(abstractC0165o.mo650b());
            if (interfaceC0311mMo1148a == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC0165o.mo650b());
                f2752f.warning(str);
                interfaceC9493j.mo687a(new IllegalArgumentException(str));
            } else {
                final AbstractC0159i abstractC0159iMo1167b = interfaceC0311mMo1148a.mo1167b(abstractC0159i);
                c0858c.f2757e.mo4061c(new InterfaceC1222b.a() { // from class: H4.b
                    @Override // p125K4.InterfaceC1222b.a
                    public final Object execute() {
                        return C0858c.m3307b(this.f2749a, abstractC0165o, abstractC0159iMo1167b);
                    }
                });
                interfaceC9493j.mo687a(null);
            }
        } catch (Exception e10) {
            f2752f.warning("Error scheduling event " + e10.getMessage());
            interfaceC9493j.mo687a(e10);
        }
    }

    @Override // p089H4.InterfaceC0860e
    /* JADX INFO: renamed from: a */
    public void mo3309a(final AbstractC0165o abstractC0165o, final AbstractC0159i abstractC0159i, final InterfaceC9493j interfaceC9493j) {
        this.f2754b.execute(new Runnable() { // from class: H4.a
            @Override // java.lang.Runnable
            public final void run() {
                C0858c.m3308c(this.f2745a, abstractC0165o, interfaceC9493j, abstractC0159i);
            }
        });
    }
}
