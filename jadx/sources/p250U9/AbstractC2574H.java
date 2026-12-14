package p250U9;

import com.google.android.gms.common.api.Api;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: U9.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2574H {
    /* JADX INFO: renamed from: a */
    public static final int m10012a(String str, int i10, int i11, int i12) {
        return (int) AbstractC2572F.m10004c(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public static final long m10013b(String str, long j10, long j11, long j12) {
        String strM10005d = AbstractC2572F.m10005d(str);
        if (strM10005d == null) {
            return j10;
        }
        Long lO = StringsKt.m34841o(strM10005d);
        if (lO == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM10005d + '\'').toString());
        }
        long jLongValue = lO.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: c */
    public static final String m10014c(String str, String str2) {
        String strM10005d = AbstractC2572F.m10005d(str);
        return strM10005d == null ? str2 : strM10005d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m10015d(String str, boolean z10) {
        String strM10005d = AbstractC2572F.m10005d(str);
        return strM10005d != null ? Boolean.parseBoolean(strM10005d) : z10;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m10016e(String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        return AbstractC2572F.m10003b(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m10017f(String str, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = 1;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            j12 = Long.MAX_VALUE;
        }
        return AbstractC2572F.m10004c(str, j10, j13, j12);
    }
}
