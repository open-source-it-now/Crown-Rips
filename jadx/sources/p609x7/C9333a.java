package p609x7;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.views.C6303b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0621d;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2693u;
import p259V6.C2676d;
import p345c7.InterfaceC4079b;
import p523q7.AbstractC8750H;
import p523q7.C8751I;

/* JADX INFO: renamed from: x7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9333a implements InterfaceC9334b {

    /* JADX INFO: renamed from: a */
    private final String f34981a;

    /* JADX INFO: renamed from: b */
    private final View f34982b;

    /* JADX INFO: renamed from: c */
    private final Function1 f34983c;

    /* JADX INFO: renamed from: d */
    private boolean f34984d;

    public C9333a(String name, View view, Function1 function1) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f34981a = name;
        this.f34982b = view;
        this.f34983c = function1;
    }

    /* JADX INFO: renamed from: a */
    private final WritableMap m39883a(Object obj) {
        Object objM37501b = C8751I.m37501b(C8751I.f32801a, obj, null, false, 6, null);
        if ((objM37501b instanceof Unit) || objM37501b == null) {
            return null;
        }
        if (objM37501b instanceof WritableMap) {
            return (WritableMap) objM37501b;
        }
        WritableMap writableMapMo37506b = C8751I.b.f32802a.mo37506b();
        AbstractC8750H.m37479d(writableMapMo37506b, "payload", objM37501b);
        return writableMapMo37506b;
    }

    @Override // p609x7.InterfaceC9334b
    public void invoke(Object obj) {
        Context context = this.f34982b.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        NativeModulesProxy nativeModulesProxyM10451a = AbstractC2693u.m10451a((ReactContext) context);
        if (nativeModulesProxyM10451a == null) {
            return;
        }
        C2676d c2676dM10398e = nativeModulesProxyM10451a.getKotlinInteropModuleRegistry().m10398e();
        if (!this.f34984d) {
            C6303b c6303bM39886a = AbstractC9336d.m39886a(this.f34982b, c2676dM10398e.m10345A());
            if (c6303bM39886a == null) {
                C0621d.m2547i(AbstractC2678f.m10379a(), "⚠️ Cannot get callbacks for " + this.f34982b.getClass(), null, 2, null);
                return;
            }
            String[] strArrM26977a = c6303bM39886a.m26977a();
            int length = strArrM26977a.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    C0621d.m2547i(AbstractC2678f.m10379a(), "⚠️ Event " + this.f34981a + " wasn't exported from " + this.f34982b.getClass(), null, 2, null);
                    return;
                }
                if (Intrinsics.m34617b(strArrM26977a[i10], this.f34981a)) {
                    this.f34984d = true;
                    break;
                }
                i10++;
            }
        }
        InterfaceC4079b interfaceC4079bM10369q = c2676dM10398e.m10369q();
        if (interfaceC4079bM10369q != null) {
            View view = this.f34982b;
            String str = this.f34981a;
            WritableMap writableMapM39883a = m39883a(obj);
            Function1 function1 = this.f34983c;
            interfaceC4079bM10369q.mo18470b(view, str, writableMapM39883a, function1 != null ? (Short) function1.invoke(obj) : null);
        }
    }
}
