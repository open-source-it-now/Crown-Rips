package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.appcompat.view.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3350e extends AbstractC3347b implements C3361e.a {

    /* JADX INFO: renamed from: c */
    private Context f11984c;

    /* JADX INFO: renamed from: d */
    private ActionBarContextView f11985d;

    /* JADX INFO: renamed from: e */
    private AbstractC3347b.a f11986e;

    /* JADX INFO: renamed from: f */
    private WeakReference f11987f;

    /* JADX INFO: renamed from: i */
    private boolean f11988i;

    /* JADX INFO: renamed from: n */
    private boolean f11989n;

    /* JADX INFO: renamed from: o */
    private C3361e f11990o;

    public C3350e(Context context, ActionBarContextView actionBarContextView, AbstractC3347b.a aVar, boolean z10) {
        this.f11984c = context;
        this.f11985d = actionBarContextView;
        this.f11986e = aVar;
        C3361e c3361eM13183T = new C3361e(actionBarContextView.getContext()).m13183T(1);
        this.f11990o = c3361eM13183T;
        c3361eM13183T.mo13182S(this);
        this.f11989n = z10;
    }

    @Override // androidx.appcompat.view.menu.C3361e.a
    /* JADX INFO: renamed from: a */
    public boolean mo12917a(C3361e c3361e, MenuItem menuItem) {
        return this.f11986e.mo12940d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C3361e.a
    /* JADX INFO: renamed from: b */
    public void mo12919b(C3361e c3361e) {
        mo13042k();
        this.f11985d.m13273l();
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: c */
    public void mo13036c() {
        if (this.f11988i) {
            return;
        }
        this.f11988i = true;
        this.f11986e.mo12937a(this);
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: d */
    public View mo13037d() {
        WeakReference weakReference = this.f11987f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: e */
    public Menu mo13038e() {
        return this.f11990o;
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: f */
    public MenuInflater mo13039f() {
        return new C3352g(this.f11985d.getContext());
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: g */
    public CharSequence mo13040g() {
        return this.f11985d.getSubtitle();
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: i */
    public CharSequence mo13041i() {
        return this.f11985d.getTitle();
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: k */
    public void mo13042k() {
        this.f11986e.mo12939c(this, this.f11990o);
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: l */
    public boolean mo13043l() {
        return this.f11985d.m13271j();
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: m */
    public void mo13044m(View view) {
        this.f11985d.setCustomView(view);
        this.f11987f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: n */
    public void mo13045n(int i10) {
        mo13046o(this.f11984c.getString(i10));
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: o */
    public void mo13046o(CharSequence charSequence) {
        this.f11985d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: q */
    public void mo13047q(int i10) {
        mo13048r(this.f11984c.getString(i10));
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: r */
    public void mo13048r(CharSequence charSequence) {
        this.f11985d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.AbstractC3347b
    /* JADX INFO: renamed from: s */
    public void mo13049s(boolean z10) {
        super.mo13049s(z10);
        this.f11985d.setTitleOptional(z10);
    }
}
