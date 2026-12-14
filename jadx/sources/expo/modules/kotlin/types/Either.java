package expo.modules.kotlin.types;

import com.facebook.react.bridge.Dynamic;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p259V6.AbstractC2679g;
import p462l8.C8206k;
import p462l8.C8214s;
import p523q7.AbstractC8790q;
import p523q7.C8744B;
import p523q7.C8777e0;
import p523q7.C8788o;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u0019\u001a\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00028\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m34231d2 = {"Lexpo/modules/kotlin/types/Either;", "", "FirstType", "SecondType", "bareValue", "", "Lq7/q;", "deferredValue", "", "Lr7/d;", "types", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/List;)V", "", FirebaseAnalytics.Param.INDEX, "", "d", "(I)Z", "a", "(I)Ljava/lang/Object;", "Lkotlin/reflect/d;", "type", "e", "(Lkotlin/reflect/d;)Z", "f", "b", "(Lkotlin/reflect/d;)Ljava/lang/Object;", "c", "Ljava/lang/Object;", "Ljava/util/List;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class Either<FirstType, SecondType> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object bareValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List deferredValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List types;

    public Either(Object bareValue, List deferredValue, List types) {
        Intrinsics.checkNotNullParameter(bareValue, "bareValue");
        Intrinsics.checkNotNullParameter(deferredValue, "deferredValue");
        Intrinsics.checkNotNullParameter(types, "types");
        this.bareValue = bareValue;
        this.deferredValue = deferredValue;
        this.types = types;
    }

    /* JADX INFO: renamed from: a */
    public final Object m26952a(int index) {
        AbstractC8790q abstractC8790q = (AbstractC8790q) this.deferredValue.get(index);
        if (abstractC8790q instanceof C8788o) {
            return ((C8788o) abstractC8790q).m37666a();
        }
        if (Intrinsics.m34617b(abstractC8790q, C8744B.f32774a)) {
            throw new C8214s("Cannot cast '" + this.bareValue + "' to '" + this.types.get(index) + "'");
        }
        if (!(abstractC8790q instanceof C8777e0)) {
            throw new C8206k();
        }
        try {
            Object objM37632a = ((C8777e0) abstractC8790q).m37632a();
            this.deferredValue.set(index, new C8788o(objM37632a));
            return objM37632a;
        } catch (Throwable th) {
            this.deferredValue.set(index, C8744B.f32774a);
            if (!(this.bareValue instanceof Dynamic)) {
                throw new C8214s("Cannot cast '" + this.bareValue + "' to '" + this.types.get(index) + "' - " + th.getMessage());
            }
            Object obj = this.bareValue;
            throw new C8214s("Cannot cast '[" + obj + "] " + AbstractC2679g.m10380a((Dynamic) obj) + "' to '" + this.types.get(index) + "' - " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m26953b(InterfaceC8064d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object objM26952a = m26952a(0);
        Intrinsics.m34620e(objM26952a, "null cannot be cast to non-null type FirstType of expo.modules.kotlin.types.Either");
        return objM26952a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m26954c(InterfaceC8064d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object objM26952a = m26952a(1);
        Intrinsics.m34620e(objM26952a, "null cannot be cast to non-null type SecondType of expo.modules.kotlin.types.Either");
        return objM26952a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26955d(int index) {
        AbstractC8790q abstractC8790q = (AbstractC8790q) this.deferredValue.get(index);
        if (abstractC8790q instanceof C8788o) {
            return true;
        }
        if (Intrinsics.m34617b(abstractC8790q, C8744B.f32774a)) {
            return false;
        }
        if (!(abstractC8790q instanceof C8777e0)) {
            throw new C8206k();
        }
        try {
            this.deferredValue.set(index, new C8788o(((C8777e0) abstractC8790q).m37632a()));
            return true;
        } catch (Throwable unused) {
            this.deferredValue.set(index, C8744B.f32774a);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26956e(InterfaceC8064d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return m26955d(0);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26957f(InterfaceC8064d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return m26955d(1);
    }
}
