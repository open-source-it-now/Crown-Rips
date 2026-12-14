package io.sentry.android.replay.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.video.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7339b {

    /* JADX INFO: renamed from: a */
    private final long f28871a;

    /* JADX INFO: renamed from: b */
    private final MediaMuxer f28872b;

    /* JADX INFO: renamed from: c */
    private boolean f28873c;

    /* JADX INFO: renamed from: d */
    private int f28874d;

    /* JADX INFO: renamed from: e */
    private int f28875e;

    /* JADX INFO: renamed from: f */
    private long f28876f;

    public C7339b(String path, float f10) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f28871a = (long) (TimeUnit.SECONDS.toMicros(1L) / f10);
        this.f28872b = new MediaMuxer(path, 0);
    }

    /* JADX INFO: renamed from: a */
    public long m31827a() {
        if (this.f28875e == 0) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.convert(this.f28876f + this.f28871a, TimeUnit.MICROSECONDS);
    }

    /* JADX INFO: renamed from: b */
    public boolean m31828b() {
        return this.f28873c;
    }

    /* JADX INFO: renamed from: c */
    public void m31829c(ByteBuffer encodedData, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.checkNotNullParameter(encodedData, "encodedData");
        Intrinsics.checkNotNullParameter(bufferInfo, "bufferInfo");
        long j10 = this.f28871a;
        int i10 = this.f28875e;
        this.f28875e = i10 + 1;
        long j11 = j10 * ((long) i10);
        this.f28876f = j11;
        bufferInfo.presentationTimeUs = j11;
        this.f28872b.writeSampleData(this.f28874d, encodedData, bufferInfo);
    }

    /* JADX INFO: renamed from: d */
    public void m31830d() {
        this.f28872b.stop();
        this.f28872b.release();
    }

    /* JADX INFO: renamed from: e */
    public void m31831e(MediaFormat videoFormat) {
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        this.f28874d = this.f28872b.addTrack(videoFormat);
        this.f28872b.start();
        this.f28873c = true;
    }
}
