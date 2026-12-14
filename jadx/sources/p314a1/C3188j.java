package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p217S0.EnumC2251M;
import p241U0.C2457l;
import p241U0.InterfaceC2448c;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: a1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3188j implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11379a;

    /* JADX INFO: renamed from: b */
    private final a f11380b;

    /* JADX INFO: renamed from: c */
    private final boolean f11381c;

    /* JADX INFO: renamed from: a1.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: b */
        public static a m12394b(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public C3188j(String str, a aVar, boolean z10) {
        this.f11379a = str;
        this.f11380b = aVar;
        this.f11381c = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        if (c2250l.m8781h0(EnumC2251M.MergePathsApi19)) {
            return new C2457l(this);
        }
        AbstractC6407e.m27306c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m12390b() {
        return this.f11380b;
    }

    /* JADX INFO: renamed from: c */
    public String m12391c() {
        return this.f11379a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12392d() {
        return this.f11381c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f11380b + '}';
    }
}
