package p544s3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: s3.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8957z extends AbstractC8933b {

    /* JADX INFO: renamed from: f */
    public double f33603f;

    /* JADX INFO: renamed from: g */
    public double f33604g;

    /* JADX INFO: renamed from: h */
    private InterfaceC8934c f33605h;

    public C8957z(ReadableMap readableMap) {
        this.f33603f = readableMap != null ? readableMap.getDouble("value") : Double.NaN;
        this.f33604g = readableMap != null ? readableMap.getDouble("offset") : 0.0d;
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "ValueAnimatedNode[" + this.f33484d + "]: value: " + this.f33603f + " offset: " + this.f33604g;
    }

    /* JADX INFO: renamed from: i */
    public final void m38294i() {
        this.f33604g += this.f33603f;
        this.f33603f = 0.0d;
    }

    /* JADX INFO: renamed from: j */
    public final void m38295j() {
        this.f33603f += this.f33604g;
        this.f33604g = 0.0d;
    }

    /* JADX INFO: renamed from: k */
    public Object mo38227k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final double m38296l() {
        if (Double.isNaN(this.f33604g + this.f33603f)) {
            mo38210h();
        }
        return this.f33604g + this.f33603f;
    }

    /* JADX INFO: renamed from: m */
    public final void m38297m() {
        InterfaceC8934c interfaceC8934c = this.f33605h;
        if (interfaceC8934c != null) {
            double dM38296l = m38296l();
            double d10 = this.f33604g;
            interfaceC8934c.mo38216a(dM38296l - d10, d10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m38298n(InterfaceC8934c interfaceC8934c) {
        this.f33605h = interfaceC8934c;
    }

    public /* synthetic */ C8957z(ReadableMap readableMap, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : readableMap);
    }
}
