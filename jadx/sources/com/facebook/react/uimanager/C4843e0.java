package com.facebook.react.uimanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p124K3.C1219i;
import p462l8.AbstractC8213r;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4843e0 {

    /* JADX INFO: renamed from: a */
    public static final C4843e0 f19303a = new C4843e0();

    private C4843e0() {
    }

    /* JADX INFO: renamed from: a */
    public static final Map m21128a() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("bubblingEventTypes", C4841d0.f19297b), AbstractC8213r.m35247a("directEventTypes", C4841d0.f19298c));
    }

    /* JADX INFO: renamed from: b */
    public static final Map m21129b(InterfaceC4863o0 resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return AbstractC7944L.m34339o(C4841d0.f19299d, AbstractC7944L.m34336l(AbstractC8213r.m35247a("ViewManagerNames", new ArrayList(resolver.mo20920a())), AbstractC8213r.m35247a("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    /* JADX INFO: renamed from: c */
    public static final Map m21130c(List viewManagers, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(viewManagers, "viewManagers");
        Map mapV = AbstractC7944L.m34346v(C4841d0.f19299d);
        Map map3 = C4841d0.f19297b;
        Map map4 = C4841d0.f19298c;
        if (map != null) {
            map.putAll(map3);
        }
        if (map2 != null) {
            map2.putAll(map4);
        }
        Iterator it = viewManagers.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Map mapM21131d = m21131d(viewManager, null, null, map, map2);
            if (!mapM21131d.isEmpty()) {
                mapV.put(name, mapM21131d);
            }
        }
        mapV.put("genericBubblingEventTypes", map3);
        mapV.put("genericDirectEventTypes", map4);
        return mapV;
    }

    /* JADX INFO: renamed from: d */
    public static final Map m21131d(ViewManager viewManager, Map map, Map map2, Map map3, Map map4) {
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (C1219i.m4570b() && C1219i.m4571c()) {
                exportedCustomBubblingEventTypeConstants = f19303a.m21134e(exportedCustomBubblingEventTypeConstants);
            }
            C4843e0 c4843e0 = f19303a;
            c4843e0.m21132f(map3, exportedCustomBubblingEventTypeConstants);
            c4843e0.m21132f(exportedCustomBubblingEventTypeConstants, map);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        } else if (map != null) {
            linkedHashMap.put("bubblingEventTypes", map);
        }
        Map exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        C4843e0 c4843e1 = f19303a;
        String name = viewManager.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        c4843e1.m21133g(name, exportedCustomDirectEventTypeConstants);
        if (exportedCustomDirectEventTypeConstants != null) {
            if (C1219i.m4570b() && C1219i.m4571c()) {
                exportedCustomDirectEventTypeConstants = c4843e1.m21134e(exportedCustomDirectEventTypeConstants);
            }
            c4843e1.m21132f(map4, exportedCustomDirectEventTypeConstants);
            c4843e1.m21132f(exportedCustomDirectEventTypeConstants, map2);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        } else if (map2 != null) {
            linkedHashMap.put("directEventTypes", map2);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            Intrinsics.m34619d(nativeProps);
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: f */
    private final void m21132f(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && C8015K.m34649n(value) && C8015K.m34649n(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map3 = new HashMap((Map) obj);
                    map.replace(str, C8015K.m34639d(map3));
                    obj = map3;
                }
                Map mapM34639d = C8015K.m34639d(obj);
                Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                m21132f(mapM34639d, C8015K.m34639d(value));
            } else {
                map.put(str, value);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m21133g(String str, Map map) {
        String str2;
        if (!C9327a.f34962b || map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            Object value = entry.getValue();
            if (C8015K.m34649n(value) && (str2 = (String) ((Map) value).get("registrationName")) != null && StringsKt.m35015K(str3, "top", false, 2, null) && StringsKt.m35015K(str2, "on", false, 2, null)) {
                String strSubstring = str3.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = str2.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                if (!Intrinsics.m34617b(strSubstring, strSubstring2)) {
                    AbstractC1026a.m3959j("UIManagerModuleConstantsHelper", "Direct event name for '" + str + "' doesn't correspond to the naming convention, expected 'topEventName'->'onEventName', got '" + str3 + "'->'" + str2 + "'");
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Map m21134e(Map eventsToNormalize) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(eventsToNormalize, "eventsToNormalize");
        HashSet<String> hashSet = new HashSet();
        for (String str : eventsToNormalize.keySet()) {
            if (!StringsKt.m35015K(str, "top", false, 2, null)) {
                hashSet.add(str);
            }
        }
        if (!(eventsToNormalize instanceof HashMap)) {
            eventsToNormalize = new HashMap(eventsToNormalize);
        }
        for (String str2 : hashSet) {
            Object obj = eventsToNormalize.get(str2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (StringsKt.m35015K(str2, "on", false, 2, null)) {
                strSubstring = str2.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                String strSubstring2 = str2.substring(0, 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = strSubstring2.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                String strSubstring3 = str2.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                strSubstring = upperCase + strSubstring3;
            }
            eventsToNormalize.put("top" + strSubstring, obj);
        }
        return eventsToNormalize;
    }
}
