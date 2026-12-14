package okio;

import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8566y {

    /* JADX INFO: renamed from: a */
    public int f32319a;

    /* JADX INFO: renamed from: b */
    public C8547f[] f32320b = new C8547f[8];

    /* JADX INFO: renamed from: c */
    private final void m37070c(int i10, C8547f c8547f) {
        C8547f c8547f2;
        while (true) {
            int i11 = i10 << 1;
            int i12 = i11 + 1;
            int i13 = this.f32319a;
            if (i12 > i13) {
                if (i11 > i13) {
                    break;
                }
                c8547f2 = this.f32320b[i11];
                Intrinsics.m34619d(c8547f2);
            } else {
                c8547f2 = this.f32320b[i11];
                Intrinsics.m34619d(c8547f2);
                C8547f c8547f3 = this.f32320b[i12];
                Intrinsics.m34619d(c8547f3);
                if (Intrinsics.m34622g(0L, c8547f3.timeoutNanos() - c8547f2.timeoutNanos()) >= 0) {
                    c8547f2 = c8547f3;
                }
            }
            if (Intrinsics.m34622g(0L, c8547f2.timeoutNanos() - c8547f.timeoutNanos()) <= 0) {
                break;
            }
            int i14 = c8547f2.index;
            c8547f2.index = i10;
            this.f32320b[i10] = c8547f2;
            i10 = i14;
        }
        this.f32320b[i10] = c8547f;
        c8547f.index = i10;
    }

    /* JADX INFO: renamed from: d */
    private final void m37071d(int i10, C8547f c8547f) {
        while (true) {
            int i11 = i10 >> 1;
            if (i11 == 0) {
                break;
            }
            C8547f c8547f2 = this.f32320b[i11];
            Intrinsics.m34619d(c8547f2);
            if (Intrinsics.m34622g(0L, c8547f.timeoutNanos() - c8547f2.timeoutNanos()) <= 0) {
                break;
            }
            c8547f2.index = i10;
            this.f32320b[i10] = c8547f2;
            i10 = i11;
        }
        this.f32320b[i10] = c8547f;
        c8547f.index = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m37072a(C8547f node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = this.f32319a + 1;
        this.f32319a = i10;
        C8547f[] c8547fArr = this.f32320b;
        if (i10 == c8547fArr.length) {
            C8547f[] c8547fArr2 = new C8547f[i10 * 2];
            AbstractC7967j.m34415k(c8547fArr, c8547fArr2, 0, 0, 0, 14, null);
            this.f32320b = c8547fArr2;
        }
        m37071d(i10, node);
    }

    /* JADX INFO: renamed from: b */
    public final C8547f m37073b() {
        return this.f32320b[1];
    }

    /* JADX INFO: renamed from: e */
    public final void m37074e(C8547f node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = node.index;
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = this.f32319a;
        C8547f c8547f = this.f32320b[i11];
        Intrinsics.m34619d(c8547f);
        node.index = -1;
        this.f32320b[i11] = null;
        this.f32319a = i11 - 1;
        if (node == c8547f) {
            return;
        }
        int iM34622g = Intrinsics.m34622g(0L, c8547f.timeoutNanos() - node.timeoutNanos());
        if (iM34622g == 0) {
            this.f32320b[i10] = c8547f;
            c8547f.index = i10;
        } else if (iM34622g < 0) {
            m37070c(i10, c8547f);
        } else {
            m37071d(i10, c8547f);
        }
    }
}
