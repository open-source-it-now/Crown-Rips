package p176O7;

import android.net.Uri;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p212R7.EnumC2167a;
import p212R7.EnumC2168b;

/* JADX INFO: renamed from: O7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1822b {

    /* JADX INFO: renamed from: a */
    private final String f6508a = C1822b.class.getSimpleName();

    /* JADX INFO: renamed from: O7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6509a;

        static {
            int[] iArr = new int[EnumC2168b.values().length];
            try {
                iArr[EnumC2168b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2168b.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2168b.EMBEDDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2168b.DEVELOPMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6509a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final UUID m7072a(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    /* JADX INFO: renamed from: b */
    public final Long m7073b(Date date) {
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m7074c(EnumC2167a enumC2167a) {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC2167a m7075d(int i10) {
        return EnumC2167a.SHA256;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC2168b m7076e(int i10) {
        if (i10 == 1) {
            return EnumC2168b.READY;
        }
        if (i10 == 3) {
            return EnumC2168b.PENDING;
        }
        if (i10 == 5) {
            return EnumC2168b.EMBEDDED;
        }
        if (i10 == 6) {
            return EnumC2168b.DEVELOPMENT;
        }
        throw new AssertionError("Invalid UpdateStatus value in database: " + i10);
    }

    /* JADX INFO: renamed from: f */
    public final String m7077f(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Date m7078g(Long l10) {
        if (l10 == null) {
            return null;
        }
        return new Date(l10.longValue());
    }

    /* JADX INFO: renamed from: h */
    public final int m7079h(EnumC2168b enumC2168b) {
        int i10 = enumC2168b == null ? -1 : a.f6509a[enumC2168b.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 == 3) {
            return 5;
        }
        if (i10 == 4) {
            return 6;
        }
        throw new AssertionError("Invalid UpdateStatus value: " + enumC2168b);
    }

    /* JADX INFO: renamed from: i */
    public final String m7080i(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: j */
    public final JSONObject m7081j(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            Log.e(this.f6508a, "Could not convert string to JSONObject", e10);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: k */
    public final Map m7082k(String str) {
        if (str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        Map mapC = AbstractC7944L.m34327c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.m34619d(next);
            String strOptString = jSONObject.optString(next);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            mapC.put(next, strOptString);
        }
        return AbstractC7944L.m34326b(mapC);
    }

    /* JADX INFO: renamed from: l */
    public final Uri m7083l(String str) {
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    /* JADX INFO: renamed from: m */
    public final String m7084m(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final byte[] m7085n(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }
}
