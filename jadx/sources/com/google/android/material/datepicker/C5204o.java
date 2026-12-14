package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import p156N.AbstractC1618W;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5204o extends RecyclerView.AbstractC3825h {

    /* JADX INFO: renamed from: d */
    private final C5190a f20914d;

    /* JADX INFO: renamed from: e */
    private final C5198i.m f20915e;

    /* JADX INFO: renamed from: f */
    private final int f20916f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MaterialCalendarGridView f20917a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f20917a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f20917a.getAdapter().m23089p(i10)) {
                C5204o.this.f20915e.mo23040a(this.f20917a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends RecyclerView.AbstractC3817D {

        /* JADX INFO: renamed from: u */
        final TextView f20919u;

        /* JADX INFO: renamed from: v */
        final MaterialCalendarGridView f20920v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(AbstractC1789e.f6039u);
            this.f20919u = textView;
            AbstractC1618W.m6106j0(textView, true);
            this.f20920v = (MaterialCalendarGridView) linearLayout.findViewById(AbstractC1789e.f6035q);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    C5204o(Context context, InterfaceC5193d interfaceC5193d, C5190a c5190a, AbstractC5196g abstractC5196g, C5198i.m mVar) {
        C5202m c5202mM22991k = c5190a.m22991k();
        C5202m c5202mM22987g = c5190a.m22987g();
        C5202m c5202mM22990j = c5190a.m22990j();
        if (c5202mM22991k.compareTo(c5202mM22990j) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c5202mM22990j.compareTo(c5202mM22987g) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f20916f = (C5203n.f20908e * C5198i.m23028w(context)) + (C5200k.m23052t(context) ? C5198i.m23028w(context) : 0);
        this.f20914d = c5190a;
        this.f20915e = mVar;
        m16841s(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: d */
    public int mo16826d() {
        return this.f20914d.m22989i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: e */
    public long mo16827e(int i10) {
        return this.f20914d.m22991k().m23070l(i10).m23069k();
    }

    /* JADX INFO: renamed from: v */
    C5202m m23091v(int i10) {
        return this.f20914d.m22991k().m23070l(i10);
    }

    /* JADX INFO: renamed from: w */
    CharSequence m23092w(int i10) {
        return m23091v(i10).m23068j();
    }

    /* JADX INFO: renamed from: x */
    int m23093x(C5202m c5202m) {
        return this.f20914d.m22991k().m23071m(c5202m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo16832j(b bVar, int i10) {
        C5202m c5202mM23070l = this.f20914d.m22991k().m23070l(i10);
        bVar.f20919u.setText(c5202mM23070l.m23068j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f20920v.findViewById(AbstractC1789e.f6035q);
        if (materialCalendarGridView.getAdapter() == null || !c5202mM23070l.equals(materialCalendarGridView.getAdapter().f20910a)) {
            C5203n c5203n = new C5203n(c5202mM23070l, null, this.f20914d, null);
            materialCalendarGridView.setNumColumns(c5202mM23070l.f20904d);
            materialCalendarGridView.setAdapter((ListAdapter) c5203n);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m23088o(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b mo16834l(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1791g.f6059n, viewGroup, false);
        if (!C5200k.m23052t(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C3834q(-1, this.f20916f));
        return new b(linearLayout, true);
    }
}
