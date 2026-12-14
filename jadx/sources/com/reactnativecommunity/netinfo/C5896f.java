package com.reactnativecommunity.netinfo;

import com.facebook.react.AbstractC4491S;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.Map;
import p172O3.InterfaceC1784a;

/* JADX INFO: renamed from: com.reactnativecommunity.netinfo.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5896f extends AbstractC4491S {
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Map m25200e() {
        HashMap map = new HashMap();
        map.put(NativeRNCNetInfoSpec.NAME, new ReactModuleInfo(NativeRNCNetInfoSpec.NAME, NativeRNCNetInfoSpec.NAME, false, false, true, false, true));
        return map;
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() {
        return new InterfaceC1784a() { // from class: com.reactnativecommunity.netinfo.e
            @Override // p172O3.InterfaceC1784a
            /* JADX INFO: renamed from: a */
            public final Map mo7018a() {
                return C5896f.m25200e();
            }
        };
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals(NativeRNCNetInfoSpec.NAME)) {
            return new NetInfoModule(reactApplicationContext);
        }
        return null;
    }
}
