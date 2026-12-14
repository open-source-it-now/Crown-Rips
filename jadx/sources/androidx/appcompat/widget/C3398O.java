package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C3360d;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: renamed from: androidx.appcompat.widget.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3398O extends C3396M implements InterfaceC3397N {

    /* JADX INFO: renamed from: M */
    private InterfaceC3397N f12480M;

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m13533a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* JADX INFO: renamed from: b */
        static void m13534b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m13535a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends C3392I {

        /* JADX INFO: renamed from: t */
        final int f12481t;

        /* JADX INFO: renamed from: u */
        final int f12482u;

        /* JADX INFO: renamed from: v */
        private InterfaceC3397N f12483v;

        /* JADX INFO: renamed from: w */
        private MenuItem f12484w;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f12481t = 21;
                this.f12482u = 22;
            } else {
                this.f12481t = 22;
                this.f12482u = 21;
            }
        }

        @Override // androidx.appcompat.widget.C3392I
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ int mo13452d(int i10, int i11, int i12, int i13, int i14) {
            return super.mo13452d(i10, i11, i12, i13, i14);
        }

        @Override // androidx.appcompat.widget.C3392I
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo13453e(MotionEvent motionEvent, int i10) {
            return super.mo13453e(motionEvent, i10);
        }

        @Override // androidx.appcompat.widget.C3392I, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C3392I, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C3392I, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C3392I, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C3392I, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C3360d c3360d;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f12483v != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c3360d = (C3360d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c3360d = (C3360d) adapter;
                    headersCount = 0;
                }
                C3363g item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= c3360d.getCount()) ? null : c3360d.getItem(i10);
                MenuItem menuItem = this.f12484w;
                if (menuItem != item) {
                    C3361e c3361eM13155b = c3360d.m13155b();
                    if (menuItem != null) {
                        this.f12483v.mo13148f(c3361eM13155b, menuItem);
                    }
                    this.f12484w = item;
                    if (item != null) {
                        this.f12483v.mo13147c(c3361eM13155b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f12481t) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f12482u) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C3360d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C3360d) adapter).m13155b().m13196e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.C3392I, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC3397N interfaceC3397N) {
            this.f12483v = interfaceC3397N;
        }

        @Override // androidx.appcompat.widget.C3392I, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    public C3398O(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: R */
    public void m13529R(Object obj) {
        a.m13533a(this.f12452L, (Transition) obj);
    }

    /* JADX INFO: renamed from: S */
    public void m13530S(Object obj) {
        a.m13534b(this.f12452L, (Transition) obj);
    }

    /* JADX INFO: renamed from: T */
    public void m13531T(InterfaceC3397N interfaceC3397N) {
        this.f12480M = interfaceC3397N;
    }

    /* JADX INFO: renamed from: U */
    public void m13532U(boolean z10) {
        b.m13535a(this.f12452L, z10);
    }

    @Override // androidx.appcompat.widget.InterfaceC3397N
    /* JADX INFO: renamed from: c */
    public void mo13147c(C3361e c3361e, MenuItem menuItem) {
        InterfaceC3397N interfaceC3397N = this.f12480M;
        if (interfaceC3397N != null) {
            interfaceC3397N.mo13147c(c3361e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3397N
    /* JADX INFO: renamed from: f */
    public void mo13148f(C3361e c3361e, MenuItem menuItem) {
        InterfaceC3397N interfaceC3397N = this.f12480M;
        if (interfaceC3397N != null) {
            interfaceC3397N.mo13148f(c3361e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.C3396M
    /* JADX INFO: renamed from: r */
    C3392I mo13518r(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
