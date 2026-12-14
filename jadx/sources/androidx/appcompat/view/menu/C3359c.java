package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;
import p376f.AbstractC6396g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3359c implements InterfaceC3366j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    Context f12127a;

    /* JADX INFO: renamed from: b */
    LayoutInflater f12128b;

    /* JADX INFO: renamed from: c */
    C3361e f12129c;

    /* JADX INFO: renamed from: d */
    ExpandedMenuView f12130d;

    /* JADX INFO: renamed from: e */
    int f12131e;

    /* JADX INFO: renamed from: f */
    int f12132f;

    /* JADX INFO: renamed from: i */
    int f12133i;

    /* JADX INFO: renamed from: n */
    private InterfaceC3366j.a f12134n;

    /* JADX INFO: renamed from: o */
    a f12135o;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        private int f12136a = -1;

        public a() {
            m13152a();
        }

        /* JADX INFO: renamed from: a */
        void m13152a() {
            C3363g c3363gM13210v = C3359c.this.f12129c.m13210v();
            if (c3363gM13210v != null) {
                ArrayList arrayListM13214z = C3359c.this.f12129c.m13214z();
                int size = arrayListM13214z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((C3363g) arrayListM13214z.get(i10)) == c3363gM13210v) {
                        this.f12136a = i10;
                        return;
                    }
                }
            }
            this.f12136a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3363g getItem(int i10) {
            ArrayList arrayListM13214z = C3359c.this.f12129c.m13214z();
            int i11 = i10 + C3359c.this.f12131e;
            int i12 = this.f12136a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return (C3363g) arrayListM13214z.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C3359c.this.f12129c.m13214z().size() - C3359c.this.f12131e;
            return this.f12136a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                C3359c c3359c = C3359c.this;
                view = c3359c.f12128b.inflate(c3359c.f12133i, viewGroup, false);
            }
            ((InterfaceC3367k.a) view).mo13099e(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m13152a();
            super.notifyDataSetChanged();
        }
    }

    public C3359c(Context context, int i10) {
        this(i10, 0);
        this.f12127a = context;
        this.f12128b = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: a */
    public ListAdapter m13150a() {
        if (this.f12135o == null) {
            this.f12135o = new a();
        }
        return this.f12135o;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: b */
    public void mo13113b(C3361e c3361e, boolean z10) {
        InterfaceC3366j.a aVar = this.f12134n;
        if (aVar != null) {
            aVar.mo12935b(c3361e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: c */
    public void mo13114c(boolean z10) {
        a aVar = this.f12135o;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: d */
    public boolean mo13136d() {
        return false;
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

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: g */
    public void mo13117g(InterfaceC3366j.a aVar) {
        this.f12134n = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: h */
    public void mo13118h(Context context, C3361e c3361e) {
        if (this.f12132f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f12132f);
            this.f12127a = contextThemeWrapper;
            this.f12128b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f12127a != null) {
            this.f12127a = context;
            if (this.f12128b == null) {
                this.f12128b = LayoutInflater.from(context);
            }
        }
        this.f12129c = c3361e;
        a aVar = this.f12135o;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC3367k m13151i(ViewGroup viewGroup) {
        if (this.f12130d == null) {
            this.f12130d = (ExpandedMenuView) this.f12128b.inflate(AbstractC6396g.f24390g, viewGroup, false);
            if (this.f12135o == null) {
                this.f12135o = new a();
            }
            this.f12130d.setAdapter((ListAdapter) this.f12135o);
            this.f12130d.setOnItemClickListener(this);
        }
        return this.f12130d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3366j
    /* JADX INFO: renamed from: j */
    public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
        if (!subMenuC3369m.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC3362f(subMenuC3369m).m13216d(null);
        InterfaceC3366j.a aVar = this.f12134n;
        if (aVar == null) {
            return true;
        }
        aVar.mo12936c(subMenuC3369m);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f12129c.m13178N(this.f12135o.getItem(i10), this, 0);
    }

    public C3359c(int i10, int i11) {
        this.f12133i = i10;
        this.f12132f = i11;
    }
}
