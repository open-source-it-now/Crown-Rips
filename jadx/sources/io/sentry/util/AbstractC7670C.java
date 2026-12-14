package io.sentry.util;

import io.sentry.C6940F;
import io.sentry.EnumC7581q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.util.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7670C {

    /* JADX INFO: renamed from: a */
    private static final Map f29826a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static List m33337a(EnumC7581q3 enumC7581q3) {
        ArrayList arrayList = new ArrayList();
        EnumC7581q3 enumC7581q4 = EnumC7581q3.AGENT;
        if (enumC7581q4 == enumC7581q3 || EnumC7581q3.AGENTLESS_SPRING == enumC7581q3) {
            arrayList.add("auto.http.spring_jakarta.webmvc");
            arrayList.add("auto.http.spring.webmvc");
            arrayList.add("auto.http.spring7.webmvc");
            arrayList.add("auto.spring_jakarta.webflux");
            arrayList.add("auto.spring.webflux");
            arrayList.add("auto.spring7.webflux");
            arrayList.add("auto.db.jdbc");
            arrayList.add("auto.http.spring_jakarta.webclient");
            arrayList.add("auto.http.spring.webclient");
            arrayList.add("auto.http.spring7.webclient");
            arrayList.add("auto.http.spring_jakarta.restclient");
            arrayList.add("auto.http.spring.restclient");
            arrayList.add("auto.http.spring7.restclient");
            arrayList.add("auto.http.spring_jakarta.resttemplate");
            arrayList.add("auto.http.spring.resttemplate");
            arrayList.add("auto.http.spring7.resttemplate");
            arrayList.add("auto.http.openfeign");
            arrayList.add("auto.http.ktor-client");
        }
        if (enumC7581q4 == enumC7581q3) {
            arrayList.add("auto.graphql.graphql");
            arrayList.add("auto.graphql.graphql22");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33338b(List list, String str) {
        if (str != null && list != null && !list.isEmpty()) {
            Map map = f29826a;
            if (map.containsKey(str)) {
                return ((Boolean) map.get(str)).booleanValue();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C6940F) it.next()).m30433a().equalsIgnoreCase(str)) {
                    f29826a.put(str, Boolean.TRUE);
                    return true;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    if (((C6940F) it2.next()).m30434b(str)) {
                        f29826a.put(str, Boolean.TRUE);
                        return true;
                    }
                    continue;
                } catch (Throwable unused) {
                }
            }
            f29826a.put(str, Boolean.FALSE);
        }
        return false;
    }
}
