package com.facebook.react.defaults;

import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.C4797s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.defaults.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4550b extends C4797s {

    /* JADX INFO: renamed from: f */
    private final boolean f18409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4550b(AbstractActivityC4776p activity, String mainComponentName, boolean z10) {
        super(activity, mainComponentName);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mainComponentName, "mainComponentName");
        this.f18409f = z10;
    }

    @Override // com.facebook.react.C4797s
    protected boolean isFabricEnabled() {
        return this.f18409f;
    }
}
