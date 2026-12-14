package com.facebook.reactnative.androidsdk;

import com.facebook.AbstractC4468m;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.InterfaceC4473r;
import com.facebook.InterfaceC5078v;
import com.facebook.login.widget.AbstractC4462d;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.Set;
import p492o3.C8406G;

/* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5032c extends AbstractC4462d {

    /* JADX INFO: renamed from: H */
    private final InterfaceC4473r f20056H;

    /* JADX INFO: renamed from: I */
    private final EventDispatcher f20057I;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4468m {
        a() {
        }

        @Override // com.facebook.AbstractC4468m
        /* JADX INFO: renamed from: d */
        protected void mo19936d(C4335a c4335a, C4335a c4335a2) {
            if (c4335a2 == null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("type", "logoutFinished");
                C5032c.this.f20057I.mo21136b(new C5033d(C4837b0.m21112e((ReactContext) C5032c.this.getContext()), C5032c.this.getId(), writableMapCreateMap));
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC5078v {
        b() {
        }

        @Override // com.facebook.InterfaceC5078v
        /* JADX INFO: renamed from: a */
        public void mo22012a(C5106z c5106z) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, c5106z.toString());
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", false);
            writableMapCreateMap.putMap("result", writableMapCreateMap2);
            C5032c.this.f20057I.mo21136b(new C5033d(C4837b0.m21112e((ReactContext) C5032c.this.getContext()), C5032c.this.getId(), writableMapCreateMap));
        }

        @Override // com.facebook.InterfaceC5078v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C8406G c8406g) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", false);
            writableMapCreateMap2.putArray("grantedPermissions", Arguments.fromJavaArgs((Object[]) C5032c.this.m22010L(c8406g.m36365c())));
            writableMapCreateMap2.putArray("declinedPermissions", Arguments.fromJavaArgs((Object[]) C5032c.this.m22010L(c8406g.m36364b())));
            writableMapCreateMap.putMap("result", writableMapCreateMap2);
            C5032c.this.f20057I.mo21136b(new C5033d(C4837b0.m21112e((ReactContext) C5032c.this.getContext()), C5032c.this.getId(), writableMapCreateMap));
        }

        @Override // com.facebook.InterfaceC5078v
        public void onCancel() {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("type", "loginFinished");
            writableMapCreateMap.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putBoolean("isCancelled", true);
            writableMapCreateMap.putMap("result", writableMapCreateMap2);
            C5032c.this.f20057I.mo21136b(new C5033d(C4837b0.m21112e((ReactContext) C5032c.this.getContext()), C5032c.this.getId(), writableMapCreateMap));
        }
    }

    public C5032c(C4831X c4831x, InterfaceC4473r interfaceC4473r) {
        super(c4831x);
        setToolTipMode(AbstractC4462d.d.NEVER_DISPLAY);
        this.f20056H = interfaceC4473r;
        this.f20057I = C4837b0.m21110c((ReactContext) getContext(), getId());
        m22011K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public String[] m22010L(Set set) {
        String[] strArr = new String[set.size()];
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (String) it.next();
            i10++;
        }
        return strArr;
    }

    /* JADX INFO: renamed from: K */
    public void m22011K() {
        new a();
        m19901C(this.f20056H, new b());
    }
}
