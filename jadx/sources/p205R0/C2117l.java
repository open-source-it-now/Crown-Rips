package p205R0;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: renamed from: R0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2117l extends AbstractC2120o {
    public C2117l(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: b */
    protected String mo8124b() {
        return "https://pinterest.com/pin/create/button/?url={url}&media=$media&description={message}";
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: h */
    protected String mo8125h() {
        return "com.pinterest";
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: i */
    protected String mo8126i() {
        return "market://details?id=com.pinterest";
    }

    @Override // p205R0.AbstractC2120o, p205R0.AbstractC2119n
    /* JADX INFO: renamed from: l */
    public void mo8127l(ReadableMap readableMap) {
        super.mo8127l(readableMap);
        mo8143m();
    }
}
