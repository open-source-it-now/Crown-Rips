package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p134L1.InterfaceC1297i;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4418f0 extends AbstractC4391L {

    /* JADX INFO: renamed from: d */
    public static final a f17873d = new a(null);

    /* JADX INFO: renamed from: c */
    private final ContentResolver f17874c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.f0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4418f0(Executor executor, InterfaceC1297i pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(pooledByteBufferFactory, "pooledByteBufferFactory");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.f17874c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b imageRequest) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        InputStream inputStreamOpenInputStream = this.f17874c.openInputStream(imageRequest.m10936v());
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException("ContentResolver returned null InputStream");
        }
        C2141k c2141kM19524e = m19524e(inputStreamOpenInputStream, -1);
        Intrinsics.checkNotNullExpressionValue(c2141kM19524e, "getEncodedImage(...)");
        return c2141kM19524e;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "QualifiedResourceFetchProducer";
    }
}
