package p381f4;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.C4878z;

/* JADX INFO: renamed from: f4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6456d extends AbstractC6457e {

    /* JADX INFO: renamed from: i */
    private final int f24904i;

    /* JADX INFO: renamed from: j */
    private final int f24905j;

    public C6456d(int i10, int i11, int i12, int i13) {
        super(i10, i11);
        this.f24904i = i12;
        this.f24905j = i13;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("width", C4878z.m21279g(this.f24904i));
        writableMapCreateMap.putDouble("height", C4878z.m21279g(this.f24905j));
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topContentSizeChange";
    }

    public C6456d(int i10, int i11, int i12) {
        this(-1, i10, i11, i12);
    }
}
