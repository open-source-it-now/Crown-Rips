package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.C3419Z;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C3361e.b, InterfaceC3367k, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c */
    private static final int[] f12060c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    private C3361e f12061a;

    /* JADX INFO: renamed from: b */
    private int f12062b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.C3361e.b
    /* JADX INFO: renamed from: a */
    public boolean mo13104a(C3363g c3363g) {
        return this.f12061a.m13177M(c3363g, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k
    /* JADX INFO: renamed from: b */
    public void mo13105b(C3361e c3361e) {
        this.f12061a = c3361e;
    }

    public int getWindowAnimations() {
        return this.f12062b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        mo13104a((C3363g) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, f12060c, i10, 0);
        if (c3419zM13661v.m13680s(0)) {
            setBackgroundDrawable(c3419zM13661v.m13668g(0));
        }
        if (c3419zM13661v.m13680s(1)) {
            setDivider(c3419zM13661v.m13668g(1));
        }
        c3419zM13661v.m13682x();
    }
}
