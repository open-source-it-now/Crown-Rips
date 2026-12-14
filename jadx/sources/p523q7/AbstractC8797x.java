package p523q7;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.types.InterfaceC6298b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p462l8.C8214s;
import p535r7.C8884d;

/* JADX INFO: renamed from: q7.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8797x {
    /* JADX INFO: renamed from: c */
    private static final AbstractC8790q m37677c(Object obj, boolean z10, InterfaceC6298b interfaceC6298b, ExpectedType expectedType, C2676d c2676d) {
        Object objM37680f;
        for (SingleType singleType : expectedType.getInnerPossibleTypes()) {
            if (z10) {
                return new C8777e0(obj, interfaceC6298b, c2676d);
            }
            if ((singleType.getExpectedCppType().m27598b().mo2724r(obj) || (obj instanceof Dynamic)) && (objM37680f = m37680f(interfaceC6298b, obj, c2676d)) != null) {
                return new C8788o(objM37680f);
            }
        }
        return C8744B.f32774a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m37678d(Object obj, C2676d c2676d, List list, List list2) {
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC8790q abstractC8790qM37677c = m37677c(obj, z10, (InterfaceC6298b) pair.getSecond(), (ExpectedType) pair.getFirst(), c2676d);
            if (abstractC8790qM37677c instanceof C8788o) {
                z10 = true;
            }
            arrayList.add(abstractC8790qM37677c);
        }
        if (z10) {
            return arrayList;
        }
        throw new C8214s("Cannot cast '" + obj + "' to 'Either<" + CollectionsKt.m34297s0(list2, ", ", null, null, 0, null, new Function1() { // from class: q7.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AbstractC8797x.m37679e((C8884d) obj2);
            }
        }, 30, null) + ">'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final CharSequence m37679e(C8884d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* JADX INFO: renamed from: f */
    private static final Object m37680f(InterfaceC6298b interfaceC6298b, Object obj, C2676d c2676d) {
        try {
            return (!interfaceC6298b.mo26961b() || (obj instanceof Dynamic)) ? interfaceC6298b.mo26960a(obj, c2676d, true) : obj;
        } catch (Throwable unused) {
            return null;
        }
    }
}
