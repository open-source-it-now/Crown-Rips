package p345c7;

import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p055E6.InterfaceC0527a;
import p381f4.AbstractC6457e;
import p523q7.C8751I;

/* JADX INFO: renamed from: c7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C4084g implements InterfaceC4079b, InterfaceC0527a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0527a f16785a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f16786b;

    /* JADX INFO: renamed from: c7.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC6457e {

        /* JADX INFO: renamed from: i */
        private final String f16787i;

        /* JADX INFO: renamed from: j */
        private final WritableMap f16788j;

        /* JADX INFO: renamed from: k */
        private final Short f16789k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, String eventNameInternal, WritableMap writableMap, Short sh) {
            super(i10, i11);
            Intrinsics.checkNotNullParameter(eventNameInternal, "eventNameInternal");
            this.f16787i = eventNameInternal;
            this.f16788j = writableMap;
            this.f16789k = sh;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: a */
        public boolean mo18476a() {
            return this.f16789k != null;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: f */
        public short mo18477f() {
            Short sh = this.f16789k;
            if (sh != null) {
                return sh.shortValue();
            }
            return (short) 0;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: i */
        protected WritableMap mo4909i() {
            WritableMap writableMap = this.f16788j;
            return writableMap == null ? Arguments.createMap() : writableMap;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: j */
        public String mo4910j() {
            return AbstractC4086i.m18480a(this.f16787i);
        }
    }

    public C4084g(InterfaceC0527a legacyEventEmitter, WeakReference reactContextHolder) {
        Intrinsics.checkNotNullParameter(legacyEventEmitter, "legacyEventEmitter");
        Intrinsics.checkNotNullParameter(reactContextHolder, "reactContextHolder");
        this.f16785a = legacyEventEmitter;
        this.f16786b = reactContextHolder;
    }

    /* JADX INFO: renamed from: c */
    private final DeviceEventManagerModule.RCTDeviceEventEmitter m18475c() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f16786b.get();
        if (reactApplicationContext != null) {
            return (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        }
        return null;
    }

    @Override // p345c7.InterfaceC4079b
    /* JADX INFO: renamed from: a */
    public void mo18469a(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitterM18475c = m18475c();
        if (rCTDeviceEventEmitterM18475c != null) {
            rCTDeviceEventEmitterM18475c.emit(eventName, C8751I.m37502d(C8751I.f32801a, map, null, 2, null));
        }
    }

    @Override // p345c7.InterfaceC4079b
    /* JADX INFO: renamed from: b */
    public void mo18470b(View view, String eventName, WritableMap writableMap, Short sh) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f16786b.get();
        if (reactApplicationContext == null) {
            return;
        }
        a aVar = new a(C4837b0.m21113f(view), view.getId(), eventName, writableMap, sh);
        EventDispatcher eventDispatcherM21110c = C4837b0.m21110c(reactApplicationContext, view.getId());
        if (eventDispatcherM21110c != null) {
            eventDispatcherM21110c.mo21136b(aVar);
        }
    }

    @Override // p055E6.InterfaceC0527a
    /* JADX INFO: renamed from: d */
    public void mo2119d(String str, Bundle bundle) {
        this.f16785a.mo2119d(str, bundle);
    }
}
