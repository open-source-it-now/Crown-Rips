package io.sentry;

import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.j1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7478j1 extends Closeable {
    /* JADX INFO: renamed from: t1 */
    static Date m32299t1(String str, ILogger iLogger) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return AbstractC7487l.m32409f(str);
            } catch (Exception e10) {
                iLogger.mo30529b(EnumC7422f3.ERROR, "Error when deserializing millis timestamp format.", e10);
                return null;
            }
        } catch (Exception unused) {
            return AbstractC7487l.m32410g(str);
        }
    }

    /* JADX INFO: renamed from: I */
    String mo32300I();

    /* JADX INFO: renamed from: I0 */
    Date mo32301I0(ILogger iLogger);

    /* JADX INFO: renamed from: M0 */
    Boolean mo32302M0();

    /* JADX INFO: renamed from: O */
    void mo32303O();

    /* JADX INFO: renamed from: Q */
    Integer mo32304Q();

    /* JADX INFO: renamed from: V */
    Long mo32305V();

    /* JADX INFO: renamed from: a1 */
    Float mo32306a1();

    /* JADX INFO: renamed from: d0 */
    TimeZone mo32307d0(ILogger iLogger);

    /* JADX INFO: renamed from: d1 */
    Object mo32308d1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0);

    /* JADX INFO: renamed from: f0 */
    String mo32309f0();

    boolean hasNext();

    /* JADX INFO: renamed from: m */
    void mo32310m(boolean z10);

    /* JADX INFO: renamed from: n0 */
    Map mo32311n0(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0);

    /* JADX INFO: renamed from: n1 */
    Object mo32312n1();

    double nextDouble();

    float nextFloat();

    int nextInt();

    long nextLong();

    /* JADX INFO: renamed from: p0 */
    void mo32313p0(ILogger iLogger, Map map, String str);

    EnumC7718b peek();

    /* JADX INFO: renamed from: q */
    void mo32314q();

    /* JADX INFO: renamed from: u */
    void mo32315u();

    /* JADX INFO: renamed from: u1 */
    List mo32316u1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0);

    /* JADX INFO: renamed from: v0 */
    Double mo32317v0();

    /* JADX INFO: renamed from: w */
    void mo32318w();

    /* JADX INFO: renamed from: z */
    void mo32319z();

    /* JADX INFO: renamed from: z0 */
    String mo32320z0();
}
