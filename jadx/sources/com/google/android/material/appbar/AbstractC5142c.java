package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.appbar.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5142c extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: a */
    private C5143d f20383a;

    /* JADX INFO: renamed from: b */
    private int f20384b;

    /* JADX INFO: renamed from: c */
    private int f20385c;

    public AbstractC5142c() {
        this.f20384b = 0;
        this.f20385c = 0;
    }

    /* JADX INFO: renamed from: E */
    public int mo22390E() {
        C5143d c5143d = this.f20383a;
        if (c5143d != null) {
            return c5143d.m22414b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: F */
    protected void mo22408F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.m14354G(view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        mo22408F(coordinatorLayout, view, i10);
        if (this.f20383a == null) {
            this.f20383a = new C5143d(view);
        }
        this.f20383a.m22415c();
        this.f20383a.m22413a();
        int i11 = this.f20384b;
        if (i11 != 0) {
            this.f20383a.m22417e(i11);
            this.f20384b = 0;
        }
        int i12 = this.f20385c;
        if (i12 == 0) {
            return true;
        }
        this.f20383a.m22416d(i12);
        this.f20385c = 0;
        return true;
    }

    public AbstractC5142c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20384b = 0;
        this.f20385c = 0;
    }
}
