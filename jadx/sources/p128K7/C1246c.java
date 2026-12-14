package p128K7;

import android.util.Log;
import androidx.appcompat.app.AbstractC3328f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1246c {

    /* JADX INFO: renamed from: a */
    public static final C1246c f4093a = new C1246c();

    private C1246c() {
    }

    /* JADX INFO: renamed from: c */
    public static final void m4667c(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        f4093a.m4668d(style, new Function0() { // from class: K7.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1246c.m4669e();
            }
        }, new Function1() { // from class: K7.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1246c.m4670f((String) obj);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (r3.equals("automatic") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (r3.equals("light") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003d, code lost:
    
        if (r3.equals("") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        r2 = 1;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m4668d(String str, Function0 function0, Function1 function1) {
        int i10 = -1;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3075958) {
                    if (iHashCode != 102970646) {
                        if (iHashCode == 1673671211) {
                        }
                    }
                    function1.invoke("Invalid user interface style: \"" + str + "\"");
                    return;
                }
                if (str.equals("dark")) {
                    i10 = 2;
                }
                function1.invoke("Invalid user interface style: \"" + str + "\"");
                return;
            }
        }
        AbstractC3328f.m12821L(i10);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m4669e() {
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m4670f(String m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        Log.e("SystemUI", m10);
        return Unit.f30640a;
    }
}
