package expo.modules.kotlin.sharedobjects;

import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2697y;
import p259V6.C2676d;
import p472m7.AbstractC8276b;
import p496o7.C8478c;
import p523q7.C8751I;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u000bR\"\u0010'\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00064"}, m34231d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "Lm7/b;", "runtime", "<init>", "(Lm7/b;)V", "LV6/d;", "appContext", "(LV6/d;)V", "", "getSharedObjectId", "()I", "Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "p", "()Lexpo/modules/kotlin/jni/JavaScriptWeakObject;", "", "event", "", "payload", "", "i", "(Ljava/lang/String;[Ljava/lang/Object;)V", "g", "(Ljava/lang/String;)V", "h", "(Ljava/lang/String;Ljava/lang/Object;)V", "eventName", "F", "U", "Y0", "()V", "c", "j", "Lo7/c;", "a", "I", "B", "C0", "(I)V", "sharedObjectId", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "A", "()Ljava/lang/ref/WeakReference;", "x0", "(Ljava/lang/ref/WeakReference;)V", "runtimeContextHolder", "v", "()Lm7/b;", "o", "()LV6/d;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class SharedObject {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int sharedObjectId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private WeakReference runtimeContextHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedObject() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final int getSharedObjectId() {
        return this.sharedObjectId;
    }

    /* JADX INFO: renamed from: i */
    private final void m26938i(String event, Object[] payload) {
        AbstractC8276b abstractC8276bM26940v;
        JSIContext jSIContextMo35370d;
        JavaScriptWeakObject javaScriptWeakObjectM26939p = m26939p();
        if (javaScriptWeakObjectM26939p == null || (abstractC8276bM26940v = m26940v()) == null || (jSIContextMo35370d = abstractC8276bM26940v.mo35370d()) == null) {
            return;
        }
        try {
            JNIUtils.Companion c6282a = JNIUtils.INSTANCE;
            ArrayList arrayList = new ArrayList(payload.length);
            for (Object obj : payload) {
                arrayList.add(C8751I.m37501b(C8751I.f32801a, obj, null, true, 2, null));
            }
            c6282a.m26867b(javaScriptWeakObjectM26939p, jSIContextMo35370d, event, arrayList.toArray(new Object[0]));
        } catch (Throwable th) {
            AbstractC2678f.m10379a().m2549b("Unable to send event '" + event + "' by shared object of type " + getClass().getSimpleName(), th);
        }
    }

    /* JADX INFO: renamed from: p */
    private final JavaScriptWeakObject m26939p() {
        int iM36651b = C8478c.m36651b(this.sharedObjectId);
        AbstractC8276b abstractC8276bM26940v = m26940v();
        if (abstractC8276bM26940v == null) {
            return null;
        }
        return C8478c.m36658i(iM36651b, abstractC8276bM26940v);
    }

    /* JADX INFO: renamed from: v */
    private final AbstractC8276b m26940v() {
        return (AbstractC8276b) this.runtimeContextHolder.get();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final WeakReference getRuntimeContextHolder() {
        return this.runtimeContextHolder;
    }

    /* JADX INFO: renamed from: B */
    public final int m26942B() {
        return this.sharedObjectId;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m26943C0(int i10) {
        this.sharedObjectId = i10;
    }

    /* JADX INFO: renamed from: F */
    public void m26944F(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    /* JADX INFO: renamed from: U */
    public void m26945U(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    /* JADX INFO: renamed from: Y0 */
    public void mo26741Y0() {
        mo26699c();
    }

    /* JADX INFO: renamed from: g */
    public final void m26946g(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        m26938i(event, new Object[0]);
    }

    /* JADX INFO: renamed from: h */
    public final void m26947h(String event, Object payload) {
        Intrinsics.checkNotNullParameter(event, "event");
        m26938i(event, new Object[]{payload});
    }

    /* JADX INFO: renamed from: j */
    public int mo26658j() {
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final C2676d m26948o() {
        AbstractC8276b abstractC8276bM26940v = m26940v();
        if (abstractC8276bM26940v != null) {
            return abstractC8276bM26940v.mo35367a();
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m26949x0(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.runtimeContextHolder = weakReference;
    }

    public SharedObject(AbstractC8276b abstractC8276b) {
        this.sharedObjectId = C8478c.m36651b(0);
        this.runtimeContextHolder = AbstractC2697y.m10453a(abstractC8276b);
    }

    public /* synthetic */ SharedObject(AbstractC8276b abstractC8276b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : abstractC8276b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedObject(C2676d appContext) {
        this(appContext.m10346B());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    /* JADX INFO: renamed from: c */
    public void mo26699c() {
    }
}
