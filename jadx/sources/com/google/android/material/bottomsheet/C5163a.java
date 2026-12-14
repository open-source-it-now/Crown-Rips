package com.google.android.material.bottomsheet;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import p156N.C1643k0;
import p156N.C1669x0;
import p185P4.AbstractC1910a;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5163a extends C1643k0.b {

    /* JADX INFO: renamed from: c */
    private final View f20538c;

    /* JADX INFO: renamed from: d */
    private int f20539d;

    /* JADX INFO: renamed from: e */
    private int f20540e;

    /* JADX INFO: renamed from: f */
    private final int[] f20541f;

    public C5163a(View view) {
        super(0);
        this.f20541f = new int[2];
        this.f20538c = view;
    }

    @Override // p156N.C1643k0.b
    /* JADX INFO: renamed from: b */
    public void mo6316b(C1643k0 c1643k0) {
        this.f20538c.setTranslationY(0.0f);
    }

    @Override // p156N.C1643k0.b
    /* JADX INFO: renamed from: c */
    public void mo6317c(C1643k0 c1643k0) {
        this.f20538c.getLocationOnScreen(this.f20541f);
        this.f20539d = this.f20541f[1];
    }

    @Override // p156N.C1643k0.b
    /* JADX INFO: renamed from: d */
    public C1669x0 mo6318d(C1669x0 c1669x0, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1643k0 c1643k0 = (C1643k0) it.next();
            if ((c1643k0.m6309c() & C1669x0.o.m6457c()) != 0) {
                this.f20538c.setTranslationY(AbstractC1910a.m7386c(this.f20540e, 0, c1643k0.m6308b()));
                break;
            }
        }
        return c1669x0;
    }

    @Override // p156N.C1643k0.b
    /* JADX INFO: renamed from: e */
    public C1643k0.a mo6319e(C1643k0 c1643k0, C1643k0.a aVar) {
        this.f20538c.getLocationOnScreen(this.f20541f);
        int i10 = this.f20539d - this.f20541f[1];
        this.f20540e = i10;
        this.f20538c.setTranslationY(i10);
        return aVar;
    }
}
