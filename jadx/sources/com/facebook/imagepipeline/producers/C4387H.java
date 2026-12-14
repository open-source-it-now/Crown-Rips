package com.facebook.imagepipeline.producers;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p134L1.InterfaceC1297i;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4387H extends AbstractC4391L {

    /* JADX INFO: renamed from: d */
    public static final a f17747d = new a(null);

    /* JADX INFO: renamed from: c */
    private final AssetManager f17748c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.H$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m19515b(C2807b c2807b) {
            String path = c2807b.m10936v().getPath();
            Intrinsics.m34619d(path);
            String strSubstring = path.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4387H(Executor executor, InterfaceC1297i pooledByteBufferFactory, AssetManager assetManager) {
        super(executor, pooledByteBufferFactory);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(pooledByteBufferFactory, "pooledByteBufferFactory");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.f17748c = assetManager;
    }

    /* JADX INFO: renamed from: g */
    private final int m19511g(C2807b c2807b) {
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        try {
            assetFileDescriptorOpenFd = this.f17748c.openFd(f17747d.m19515b(c2807b));
            int length = (int) assetFileDescriptorOpenFd.getLength();
            try {
                assetFileDescriptorOpenFd.close();
                return length;
            } catch (IOException unused) {
                return length;
            }
        } catch (IOException unused2) {
            if (assetFileDescriptorOpenFd != null) {
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused3) {
                }
            }
            return -1;
        } catch (Throwable th) {
            if (assetFileDescriptorOpenFd != null) {
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m19524e(this.f17748c.open(f17747d.m19515b(imageRequest), 2), m19511g(imageRequest));
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "LocalAssetFetchProducer";
    }
}
