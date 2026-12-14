package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C3856g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.datepicker.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5207r extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.google.android.material.datepicker.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C3856g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C3856g
        /* JADX INFO: renamed from: v */
        protected float mo17289v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    AbstractC5207r(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M1 */
    public void mo16577M1(RecyclerView recyclerView, RecyclerView.C3814A c3814a, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.m17064p(i10);
        m16911N1(aVar);
    }
}
