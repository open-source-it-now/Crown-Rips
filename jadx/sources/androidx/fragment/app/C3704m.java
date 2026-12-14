package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.fragment.app.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3704m {

    /* JADX INFO: renamed from: a */
    private final AbstractC3706o f14740a;

    private C3704m(AbstractC3706o abstractC3706o) {
        this.f14740a = abstractC3706o;
    }

    /* JADX INFO: renamed from: b */
    public static C3704m m15965b(AbstractC3706o abstractC3706o) {
        return new C3704m((AbstractC3706o) AbstractC1455f.m5378h(abstractC3706o, "callbacks == null"));
    }

    /* JADX INFO: renamed from: a */
    public void m15966a(Fragment fragment) {
        AbstractC3706o abstractC3706o = this.f14740a;
        abstractC3706o.f14746e.m16108n(abstractC3706o, abstractC3706o, fragment);
    }

    /* JADX INFO: renamed from: c */
    public void m15967c() {
        this.f14740a.f14746e.m16123y();
    }

    /* JADX INFO: renamed from: d */
    public boolean m15968d(MenuItem menuItem) {
        return this.f14740a.f14746e.m16045B(menuItem);
    }

    /* JADX INFO: renamed from: e */
    public void m15969e() {
        this.f14740a.f14746e.m16047C();
    }

    /* JADX INFO: renamed from: f */
    public void m15970f() {
        this.f14740a.f14746e.m16050E();
    }

    /* JADX INFO: renamed from: g */
    public void m15971g() {
        this.f14740a.f14746e.m16064N();
    }

    /* JADX INFO: renamed from: h */
    public void m15972h() {
        this.f14740a.f14746e.m16072R();
    }

    /* JADX INFO: renamed from: i */
    public void m15973i() {
        this.f14740a.f14746e.m16074S();
    }

    /* JADX INFO: renamed from: j */
    public void m15974j() {
        this.f14740a.f14746e.m16077U();
    }

    /* JADX INFO: renamed from: k */
    public boolean m15975k() {
        return this.f14740a.f14746e.m16087b0(true);
    }

    /* JADX INFO: renamed from: l */
    public AbstractC3714w m15976l() {
        return this.f14740a.f14746e;
    }

    /* JADX INFO: renamed from: m */
    public void m15977m() {
        this.f14740a.f14746e.m16078U0();
    }

    /* JADX INFO: renamed from: n */
    public View m15978n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f14740a.f14746e.m16120w0().onCreateView(view, str, context, attributeSet);
    }
}
