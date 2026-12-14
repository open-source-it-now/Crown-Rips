package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p168O.C1760j;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3860k extends C1622a {

    /* JADX INFO: renamed from: d */
    final RecyclerView f15556d;

    /* JADX INFO: renamed from: e */
    private final a f15557e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends C1622a {

        /* JADX INFO: renamed from: d */
        final C3860k f15558d;

        /* JADX INFO: renamed from: e */
        private Map f15559e = new WeakHashMap();

        public a(C3860k c3860k) {
            this.f15558d = c3860k;
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: a */
        public boolean mo6219a(View view, AccessibilityEvent accessibilityEvent) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            return c1622a != null ? c1622a.mo6219a(view, accessibilityEvent) : super.mo6219a(view, accessibilityEvent);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: b */
        public C1760j mo6220b(View view) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            return c1622a != null ? c1622a.mo6220b(view) : super.mo6220b(view);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: f */
        public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                c1622a.mo6222f(view, accessibilityEvent);
            } else {
                super.mo6222f(view, accessibilityEvent);
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            if (this.f15558d.m17330o() || this.f15558d.f15556d.getLayoutManager() == null) {
                super.mo6223g(view, c1759i);
                return;
            }
            this.f15558d.f15556d.getLayoutManager().m16918S0(view, c1759i);
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                c1622a.mo6223g(view, c1759i);
            } else {
                super.mo6223g(view, c1759i);
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: h */
        public void mo6224h(View view, AccessibilityEvent accessibilityEvent) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                c1622a.mo6224h(view, accessibilityEvent);
            } else {
                super.mo6224h(view, accessibilityEvent);
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: i */
        public boolean mo6225i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1622a c1622a = (C1622a) this.f15559e.get(viewGroup);
            return c1622a != null ? c1622a.mo6225i(viewGroup, view, accessibilityEvent) : super.mo6225i(viewGroup, view, accessibilityEvent);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: j */
        public boolean mo6226j(View view, int i10, Bundle bundle) {
            if (this.f15558d.m17330o() || this.f15558d.f15556d.getLayoutManager() == null) {
                return super.mo6226j(view, i10, bundle);
            }
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                if (c1622a.mo6226j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.mo6226j(view, i10, bundle)) {
                return true;
            }
            return this.f15558d.f15556d.getLayoutManager().m16953m1(view, i10, bundle);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: l */
        public void mo6227l(View view, int i10) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                c1622a.mo6227l(view, i10);
            } else {
                super.mo6227l(view, i10);
            }
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: m */
        public void mo6228m(View view, AccessibilityEvent accessibilityEvent) {
            C1622a c1622a = (C1622a) this.f15559e.get(view);
            if (c1622a != null) {
                c1622a.mo6228m(view, accessibilityEvent);
            } else {
                super.mo6228m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: n */
        C1622a m17331n(View view) {
            return (C1622a) this.f15559e.remove(view);
        }

        /* JADX INFO: renamed from: o */
        void m17332o(View view) {
            C1622a c1622aM6105j = AbstractC1618W.m6105j(view);
            if (c1622aM6105j == null || c1622aM6105j == this) {
                return;
            }
            this.f15559e.put(view, c1622aM6105j);
        }
    }

    public C3860k(RecyclerView recyclerView) {
        this.f15556d = recyclerView;
        C1622a c1622aM17329n = m17329n();
        if (c1622aM17329n == null || !(c1622aM17329n instanceof a)) {
            this.f15557e = new a(this);
        } else {
            this.f15557e = (a) c1622aM17329n;
        }
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: f */
    public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo6222f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m17330o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo16578O0(accessibilityEvent);
        }
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: g */
    public void mo6223g(View view, C1759i c1759i) {
        super.mo6223g(view, c1759i);
        if (m17330o() || this.f15556d.getLayoutManager() == null) {
            return;
        }
        this.f15556d.getLayoutManager().m16915Q0(c1759i);
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: j */
    public boolean mo6226j(View view, int i10, Bundle bundle) {
        if (super.mo6226j(view, i10, bundle)) {
            return true;
        }
        if (m17330o() || this.f15556d.getLayoutManager() == null) {
            return false;
        }
        return this.f15556d.getLayoutManager().m16949k1(i10, bundle);
    }

    /* JADX INFO: renamed from: n */
    public C1622a m17329n() {
        return this.f15557e;
    }

    /* JADX INFO: renamed from: o */
    boolean m17330o() {
        return this.f15556d.m16718l0();
    }
}
