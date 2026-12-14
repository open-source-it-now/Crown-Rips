package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.view.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3347b {

    /* JADX INFO: renamed from: a */
    private Object f11976a;

    /* JADX INFO: renamed from: b */
    private boolean f11977b;

    /* JADX INFO: renamed from: androidx.appcompat.view.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12937a(AbstractC3347b abstractC3347b);

        /* JADX INFO: renamed from: b */
        boolean mo12938b(AbstractC3347b abstractC3347b, Menu menu);

        /* JADX INFO: renamed from: c */
        boolean mo12939c(AbstractC3347b abstractC3347b, Menu menu);

        /* JADX INFO: renamed from: d */
        boolean mo12940d(AbstractC3347b abstractC3347b, MenuItem menuItem);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo13036c();

    /* JADX INFO: renamed from: d */
    public abstract View mo13037d();

    /* JADX INFO: renamed from: e */
    public abstract Menu mo13038e();

    /* JADX INFO: renamed from: f */
    public abstract MenuInflater mo13039f();

    /* JADX INFO: renamed from: g */
    public abstract CharSequence mo13040g();

    /* JADX INFO: renamed from: h */
    public Object m13057h() {
        return this.f11976a;
    }

    /* JADX INFO: renamed from: i */
    public abstract CharSequence mo13041i();

    /* JADX INFO: renamed from: j */
    public boolean m13058j() {
        return this.f11977b;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo13042k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo13043l();

    /* JADX INFO: renamed from: m */
    public abstract void mo13044m(View view);

    /* JADX INFO: renamed from: n */
    public abstract void mo13045n(int i10);

    /* JADX INFO: renamed from: o */
    public abstract void mo13046o(CharSequence charSequence);

    /* JADX INFO: renamed from: p */
    public void m13059p(Object obj) {
        this.f11976a = obj;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo13047q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract void mo13048r(CharSequence charSequence);

    /* JADX INFO: renamed from: s */
    public void mo13049s(boolean z10) {
        this.f11977b = z10;
    }
}
