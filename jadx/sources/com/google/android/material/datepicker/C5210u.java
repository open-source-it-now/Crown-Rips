package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;
import p173O4.AbstractC1791g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5210u extends RecyclerView.AbstractC3825h {

    /* JADX INFO: renamed from: d */
    private final C5198i f20927d;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends RecyclerView.AbstractC3817D {

        /* JADX INFO: renamed from: u */
        final TextView f20928u;

        a(TextView textView) {
            super(textView);
            this.f20928u = textView;
        }
    }

    C5210u(C5198i c5198i) {
        this.f20927d = c5198i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: d */
    public int mo16826d() {
        return this.f20927d.m23035s().m22992l();
    }

    /* JADX INFO: renamed from: u */
    int m23112u(int i10) {
        return i10 - this.f20927d.m23035s().m22991k().f20903c;
    }

    /* JADX INFO: renamed from: v */
    int m23113v(int i10) {
        return this.f20927d.m23035s().m22991k().f20903c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo16832j(a aVar, int i10) {
        int iM23113v = m23113v(i10);
        aVar.f20928u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM23113v)));
        TextView textView = aVar.f20928u;
        textView.setContentDescription(AbstractC5194e.m23006e(textView.getContext(), iM23113v));
        C5192c c5192cM23036t = this.f20927d.m23036t();
        if (AbstractC5209t.m23106g().get(1) == iM23113v) {
            C5191b c5191b = c5192cM23036t.f20813f;
        } else {
            C5191b c5191b2 = c5192cM23036t.f20811d;
        }
        this.f20927d.m23038v();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3825h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public a mo16834l(ViewGroup viewGroup, int i10) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1791g.f6061p, viewGroup, false));
    }
}
