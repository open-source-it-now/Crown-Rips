package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p462l8.C8206k;
import p508p4.EnumC8591a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4939w extends AbstractC4937u {

    /* JADX INFO: renamed from: g */
    private final boolean f19726g;

    /* JADX INFO: renamed from: h */
    private final C4920d f19727h;

    /* JADX INFO: renamed from: i */
    private Set f19728i;

    /* JADX INFO: renamed from: j */
    private Set f19729j;

    /* JADX INFO: renamed from: k */
    private Set f19730k;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19731a;

        static {
            int[] iArr = new int[EnumC8591a.values().length];
            try {
                iArr[EnumC8591a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8591a.Prerender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8591a.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19731a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4939w(ViewGroup scrollView) {
        super(scrollView);
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        boolean z10 = false;
        if (!(scrollView instanceof ViewGroupOnHierarchyChangeListenerC4927k) && (scrollView instanceof ViewGroupOnHierarchyChangeListenerC4925i)) {
            z10 = true;
        }
        this.f19726g = z10;
        this.f19727h = new C4920d(z10);
        this.f19728i = new LinkedHashSet();
        this.f19729j = new LinkedHashSet();
        this.f19730k = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: o */
    private final void m21636o(InterfaceC4934r interfaceC4934r) {
        Rect containerRelativeRect = interfaceC4934r.getContainerRelativeRect();
        EnumC8591a enumC8591a = EnumC8591a.Hidden;
        Rect rectM21624b = m21624b();
        if (AbstractC4936t.m21621b(containerRelativeRect, m21629g())) {
            rectM21624b = m21629g();
            enumC8591a = EnumC8591a.Visible;
        } else if (AbstractC4936t.m21621b(containerRelativeRect, m21626d())) {
            enumC8591a = EnumC8591a.Prerender;
            rectM21624b = m21626d();
        }
        interfaceC4934r.mo21619b(enumC8591a, rectM21624b);
        int i10 = a.f19731a[enumC8591a.ordinal()];
        if (i10 == 1) {
            this.f19728i.add(interfaceC4934r.getVirtualViewID());
            this.f19729j.remove(interfaceC4934r.getVirtualViewID());
            this.f19730k.add(interfaceC4934r.getVirtualViewID());
        } else if (i10 == 2) {
            this.f19728i.add(interfaceC4934r.getVirtualViewID());
            this.f19729j.add(interfaceC4934r.getVirtualViewID());
            this.f19730k.remove(interfaceC4934r.getVirtualViewID());
        } else {
            if (i10 != 3) {
                throw new C8206k();
            }
            this.f19728i.remove(interfaceC4934r.getVirtualViewID());
            this.f19729j.remove(interfaceC4934r.getVirtualViewID());
            this.f19730k.remove(interfaceC4934r.getVirtualViewID());
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m21637p() {
        Set setM21395s = mo21628f().m21395s(m21629g());
        Set setM21395s2 = mo21628f().m21395s(m21626d());
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:updateModes", "V: " + this.f19730k + ", P: " + this.f19729j + ", PV: " + this.f19728i);
        }
        Set setK = AbstractC7953V.m34370k(setM21395s2, setM21395s);
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:updateModes", "V': " + setM21395s + ", P': " + setK + ", PV': " + setM21395s2);
        }
        Set setK2 = AbstractC7953V.m34370k(setM21395s, this.f19730k);
        Set setK3 = AbstractC7953V.m34370k(setK, this.f19729j);
        Set setK4 = AbstractC7953V.m34370k(this.f19728i, setM21395s2);
        if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:updateModes", "toV: " + setK2 + ", toP: " + setK3 + ", toH: " + setK4);
        }
        Iterator it = setK2.iterator();
        while (it.hasNext()) {
            InterfaceC4934r interfaceC4934rM21394m = mo21628f().m21394m((String) it.next());
            if (interfaceC4934rM21394m != null) {
                interfaceC4934rM21394m.mo21619b(EnumC8591a.Visible, m21629g());
            }
        }
        Iterator it2 = setK3.iterator();
        while (it2.hasNext()) {
            InterfaceC4934r interfaceC4934rM21394m2 = mo21628f().m21394m((String) it2.next());
            if (interfaceC4934rM21394m2 != null) {
                interfaceC4934rM21394m2.mo21619b(EnumC8591a.Prerender, m21626d());
            }
        }
        Iterator it3 = setK4.iterator();
        while (it3.hasNext()) {
            InterfaceC4934r interfaceC4934rM21394m3 = mo21628f().m21394m((String) it3.next());
            if (interfaceC4934rM21394m3 != null) {
                interfaceC4934rM21394m3.mo21619b(EnumC8591a.Hidden, m21624b());
            }
        }
        this.f19730k = setM21395s;
        this.f19729j = CollectionsKt.m34270X0(setK);
        this.f19728i = CollectionsKt.m34270X0(setM21395s2);
    }

    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: h */
    public void mo21630h(InterfaceC4934r virtualView) {
        Intrinsics.checkNotNullParameter(virtualView, "virtualView");
        if (mo21628f().add(virtualView)) {
            if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
                AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:add", "virtualViewID=" + virtualView.getVirtualViewID());
            }
        } else if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
            AbstractC1026a.m3951b("VirtualViewContainerStateExperimental:update", "virtualViewID=" + virtualView.getVirtualViewID());
        }
        mo21632j(virtualView);
    }

    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: i */
    public void mo21631i(InterfaceC4934r virtualView) {
        Intrinsics.checkNotNullParameter(virtualView, "virtualView");
        super.mo21631i(virtualView);
        this.f19728i.remove(virtualView.getVirtualViewID());
        this.f19729j.remove(virtualView.getVirtualViewID());
        this.f19730k.remove(virtualView.getVirtualViewID());
    }

    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: j */
    protected void mo21632j(InterfaceC4934r interfaceC4934r) {
        m21633l();
        if (interfaceC4934r != null) {
            m21636o(interfaceC4934r);
        } else {
            m21637p();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C4920d mo21628f() {
        return this.f19727h;
    }
}
