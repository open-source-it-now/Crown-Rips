package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p384f7.EnumC6485a;

/* JADX INFO: renamed from: q7.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8789p extends AbstractC8792s {

    /* JADX INFO: renamed from: q7.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32947a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32947a = iArr;
        }
    }

    /* JADX INFO: renamed from: i */
    private final LocalDate m37667i(long j10) {
        LocalDate localDate = Instant.ofEpochMilli(j10).atZone(ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(new SingleType(EnumC6485a.f25041e, null, 2, null), new SingleType(EnumC6485a.f25045o, null, 2, null));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public LocalDate mo34121e(Object value, C2676d c2676d, boolean z10) throws UnexpectedException {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof String) {
            LocalDate localDate = LocalDate.parse((CharSequence) value, DateTimeFormatter.ISO_DATE_TIME);
            Intrinsics.checkNotNullExpressionValue(localDate, "parse(...)");
            return localDate;
        }
        if (value instanceof Long) {
            return m37667i(((Number) value).longValue());
        }
        throw new UnexpectedException("Unknown argument type: " + C8010F.m34599b(value.getClass()));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public LocalDate mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws UnexpectedException {
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = a.f32947a[value.getType().ordinal()];
        if (i10 == 1) {
            LocalDate localDate = LocalDate.parse(value.asString(), DateTimeFormatter.ISO_DATE_TIME);
            Intrinsics.checkNotNullExpressionValue(localDate, "parse(...)");
            return localDate;
        }
        if (i10 == 2) {
            return m37667i((long) value.asDouble());
        }
        throw new UnexpectedException("Unknown argument type: " + value.getType());
    }
}
