package p408h7;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p345c7.InterfaceC4079b;
import p434j7.InterfaceC7776a;
import p462l8.AbstractC8202g;
import p472m7.AbstractC8276b;
import p472m7.C8275a;
import p523q7.InterfaceC8764W;

/* JADX INFO: renamed from: h7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6740c implements InterfaceC7776a {

    /* JADX INFO: renamed from: a */
    private WeakReference f26714a = new WeakReference(null);

    /* JADX INFO: renamed from: b */
    private final Lazy f26715b = AbstractC8202g.m35228a(new Function0() { // from class: h7.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC6740c.m29571h(this.f26713a);
        }
    });

    /* JADX INFO: renamed from: c */
    public Lazy f26716c;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4079b m29570f() {
        return (InterfaceC4079b) this.f26715b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final InterfaceC4079b m29571h(AbstractC6740c abstractC6740c) {
        return abstractC6740c.mo29572a().m10362i(abstractC6740c);
    }

    @Override // p434j7.InterfaceC7776a
    /* JADX INFO: renamed from: a */
    public C2676d mo29572a() {
        Object obj = this.f26714a.get();
        if (obj != null) {
            return (C2676d) obj;
        }
        throw new IllegalArgumentException("You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes.");
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC8764W m29573d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public abstract C6742e mo130e();

    /* JADX INFO: renamed from: g */
    public final AbstractC8276b m29574g() {
        C2676d c2676d = (C2676d) this.f26714a.get();
        C8275a c8275aM10346B = c2676d != null ? c2676d.m10346B() : null;
        if (c8275aM10346B != null) {
            return c8275aM10346B;
        }
        throw new IllegalArgumentException("The module wasn't created! You can't access the hosting runtime.");
    }

    /* JADX INFO: renamed from: i */
    public final void m29575i(String name, Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC4079b interfaceC4079bM29570f = m29570f();
        if (interfaceC4079bM29570f != null) {
            interfaceC4079bM29570f.mo2119d(name, bundle);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m29576j(String name, Map body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        InterfaceC4079b interfaceC4079bM29570f = m29570f();
        if (interfaceC4079bM29570f != null) {
            interfaceC4079bM29570f.mo18469a(name, body);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29577k(Lazy lazy) {
        Intrinsics.checkNotNullParameter(lazy, "<set-?>");
        this.f26716c = lazy;
    }

    /* JADX INFO: renamed from: l */
    public final void m29578l(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.f26714a = weakReference;
    }
}
