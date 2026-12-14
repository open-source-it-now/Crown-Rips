package p429j2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p329b2.C3981c;
import p379f2.InterfaceC6423E;
import p379f2.InterfaceC6424F;
import p416i2.InterfaceC6832a;
import p416i2.InterfaceC6833b;

/* JADX INFO: renamed from: j2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7750b implements InterfaceC6424F {

    /* JADX INFO: renamed from: d */
    private InterfaceC6833b f30057d;

    /* JADX INFO: renamed from: a */
    private boolean f30054a = false;

    /* JADX INFO: renamed from: b */
    private boolean f30055b = false;

    /* JADX INFO: renamed from: c */
    private boolean f30056c = true;

    /* JADX INFO: renamed from: e */
    private InterfaceC6832a f30058e = null;

    /* JADX INFO: renamed from: f */
    private final C3981c f30059f = C3981c.m18186a();

    public C7750b(InterfaceC6833b interfaceC6833b) {
        if (interfaceC6833b != null) {
            m33767p(interfaceC6833b);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33752a() {
        if (this.f30054a) {
            return;
        }
        this.f30059f.m18187b(C3981c.a.ON_ATTACH_CONTROLLER);
        this.f30054a = true;
        InterfaceC6832a interfaceC6832a = this.f30058e;
        if (interfaceC6832a == null || interfaceC6832a.mo18408e() == null) {
            return;
        }
        this.f30058e.mo18411g();
    }

    /* JADX INFO: renamed from: b */
    private void m33753b() {
        if (this.f30055b && this.f30056c) {
            m33752a();
        } else {
            m33755d();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7750b m33754c(InterfaceC6833b interfaceC6833b, Context context) {
        C7750b c7750b = new C7750b(interfaceC6833b);
        c7750b.m33764m(context);
        return c7750b;
    }

    /* JADX INFO: renamed from: d */
    private void m33755d() {
        if (this.f30054a) {
            this.f30059f.m18187b(C3981c.a.ON_DETACH_CONTROLLER);
            this.f30054a = false;
            if (m33760i()) {
                this.f30058e.mo18406d();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m33756q(InterfaceC6424F interfaceC6424F) {
        Object objM33759h = m33759h();
        if (objM33759h instanceof InterfaceC6423E) {
            ((InterfaceC6423E) objM33759h).mo27393m(interfaceC6424F);
        }
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6832a m33757e() {
        return this.f30058e;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6833b m33758f() {
        return (InterfaceC6833b) AbstractC0924k.m3502g(this.f30057d);
    }

    @Override // p379f2.InterfaceC6424F
    /* JADX INFO: renamed from: g */
    public void mo12467g(boolean z10) {
        if (this.f30056c == z10) {
            return;
        }
        this.f30059f.m18187b(z10 ? C3981c.a.ON_DRAWABLE_SHOW : C3981c.a.ON_DRAWABLE_HIDE);
        this.f30056c = z10;
        m33753b();
    }

    /* JADX INFO: renamed from: h */
    public Drawable m33759h() {
        InterfaceC6833b interfaceC6833b = this.f30057d;
        if (interfaceC6833b == null) {
            return null;
        }
        return interfaceC6833b.mo29084e();
    }

    /* JADX INFO: renamed from: i */
    public boolean m33760i() {
        InterfaceC6832a interfaceC6832a = this.f30058e;
        return interfaceC6832a != null && interfaceC6832a.mo18408e() == this.f30057d;
    }

    /* JADX INFO: renamed from: j */
    public void m33761j() {
        this.f30059f.m18187b(C3981c.a.ON_HOLDER_ATTACH);
        this.f30055b = true;
        m33753b();
    }

    /* JADX INFO: renamed from: k */
    public void m33762k() {
        this.f30059f.m18187b(C3981c.a.ON_HOLDER_DETACH);
        this.f30055b = false;
        m33753b();
    }

    /* JADX INFO: renamed from: l */
    public boolean m33763l(MotionEvent motionEvent) {
        if (m33760i()) {
            return this.f30058e.mo18404c(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void m33765n() {
        m33766o(null);
    }

    /* JADX INFO: renamed from: o */
    public void m33766o(InterfaceC6832a interfaceC6832a) {
        boolean z10 = this.f30054a;
        if (z10) {
            m33755d();
        }
        if (m33760i()) {
            this.f30059f.m18187b(C3981c.a.ON_CLEAR_OLD_CONTROLLER);
            this.f30058e.mo11404f(null);
        }
        this.f30058e = interfaceC6832a;
        if (interfaceC6832a != null) {
            this.f30059f.m18187b(C3981c.a.ON_SET_CONTROLLER);
            this.f30058e.mo11404f(this.f30057d);
        } else {
            this.f30059f.m18187b(C3981c.a.ON_CLEAR_CONTROLLER);
        }
        if (z10) {
            m33752a();
        }
    }

    @Override // p379f2.InterfaceC6424F
    public void onDraw() {
        if (this.f30054a) {
            return;
        }
        AbstractC1026a.m3942D(C3981c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f30058e)), toString());
        this.f30055b = true;
        this.f30056c = true;
        m33753b();
    }

    /* JADX INFO: renamed from: p */
    public void m33767p(InterfaceC6833b interfaceC6833b) {
        this.f30059f.m18187b(C3981c.a.ON_SET_HIERARCHY);
        boolean zM33760i = m33760i();
        m33756q(null);
        InterfaceC6833b interfaceC6833b2 = (InterfaceC6833b) AbstractC0924k.m3502g(interfaceC6833b);
        this.f30057d = interfaceC6833b2;
        Drawable drawableMo29084e = interfaceC6833b2.mo29084e();
        mo12467g(drawableMo29084e == null || drawableMo29084e.isVisible());
        m33756q(this);
        if (zM33760i) {
            this.f30058e.mo11404f(interfaceC6833b);
        }
    }

    public String toString() {
        return AbstractC0922i.m3490b(this).m3495c("controllerAttached", this.f30054a).m3495c("holderAttached", this.f30055b).m3495c("drawableVisible", this.f30056c).m3494b("events", this.f30059f.toString()).toString();
    }

    /* JADX INFO: renamed from: m */
    public void m33764m(Context context) {
    }
}
