package com.facebook.react;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.C4564E0;
import com.facebook.react.devsupport.C4595d0;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p100I3.InterfaceC0934a;
import p124K3.C1219i;
import p208R3.InterfaceC2147a;

/* JADX INFO: renamed from: com.facebook.react.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5015w {

    /* JADX INFO: renamed from: a */
    private final Activity f20022a;

    /* JADX INFO: renamed from: b */
    private C4490Q f20023b;

    /* JADX INFO: renamed from: c */
    private final String f20024c;

    /* JADX INFO: renamed from: d */
    private Bundle f20025d;

    /* JADX INFO: renamed from: e */
    private C4595d0 f20026e;

    /* JADX INFO: renamed from: f */
    private AbstractC4485L f20027f;

    /* JADX INFO: renamed from: g */
    private InterfaceC5016x f20028g;

    /* JADX INFO: renamed from: h */
    private InterfaceC0934a f20029h;

    /* JADX INFO: renamed from: i */
    private boolean f20030i;

    public C5015w(Activity activity, InterfaceC5016x interfaceC5016x, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f20030i = C1219i.m4570b();
        this.f20022a = activity;
        this.f20024c = str;
        this.f20025d = bundle;
        this.f20026e = new C4595d0();
        this.f20028g = interfaceC5016x;
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC0145f m21974d() {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        if (C1219i.m4569a()) {
            InterfaceC5016x interfaceC5016x = this.f20028g;
            if ((interfaceC5016x != null ? interfaceC5016x.getDevSupportManager() : null) != null) {
                InterfaceC5016x interfaceC5016x2 = this.f20028g;
                if (interfaceC5016x2 != null) {
                    return interfaceC5016x2.getDevSupportManager();
                }
                return null;
            }
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 != null && abstractC4485L2.m20077g()) {
            AbstractC4485L abstractC4485L3 = this.f20027f;
            if ((abstractC4485L3 != null ? abstractC4485L3.m20073c() : null) != null && (abstractC4485L = this.f20027f) != null && (c4480gM20073c = abstractC4485L.m20073c()) != null) {
                return c4480gM20073c.m20022A();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m21975t(C5015w c5015w) {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        AbstractC4485L abstractC4485L2 = c5015w.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g()) {
            return;
        }
        AbstractC4485L abstractC4485L3 = c5015w.f20027f;
        if ((abstractC4485L3 != null ? abstractC4485L3.m20073c() : null) == null || (abstractC4485L = c5015w.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20036a0();
    }

    /* JADX INFO: renamed from: b */
    protected C4490Q mo20939b() {
        C4490Q c4490q = new C4490Q(this.f20022a);
        c4490q.setIsFabric(this.f20030i);
        return c4490q;
    }

    /* JADX INFO: renamed from: c */
    public final ReactContext m21976c() {
        if (!C1219i.m4569a()) {
            return m21977e().m20043z();
        }
        InterfaceC5016x interfaceC5016x = this.f20028g;
        if (interfaceC5016x == null || interfaceC5016x == null) {
            return null;
        }
        return interfaceC5016x.mo20873j();
    }

    /* JADX INFO: renamed from: e */
    public final C4480G m21977e() {
        AbstractC4485L abstractC4485L = this.f20027f;
        if (abstractC4485L == null) {
            throw new IllegalStateException("Cannot get ReactInstanceManager without a ReactNativeHost.");
        }
        C4480G c4480gM20073c = abstractC4485L.m20073c();
        Intrinsics.checkNotNullExpressionValue(c4480gM20073c, "getReactInstanceManager(...)");
        return c4480gM20073c;
    }

    /* JADX INFO: renamed from: f */
    public final C4490Q m21978f() {
        if (!C1219i.m4569a()) {
            return this.f20023b;
        }
        InterfaceC0934a interfaceC0934a = this.f20029h;
        if (interfaceC0934a != null) {
            return (C4490Q) (interfaceC0934a != null ? interfaceC0934a.mo3536a() : null);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m21979g(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        if (C1219i.m4569a()) {
            InterfaceC5016x interfaceC5016x = this.f20028g;
            if (this.f20029h == null && interfaceC5016x != null) {
                this.f20029h = interfaceC5016x.mo20867d(this.f20022a, appKey, this.f20025d);
            }
            InterfaceC0934a interfaceC0934a = this.f20029h;
            if (interfaceC0934a != null) {
                interfaceC0934a.start();
                return;
            }
            return;
        }
        if (this.f20023b != null) {
            throw new IllegalStateException("Cannot loadApp while app is already running.");
        }
        C4490Q c4490qMo20939b = mo20939b();
        this.f20023b = c4490qMo20939b;
        AbstractC4485L abstractC4485L = this.f20027f;
        if (abstractC4485L == null || c4490qMo20939b == null) {
            return;
        }
        c4490qMo20939b.m20102v(abstractC4485L != null ? abstractC4485L.m20073c() : null, appKey, this.f20025d);
    }

    /* JADX INFO: renamed from: h */
    public final void m21980h(int i10, int i11, Intent intent, boolean z10) {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null && z10) {
            if (interfaceC5016x != null) {
                interfaceC5016x.onActivityResult(this.f20022a, i10, i11, intent);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || !z10 || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20024N(this.f20022a, i10, i11, intent);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m21981i() {
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            return interfaceC5016x != null && interfaceC5016x.mo20865a();
        }
        AbstractC4485L abstractC4485L = this.f20027f;
        if (abstractC4485L == null || !abstractC4485L.m20077g()) {
            return false;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 != null && (c4480gM20073c = abstractC4485L2.m20073c()) != null) {
            c4480gM20073c.m20025O();
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m21982j(Configuration configuration) {
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                Activity activity = this.f20022a;
                if (activity == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                interfaceC5016x.mo20868e(activity);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L = this.f20027f;
        if (abstractC4485L == null || !abstractC4485L.m20077g()) {
            return;
        }
        C4480G c4480gM21977e = m21977e();
        Activity activity2 = this.f20022a;
        if (activity2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c4480gM21977e.m20026P(activity2, configuration);
    }

    /* JADX INFO: renamed from: k */
    public final void m21983k() {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        m21995x();
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                interfaceC5016x.mo20871h(this.f20022a);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20028R(this.f20022a);
    }

    /* JADX INFO: renamed from: l */
    public final void m21984l() {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                interfaceC5016x.mo20869f(this.f20022a);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20030T(this.f20022a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: m */
    public final void m21985m() {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (!(this.f20022a instanceof InterfaceC2147a)) {
            throw new ClassCastException("Host Activity `" + this.f20022a.getClass().getSimpleName() + "` does not implement DefaultHardwareBackBtnHandler");
        }
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                Activity activity = this.f20022a;
                Intrinsics.m34620e(activity, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
                interfaceC5016x.mo20874k(activity, (InterfaceC2147a) activity);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        Activity activity2 = this.f20022a;
        Intrinsics.m34620e(activity2, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler");
        c4480gM20073c.m20032V(activity2, (InterfaceC2147a) activity2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX INFO: renamed from: n */
    public final boolean m21986n(int i10, KeyEvent event) {
        AbstractC4485L abstractC4485L;
        AbstractC4485L abstractC4485L2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i10 != 90) {
            return false;
        }
        if (C1219i.m4569a()) {
            InterfaceC5016x interfaceC5016x = this.f20028g;
            if ((interfaceC5016x != null ? interfaceC5016x.getDevSupportManager() : null) == null) {
                abstractC4485L = this.f20027f;
                return abstractC4485L != null ? false : false;
            }
        } else {
            abstractC4485L = this.f20027f;
            if (abstractC4485L != null || !abstractC4485L.m20077g() || (abstractC4485L2 = this.f20027f) == null || !abstractC4485L2.m20076f()) {
                return false;
            }
        }
        event.startTracking();
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m21987o(int i10) {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (i10 != 4 && i10 != 90) {
            return false;
        }
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            InterfaceC0145f interfaceC0145fMo20876l = interfaceC5016x != null ? interfaceC5016x.getDevSupportManager() : null;
            if (interfaceC0145fMo20876l == null || (interfaceC0145fMo20876l instanceof C4564E0)) {
                return false;
            }
            interfaceC0145fMo20876l.mo584E();
            return true;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || !abstractC4485L.m20076f()) {
            return false;
        }
        AbstractC4485L abstractC4485L3 = this.f20027f;
        if (abstractC4485L3 != null && (c4480gM20073c = abstractC4485L3.m20073c()) != null) {
            c4480gM20073c.m20038h0();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m21988p(Intent intent) {
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                interfaceC5016x.onNewIntent(intent);
            }
            return true;
        }
        AbstractC4485L abstractC4485L = this.f20027f;
        if (abstractC4485L == null || !abstractC4485L.m20077g()) {
            return false;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 != null && (c4480gM20073c = abstractC4485L2.m20073c()) != null) {
            c4480gM20073c.m20033X(intent);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m21989q() {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                interfaceC5016x.mo20877m(this.f20022a);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20034Y(this.f20022a);
    }

    /* JADX INFO: renamed from: r */
    public final void m21990r(boolean z10) {
        AbstractC4485L abstractC4485L;
        C4480G c4480gM20073c;
        InterfaceC5016x interfaceC5016x;
        if (C1219i.m4569a() && (interfaceC5016x = this.f20028g) != null) {
            if (interfaceC5016x != null) {
                interfaceC5016x.onWindowFocusChange(z10);
                return;
            }
            return;
        }
        AbstractC4485L abstractC4485L2 = this.f20027f;
        if (abstractC4485L2 == null || !abstractC4485L2.m20077g() || (abstractC4485L = this.f20027f) == null || (c4480gM20073c = abstractC4485L.m20073c()) == null) {
            return;
        }
        c4480gM20073c.m20035Z(z10);
    }

    /* JADX INFO: renamed from: s */
    public final void m21991s() {
        InterfaceC0145f interfaceC0145fM21974d = m21974d();
        if (interfaceC0145fM21974d == null) {
            return;
        }
        if (!(interfaceC0145fM21974d instanceof C4564E0)) {
            interfaceC0145fM21974d.mo603r();
            return;
        }
        if (!C1219i.m4569a()) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.v
                @Override // java.lang.Runnable
                public final void run() {
                    C5015w.m21975t(this.f19385a);
                }
            });
            return;
        }
        InterfaceC5016x interfaceC5016x = this.f20028g;
        if (interfaceC5016x != null) {
            interfaceC5016x.mo20866c("ReactDelegate.reload()");
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m21992u(C4490Q c4490q) {
        this.f20023b = c4490q;
    }

    /* JADX INFO: renamed from: v */
    public final void m21993v(InterfaceC0934a interfaceC0934a) {
        this.f20029h = interfaceC0934a;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m21994w(int i10, KeyEvent keyEvent) {
        InterfaceC0145f interfaceC0145fM21974d = m21974d();
        if (interfaceC0145fM21974d != null && interfaceC0145fM21974d.mo600o() && !(interfaceC0145fM21974d instanceof C4564E0)) {
            if (i10 == 82) {
                interfaceC0145fM21974d.mo584E();
                return true;
            }
            C4595d0 c4595d0 = this.f20026e;
            if (Intrinsics.m34617b(c4595d0 != null ? Boolean.valueOf(c4595d0.m20352b(i10, this.f20022a.getCurrentFocus())) : null, Boolean.TRUE)) {
                interfaceC0145fM21974d.mo603r();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final void m21995x() {
        if (C1219i.m4569a()) {
            InterfaceC0934a interfaceC0934a = this.f20029h;
            if (interfaceC0934a != null) {
                interfaceC0934a.stop();
            }
            this.f20029h = null;
            return;
        }
        C4490Q c4490q = this.f20023b;
        if (c4490q != null) {
            if (c4490q != null) {
                c4490q.m20103w();
            }
            this.f20023b = null;
        }
    }

    public C5015w(Activity activity, AbstractC4485L abstractC4485L, String str, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1219i.m4570b();
        this.f20030i = z10;
        this.f20022a = activity;
        this.f20024c = str;
        this.f20025d = bundle;
        this.f20026e = new C4595d0();
        this.f20027f = abstractC4485L;
    }
}
