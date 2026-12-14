package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import p156N.AbstractC1656r;
import p376f.AbstractC6393d;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3365i {

    /* JADX INFO: renamed from: a */
    private final Context f12208a;

    /* JADX INFO: renamed from: b */
    private final C3361e f12209b;

    /* JADX INFO: renamed from: c */
    private final boolean f12210c;

    /* JADX INFO: renamed from: d */
    private final int f12211d;

    /* JADX INFO: renamed from: e */
    private final int f12212e;

    /* JADX INFO: renamed from: f */
    private View f12213f;

    /* JADX INFO: renamed from: g */
    private int f12214g;

    /* JADX INFO: renamed from: h */
    private boolean f12215h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3366j.a f12216i;

    /* JADX INFO: renamed from: j */
    private AbstractC3364h f12217j;

    /* JADX INFO: renamed from: k */
    private PopupWindow.OnDismissListener f12218k;

    /* JADX INFO: renamed from: l */
    private final PopupWindow.OnDismissListener f12219l;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C3365i.this.mo13253e();
        }
    }

    public C3365i(Context context, C3361e c3361e, View view, boolean z10, int i10) {
        this(context, c3361e, view, z10, i10, 0);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC3364h m13248a() {
        Display defaultDisplay = ((WindowManager) this.f12208a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC3364h viewOnKeyListenerC3358b = Math.min(point.x, point.y) >= this.f12208a.getResources().getDimensionPixelSize(AbstractC6393d.f24303a) ? new ViewOnKeyListenerC3358b(this.f12208a, this.f12213f, this.f12211d, this.f12212e, this.f12210c) : new ViewOnKeyListenerC3368l(this.f12208a, this.f12209b, this.f12213f, this.f12211d, this.f12212e, this.f12210c);
        viewOnKeyListenerC3358b.mo13138k(this.f12209b);
        viewOnKeyListenerC3358b.mo13144t(this.f12219l);
        viewOnKeyListenerC3358b.mo13140o(this.f12213f);
        viewOnKeyListenerC3358b.mo13117g(this.f12216i);
        viewOnKeyListenerC3358b.mo13141q(this.f12215h);
        viewOnKeyListenerC3358b.mo13142r(this.f12214g);
        return viewOnKeyListenerC3358b;
    }

    /* JADX INFO: renamed from: l */
    private void m13249l(int i10, int i11, boolean z10, boolean z11) {
        AbstractC3364h abstractC3364hM13251c = m13251c();
        abstractC3364hM13251c.mo13145u(z11);
        if (z10) {
            if ((AbstractC1656r.m6370b(this.f12214g, this.f12213f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f12213f.getWidth();
            }
            abstractC3364hM13251c.mo13143s(i10);
            abstractC3364hM13251c.mo13146v(i11);
            int i12 = (int) ((this.f12208a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC3364hM13251c.m13247p(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        abstractC3364hM13251c.show();
    }

    /* JADX INFO: renamed from: b */
    public void m13250b() {
        if (m13252d()) {
            this.f12217j.dismiss();
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC3364h m13251c() {
        if (this.f12217j == null) {
            this.f12217j = m13248a();
        }
        return this.f12217j;
    }

    /* JADX INFO: renamed from: d */
    public boolean m13252d() {
        AbstractC3364h abstractC3364h = this.f12217j;
        return abstractC3364h != null && abstractC3364h.mo13135a();
    }

    /* JADX INFO: renamed from: e */
    protected void mo13253e() {
        this.f12217j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f12218k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m13254f(View view) {
        this.f12213f = view;
    }

    /* JADX INFO: renamed from: g */
    public void m13255g(boolean z10) {
        this.f12215h = z10;
        AbstractC3364h abstractC3364h = this.f12217j;
        if (abstractC3364h != null) {
            abstractC3364h.mo13141q(z10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m13256h(int i10) {
        this.f12214g = i10;
    }

    /* JADX INFO: renamed from: i */
    public void m13257i(PopupWindow.OnDismissListener onDismissListener) {
        this.f12218k = onDismissListener;
    }

    /* JADX INFO: renamed from: j */
    public void m13258j(InterfaceC3366j.a aVar) {
        this.f12216i = aVar;
        AbstractC3364h abstractC3364h = this.f12217j;
        if (abstractC3364h != null) {
            abstractC3364h.mo13117g(aVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m13259k() {
        if (!m13260m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m13260m() {
        if (m13252d()) {
            return true;
        }
        if (this.f12213f == null) {
            return false;
        }
        m13249l(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m13261n(int i10, int i11) {
        if (m13252d()) {
            return true;
        }
        if (this.f12213f == null) {
            return false;
        }
        m13249l(i10, i11, true, true);
        return true;
    }

    public C3365i(Context context, C3361e c3361e, View view, boolean z10, int i10, int i11) {
        this.f12214g = 8388611;
        this.f12219l = new a();
        this.f12208a = context;
        this.f12209b = c3361e;
        this.f12213f = view;
        this.f12210c = z10;
        this.f12211d = i10;
        this.f12212e = i11;
    }
}
