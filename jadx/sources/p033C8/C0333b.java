package p033C8;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7941I;

/* JADX INFO: renamed from: C8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0333b extends AbstractC7941I {

    /* JADX INFO: renamed from: a */
    private final int f1282a;

    /* JADX INFO: renamed from: b */
    private final int f1283b;

    /* JADX INFO: renamed from: c */
    private boolean f1284c;

    /* JADX INFO: renamed from: d */
    private int f1285d;

    public C0333b(int i10, int i11, int i12) {
        this.f1282a = i12;
        this.f1283b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f1284c = z10;
        this.f1285d = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1284c;
    }

    @Override // kotlin.collections.AbstractC7941I
    public int nextInt() {
        int i10 = this.f1285d;
        if (i10 != this.f1283b) {
            this.f1285d = this.f1282a + i10;
            return i10;
        }
        if (!this.f1284c) {
            throw new NoSuchElementException();
        }
        this.f1284c = false;
        return i10;
    }
}
