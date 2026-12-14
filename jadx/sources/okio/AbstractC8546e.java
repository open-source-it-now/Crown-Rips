package okio;

import com.facebook.imageutils.JfifUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p323aa.AbstractC3242b;

/* JADX INFO: renamed from: okio.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8546e {

    /* JADX INFO: renamed from: a */
    private static final C8549h.a f32271a = new C8549h.a();

    /* JADX INFO: renamed from: b */
    private static final int f32272b = -1234567890;

    /* JADX INFO: renamed from: a */
    public static final boolean m36921a(byte[] a10, int i10, byte[] b10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m36922b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m36923c() {
        return f32272b;
    }

    /* JADX INFO: renamed from: d */
    public static final C8549h.a m36924d() {
        return f32271a;
    }

    /* JADX INFO: renamed from: e */
    public static final int m36925e(C8552k c8552k, int i10) {
        Intrinsics.checkNotNullParameter(c8552k, "<this>");
        return i10 == f32272b ? c8552k.m37013x() : i10;
    }

    /* JADX INFO: renamed from: f */
    public static final int m36926f(byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i10 == f32272b ? bArr.length : i10;
    }

    /* JADX INFO: renamed from: g */
    public static final C8549h.a m36927g(C8549h.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return unsafeCursor == f32271a ? new C8549h.a() : unsafeCursor;
    }

    /* JADX INFO: renamed from: h */
    public static final int m36928h(int i10) {
        return ((i10 & JfifUtil.MARKER_FIRST_BYTE) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    /* JADX INFO: renamed from: i */
    public static final short m36929i(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }

    /* JADX INFO: renamed from: j */
    public static final String m36930j(byte b10) {
        return StringsKt.m35016q(new char[]{AbstractC3242b.m12575d()[(b10 >> 4) & 15], AbstractC3242b.m12575d()[b10 & 15]});
    }

    /* JADX INFO: renamed from: k */
    public static final String m36931k(int i10) {
        if (i10 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {AbstractC3242b.m12575d()[(i10 >> 28) & 15], AbstractC3242b.m12575d()[(i10 >> 24) & 15], AbstractC3242b.m12575d()[(i10 >> 20) & 15], AbstractC3242b.m12575d()[(i10 >> 16) & 15], AbstractC3242b.m12575d()[(i10 >> 12) & 15], AbstractC3242b.m12575d()[(i10 >> 8) & 15], AbstractC3242b.m12575d()[(i10 >> 4) & 15], AbstractC3242b.m12575d()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return StringsKt.m35017r(cArr, i11, 8);
    }
}
