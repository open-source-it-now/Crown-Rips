package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3864o {

    /* JADX INFO: renamed from: a */
    final b f15566a;

    /* JADX INFO: renamed from: b */
    a f15567b = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f15568a = 0;

        /* JADX INFO: renamed from: b */
        int f15569b;

        /* JADX INFO: renamed from: c */
        int f15570c;

        /* JADX INFO: renamed from: d */
        int f15571d;

        /* JADX INFO: renamed from: e */
        int f15572e;

        a() {
        }

        /* JADX INFO: renamed from: a */
        void m17359a(int i10) {
            this.f15568a = i10 | this.f15568a;
        }

        /* JADX INFO: renamed from: b */
        boolean m17360b() {
            int i10 = this.f15568a;
            if ((i10 & 7) != 0 && (i10 & m17361c(this.f15571d, this.f15569b)) == 0) {
                return false;
            }
            int i11 = this.f15568a;
            if ((i11 & 112) != 0 && (i11 & (m17361c(this.f15571d, this.f15570c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f15568a;
            if ((i12 & 1792) != 0 && (i12 & (m17361c(this.f15572e, this.f15569b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f15568a;
            return (i13 & 28672) == 0 || ((m17361c(this.f15572e, this.f15570c) << 12) & i13) != 0;
        }

        /* JADX INFO: renamed from: c */
        int m17361c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        /* JADX INFO: renamed from: d */
        void m17362d() {
            this.f15568a = 0;
        }

        /* JADX INFO: renamed from: e */
        void m17363e(int i10, int i11, int i12, int i13) {
            this.f15569b = i10;
            this.f15570c = i11;
            this.f15571d = i12;
            this.f15572e = i13;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        View mo16978a(int i10);

        /* JADX INFO: renamed from: b */
        int mo16979b(View view);

        /* JADX INFO: renamed from: c */
        int mo16980c();

        /* JADX INFO: renamed from: d */
        int mo16981d();

        /* JADX INFO: renamed from: e */
        int mo16982e(View view);
    }

    C3864o(b bVar) {
        this.f15566a = bVar;
    }

    /* JADX INFO: renamed from: a */
    View m17357a(int i10, int i11, int i12, int i13) {
        int iMo16980c = this.f15566a.mo16980c();
        int iMo16981d = this.f15566a.mo16981d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewMo16978a = this.f15566a.mo16978a(i10);
            this.f15567b.m17363e(iMo16980c, iMo16981d, this.f15566a.mo16979b(viewMo16978a), this.f15566a.mo16982e(viewMo16978a));
            if (i12 != 0) {
                this.f15567b.m17362d();
                this.f15567b.m17359a(i12);
                if (this.f15567b.m17360b()) {
                    return viewMo16978a;
                }
            }
            if (i13 != 0) {
                this.f15567b.m17362d();
                this.f15567b.m17359a(i13);
                if (this.f15567b.m17360b()) {
                    view = viewMo16978a;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    boolean m17358b(View view, int i10) {
        this.f15567b.m17363e(this.f15566a.mo16980c(), this.f15566a.mo16981d(), this.f15566a.mo16979b(view), this.f15566a.mo16982e(view));
        if (i10 == 0) {
            return false;
        }
        this.f15567b.m17362d();
        this.f15567b.m17359a(i10);
        return this.f15567b.m17360b();
    }
}
