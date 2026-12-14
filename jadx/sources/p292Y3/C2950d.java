package p292Y3;

import com.facebook.react.AbstractC4493a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p160N3.InterfaceC1700a;
import p172O3.InterfaceC1784a;
import p208R3.InterfaceC2147a;
import p555t3.C9035a;

/* JADX INFO: renamed from: Y3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2950d extends AbstractC4493a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0145f f10532a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2147a f10533b;

    public C2950d(InterfaceC0145f devSupportManager, InterfaceC2147a hardwareBackBtnHandler) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        Intrinsics.checkNotNullParameter(hardwareBackBtnHandler, "hardwareBackBtnHandler");
        this.f10532a = devSupportManager;
        this.f10533b = hardwareBackBtnHandler;
    }

    /* JADX INFO: renamed from: f */
    private final InterfaceC1784a m11455f() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceInfoModule.class, SourceCodeModule.class, DevMenuModule.class, DevSettingsModule.class, DeviceEventManagerModule.class, LogBoxModule.class, ExceptionsManagerModule.class, HeadlessJsTaskSupportModule.class};
        final HashMap map = new HashMap();
        for (int i10 = 0; i10 < 9; i10++) {
            Class cls = clsArr[i10];
            InterfaceC1700a interfaceC1700a = (InterfaceC1700a) cls.getAnnotation(InterfaceC1700a.class);
            if (interfaceC1700a != null) {
                String strName = interfaceC1700a.name();
                String strName2 = interfaceC1700a.name();
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                map.put(strName, new ReactModuleInfo(strName2, name, interfaceC1700a.canOverrideExistingModule(), interfaceC1700a.needsEagerInit(), interfaceC1700a.isCxxModule(), ReactModuleInfo.f18823g.m20570a(cls)));
            }
        }
        return new InterfaceC1784a() { // from class: Y3.c
            @Override // p172O3.InterfaceC1784a
            /* JADX INFO: renamed from: a */
            public final Map mo7018a() {
                return C2950d.m11456g(map);
            }
        };
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() throws Exception {
        if (!C9035a.m38737a()) {
            return m11455f();
        }
        try {
            Class clsM38738b = C9035a.m38738b(C2950d.class.getName() + "$$ReactModuleInfoProvider");
            Object objNewInstance = clsM38738b != null ? clsM38738b.newInstance() : null;
            InterfaceC1784a interfaceC1784a = objNewInstance instanceof InterfaceC1784a ? (InterfaceC1784a) objNewInstance : null;
            return interfaceC1784a == null ? m11455f() : interfaceC1784a;
        } catch (Exception e10) {
            if (e10 instanceof ClassNotFoundException) {
                return m11455f();
            }
            if (!(e10 instanceof InstantiationException) && !(e10 instanceof IllegalAccessException)) {
                throw e10;
            }
            throw new RuntimeException("No ReactModuleInfoProvider for " + C2950d.class.getName() + "$$ReactModuleInfoProvider", e10);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        switch (name.hashCode()) {
            case -2013505529:
                if (name.equals("LogBox")) {
                    return new LogBoxModule(reactContext, this.f10532a);
                }
                return null;
            case -1633589448:
                if (name.equals("DevSettings")) {
                    return new DevSettingsModule(reactContext, this.f10532a);
                }
                return null;
            case -1520650172:
                if (name.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactContext);
                }
                return null;
            case -1071344908:
                if (name.equals("DevMenu")) {
                    return new DevMenuModule(reactContext, this.f10532a);
                }
                return null;
            case -1037217463:
                if (name.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactContext, this.f10533b);
                }
                return null;
            case -790603268:
                if (name.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactContext);
                }
                return null;
            case 512434409:
                if (name.equals("ExceptionsManager")) {
                    return new ExceptionsManagerModule(this.f10532a);
                }
                return null;
            case 881516744:
                if (name.equals("SourceCode")) {
                    return new SourceCodeModule(reactContext);
                }
                return null;
            case 1256514152:
                if (name.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactContext);
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Map m11456g(Map map) {
        return map;
    }
}
