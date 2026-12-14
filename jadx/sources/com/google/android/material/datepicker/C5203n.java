package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p173O4.AbstractC1791g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5203n extends BaseAdapter {

    /* JADX INFO: renamed from: e */
    static final int f20908e = AbstractC5209t.m23108i().getMaximum(4);

    /* JADX INFO: renamed from: f */
    private static final int f20909f = (AbstractC5209t.m23108i().getMaximum(5) + AbstractC5209t.m23108i().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a */
    final C5202m f20910a;

    /* JADX INFO: renamed from: b */
    private Collection f20911b;

    /* JADX INFO: renamed from: c */
    C5192c f20912c;

    /* JADX INFO: renamed from: d */
    final C5190a f20913d;

    C5203n(C5202m c5202m, InterfaceC5193d interfaceC5193d, C5190a c5190a, AbstractC5196g abstractC5196g) {
        this.f20910a = c5202m;
        this.f20913d = c5190a;
        this.f20911b = interfaceC5193d.m23001m1();
    }

    /* JADX INFO: renamed from: c */
    private String m23074c(Context context, long j10) {
        return AbstractC5194e.m23002a(context, j10, m23077j(j10), m23085i(j10), m23084g(j10));
    }

    /* JADX INFO: renamed from: f */
    private void m23075f(Context context) {
        if (this.f20912c == null) {
            this.f20912c = new C5192c(context);
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m23076h(long j10) {
        throw null;
    }

    /* JADX INFO: renamed from: j */
    private boolean m23077j(long j10) {
        return AbstractC5209t.m23106g().getTimeInMillis() == j10;
    }

    /* JADX INFO: renamed from: m */
    private void m23078m(TextView textView, long j10, int i10) {
        C5191b c5191b;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(m23074c(textView.getContext(), j10));
        if (this.f20913d.m22986f().mo22997Y0(j10)) {
            textView.setEnabled(true);
            boolean zM23076h = m23076h(j10);
            textView.setSelected(zM23076h);
            if (zM23076h) {
                c5191b = this.f20912c.f20809b;
            } else {
                c5191b = m23077j(j10) ? this.f20912c.f20810c : this.f20912c.f20808a;
            }
        } else {
            textView.setEnabled(false);
            c5191b = this.f20912c.f20814g;
        }
        c5191b.m22999b(textView);
    }

    /* JADX INFO: renamed from: n */
    private void m23079n(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (C5202m.m23062c(j10).equals(this.f20910a)) {
            int iM23067h = this.f20910a.m23067h(j10);
            m23078m((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m23080a(iM23067h) - materialCalendarGridView.getFirstVisiblePosition()), j10, iM23067h);
        }
    }

    /* JADX INFO: renamed from: a */
    int m23080a(int i10) {
        return m23081b() + (i10 - 1);
    }

    /* JADX INFO: renamed from: b */
    int m23081b() {
        return this.f20910a.m23065e(this.f20913d.m22988h());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < m23081b() || i10 > m23086k()) {
            return null;
        }
        return Long.valueOf(this.f20910a.m23066f(m23087l(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        m23075f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1791g.f6056k, viewGroup, false);
        }
        int iM23081b = i10 - m23081b();
        if (iM23081b >= 0) {
            C5202m c5202m = this.f20910a;
            if (iM23081b >= c5202m.f20905e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iM23081b + 1;
                textView.setTag(c5202m);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        m23078m(textView, item.longValue(), i11);
        return textView;
    }

    /* JADX INFO: renamed from: g */
    boolean m23084g(long j10) {
        throw null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f20909f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f20910a.f20904d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    boolean m23085i(long j10) {
        throw null;
    }

    /* JADX INFO: renamed from: k */
    int m23086k() {
        return (m23081b() + this.f20910a.f20905e) - 1;
    }

    /* JADX INFO: renamed from: l */
    int m23087l(int i10) {
        return (i10 - m23081b()) + 1;
    }

    /* JADX INFO: renamed from: o */
    public void m23088o(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f20911b.iterator();
        while (it.hasNext()) {
            m23079n(materialCalendarGridView, ((Long) it.next()).longValue());
        }
    }

    /* JADX INFO: renamed from: p */
    boolean m23089p(int i10) {
        return i10 >= m23081b() && i10 <= m23086k();
    }
}
