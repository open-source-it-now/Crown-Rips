package p523q7;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import p511p7.C8633l;

/* JADX INFO: renamed from: q7.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8769a0 extends AbstractC8780g {

    /* JADX INFO: renamed from: q7.a0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f32839a = new a();

        a() {
            super(1, C8633l.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C8633l invoke(JavaScriptTypedArray p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new C8633l(p10);
        }
    }

    public C8769a0() {
        super(a.f32839a);
    }
}
