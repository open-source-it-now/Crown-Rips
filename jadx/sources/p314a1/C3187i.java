package p314a1;

import p301Z0.C3104d;
import p301Z0.C3108h;

/* JADX INFO: renamed from: a1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3187i {

    /* JADX INFO: renamed from: a */
    private final a f11370a;

    /* JADX INFO: renamed from: b */
    private final C3108h f11371b;

    /* JADX INFO: renamed from: c */
    private final C3104d f11372c;

    /* JADX INFO: renamed from: d */
    private final boolean f11373d;

    /* JADX INFO: renamed from: a1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public C3187i(a aVar, C3108h c3108h, C3104d c3104d, boolean z10) {
        this.f11370a = aVar;
        this.f11371b = c3108h;
        this.f11372c = c3104d;
        this.f11373d = z10;
    }

    /* JADX INFO: renamed from: a */
    public a m12385a() {
        return this.f11370a;
    }

    /* JADX INFO: renamed from: b */
    public C3108h m12386b() {
        return this.f11371b;
    }

    /* JADX INFO: renamed from: c */
    public C3104d m12387c() {
        return this.f11372c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12388d() {
        return this.f11373d;
    }
}
