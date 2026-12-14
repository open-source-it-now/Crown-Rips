package com.google.firebase.datatransport;

import android.content.Context;
import com.google.android.datatransport.cct.C5107a;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import p017B4.C0170t;
import p632z4.InterfaceC9492i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC9492i m24244a(ComponentContainer componentContainer) {
        C0170t.m695f((Context) componentContainer.get(Context.class));
        return C0170t.m693c().m697g(C5107a.f20329g);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC9492i m24245b(ComponentContainer componentContainer) {
        C0170t.m695f((Context) componentContainer.get(Context.class));
        return C0170t.m693c().m697g(C5107a.f20330h);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC9492i m24246c(ComponentContainer componentContainer) {
        C0170t.m695f((Context) componentContainer.get(Context.class));
        return C0170t.m693c().m697g(C5107a.f20330h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.builder(InterfaceC9492i.class).name(LIBRARY_NAME).add(Dependency.required((Class<?>) Context.class)).factory(new ComponentFactory() { // from class: z5.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.m24246c(componentContainer);
            }
        }).build(), Component.builder(Qualified.qualified(LegacyTransportBackend.class, InterfaceC9492i.class)).add(Dependency.required((Class<?>) Context.class)).factory(new ComponentFactory() { // from class: z5.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.m24245b(componentContainer);
            }
        }).build(), Component.builder(Qualified.qualified(TransportBackend.class, InterfaceC9492i.class)).add(Dependency.required((Class<?>) Context.class)).factory(new ComponentFactory() { // from class: z5.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.m24244a(componentContainer);
            }
        }).build(), LibraryVersionComponent.create(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
