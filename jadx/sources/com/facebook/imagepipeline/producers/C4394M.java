package com.facebook.imagepipeline.producers;

import java.io.FileInputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p134L1.InterfaceC1297i;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4394M extends AbstractC4391L {

    /* JADX INFO: renamed from: c */
    public static final a f17774c = new a(null);

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4394M(Executor executor, InterfaceC1297i pooledByteBufferFactory) {
        super(executor, pooledByteBufferFactory);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(pooledByteBufferFactory, "pooledByteBufferFactory");
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m19524e(new FileInputStream(imageRequest.m10935u().toString()), (int) imageRequest.m10935u().length());
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "LocalFileFetchProducer";
    }
}
