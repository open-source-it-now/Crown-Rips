package p508p4;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: p4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8593c extends AbstractC6457e {

    /* JADX INFO: renamed from: i */
    private final EnumC8591a f32428i;

    /* JADX INFO: renamed from: j */
    private final boolean f32429j;

    /* JADX INFO: renamed from: k */
    private final ReadableMap f32430k;

    /* JADX INFO: renamed from: l */
    private final ReadableMap f32431l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8593c(int i10, int i11, EnumC8591a mode, Rect targetRect, Rect thresholdRect, boolean z10) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        Intrinsics.checkNotNullParameter(thresholdRect, "thresholdRect");
        this.f32428i = mode;
        this.f32429j = z10;
        this.f32430k = AbstractC8594d.m37137b(targetRect);
        this.f32431l = AbstractC8594d.m37137b(thresholdRect);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: e */
    protected boolean mo27467e() {
        return this.f32429j;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    public WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("mode", this.f32428i.m37135b());
        writableMapCreateMap.putMap("targetRect", this.f32430k);
        writableMapCreateMap.putMap("thresholdRect", this.f32431l);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "modeChange";
    }
}
