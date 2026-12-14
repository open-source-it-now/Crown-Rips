package kotlin.coroutines.jvm.internal;

import com.google.firebase.messaging.Constants;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7998g {
    /* JADX INFO: renamed from: a */
    private static final InterfaceC7997f m34588a(AbstractC7992a abstractC7992a) {
        return (InterfaceC7997f) abstractC7992a.getClass().getAnnotation(InterfaceC7997f.class);
    }

    /* JADX INFO: renamed from: b */
    private static final int m34589b(AbstractC7992a abstractC7992a) {
        try {
            Field declaredField = abstractC7992a.getClass().getDeclaredField(Constants.ScionAnalytics.PARAM_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC7992a);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final StackTraceElement m34590c(AbstractC7992a abstractC7992a) {
        String strM34583c;
        Intrinsics.checkNotNullParameter(abstractC7992a, "<this>");
        InterfaceC7997f interfaceC7997fM34588a = m34588a(abstractC7992a);
        if (interfaceC7997fM34588a == null || interfaceC7997fM34588a.m34587v() < 1) {
            return null;
        }
        int iM34589b = m34589b(abstractC7992a);
        int i10 = iM34589b < 0 ? -1 : interfaceC7997fM34588a.m34585l()[iM34589b];
        String strM34595b = C8000i.f30711a.m34595b(abstractC7992a);
        if (strM34595b == null) {
            strM34583c = interfaceC7997fM34588a.m34583c();
        } else {
            strM34583c = strM34595b + '/' + interfaceC7997fM34588a.m34583c();
        }
        return new StackTraceElement(strM34583c, interfaceC7997fM34588a.m34586m(), interfaceC7997fM34588a.m34584f(), i10);
    }
}
