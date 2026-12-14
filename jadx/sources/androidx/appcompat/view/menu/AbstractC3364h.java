package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import p439k.InterfaceC7813e;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: androidx.appcompat.view.menu.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3364h implements InterfaceC7813e, InterfaceC3366j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    private Rect f12207a;

    AbstractC3364h() {
    }

    /* JADX INFO: renamed from: n */
    protected static int m13243n(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: w */
    protected static boolean m13244w(C3361e c3361e) {
        int size = c3361e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c3361e.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    protected static C3360d m13245x(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C3360d) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C3360d) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: e */
    public boolean mo13115e(C3361e c3361e, C3363g c3363g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: f */
    public boolean mo13116f(C3361e c3361e, C3363g c3363g) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo13138k(C3361e c3361e);

    /* JADX INFO: renamed from: l */
    protected boolean mo13139l() {
        return true;
    }

    /* JADX INFO: renamed from: m */
    public Rect m13246m() {
        return this.f12207a;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo13140o(View view);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m13245x(listAdapter).f12138a.m13178N((MenuItem) listAdapter.getItem(i10), this, mo13139l() ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public void m13247p(Rect rect) {
        this.f12207a = rect;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo13141q(boolean z10);

    /* JADX INFO: renamed from: r */
    public abstract void mo13142r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo13143s(int i10);

    /* JADX INFO: renamed from: t */
    public abstract void mo13144t(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: u */
    public abstract void mo13145u(boolean z10);

    /* JADX INFO: renamed from: v */
    public abstract void mo13146v(int i10);

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: h */
    public void mo13118h(Context context, C3361e c3361e) {
    }
}
