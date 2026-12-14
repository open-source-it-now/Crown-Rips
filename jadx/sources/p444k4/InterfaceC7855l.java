package p444k4;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.InterfaceC4865p0;

/* JADX INFO: renamed from: k4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7855l extends InterfaceC4865p0 {
    void pause(View view);

    void play(View view, int i10, int i11);

    void reset(View view);

    void resume(View view);

    void setApplyOpacityToLayersAndroid(View view, boolean z10);

    void setAutoPlay(View view, boolean z10);

    void setCacheComposition(View view, boolean z10);

    void setColorFilters(View view, ReadableArray readableArray);

    void setDummy(View view, ReadableMap readableMap);

    void setEnableMergePathsAndroidForKitKatAndAbove(View view, boolean z10);

    void setEnableSafeModeAndroid(View view, boolean z10);

    void setHardwareAccelerationAndroid(View view, boolean z10);

    void setImageAssetsFolder(View view, String str);

    void setLoop(View view, boolean z10);

    void setProgress(View view, float f10);

    void setRenderMode(View view, String str);

    void setResizeMode(View view, String str);

    void setSourceDotLottieURI(View view, String str);

    void setSourceJson(View view, String str);

    void setSourceName(View view, String str);

    void setSourceURL(View view, String str);

    void setSpeed(View view, double d10);

    void setTextFiltersAndroid(View view, ReadableArray readableArray);

    void setTextFiltersIOS(View view, ReadableArray readableArray);
}
