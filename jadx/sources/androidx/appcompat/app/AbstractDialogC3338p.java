package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.DialogC3299k;
import androidx.appcompat.view.AbstractC3347b;
import p156N.AbstractC1658s;
import p376f.AbstractC6390a;

/* JADX INFO: renamed from: androidx.appcompat.app.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogC3338p extends DialogC3299k implements InterfaceC3326d {

    /* JADX INFO: renamed from: d */
    private AbstractC3328f f11911d;

    /* JADX INFO: renamed from: e */
    private final AbstractC1658s.a f11912e;

    public AbstractDialogC3338p(Context context, int i10) {
        super(context, m12970i(context, i10));
        this.f11912e = new AbstractC1658s.a() { // from class: androidx.appcompat.app.o
            @Override // p156N.AbstractC1658s.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f11910a.m12972j(keyEvent);
            }
        };
        AbstractC3328f abstractC3328fM12971h = m12971h();
        abstractC3328fM12971h.mo12844N(m12970i(context, i10));
        abstractC3328fM12971h.mo12858y(null);
    }

    /* JADX INFO: renamed from: i */
    private static int m12970i(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC6390a.f24292y, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m12695f();
        m12971h().mo12846e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m12971h().mo12859z();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC1658s.m6373b(this.f11912e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: e */
    public AbstractC3347b mo12810e(AbstractC3347b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public View findViewById(int i10) {
        return m12971h().mo12850l(i10);
    }

    /* JADX INFO: renamed from: h */
    public AbstractC3328f m12971h() {
        if (this.f11911d == null) {
            this.f11911d = AbstractC3328f.m12828k(this, this);
        }
        return this.f11911d;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m12971h().mo12856v();
    }

    /* JADX INFO: renamed from: j */
    boolean m12972j(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: k */
    public boolean m12973k(int i10) {
        return m12971h().mo12839H(i10);
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        m12971h().mo12855u();
        super.onCreate(bundle);
        m12971h().mo12858y(bundle);
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    protected void onStop() {
        super.onStop();
        m12971h().mo12838E();
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    public void setContentView(int i10) {
        m12695f();
        m12971h().mo12840I(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m12971h().mo12845O(charSequence);
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    public void setContentView(View view) {
        m12695f();
        m12971h().mo12841J(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        m12971h().mo12845O(getContext().getString(i10));
    }

    @Override // androidx.activity.DialogC3299k, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m12695f();
        m12971h().mo12842K(view, layoutParams);
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: b */
    public void mo12807b(AbstractC3347b abstractC3347b) {
    }

    @Override // androidx.appcompat.app.InterfaceC3326d
    /* JADX INFO: renamed from: c */
    public void mo12808c(AbstractC3347b abstractC3347b) {
    }
}
