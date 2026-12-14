package p543s2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p051E2.C0514e;
import p051E2.InterfaceC0510a;
import p051E2.InterfaceC0512c;
import p075G2.C0782c;
import p075G2.InterfaceC0781b;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0928o;
import p098I1.InterfaceC0927n;
import p111J2.AbstractC1032d;
import p123K2.InterfaceC1198n;
import p182P1.InterfaceC1897b;
import p195Q2.InterfaceC2065a;
import p207R2.C2133c;
import p207R2.InterfaceC2135e;
import p442k2.C7837c;
import p442k2.InterfaceC7835a;
import p456l2.C8157a;
import p456l2.InterfaceC8158b;
import p456l2.InterfaceC8159c;
import p467m2.C8254a;
import p467m2.C8255b;
import p467m2.C8256c;
import p467m2.C8257d;
import p479n2.C8323c;
import p479n2.C8324d;
import p479n2.C8326f;
import p479n2.InterfaceC8321a;
import p479n2.InterfaceC8322b;
import p506p2.C8587k;
import p518q2.C8714a;
import p518q2.C8715b;
import p530r2.C8856b;
import p530r2.C8860f;
import p604x2.AbstractC9325c;

/* JADX INFO: renamed from: s2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8931d implements InterfaceC2065a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0781b f33464a;

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f33465b;

    /* JADX INFO: renamed from: c */
    private final ExecutorService f33466c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1897b f33467d;

    /* JADX INFO: renamed from: e */
    private final AbstractC1032d f33468e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1198n f33469f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0927n f33470g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0927n f33471h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0927n f33472i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0927n f33473j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0927n f33474k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0927n f33475l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC0927n f33476m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC0927n f33477n = AbstractC0928o.f2926b;

    public C8931d(InterfaceC0781b interfaceC0781b, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, InterfaceC1897b interfaceC1897b, AbstractC1032d abstractC1032d, InterfaceC1198n interfaceC1198n, InterfaceC0927n interfaceC0927n, InterfaceC0927n interfaceC0927n2, InterfaceC0927n interfaceC0927n3, InterfaceC0927n interfaceC0927n4, InterfaceC0927n interfaceC0927n5, InterfaceC0927n interfaceC0927n6, InterfaceC0927n interfaceC0927n7) {
        this.f33464a = interfaceC0781b;
        this.f33465b = scheduledExecutorService;
        this.f33466c = executorService;
        this.f33467d = interfaceC1897b;
        this.f33468e = abstractC1032d;
        this.f33469f = interfaceC1198n;
        this.f33470g = interfaceC0927n;
        this.f33471h = interfaceC0927n2;
        this.f33472i = interfaceC0927n3;
        this.f33473j = interfaceC0927n4;
        this.f33475l = interfaceC0927n6;
        this.f33474k = interfaceC0927n5;
        this.f33476m = interfaceC0927n7;
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC0510a m38204c(C0514e c0514e) {
        InterfaceC0512c interfaceC0512cM2061d = c0514e.m2061d();
        return this.f33464a.mo3112a(c0514e, new Rect(0, 0, interfaceC0512cM2061d.getWidth(), interfaceC0512cM2061d.getHeight()));
    }

    /* JADX INFO: renamed from: d */
    private C0782c m38205d(C0514e c0514e) {
        return new C0782c(new C8254a(c0514e.hashCode(), ((Boolean) this.f33472i.get()).booleanValue()), this.f33469f);
    }

    /* JADX INFO: renamed from: e */
    private InterfaceC7835a m38206e(C0514e c0514e, Bitmap.Config config, AbstractC9325c abstractC9325c) {
        InterfaceC8321a c8326f;
        InterfaceC8322b interfaceC8322bM38208g;
        InterfaceC0510a interfaceC0510aM38204c = m38204c(c0514e);
        C8714a c8714a = new C8714a(interfaceC0510aM38204c);
        InterfaceC8158b interfaceC8158bM38207f = m38207f(c0514e);
        C8715b c8715b = new C8715b(interfaceC8158bM38207f, interfaceC0510aM38204c, ((Boolean) this.f33473j.get()).booleanValue());
        int iIntValue = ((Integer) this.f33471h.get()).intValue();
        if (iIntValue > 0) {
            c8326f = new C8324d(iIntValue);
            interfaceC8322bM38208g = m38208g(c8715b, config);
        } else {
            c8326f = null;
            interfaceC8322bM38208g = null;
        }
        if (((Boolean) this.f33473j.get()).booleanValue()) {
            c8326f = new C8326f(c0514e.m2062e(), c8714a, c8715b, new C8587k(this.f33468e, ((Integer) this.f33475l.get()).intValue(), ((Integer) this.f33476m.get()).intValue()), ((Boolean) this.f33474k.get()).booleanValue());
        }
        return C7837c.m34044r(new C8157a(this.f33468e, interfaceC8158bM38207f, c8714a, c8715b, ((Boolean) this.f33473j.get()).booleanValue(), c8326f, interfaceC8322bM38208g, null), this.f33467d, this.f33465b);
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC8158b m38207f(C0514e c0514e) {
        int iIntValue = ((Integer) this.f33470g.get()).intValue();
        if (iIntValue == 1) {
            return new C8255b(m38205d(c0514e), true);
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? new C8257d() : new C8256c();
        }
        return new C8255b(m38205d(c0514e), false);
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC8322b m38208g(InterfaceC8159c interfaceC8159c, Bitmap.Config config) {
        AbstractC1032d abstractC1032d = this.f33468e;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return new C8323c(abstractC1032d, interfaceC8159c, config, this.f33466c);
    }

    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: a */
    public Drawable mo7948a(InterfaceC2135e interfaceC2135e) {
        if (!mo7949b(interfaceC2135e)) {
            return null;
        }
        C2133c c2133c = (C2133c) interfaceC2135e;
        InterfaceC0512c interfaceC0512cM8177f1 = c2133c.m8177f1();
        InterfaceC7835a interfaceC7835aM38206e = m38206e((C0514e) AbstractC0924k.m3502g(c2133c.m8178g1()), interfaceC0512cM8177f1 != null ? interfaceC0512cM8177f1.mo2052z() : null, null);
        return ((Boolean) this.f33477n.get()).booleanValue() ? new C8860f(interfaceC7835aM38206e) : new C8856b(interfaceC7835aM38206e);
    }

    @Override // p195Q2.InterfaceC2065a
    /* JADX INFO: renamed from: b */
    public boolean mo7949b(InterfaceC2135e interfaceC2135e) {
        return interfaceC2135e instanceof C2133c;
    }
}
