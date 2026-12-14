package p351d1;

import android.graphics.PointF;
import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p301Z0.C3105e;
import p301Z0.C3107g;
import p301Z0.C3109i;
import p301Z0.C3114n;
import p301Z0.InterfaceC3115o;
import p364e1.AbstractC6100c;
import p391g1.C6643a;
import p391g1.C6646d;

/* JADX INFO: renamed from: d1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5982c {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22783a = AbstractC6100c.a.m25877a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22784b = AbstractC6100c.a.m25877a("k");

    /* JADX INFO: renamed from: a */
    private static void m25451a(C3102b c3102b, C2277k c2277k) {
        Float fValueOf = Float.valueOf(0.0f);
        if (c3102b.mo12124m().isEmpty()) {
            c3102b.mo12124m().add(new C6643a(c2277k, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c2277k.m8895f())));
        } else if (((C6643a) c3102b.mo12124m().get(0)).f25906b == null) {
            c3102b.mo12124m().set(0, new C6643a(c2277k, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c2277k.m8895f())));
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m25452b(C3105e c3105e) {
        if (c3105e != null) {
            return c3105e.mo12122k() && ((PointF) ((C6643a) c3105e.mo12124m().get(0)).f25906b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m25453c(InterfaceC3115o interfaceC3115o) {
        if (interfaceC3115o != null) {
            return !(interfaceC3115o instanceof C3109i) && interfaceC3115o.mo12122k() && ((PointF) ((C6643a) interfaceC3115o.mo12124m().get(0)).f25906b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m25454d(C3102b c3102b) {
        if (c3102b != null) {
            return c3102b.mo12122k() && ((Float) ((C6643a) c3102b.mo12124m().get(0)).f25906b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m25455e(C3107g c3107g) {
        if (c3107g != null) {
            return c3107g.mo12122k() && ((C6646d) ((C6643a) c3107g.mo12124m().get(0)).f25906b).m29064a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m25456f(C3102b c3102b) {
        if (c3102b != null) {
            return c3102b.mo12122k() && ((Float) ((C6643a) c3102b.mo12124m().get(0)).f25906b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m25457g(C3102b c3102b) {
        if (c3102b != null) {
            return c3102b.mo12122k() && ((Float) ((C6643a) c3102b.mo12124m().get(0)).f25906b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static C3114n m25458h(AbstractC6100c abstractC6100c, C2277k c2277k) {
        boolean z10 = abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_OBJECT;
        if (z10) {
            abstractC6100c.mo25873u();
        }
        C3105e c3105eM25446a = null;
        InterfaceC3115o interfaceC3115oM25447b = null;
        C3102b c3102bM25464f = null;
        C3107g c3107gM25468j = null;
        C3102b c3102bM25464f2 = null;
        C3102b c3102bM25464f3 = null;
        C3102b c3102bM25464f4 = null;
        C3102b c3102bM25464f5 = null;
        C3102b c3102bM25464f6 = null;
        C3104d c3104dM25466h = null;
        C3102b c3102bM25464f7 = null;
        C3102b c3102bM25464f8 = null;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22783a)) {
                case 0:
                    abstractC6100c.mo25873u();
                    while (abstractC6100c.hasNext()) {
                        if (abstractC6100c.mo25869o(f22784b) != 0) {
                            abstractC6100c.mo25870p();
                            abstractC6100c.mo25865O();
                        } else {
                            c3105eM25446a = AbstractC5980a.m25446a(abstractC6100c, c2277k);
                        }
                    }
                    abstractC6100c.mo25871q();
                    break;
                case 1:
                    interfaceC3115oM25447b = AbstractC5980a.m25447b(abstractC6100c, c2277k);
                    break;
                case 2:
                    c3107gM25468j = AbstractC5983d.m25468j(abstractC6100c, c2277k);
                    break;
                case 3:
                    c3102bM25464f6 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    m25451a(c3102bM25464f6, c2277k);
                    break;
                case 4:
                    c3102bM25464f = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    m25451a(c3102bM25464f, c2277k);
                    break;
                case 5:
                    c3104dM25466h = AbstractC5983d.m25466h(abstractC6100c, c2277k);
                    break;
                case 6:
                    c3102bM25464f7 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 7:
                    c3102bM25464f8 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 8:
                    c3102bM25464f2 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 9:
                    c3102bM25464f3 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 10:
                    c3102bM25464f4 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    m25451a(c3102bM25464f4, c2277k);
                    break;
                case 11:
                    c3102bM25464f5 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    m25451a(c3102bM25464f5, c2277k);
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        if (z10) {
            abstractC6100c.mo25871q();
        }
        return new C3114n(m25452b(c3105eM25446a) ? null : c3105eM25446a, m25453c(interfaceC3115oM25447b) ? null : interfaceC3115oM25447b, m25455e(c3107gM25468j) ? null : c3107gM25468j, m25454d(c3102bM25464f) ? null : c3102bM25464f, c3104dM25466h, c3102bM25464f7, c3102bM25464f8, m25457g(c3102bM25464f2) ? null : c3102bM25464f2, m25456f(c3102bM25464f3) ? null : c3102bM25464f3, m25454d(c3102bM25464f4) ? null : c3102bM25464f4, m25454d(c3102bM25464f5) ? null : c3102bM25464f5, m25454d(c3102bM25464f6) ? null : c3102bM25464f6);
    }
}
