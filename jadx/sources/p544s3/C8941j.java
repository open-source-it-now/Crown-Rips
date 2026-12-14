package p544s3;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p605x3.C9327a;

/* JADX INFO: renamed from: s3.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8941j extends AbstractC8936e {

    /* JADX INFO: renamed from: l */
    public static final a f33512l = new a(null);

    /* JADX INFO: renamed from: e */
    private long f33513e;

    /* JADX INFO: renamed from: f */
    private double[] f33514f;

    /* JADX INFO: renamed from: g */
    private double f33515g;

    /* JADX INFO: renamed from: h */
    private double f33516h;

    /* JADX INFO: renamed from: i */
    private int f33517i;

    /* JADX INFO: renamed from: j */
    private int f33518j;

    /* JADX INFO: renamed from: k */
    private int f33519k;

    /* JADX INFO: renamed from: s3.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8941j(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f33513e = -1L;
        this.f33514f = new double[0];
        this.f33517i = 1;
        this.f33518j = 1;
        mo38218a(config);
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: a */
    public void mo38218a(ReadableMap config) {
        int size;
        Intrinsics.checkNotNullParameter(config, "config");
        ReadableArray array = config.getArray("frames");
        if (array != null && this.f33514f.length != (size = array.size())) {
            double[] dArr = new double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = array.getDouble(i10);
            }
            this.f33514f = dArr;
        }
        this.f33515g = (config.hasKey("toValue") && config.getType("toValue") == ReadableType.Number) ? config.getDouble("toValue") : 0.0d;
        int i11 = (config.hasKey("iterations") && config.getType("iterations") == ReadableType.Number) ? config.getInt("iterations") : 1;
        this.f33517i = i11;
        this.f33518j = 1;
        this.f33485a = i11 == 0;
        this.f33513e = -1L;
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: b */
    public void mo38219b(long j10) {
        double d10;
        C8957z c8957z = this.f33486b;
        if (c8957z == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        if (this.f33513e < 0) {
            this.f33513e = j10;
            if (this.f33518j == 1) {
                this.f33516h = c8957z.f33603f;
            }
        }
        int iRound = (int) Math.round(((j10 - this.f33513e) / ((long) 1000000)) / 16.666666666666668d);
        if (iRound < 0) {
            String str = "Calculated frame index should never be lower than 0. Called with frameTimeNanos " + j10 + " and mStartFrameTimeNanos " + this.f33513e;
            if (C9327a.f34962b) {
                throw new IllegalStateException(str.toString());
            }
            if (this.f33519k < 100) {
                AbstractC1026a.m3944F("ReactNative", str);
                this.f33519k++;
                return;
            }
            return;
        }
        if (this.f33485a) {
            return;
        }
        double[] dArr = this.f33514f;
        if (iRound >= dArr.length - 1) {
            int i10 = this.f33517i;
            if (i10 == -1 || this.f33518j < i10) {
                double d11 = this.f33516h;
                d10 = (dArr[dArr.length - 1] * (this.f33515g - d11)) + d11;
                this.f33513e = -1L;
                this.f33518j++;
            } else {
                d10 = this.f33515g;
                this.f33485a = true;
            }
        } else {
            double d12 = this.f33516h;
            d10 = (dArr[iRound] * (this.f33515g - d12)) + d12;
        }
        c8957z.f33603f = d10;
    }
}
