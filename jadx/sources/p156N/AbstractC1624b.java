package p156N;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: N.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1624b {

    /* JADX INFO: renamed from: a */
    private final Context f5377a;

    /* JADX INFO: renamed from: b */
    private a f5378b;

    /* JADX INFO: renamed from: c */
    private b f5379c;

    /* JADX INFO: renamed from: N.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
    }

    /* JADX INFO: renamed from: N.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC1624b(Context context) {
        this.f5377a = context;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo6229a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo6230b();

    /* JADX INFO: renamed from: c */
    public abstract View mo6231c(MenuItem menuItem);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo6232d();

    /* JADX INFO: renamed from: e */
    public abstract void mo6233e(SubMenu subMenu);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo6234f();

    /* JADX INFO: renamed from: g */
    public void m6235g() {
        this.f5379c = null;
        this.f5378b = null;
    }

    /* JADX INFO: renamed from: h */
    public void m6236h(a aVar) {
        this.f5378b = aVar;
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo6237i(b bVar);
}
