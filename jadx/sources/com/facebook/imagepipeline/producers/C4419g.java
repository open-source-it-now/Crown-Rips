package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p014B1.InterfaceC0123d;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4419g extends C4423i {

    /* JADX INFO: renamed from: d */
    public static final a f17875d = new a(null);

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4419g(InterfaceC1208x memoryCache, InterfaceC1195k cacheKeyFactory, InterfaceC4408a0 inputProducer) {
        super(memoryCache, cacheKeyFactory, inputProducer);
        Intrinsics.checkNotNullParameter(memoryCache, "memoryCache");
        Intrinsics.checkNotNullParameter(cacheKeyFactory, "cacheKeyFactory");
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
    }

    @Override // com.facebook.imagepipeline.producers.C4423i
    /* JADX INFO: renamed from: d */
    protected String mo19679d() {
        return "pipe_ui";
    }

    @Override // com.facebook.imagepipeline.producers.C4423i
    /* JADX INFO: renamed from: e */
    protected String mo19680e() {
        return "BitmapMemoryCacheGetProducer";
    }

    @Override // com.facebook.imagepipeline.producers.C4423i
    /* JADX INFO: renamed from: g */
    protected InterfaceC4433n mo19681g(InterfaceC4433n consumer, InterfaceC0123d cacheKey, boolean z10) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        return consumer;
    }
}
