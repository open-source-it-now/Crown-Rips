package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3360d extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    C3361e f12138a;

    /* JADX INFO: renamed from: b */
    private int f12139b = -1;

    /* JADX INFO: renamed from: c */
    private boolean f12140c;

    /* JADX INFO: renamed from: d */
    private final boolean f12141d;

    /* JADX INFO: renamed from: e */
    private final LayoutInflater f12142e;

    /* JADX INFO: renamed from: f */
    private final int f12143f;

    public C3360d(C3361e c3361e, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f12141d = z10;
        this.f12142e = layoutInflater;
        this.f12138a = c3361e;
        this.f12143f = i10;
        m13154a();
    }

    /* JADX INFO: renamed from: a */
    void m13154a() {
        C3363g c3363gM13210v = this.f12138a.m13210v();
        if (c3363gM13210v != null) {
            ArrayList arrayListM13214z = this.f12138a.m13214z();
            int size = arrayListM13214z.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((C3363g) arrayListM13214z.get(i10)) == c3363gM13210v) {
                    this.f12139b = i10;
                    return;
                }
            }
        }
        this.f12139b = -1;
    }

    /* JADX INFO: renamed from: b */
    public C3361e m13155b() {
        return this.f12138a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3363g getItem(int i10) {
        ArrayList arrayListM13214z = this.f12141d ? this.f12138a.m13214z() : this.f12138a.m13169E();
        int i11 = this.f12139b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (C3363g) arrayListM13214z.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m13157d(boolean z10) {
        this.f12140c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListM13214z = this.f12141d ? this.f12138a.m13214z() : this.f12138a.m13169E();
        return this.f12139b < 0 ? arrayListM13214z.size() : arrayListM13214z.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f12142e.inflate(this.f12143f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f12138a.mo13171G() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        InterfaceC3367k.a aVar = (InterfaceC3367k.a) view;
        if (this.f12140c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo13099e(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m13154a();
        super.notifyDataSetChanged();
    }
}
