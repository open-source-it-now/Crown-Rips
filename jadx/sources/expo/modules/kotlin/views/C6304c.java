package expo.modules.kotlin.views;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6041v;
import p523q7.C8770b;

/* JADX INFO: renamed from: expo.modules.kotlin.views.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6304c extends AbstractC6302a {

    /* JADX INFO: renamed from: c */
    private final Function2 f23964c;

    /* JADX INFO: renamed from: d */
    private boolean f23965d;

    /* JADX INFO: renamed from: e */
    private final boolean f23966e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6304c(String name, C8770b propType, Function2 setter) {
        super(name, propType);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(propType, "propType");
        Intrinsics.checkNotNullParameter(setter, "setter");
        this.f23964c = setter;
        this.f23966e = propType.m37552g().m38010c().mo38002a();
    }

    /* JADX INFO: renamed from: g */
    private final void m26978g(Object obj, View view, C2676d c2676d) throws C6041v {
        CodedException unexpectedException;
        try {
            Function2 function2M26979f = m26979f();
            Intrinsics.m34620e(view, "null cannot be cast to non-null type ViewType of expo.modules.kotlin.views.ConcreteViewProp");
            function2M26979f.invoke(view, C8770b.m37547c(m26973b(), obj, c2676d, false, 4, null));
            Unit unit = Unit.f30640a;
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof AbstractC0324a) {
                AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new C6041v(m26972a(), C8010F.m34599b(view.getClass()), unexpectedException);
        }
    }

    @Override // expo.modules.kotlin.views.AbstractC6302a
    /* JADX INFO: renamed from: c */
    public boolean mo26974c() {
        return this.f23965d;
    }

    @Override // expo.modules.kotlin.views.AbstractC6302a
    /* JADX INFO: renamed from: d */
    public void mo26975d(Dynamic prop, View onView, C2676d c2676d) throws C6041v {
        Intrinsics.checkNotNullParameter(prop, "prop");
        Intrinsics.checkNotNullParameter(onView, "onView");
        m26978g(prop, onView, c2676d);
    }

    @Override // expo.modules.kotlin.views.AbstractC6302a
    /* JADX INFO: renamed from: e */
    public void mo26976e(Object obj, View onView, C2676d c2676d) throws C6041v {
        Intrinsics.checkNotNullParameter(onView, "onView");
        m26978g(obj, onView, c2676d);
    }

    /* JADX INFO: renamed from: f */
    protected final Function2 m26979f() {
        return this.f23964c;
    }
}
