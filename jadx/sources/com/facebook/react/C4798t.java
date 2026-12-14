package com.facebook.react;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p502ws.WebSocketProtocol;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.facebook.react.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4798t {

    /* JADX INFO: renamed from: b */
    private static final a f19116b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Map f19117c = AbstractC7944L.m34336l(AbstractC8213r.m35247a(23, "select"), AbstractC8213r.m35247a(66, "select"), AbstractC8213r.m35247a(62, "select"), AbstractC8213r.m35247a(Integer.valueOf(WebSocketProtocol.PAYLOAD_SHORT), "play"), AbstractC8213r.m35247a(127, "pause"), AbstractC8213r.m35247a(85, "playPause"), AbstractC8213r.m35247a(89, "rewind"), AbstractC8213r.m35247a(90, "fastForward"), AbstractC8213r.m35247a(86, "stop"), AbstractC8213r.m35247a(87, "next"), AbstractC8213r.m35247a(88, "previous"), AbstractC8213r.m35247a(19, "up"), AbstractC8213r.m35247a(22, "right"), AbstractC8213r.m35247a(20, "down"), AbstractC8213r.m35247a(21, "left"), AbstractC8213r.m35247a(165, "info"), AbstractC8213r.m35247a(82, "menu"), AbstractC8213r.m35247a(166, "channelUp"), AbstractC8213r.m35247a(167, "channelDown"));

    /* JADX INFO: renamed from: a */
    private int f19118a = -1;

    /* JADX INFO: renamed from: com.facebook.react.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m20942b(ReactContext reactContext, String str, int i10, int i11) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i11);
        if (i10 != -1) {
            writableNativeMap.putInt("tag", i10);
        }
        reactContext.emitDeviceEvent("onHWKeyEvent", writableNativeMap);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m20943c(C4798t c4798t, ReactContext reactContext, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        c4798t.m20942b(reactContext, str, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m20944a(ReactContext context) {
        C4798t c4798t;
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = this.f19118a;
        if (i10 != -1) {
            c4798t = this;
            m20943c(c4798t, context, "blur", i10, 0, 8, null);
        } else {
            c4798t = this;
        }
        c4798t.f19118a = -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m20945d(KeyEvent ev, ReactContext context) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(context, "context");
        int keyCode = ev.getKeyCode();
        int action = ev.getAction();
        if (action == 1 || action == 0) {
            Map map = f19117c;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                m20942b(context, (String) map.get(Integer.valueOf(keyCode)), this.f19118a, action);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m20946e(View newFocusedView, ReactContext context) {
        Intrinsics.checkNotNullParameter(newFocusedView, "newFocusedView");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.f19118a == newFocusedView.getId()) {
            return;
        }
        int i10 = this.f19118a;
        if (i10 != -1) {
            m20943c(this, context, "blur", i10, 0, 8, null);
        }
        this.f19118a = newFocusedView.getId();
        m20943c(this, context, "focus", newFocusedView.getId(), 0, 8, null);
    }
}
