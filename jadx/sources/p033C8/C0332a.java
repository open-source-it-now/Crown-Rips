package p033C8;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7974q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0332a extends AbstractC7974q {

    /* JADX INFO: renamed from: a */
    private final int f1278a;

    /* JADX INFO: renamed from: b */
    private final int f1279b;

    /* JADX INFO: renamed from: c */
    private boolean f1280c;

    /* JADX INFO: renamed from: d */
    private int f1281d;

    public C0332a(char c10, char c11, int i10) {
        this.f1278a = i10;
        this.f1279b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? Intrinsics.m34621f(c10, c11) >= 0 : Intrinsics.m34621f(c10, c11) <= 0) {
            z10 = true;
        }
        this.f1280c = z10;
        this.f1281d = z10 ? c10 : c11;
    }

    @Override // kotlin.collections.AbstractC7974q
    /* JADX INFO: renamed from: d */
    public char mo1239d() {
        int i10 = this.f1281d;
        if (i10 != this.f1279b) {
            this.f1281d = this.f1278a + i10;
        } else {
            if (!this.f1280c) {
                throw new NoSuchElementException();
            }
            this.f1280c = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1280c;
    }
}
