package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import kotlin.jvm.internal.Intrinsics;
import p134L1.InterfaceC1289a;
import p134L1.InterfaceC1292d;
import p243U2.C2496z;
import p243U2.InterfaceC2470A;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4371e extends AbstractC4367a implements InterfaceC1289a {

    /* JADX INFO: renamed from: k */
    private final int[] f17672k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4371e(InterfaceC1292d memoryTrimmableRegistry, C2496z poolParams, InterfaceC2470A poolStatsTracker) {
        super(memoryTrimmableRegistry, poolParams, poolStatsTracker);
        Intrinsics.checkNotNullParameter(memoryTrimmableRegistry, "memoryTrimmableRegistry");
        Intrinsics.checkNotNullParameter(poolParams, "poolParams");
        Intrinsics.checkNotNullParameter(poolStatsTracker, "poolStatsTracker");
        SparseIntArray sparseIntArray = poolParams.f8773c;
        if (sparseIntArray != null) {
            this.f17672k = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f17672k[i10] = sparseIntArray.keyAt(i10);
            }
        } else {
            this.f17672k = new int[0];
        }
        m19415t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public byte[] mo19397h(int i10) {
        return new byte[i10];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo19409l(byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int mo19412p(byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.length;
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: o */
    protected int mo19411o(int i10) {
        if (i10 <= 0) {
            throw new AbstractC4367a.b(Integer.valueOf(i10));
        }
        for (int i11 : this.f17672k) {
            if (i11 >= i10) {
                return i11;
            }
        }
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: q */
    protected int mo19413q(int i10) {
        return i10;
    }
}
