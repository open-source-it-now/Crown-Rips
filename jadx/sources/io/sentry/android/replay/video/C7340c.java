package io.sentry.android.replay.video;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.android.replay.util.C7333n;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: io.sentry.android.replay.video.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7340c {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28877a;

    /* JADX INFO: renamed from: b */
    private final C7338a f28878b;

    /* JADX INFO: renamed from: c */
    private final Function0 f28879c;

    /* JADX INFO: renamed from: d */
    private final Lazy f28880d;

    /* JADX INFO: renamed from: e */
    private final MediaCodec f28881e;

    /* JADX INFO: renamed from: f */
    private final Lazy f28882f;

    /* JADX INFO: renamed from: g */
    private final MediaCodec.BufferInfo f28883g;

    /* JADX INFO: renamed from: h */
    private final C7339b f28884h;

    /* JADX INFO: renamed from: i */
    private Surface f28885i;

    /* JADX INFO: renamed from: io.sentry.android.replay.video.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f28886a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10 = false;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                String name = mediaCodecInfo.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.m34864Q(name, "c2.exynos", false, 2, null)) {
                    z10 = true;
                    break;
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.video.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFormat invoke() {
            int iM31821a = C7340c.this.m31838g().m31821a();
            try {
                MediaCodecInfo.VideoCapabilities videoCapabilities = C7340c.this.m31837e().getCodecInfo().getCapabilitiesForType(C7340c.this.m31838g().m31824d()).getVideoCapabilities();
                if (!videoCapabilities.getBitrateRange().contains(Integer.valueOf(iM31821a))) {
                    C7340c.this.m31839h().getLogger().mo30530c(EnumC7422f3.DEBUG, "Encoder doesn't support the provided bitRate: " + iM31821a + ", the value will be clamped to the closest one", new Object[0]);
                    Object objClamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(iM31821a));
                    Intrinsics.checkNotNullExpressionValue(objClamp, "clamp(...)");
                    iM31821a = ((Number) objClamp).intValue();
                }
            } catch (Throwable th) {
                C7340c.this.m31839h().getLogger().mo30529b(EnumC7422f3.DEBUG, "Could not retrieve MediaCodec info", th);
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(C7340c.this.m31838g().m31824d(), C7340c.this.m31838g().m31826f(), C7340c.this.m31838g().m31825e());
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", iM31821a);
            mediaFormatCreateVideoFormat.setFloat("frame-rate", C7340c.this.m31838g().m31823c());
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 6);
            return mediaFormatCreateVideoFormat;
        }
    }

    public C7340c(C7725w3 options, C7338a muxerConfig, Function0 function0) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(muxerConfig, "muxerConfig");
        this.f28877a = options;
        this.f28878b = muxerConfig;
        this.f28879c = function0;
        EnumC8205j enumC8205j = EnumC8205j.NONE;
        this.f28880d = AbstractC8202g.m35229b(enumC8205j, a.f28886a);
        MediaCodec mediaCodecCreateByCodecName = m31833d() ? MediaCodec.createByCodecName("c2.android.avc.encoder") : MediaCodec.createEncoderByType(muxerConfig.m31824d());
        Intrinsics.m34619d(mediaCodecCreateByCodecName);
        this.f28881e = mediaCodecCreateByCodecName;
        this.f28882f = AbstractC8202g.m35229b(enumC8205j, new b());
        this.f28883g = new MediaCodec.BufferInfo();
        String absolutePath = muxerConfig.m31822b().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.f28884h = new C7339b(absolutePath, muxerConfig.m31823c());
    }

    /* JADX INFO: renamed from: a */
    private final void m31832a(boolean z10) {
        ByteBuffer byteBuffer;
        if (this.f28877a.getSessionReplay().m33699u()) {
            this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: drainCodec(" + z10 + ')', new Object[0]);
        }
        if (z10) {
            if (this.f28877a.getSessionReplay().m33699u()) {
                this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            this.f28881e.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = this.f28881e.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = this.f28881e.dequeueOutputBuffer(this.f28883g, 100000L);
            if (iDequeueOutputBuffer == -1) {
                if (!z10) {
                    return;
                }
                if (this.f28877a.getSessionReplay().m33699u()) {
                    this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.f28881e.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this.f28884h.m31828b()) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat outputFormat = this.f28881e.getOutputFormat();
                Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                if (this.f28877a.getSessionReplay().m33699u()) {
                    this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                }
                this.f28884h.m31831e(outputFormat);
            } else if (iDequeueOutputBuffer < 0) {
                if (this.f28877a.getSessionReplay().m33699u()) {
                    this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer, new Object[0]);
                }
            } else {
                if (outputBuffers == null || (byteBuffer = outputBuffers[iDequeueOutputBuffer]) == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                if ((this.f28883g.flags & 2) != 0) {
                    if (this.f28877a.getSessionReplay().m33699u()) {
                        this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                    }
                    this.f28883g.size = 0;
                }
                if (this.f28883g.size != 0) {
                    if (!this.f28884h.m31828b()) {
                        throw new RuntimeException("muxer hasn't started");
                    }
                    this.f28884h.m31829c(byteBuffer, this.f28883g);
                    if (this.f28877a.getSessionReplay().m33699u()) {
                        this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: sent " + this.f28883g.size + " bytes to muxer", new Object[0]);
                    }
                }
                this.f28881e.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.f28883g.flags & 4) != 0) {
                    if (this.f28877a.getSessionReplay().m33699u()) {
                        if (z10) {
                            this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                            return;
                        } else {
                            this.f28877a.getLogger().mo30530c(EnumC7422f3.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m31833d() {
        return ((Boolean) this.f28880d.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    private final MediaFormat m31834f() {
        return (MediaFormat) this.f28882f.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX INFO: renamed from: b */
    public final void m31835b(Bitmap image) {
        Surface surface;
        Canvas canvasLockCanvas;
        Intrinsics.checkNotNullParameter(image, "image");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.m34860O(MANUFACTURER, "xiaomi", true)) {
            surface = this.f28885i;
            if (surface != null) {
                canvasLockCanvas = surface.lockCanvas(null);
            } else {
                canvasLockCanvas = null;
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            if (StringsKt.m34860O(MANUFACTURER, "motorola", true)) {
                surface = this.f28885i;
                if (surface != null) {
                    canvasLockCanvas = surface.lockCanvas(null);
                } else {
                    canvasLockCanvas = null;
                }
            } else {
                C7333n c7333n = C7333n.f28853a;
                C7333n.a aVar = C7333n.a.SOC_MANUFACTURER;
                if (StringsKt.m35022w(C7333n.m31799b(c7333n, aVar, null, 2, null), "spreadtrum", true) || StringsKt.m35022w(C7333n.m31799b(c7333n, aVar, null, 2, null), "unisoc", true)) {
                    surface = this.f28885i;
                    if (surface != null) {
                        canvasLockCanvas = surface.lockCanvas(null);
                    } else {
                        canvasLockCanvas = null;
                    }
                } else {
                    Surface surface2 = this.f28885i;
                    if (surface2 != null) {
                        canvasLockCanvas = surface2.lockHardwareCanvas();
                    } else {
                        canvasLockCanvas = null;
                    }
                }
            }
        }
        if (canvasLockCanvas != null) {
            canvasLockCanvas.drawBitmap(image, 0.0f, 0.0f, (Paint) null);
        }
        Surface surface3 = this.f28885i;
        if (surface3 != null) {
            surface3.unlockCanvasAndPost(canvasLockCanvas);
        }
        m31832a(false);
    }

    /* JADX INFO: renamed from: c */
    public final long m31836c() {
        return this.f28884h.m31827a();
    }

    /* JADX INFO: renamed from: e */
    public final MediaCodec m31837e() {
        return this.f28881e;
    }

    /* JADX INFO: renamed from: g */
    public final C7338a m31838g() {
        return this.f28878b;
    }

    /* JADX INFO: renamed from: h */
    public final C7725w3 m31839h() {
        return this.f28877a;
    }

    /* JADX INFO: renamed from: i */
    public final void m31840i() {
        try {
            Function0 function0 = this.f28879c;
            if (function0 != null) {
                function0.invoke();
            }
            m31832a(true);
            this.f28881e.stop();
            this.f28881e.release();
            Surface surface = this.f28885i;
            if (surface != null) {
                surface.release();
            }
            this.f28884h.m31830d();
        } catch (Throwable th) {
            this.f28877a.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to properly release video encoder", th);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m31841j() {
        this.f28881e.configure(m31834f(), (Surface) null, (MediaCrypto) null, 1);
        this.f28885i = this.f28881e.createInputSurface();
        this.f28881e.start();
        m31832a(false);
    }

    public /* synthetic */ C7340c(C7725w3 c7725w3, C7338a c7338a, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7725w3, c7338a, (i10 & 4) != 0 ? null : function0);
    }
}
