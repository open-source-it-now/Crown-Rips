package okhttp3.internal.http2;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.C8552k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34231d2 = {"Lokhttp3/internal/http2/Header;", "", "Lokio/k;", AppMeasurementSdk.ConditionalUserProperty.NAME, "value", "<init>", "(Lokio/k;Lokio/k;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lokio/k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "()Lokio/k;", "component2", "copy", "(Lokio/k;Lokio/k;)Lokhttp3/internal/http2/Header;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lokio/k;", "hpackSize", "I", "Companion", "okhttp"}, m34232k = 1, m34233mv = {1, 6, 0}, m34235xi = 48)
public final /* data */ class Header {
    public static final C8552k PSEUDO_PREFIX;
    public static final C8552k RESPONSE_STATUS;
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final C8552k TARGET_AUTHORITY;
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final C8552k TARGET_METHOD;
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final C8552k TARGET_PATH;
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final C8552k TARGET_SCHEME;
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    public final C8552k name;
    public final C8552k value;

    static {
        C8552k.a aVar = C8552k.f32288d;
        PSEUDO_PREFIX = aVar.m37022g(":");
        RESPONSE_STATUS = aVar.m37022g(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = aVar.m37022g(TARGET_METHOD_UTF8);
        TARGET_PATH = aVar.m37022g(TARGET_PATH_UTF8);
        TARGET_SCHEME = aVar.m37022g(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = aVar.m37022g(TARGET_AUTHORITY_UTF8);
    }

    public Header(C8552k name, C8552k value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.hpackSize = name.m37013x() + 32 + value.m37013x();
    }

    public static /* synthetic */ Header copy$default(Header header, C8552k c8552k, C8552k c8552k2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c8552k = header.name;
        }
        if ((i10 & 2) != 0) {
            c8552k2 = header.value;
        }
        return header.copy(c8552k, c8552k2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final C8552k getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final C8552k getValue() {
        return this.value;
    }

    public final Header copy(C8552k name, C8552k value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Header(name, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Header)) {
            return false;
        }
        Header header = (Header) other;
        return Intrinsics.m34617b(this.name, header.name) && Intrinsics.m34617b(this.value, header.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return this.name.m37001C() + ": " + this.value.m37001C();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Header(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        C8552k.a aVar = C8552k.f32288d;
        this(aVar.m37022g(name), aVar.m37022g(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(C8552k name, String value) {
        this(name, C8552k.f32288d.m37022g(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
