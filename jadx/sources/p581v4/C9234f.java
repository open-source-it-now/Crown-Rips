package p581v4;

import android.content.Context;

/* JADX INFO: renamed from: v4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9234f implements InterfaceC9237i {

    /* JADX INFO: renamed from: a */
    private final Context f34737a;

    /* JADX INFO: renamed from: b */
    private final C9229a f34738b;

    /* JADX INFO: renamed from: c */
    private final int f34739c;

    public C9234f(Context context, int i10) {
        this.f34737a = context;
        this.f34739c = i10;
        C9229a c9229a = new C9229a(5);
        this.f34738b = c9229a;
        c9229a.m39641a(context.getApplicationInfo().sourceDir);
    }

    @Override // p581v4.InterfaceC9237i
    public InterfaceC9236h get() {
        return new C9233e(new C9235g(this.f34737a, this.f34738b), new C9230b(this.f34737a, this.f34738b), new C9240l(), new C9231c(this.f34737a), new C9238j(this.f34739c), new C9232d(), new C9239k(), new C9240l());
    }
}
