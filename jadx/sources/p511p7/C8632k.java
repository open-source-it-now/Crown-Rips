package p511p7;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: p7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8632k implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8626e f32467a;

    /* JADX INFO: renamed from: b */
    private int f32468b;

    public C8632k(InterfaceC8626e typedArray) {
        Intrinsics.checkNotNullParameter(typedArray, "typedArray");
        this.f32467a = typedArray;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f32468b < this.f32467a.mo26899e();
    }

    @Override // java.util.Iterator
    public Object next() {
        InterfaceC8626e interfaceC8626e = this.f32467a;
        int i10 = this.f32468b;
        this.f32468b = i10 + 1;
        return interfaceC8626e.get(i10);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
