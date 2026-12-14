package p249U8;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p130K9.AbstractC1272a;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2527H {

    /* JADX INFO: renamed from: a */
    public static final C2527H f8987a = new C2527H();

    /* JADX INFO: renamed from: b */
    public static final C7919c f8988b;

    /* JADX INFO: renamed from: c */
    public static final C7918b f8989c;

    /* JADX INFO: renamed from: d */
    private static final C7918b f8990d;

    /* JADX INFO: renamed from: e */
    private static final C7918b f8991e;

    static {
        C7919c c7919c = new C7919c("kotlin.jvm.JvmField");
        f8988b = c7919c;
        C7918b.a aVar = C7918b.f30495d;
        f8989c = aVar.m34146c(c7919c);
        f8990d = aVar.m34146c(new C7919c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f8991e = C7918b.a.m34144b(aVar, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private C2527H() {
    }

    /* JADX INFO: renamed from: b */
    public static final String m9819b(String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (m9823f(propertyName)) {
            return propertyName;
        }
        return "get" + AbstractC1272a.m4781a(propertyName);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9820c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.m35015K(name, "get", false, 2, null) || StringsKt.m35015K(name, "is", false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m9821d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.m35015K(name, "set", false, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public static final String m9822e(String propertyName) {
        String strM4781a;
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set");
        if (m9823f(propertyName)) {
            strM4781a = propertyName.substring(2);
            Intrinsics.checkNotNullExpressionValue(strM4781a, "substring(...)");
        } else {
            strM4781a = AbstractC1272a.m4781a(propertyName);
        }
        sb2.append(strM4781a);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m9823f(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt.m35015K(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.m34621f(97, cCharAt) > 0 || Intrinsics.m34621f(cCharAt, 122) > 0;
    }

    /* JADX INFO: renamed from: a */
    public final C7918b m9824a() {
        return f8991e;
    }
}
