package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
import io.sentry.C7725w3;
import io.sentry.C7735y3;
import io.sentry.EnumC7006S1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7484k1;
import io.sentry.protocol.C7568r;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.rrweb.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7622h extends AbstractC7616b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: c */
    private String f29716c;

    /* JADX INFO: renamed from: d */
    private Map f29717d;

    /* JADX INFO: renamed from: e */
    private Map f29718e;

    /* JADX INFO: renamed from: f */
    private Map f29719f;

    public C7622h() {
        super(EnumC7617c.Custom);
        this.f29717d = new HashMap();
        this.f29716c = "options";
    }

    /* JADX INFO: renamed from: g */
    private void m33196g(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("tag").mo32388c(this.f29716c);
        interfaceC7484k1.mo32397l("payload");
        m33197h(interfaceC7484k1, iLogger);
        Map map = this.f29719f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29719f.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: h */
    private void m33197h(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        Map map = this.f29717d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29717d.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33196g(interfaceC7484k1, iLogger);
        Map map = this.f29718e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29718e.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7622h(C7725w3 c7725w3) {
        String str;
        this();
        C7568r sdkVersion = c7725w3.getSdkVersion();
        if (sdkVersion != null) {
            this.f29717d.put("nativeSdkName", sdkVersion.m32922f());
            this.f29717d.put("nativeSdkVersion", sdkVersion.m32924h());
        }
        C7735y3 sessionReplay = c7725w3.getSessionReplay();
        this.f29717d.put("errorSampleRate", sessionReplay.m33690l());
        this.f29717d.put("sessionSampleRate", sessionReplay.m33695q());
        this.f29717d.put("maskAllImages", Boolean.valueOf(sessionReplay.m33684e().contains("android.widget.ImageView")));
        this.f29717d.put("maskAllText", Boolean.valueOf(sessionReplay.m33684e().contains("android.widget.TextView")));
        this.f29717d.put("quality", sessionReplay.m33691m().serializedName());
        this.f29717d.put("maskedViewClasses", sessionReplay.m33684e());
        this.f29717d.put("unmaskedViewClasses", sessionReplay.m33697s());
        if (sessionReplay.m33692n() == EnumC7006S1.PIXEL_COPY) {
            str = "pixelCopy";
        } else {
            str = "canvas";
        }
        this.f29717d.put("screenshotStrategy", str);
        this.f29717d.put("networkDetailHasUrls", Boolean.valueOf(!sessionReplay.m33686g().isEmpty()));
        if (sessionReplay.m33686g().isEmpty()) {
            return;
        }
        this.f29717d.put("networkDetailAllowUrls", sessionReplay.m33686g());
        this.f29717d.put("networkRequestHeaders", sessionReplay.m33688j());
        this.f29717d.put("networkResponseHeaders", sessionReplay.m33689k());
        this.f29717d.put("networkCaptureBodies", Boolean.valueOf(sessionReplay.m33700v()));
        if (sessionReplay.m33687h().isEmpty()) {
            return;
        }
        this.f29717d.put("networkDetailDenyUrls", sessionReplay.m33687h());
    }
}
