package io.invertase.firebase.app;

import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import io.invertase.firebase.utils.NativeRNFBTurboUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.invertase.firebase.app.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6886b implements InterfaceC4486M {
    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        if (AbstractC6885a.m30188a() == null) {
            AbstractC6885a.m30189b(reactApplicationContext.getApplicationContext());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NativeRNFBTurboApp(reactApplicationContext));
        arrayList.add(new NativeRNFBTurboUtils(reactApplicationContext));
        return arrayList;
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.EMPTY_LIST;
    }
}
