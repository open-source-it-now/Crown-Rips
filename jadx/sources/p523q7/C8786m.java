package p523q7;

import android.graphics.Color;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p259V6.C2676d;
import p384f7.EnumC6485a;

/* JADX INFO: renamed from: q7.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8786m extends AbstractC8792s {

    /* JADX INFO: renamed from: q7.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32936a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32936a = iArr;
        }
    }

    /* JADX INFO: renamed from: g */
    private final Color m37651g(double[] dArr) throws C8748F {
        if (dArr.length < 3) {
            throw new C8748F(dArr.length);
        }
        Double dM = AbstractC7967j.m34456M(dArr, 3);
        return AbstractC8785l.f32928a.m37649d((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) (dM != null ? dM.doubleValue() : 1.0d));
    }

    /* JADX INFO: renamed from: h */
    private final Color m37652h(int i10) {
        return AbstractC8785l.f32928a.m37650e(i10);
    }

    /* JADX INFO: renamed from: i */
    private final Color m37653i(String str) {
        String lowerCase = StringsKt.m34891d1(str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List list = (List) AbstractC8787n.f32937a.get(lowerCase);
        if (list != null) {
            return AbstractC8785l.f32928a.m37649d(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
        }
        if (StringsKt.m34855L0(lowerCase, '#', false, 2, null)) {
            Color colorM37664i = AbstractC8787n.m37664i(lowerCase);
            return colorM37664i != null ? colorM37664i : AbstractC8785l.f32928a.m37650e(Color.parseColor(lowerCase));
        }
        Color colorM37663h = AbstractC8787n.m37663h(lowerCase);
        return colorM37663h != null ? colorM37663h : AbstractC8785l.f32928a.m37650e(Color.parseColor(lowerCase));
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(new SingleType(EnumC6485a.f25041e, null, 2, null), new SingleType(EnumC6485a.f25045o, null, 2, null), new SingleType(EnumC6485a.f25052v, new ExpectedType[]{new ExpectedType(EnumC6485a.f25040d)}));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Color mo34121e(Object value, C2676d c2676d, boolean z10) throws UnexpectedException {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Integer) {
            return m37652h(((Number) value).intValue());
        }
        if (value instanceof String) {
            return m37653i((String) value);
        }
        if (value instanceof double[]) {
            return m37651g((double[]) value);
        }
        throw new UnexpectedException("Unknown argument type: " + C8010F.m34599b(value.getClass()));
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Color mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws DynamicCastException, UnexpectedException {
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = a.f32936a[value.getType().ordinal()];
        if (i10 == 1) {
            return m37652h((int) value.asDouble());
        }
        if (i10 == 2) {
            String strAsString = value.asString();
            if (strAsString != null) {
                return m37653i(strAsString);
            }
            throw new DynamicCastException(C8010F.m34599b(String.class));
        }
        if (i10 != 3) {
            throw new UnexpectedException("Unknown argument type: " + value.getType());
        }
        ReadableArray readableArrayAsArray = value.asArray();
        if (readableArrayAsArray == null) {
            throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
        }
        ArrayList<Object> arrayList = readableArrayAsArray.toArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        for (Object obj : arrayList) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Double");
            Double d10 = (Double) obj;
            d10.doubleValue();
            arrayList2.add(d10);
        }
        return m37651g(CollectionsKt.m34259Q0(arrayList2));
    }
}
