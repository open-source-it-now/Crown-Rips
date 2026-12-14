package com.google.android.material.appbar;

import android.view.View;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: com.google.android.material.appbar.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5143d {

    /* JADX INFO: renamed from: a */
    private final View f20386a;

    /* JADX INFO: renamed from: b */
    private int f20387b;

    /* JADX INFO: renamed from: c */
    private int f20388c;

    /* JADX INFO: renamed from: d */
    private int f20389d;

    /* JADX INFO: renamed from: e */
    private int f20390e;

    /* JADX INFO: renamed from: f */
    private boolean f20391f = true;

    /* JADX INFO: renamed from: g */
    private boolean f20392g = true;

    public C5143d(View view) {
        this.f20386a = view;
    }

    /* JADX INFO: renamed from: a */
    void m22413a() {
        View view = this.f20386a;
        AbstractC1618W.m6080T(view, this.f20389d - (view.getTop() - this.f20387b));
        View view2 = this.f20386a;
        AbstractC1618W.m6079S(view2, this.f20390e - (view2.getLeft() - this.f20388c));
    }

    /* JADX INFO: renamed from: b */
    public int m22414b() {
        return this.f20389d;
    }

    /* JADX INFO: renamed from: c */
    void m22415c() {
        this.f20387b = this.f20386a.getTop();
        this.f20388c = this.f20386a.getLeft();
    }

    /* JADX INFO: renamed from: d */
    public boolean m22416d(int i10) {
        if (!this.f20392g || this.f20390e == i10) {
            return false;
        }
        this.f20390e = i10;
        m22413a();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m22417e(int i10) {
        if (!this.f20391f || this.f20389d == i10) {
            return false;
        }
        this.f20389d = i10;
        m22413a();
        return true;
    }
}
