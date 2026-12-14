package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.AbstractC3347b;
import androidx.appcompat.widget.C3431f0;
import androidx.core.app.AbstractC3537a;
import androidx.core.app.AbstractC3544h;
import androidx.core.app.C3557u;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.savedstate.C3874a;
import p096I.C0903h;
import p349d.InterfaceC5960b;

/* JADX INFO: renamed from: androidx.appcompat.app.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC3325c extends AbstractActivityC3701j implements InterfaceC3326d, C3557u.a {

    /* JADX INFO: renamed from: a */
    private AbstractC3328f f11791a;

    /* JADX INFO: renamed from: b */
    private Resources f11792b;

    /* JADX INFO: renamed from: androidx.appcompat.app.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C3874a.c {
        a() {
        }

        @Override // androidx.savedstate.C3874a.c
        /* JADX INFO: renamed from: a */
        public Bundle mo12689a() {
            Bundle bundle = new Bundle();
            AbstractActivityC3325c.this.m12811r().mo12836C(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC5960b {
        b() {
        }

        @Override // p349d.InterfaceC5960b
        /* JADX INFO: renamed from: a */
        public void mo12690a(Context context) {
            AbstractC3328f abstractC3328fM12811r = AbstractActivityC3325c.this.m12811r();
            abstractC3328fM12811r.mo12855u();
            abstractC3328fM12811r.mo12858y(AbstractActivityC3325c.this.getSavedStateRegistry().m17449b("androidx:appcompat"));
        }
    }

    public AbstractActivityC3325c() {
        m12804t();
    }

    /* JADX INFO: renamed from: A */
    private boolean m12803A(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m12804t() {
        getSavedStateRegistry().m17454h("androidx:appcompat", new a());
        addOnContextAvailableListener(new b());
    }

    /* JADX INFO: renamed from: B */
    public void m12805B(Intent intent) {
        AbstractC3544h.m14487e(this, intent);
    }

    /* JADX INFO: renamed from: C */
    public boolean m12806C(Intent intent) {
        return AbstractC3544h.m14488f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        m12811r().mo12846e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(m12811r().mo12849i(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC3323a abstractC3323aM12812s = m12812s();
        if (getWindow().hasFeature(0)) {
            if (abstractC3323aM12812s == null || !abstractC3323aM12812s.m12772f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.C3557u.a
    /* JADX INFO: renamed from: d */
    public Intent mo12809d() {
        return AbstractC3544h.m14483a(this);
    }

    @Override // androidx.core.app.AbstractActivityC3542f, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC3323a abstractC3323aM12812s = m12812s();
        if (keyCode == 82 && abstractC3323aM12812s != null && abstractC3323aM12812s.m12781o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: e */
    public AbstractC3347b mo12810e(AbstractC3347b.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public View findViewById(int i10) {
        return m12811r().mo12850l(i10);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m12811r().mo12853r();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f11792b == null && C3431f0.m13738c()) {
            this.f11792b = new C3431f0(this, super.getResources());
        }
        Resources resources = this.f11792b;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m12811r().mo12856v();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m12811r().mo12857x(configuration);
        if (this.f11792b != null) {
            this.f11792b.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m12817y();
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m12811r().mo12859z();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (m12803A(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        AbstractC3323a abstractC3323aM12812s = m12812s();
        if (menuItem.getItemId() != 16908332 || abstractC3323aM12812s == null || (abstractC3323aM12812s.mo12775i() & 4) == 0) {
            return false;
        }
        return m12818z();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m12811r().mo12834A(bundle);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m12811r().mo12835B();
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onStart() {
        super.onStart();
        m12811r().mo12837D();
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onStop() {
        super.onStop();
        m12811r().mo12838E();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        m12811r().mo12845O(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC3323a abstractC3323aM12812s = m12812s();
        if (getWindow().hasFeature(0)) {
            if (abstractC3323aM12812s == null || !abstractC3323aM12812s.m12782p()) {
                super.openOptionsMenu();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public AbstractC3328f m12811r() {
        if (this.f11791a == null) {
            this.f11791a = AbstractC3328f.m12827j(this, this);
        }
        return this.f11791a;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC3323a m12812s() {
        return m12811r().mo12854t();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        m12811r().mo12840I(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        m12811r().mo12844N(i10);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j
    public void supportInvalidateOptionsMenu() {
        m12811r().mo12856v();
    }

    /* JADX INFO: renamed from: u */
    public void m12813u(C3557u c3557u) {
        c3557u.m14617b(this);
    }

    /* JADX INFO: renamed from: z */
    public boolean m12818z() {
        Intent intentMo12809d = mo12809d();
        if (intentMo12809d == null) {
            return false;
        }
        if (!m12806C(intentMo12809d)) {
            m12805B(intentMo12809d);
            return true;
        }
        C3557u c3557uM14615e = C3557u.m14615e(this);
        m12813u(c3557uM14615e);
        m12816x(c3557uM14615e);
        c3557uM14615e.m14619f();
        try {
            AbstractC3537a.m14451r(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        m12811r().mo12841J(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        m12811r().mo12842K(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: b */
    public void mo12807b(AbstractC3347b abstractC3347b) {
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: c */
    public void mo12808c(AbstractC3347b abstractC3347b) {
    }

    /* JADX INFO: renamed from: v */
    protected void m12814v(C0903h c0903h) {
    }

    /* JADX INFO: renamed from: w */
    protected void m12815w(int i10) {
    }

    /* JADX INFO: renamed from: x */
    public void m12816x(C3557u c3557u) {
    }

    /* JADX INFO: renamed from: y */
    public void m12817y() {
    }
}
