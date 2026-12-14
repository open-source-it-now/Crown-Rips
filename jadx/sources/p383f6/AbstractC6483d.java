package p383f6;

import android.content.Context;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6483d {

    /* JADX INFO: renamed from: a */
    private static final String f25022a = String.format("%s.java", AbstractC6483d.class.getSimpleName());

    /* JADX INFO: renamed from: b */
    private static List f25023b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private static EnumC6480a f25024c = EnumC6480a.WARN;

    /* JADX INFO: renamed from: d */
    private static EnumC6480a f25025d = EnumC6480a.FATAL;

    /* JADX INFO: renamed from: a */
    public static void m27582a(InterfaceC6482c interfaceC6482c) {
        f25023b.add(interfaceC6482c);
    }

    /* JADX INFO: renamed from: b */
    public static void m27583b(String str, Object... objArr) {
        Pair pairM27586e = m27586e();
        m27590i(EnumC6480a.DEBUG, (String) pairM27586e.first, (String) pairM27586e.second, str, true, objArr);
    }

    /* JADX INFO: renamed from: c */
    public static void m27584c(String str, Object... objArr) {
        Pair pairM27586e = m27586e();
        m27590i(EnumC6480a.ERROR, (String) pairM27586e.first, (String) pairM27586e.second, str, true, objArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m27585d(String str, Object... objArr) {
        Pair pairM27586e = m27586e();
        m27590i(EnumC6480a.FATAL, (String) pairM27586e.first, (String) pairM27586e.second, str, true, objArr);
    }

    /* JADX INFO: renamed from: e */
    private static Pair m27586e() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i10 = 2; i10 < stackTrace.length; i10++) {
            StackTraceElement stackTraceElement = stackTrace[i10];
            if (stackTraceElement.getFileName() != null && !stackTraceElement.getFileName().equals(f25022a)) {
                return new Pair(stackTraceElement.getFileName(), stackTraceElement.getMethodName());
            }
        }
        throw new IllegalStateException("Get a stack trace that never leaves the OptiLoggerStreamsContainer class!");
    }

    /* JADX INFO: renamed from: f */
    public static List m27587f() {
        return new ArrayList(f25023b);
    }

    /* JADX INFO: renamed from: g */
    public static EnumC6480a m27588g() {
        return f25025d;
    }

    /* JADX INFO: renamed from: h */
    public static void m27589h(Context context) {
        m27582a(new C6484e(context, context.getSharedPreferences("com.optimove.sdk.core", 0).getInt("tenantId", -1)));
        m27582a(new C6481b());
    }

    /* JADX INFO: renamed from: i */
    private static void m27590i(EnumC6480a enumC6480a, String str, String str2, String str3, boolean z10, Object... objArr) {
        if (objArr.length != 0) {
            str3 = String.format(str3, objArr);
        }
        for (InterfaceC6482c interfaceC6482c : new ArrayList(f25023b)) {
            if (interfaceC6482c != null && (!interfaceC6482c.mo27580a() || enumC6480a.m27579b() >= f25024c.m27579b())) {
                if (interfaceC6482c.mo27580a() || (enumC6480a.m27579b() >= f25025d.m27579b() && z10)) {
                    interfaceC6482c.mo27581b(enumC6480a, str, str2, str3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m27591j(EnumC6480a enumC6480a) {
        f25025d = enumC6480a;
    }

    /* JADX INFO: renamed from: k */
    public static void m27592k(EnumC6480a enumC6480a) {
        f25024c = enumC6480a;
    }

    /* JADX INFO: renamed from: l */
    public static void m27593l(String str, Object... objArr) {
        Pair pairM27586e = m27586e();
        m27590i(EnumC6480a.WARN, (String) pairM27586e.first, (String) pairM27586e.second, str, true, objArr);
    }
}
