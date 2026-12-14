package androidx.core.util;

import kotlin.jvm.internal.Intrinsics;
import p144M.InterfaceC1453d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool implements InterfaceC1453d {

    /* JADX INFO: renamed from: a */
    private final Object[] f14004a;

    /* JADX INFO: renamed from: b */
    private int f14005b;

    public Pools$SimplePool(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f14004a = new Object[i10];
    }

    /* JADX INFO: renamed from: c */
    private final boolean m14646c(Object obj) {
        int i10 = this.f14005b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f14004a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // p144M.InterfaceC1453d
    /* JADX INFO: renamed from: a */
    public boolean mo4846a(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (m14646c(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f14005b;
        Object[] objArr = this.f14004a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f14005b = i10 + 1;
        return true;
    }

    @Override // p144M.InterfaceC1453d
    /* JADX INFO: renamed from: b */
    public Object mo4847b() {
        int i10 = this.f14005b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f14004a[i11];
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f14004a[i11] = null;
        this.f14005b--;
        return obj;
    }
}
