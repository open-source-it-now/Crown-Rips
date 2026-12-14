package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.share.widget.C5039c;
import p342c4.InterfaceC4073a;
import p545s4.AbstractC8962e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class FBShareButtonManager extends SimpleViewManager<C5039c> {
    public static final String REACT_CLASS = "RCTFBShareButton";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC4073a(name = "shareContent")
    public void setShareContent(C5039c c5039c, ReadableMap readableMap) {
        AbstractC8962e abstractC8962eM22018e = AbstractC5035f.m22018e(readableMap);
        if (abstractC8962eM22018e != null) {
            c5039c.setShareContent(abstractC8962eM22018e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C5039c createViewInstance(C4831X c4831x) {
        return new C5039c(c4831x);
    }
}
