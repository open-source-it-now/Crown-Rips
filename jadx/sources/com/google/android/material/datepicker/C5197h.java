package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1792h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5197h extends BaseAdapter {

    /* JADX INFO: renamed from: d */
    private static final int f20817d = 4;

    /* JADX INFO: renamed from: a */
    private final Calendar f20818a;

    /* JADX INFO: renamed from: b */
    private final int f20819b;

    /* JADX INFO: renamed from: c */
    private final int f20820c;

    public C5197h() {
        Calendar calendarM23108i = AbstractC5209t.m23108i();
        this.f20818a = calendarM23108i;
        this.f20819b = calendarM23108i.getMaximum(7);
        this.f20820c = calendarM23108i.getFirstDayOfWeek();
    }

    /* JADX INFO: renamed from: b */
    private int m23014b(int i10) {
        int i11 = i10 + this.f20820c;
        int i12 = this.f20819b;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f20819b) {
            return null;
        }
        return Integer.valueOf(m23014b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f20819b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1791g.f6057l, viewGroup, false);
        }
        this.f20818a.set(7, m23014b(i10));
        textView.setText(this.f20818a.getDisplayName(7, f20817d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(AbstractC1792h.f6075l), this.f20818a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C5197h(int i10) {
        Calendar calendarM23108i = AbstractC5209t.m23108i();
        this.f20818a = calendarM23108i;
        this.f20819b = calendarM23108i.getMaximum(7);
        this.f20820c = i10;
    }
}
