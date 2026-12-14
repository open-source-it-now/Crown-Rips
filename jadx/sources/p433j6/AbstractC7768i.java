package p433j6;

import android.app.Application;
import android.content.Context;
import com.optimove.android.optimobile.DeferredDeepLinkHandlerInterface;
import com.optimove.android.optimobile.DeferredDeepLinkHelper;
import com.optimove.android.optimobile.InAppDeepLinkHandlerInterface;
import com.optimove.android.optimobile.OptimoveInApp;
import com.optimove.android.optimobile.PushActionHandlerInterface;
import com.optimove.android.optimobile.PushMessage;
import com.optimove.reactnative.PushReceiver;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p246U5.C2507f;
import p446k6.C7899a;
import p446k6.C7900b;
import p446k6.C7901c;

/* JADX INFO: renamed from: j6.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7768i {
    /* JADX INFO: renamed from: d */
    public static void m33817d(C7761b c7761b, Context context) {
        C2507f.b bVar = new C2507f.b(c7761b.m33801f(), c7761b.m33800e());
        if (c7761b.m33798c() != null) {
            bVar.m9745d(c7761b.m33798c());
        }
        if (c7761b.m33797b() != null) {
            bVar.m9744c(c7761b.m33797b());
        }
        if (c7761b.m33796a()) {
            bVar.m9743b(new DeferredDeepLinkHandlerInterface() { // from class: j6.e
                @Override // com.optimove.android.optimobile.DeferredDeepLinkHandlerInterface
                public final void handle(Context context2, DeferredDeepLinkHelper.DeepLinkResolution deepLinkResolution, String str, DeferredDeepLinkHelper.DeepLink deepLink) {
                    C7763d.m33808d().m33811b(new C7899a(deepLinkResolution, str, deepLink));
                }
            });
        }
        if (c7761b.m33799d() != null) {
            bVar.m9747f(c7761b.m33799d().intValue());
        }
        m33818e(bVar);
        C7763d.m33809f();
        C2506e.m9657k((Application) context.getApplicationContext(), bVar.m9742a());
        m33819f();
    }

    /* JADX INFO: renamed from: e */
    private static void m33818e(C2507f.b bVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("id", 9);
            jSONObject.put("version", "3.2.0");
            jSONObject2.put("id", 7);
            jSONObject2.put("version", "Unknown");
            bVar.m9749h(jSONObject);
            bVar.m9748g(jSONObject2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m33819f() {
        C2506e.m9656h().m9665C(new PushActionHandlerInterface() { // from class: j6.f
            @Override // com.optimove.android.optimobile.PushActionHandlerInterface
            public final void handle(Context context, PushMessage pushMessage, String str) {
                PushReceiver.m25169b(context, pushMessage, str);
            }
        });
        OptimoveInApp.getInstance().setOnInboxUpdated(new OptimoveInApp.InAppInboxUpdatedHandler() { // from class: j6.g
            @Override // com.optimove.android.optimobile.OptimoveInApp.InAppInboxUpdatedHandler, java.lang.Runnable
            public final void run() {
                C7763d.m33808d().m33811b(new C7901c());
            }
        });
        OptimoveInApp.getInstance().setDeepLinkHandler(new InAppDeepLinkHandlerInterface() { // from class: j6.h
            @Override // com.optimove.android.optimobile.InAppDeepLinkHandlerInterface
            public final void handle(Context context, InAppDeepLinkHandlerInterface.InAppButtonPress inAppButtonPress) {
                C7763d.m33808d().m33811b(new C7900b(inAppButtonPress));
            }
        });
    }
}
