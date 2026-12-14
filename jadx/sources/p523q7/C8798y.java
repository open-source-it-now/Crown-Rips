package p523q7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Enumerable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0621d;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2695w;
import p259V6.C2676d;
import p357d7.C6023d;
import p357d7.C6034o;

/* JADX INFO: renamed from: q7.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8798y extends AbstractC8792s {

    /* JADX INFO: renamed from: a */
    private final Class f32975a;

    /* JADX INFO: renamed from: b */
    private final Enum[] f32976b;

    /* JADX INFO: renamed from: c */
    private final List f32977c;

    public C8798y(Class enumClass) {
        Intrinsics.checkNotNullParameter(enumClass, "enumClass");
        this.f32975a = enumClass;
        Object[] enumConstants = enumClass.getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Passed type is not an enum type");
        }
        Enum[] enumArr = (Enum[]) enumConstants;
        if (enumArr.length == 0) {
            throw new IllegalArgumentException("Passed enum type is empty");
        }
        this.f32976b = enumArr;
        Field[] declaredFields = enumClass.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                arrayList.add(field);
            }
        }
        this.f32977c = arrayList;
        if (Enumerable.class.isAssignableFrom(this.f32975a)) {
            return;
        }
        C0621d.m2544c(AbstractC2678f.m10379a(), "Enum '" + this.f32975a.getSimpleName() + "' should inherit from " + C8010F.m34599b(Enumerable.class) + ".", null, 2, null);
    }

    /* JADX INFO: renamed from: g */
    private final Enum m37681g(Object obj, Enum[] enumArr, Field field) {
        Enum r10;
        field.setAccessible(true);
        Class<?> type = field.getType();
        Intrinsics.m34619d(type);
        Object objM37683k = m37683k(obj, type);
        int length = enumArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                r10 = null;
                break;
            }
            r10 = enumArr[i10];
            if (Intrinsics.m34617b(field.get(r10), objM37683k)) {
                break;
            }
            i10++;
        }
        if (r10 != null) {
            return r10;
        }
        throw new IllegalArgumentException(("Couldn't convert '" + obj + "' to " + this.f32975a.getSimpleName() + " where " + field.getName() + " is the enum parameter").toString());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX INFO: renamed from: h */
    private final Enum m37682h(String str, Enum[] enumArr) throws C6023d {
        for (Enum r10 : enumArr) {
            if (Intrinsics.m34617b(r10.name(), str)) {
                if (r10 != null) {
                    return r10;
                }
                throw new C6023d(this.f32975a, enumArr, str);
            }
        }
        r10 = null;
        if (r10 != null) {
            return r10;
        }
        throw new C6023d(this.f32975a, enumArr, str);
    }

    /* JADX INFO: renamed from: k */
    private final Object m37683k(Object obj, Class cls) {
        if (obj instanceof Dynamic) {
            return Intrinsics.m34617b(cls, String.class) ? ((Dynamic) obj).asString() : Integer.valueOf(((Dynamic) obj).asInt());
        }
        if (Intrinsics.m34617b(cls, String.class)) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
            return (String) obj;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Int");
        return (Integer) obj;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return ExpectedType.INSTANCE.m26858b();
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Enum mo34121e(Object value, C2676d c2676d, boolean z10) throws C6034o {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f32977c.isEmpty()) {
            return m37682h((String) value, this.f32976b);
        }
        if (this.f32977c.size() == 1) {
            return m37681g(value, this.f32976b, (Field) CollectionsKt.m34288j0(this.f32977c));
        }
        throw new C6034o(value.getClass(), this.f32975a, null, 4, null);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Enum mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6034o, DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.f32977c.isEmpty()) {
            if (this.f32977c.size() == 1) {
                return m37681g(value, this.f32976b, (Field) CollectionsKt.m34288j0(this.f32977c));
            }
            throw new C6034o(AbstractC2695w.m10452a(value.getType()), this.f32975a, null, 4, null);
        }
        String strAsString = value.asString();
        if (strAsString != null) {
            return m37682h(strAsString, this.f32976b);
        }
        throw new DynamicCastException(String.class);
    }
}
