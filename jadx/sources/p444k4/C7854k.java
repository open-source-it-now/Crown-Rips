package p444k4;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC4838c;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: renamed from: k4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7854k extends AbstractC4838c {
    public C7854k(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: a */
    public void mo21117b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "resume":
                ((InterfaceC7855l) this.f19294a).resume(view);
                break;
            case "play":
                ((InterfaceC7855l) this.f19294a).play(view, readableArray.getInt(0), readableArray.getInt(1));
                break;
            case "pause":
                ((InterfaceC7855l) this.f19294a).pause(view);
                break;
            case "reset":
                ((InterfaceC7855l) this.f19294a).reset(view);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC4838c, com.facebook.react.uimanager.InterfaceC4845f0
    /* JADX INFO: renamed from: d */
    public void mo21118d(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1931191604:
                if (str.equals("imageAssetsFolder")) {
                    b10 = 0;
                }
                break;
            case -1698420908:
                if (str.equals("sourceURL")) {
                    b10 = 1;
                }
                break;
            case -1620771041:
                if (str.equals("textFiltersIOS")) {
                    b10 = 2;
                }
                break;
            case -1574978155:
                if (str.equals("applyOpacityToLayersAndroid")) {
                    b10 = 3;
                }
                break;
            case -1111735389:
                if (str.equals("sourceJson")) {
                    b10 = 4;
                }
                break;
            case -1111633594:
                if (str.equals("sourceName")) {
                    b10 = 5;
                }
                break;
            case -1073046328:
                if (str.equals("cacheComposition")) {
                    b10 = 6;
                }
                break;
            case -1001078227:
                if (str.equals(ReactProgressBarViewManager.PROP_PROGRESS)) {
                    b10 = 7;
                }
                break;
            case -413415295:
                if (str.equals("textFiltersAndroid")) {
                    b10 = 8;
                }
                break;
            case -204076609:
                if (str.equals("sourceDotLottieURI")) {
                    b10 = 9;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    b10 = 10;
                }
                break;
            case 95945896:
                if (str.equals("dummy")) {
                    b10 = 11;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    b10 = 12;
                }
                break;
            case 399078087:
                if (str.equals("hardwareAccelerationAndroid")) {
                    b10 = 13;
                }
                break;
            case 1192042876:
                if (str.equals("enableSafeModeAndroid")) {
                    b10 = 14;
                }
                break;
            case 1193882713:
                if (str.equals("renderMode")) {
                    b10 = 15;
                }
                break;
            case 1410565912:
                if (str.equals("colorFilters")) {
                    b10 = 16;
                }
                break;
            case 1438608771:
                if (str.equals("autoPlay")) {
                    b10 = 17;
                }
                break;
            case 2049757303:
                if (str.equals("resizeMode")) {
                    b10 = 18;
                }
                break;
            case 2111299681:
                if (str.equals("enableMergePathsAndroidForKitKatAndAbove")) {
                    b10 = 19;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((InterfaceC7855l) this.f19294a).setImageAssetsFolder(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((InterfaceC7855l) this.f19294a).setSourceURL(view, obj != null ? (String) obj : null);
                break;
            case 2:
                ((InterfaceC7855l) this.f19294a).setTextFiltersIOS(view, (ReadableArray) obj);
                break;
            case 3:
                ((InterfaceC7855l) this.f19294a).setApplyOpacityToLayersAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((InterfaceC7855l) this.f19294a).setSourceJson(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC7855l) this.f19294a).setSourceName(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC7855l) this.f19294a).setCacheComposition(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((InterfaceC7855l) this.f19294a).setProgress(view, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case 8:
                ((InterfaceC7855l) this.f19294a).setTextFiltersAndroid(view, (ReadableArray) obj);
                break;
            case 9:
                ((InterfaceC7855l) this.f19294a).setSourceDotLottieURI(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((InterfaceC7855l) this.f19294a).setLoop(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((InterfaceC7855l) this.f19294a).setDummy(view, (ReadableMap) obj);
                break;
            case 12:
                ((InterfaceC7855l) this.f19294a).setSpeed(view, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 13:
                ((InterfaceC7855l) this.f19294a).setHardwareAccelerationAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((InterfaceC7855l) this.f19294a).setEnableSafeModeAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((InterfaceC7855l) this.f19294a).setRenderMode(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((InterfaceC7855l) this.f19294a).setColorFilters(view, (ReadableArray) obj);
                break;
            case 17:
                ((InterfaceC7855l) this.f19294a).setAutoPlay(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                ((InterfaceC7855l) this.f19294a).setResizeMode(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((InterfaceC7855l) this.f19294a).setEnableMergePathsAndroidForKitKatAndAbove(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo21118d(view, str, obj);
                break;
        }
    }
}
