package io.sentry;

import io.sentry.backpressure.C7354c;
import io.sentry.backpressure.InterfaceC7353b;
import io.sentry.cache.C7380t;
import io.sentry.cache.InterfaceC7367g;
import io.sentry.clientreport.C7389e;
import io.sentry.clientreport.C7394j;
import io.sentry.clientreport.InterfaceC7392h;
import io.sentry.internal.debugmeta.C7466b;
import io.sentry.internal.debugmeta.InterfaceC7465a;
import io.sentry.internal.gestures.InterfaceC7468a;
import io.sentry.internal.modules.C7474e;
import io.sentry.internal.modules.InterfaceC7471b;
import io.sentry.logger.C7492a;
import io.sentry.logger.InterfaceC7495d;
import io.sentry.metrics.C7505a;
import io.sentry.metrics.InterfaceC7508d;
import io.sentry.protocol.C7568r;
import io.sentry.transport.C7654r;
import io.sentry.transport.C7656t;
import io.sentry.transport.InterfaceC7653q;
import io.sentry.util.AbstractC7668A;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.AbstractC7708y;
import io.sentry.util.C7678a;
import io.sentry.util.C7694p;
import io.sentry.util.C7699s;
import io.sentry.util.runtime.C7698b;
import io.sentry.util.runtime.InterfaceC7697a;
import io.sentry.util.thread.C7702b;
import io.sentry.util.thread.InterfaceC7701a;
import java.io.File;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: io.sentry.w3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7725w3 {
    static final EnumC7422f3 DEFAULT_DIAGNOSTIC_LEVEL = EnumC7422f3.DEBUG;
    private static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    public static final long MAX_EVENT_SIZE_BYTES = 1048576;
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private InterfaceC7353b backpressureMonitor;
    private a beforeBreadcrumb;
    private b beforeEnvelopeCallback;
    private c beforeSend;
    private c beforeSendFeedback;
    private d beforeSendReplay;
    private e beforeSendTransaction;
    private final Set<String> bundleIds;
    private String cacheDirPath;
    private boolean captureOpenTelemetryEvents;
    InterfaceC7392h clientReportRecorder;
    private InterfaceC7458i compositePerformanceCollector;
    private InterfaceC6975M connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List<String> contextTags;
    private InterfaceC6980N continuousProfiler;
    private f cron;
    private final C7694p dateProvider;
    private long deadlineTimeout;
    private boolean debug;
    private InterfaceC7465a debugMetaLoader;
    private EnumC6957I1 defaultScopeType;
    private final List<String> defaultTracePropagationTargets;
    private EnumC7422f3 diagnosticLevel;
    private String dist;
    private String distinctId;
    private g distribution;
    private InterfaceC6985O distributionController;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableDeduplication;
    private boolean enableEventSizeLimiting;
    private boolean enableExternalConfiguration;
    private boolean enablePrettySerializationOutput;
    private boolean enableScopePersistence;
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private InterfaceC7367g envelopeDiskCache;
    private final C7694p envelopeReader;
    private String environment;
    private final List<InterfaceC6925C> eventProcessors;
    private InterfaceC7405d0 executorService;
    private final C6930D experimental;
    private ILogger fatalLogger;
    private C7049a3 feedbackOptions;
    private long flushTimeoutMillis;
    private boolean forceInit;
    private C6945G fullyDisplayedReporter;
    private final List<InterfaceC7468a> gestureTargetLocators;
    private Boolean globalHubMode;
    private Long idleTimeout;
    private List<C6940F> ignoredCheckIns;
    private List<C6940F> ignoredErrors;
    private final Set<Class<? extends Throwable>> ignoredExceptionsForType;
    private List<C6940F> ignoredSpanOrigins;
    private List<C6940F> ignoredTransactions;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private EnumC7514n0 initPriority;
    private EnumC7521o0 instrumenter;
    private final List<InterfaceC7527p0> integrations;
    private volatile C7409d4 internalTracesSampler;
    protected final C7678a lock;
    private ILogger logger;
    private h logs;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxFeatureFlags;
    private int maxQueueSize;
    private n maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private i metrics;
    private InterfaceC7471b modulesLoader;
    private final List<InterfaceC7040Z> observers;
    private j onDiscard;
    private k onOversizedEvent;
    private EnumC7581q3 openTelemetryMode;
    private final List<InterfaceC7009T> optionsObservers;
    private final C7694p parsedDsn;
    private final List<InterfaceC7014U> performanceCollectors;
    private boolean printUncaughtStackTrace;
    private EnumC7632t1 profileLifecycle;
    private Double profileSessionSampleRate;
    private InterfaceC7030X profilerConverter;
    private Double profilesSampleRate;
    private l profilesSampler;
    private String profilingTracesDirPath;
    private int profilingTracesHz;
    private String proguardUuid;
    private boolean propagateTraceparent;
    private m proxy;
    private int readTimeoutMillis;
    private String release;
    private InterfaceC7738z1 replayController;
    private InterfaceC7697a runtimeManager;
    private Double sampleRate;
    private C7568r sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final C7694p serializer;
    private String serverName;
    private long sessionFlushTimeoutMillis;
    private C7735y3 sessionReplay;
    private long sessionTrackingIntervalMillis;
    private long shutdownTimeoutMillis;
    private InterfaceC7429g0 socketTagger;
    private InterfaceC7459i0 spanFactory;
    private String spotlightConnectionUrl;
    private SSLSocketFactory sslSocketFactory;
    private boolean startProfilerOnAppStart;
    private final Map<String, String> tags;
    private InterfaceC7701a threadChecker;
    private boolean traceOptionsRequests;
    private List<String> tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private o tracesSampler;
    private InterfaceC7483k0 transactionProfiler;
    private InterfaceC7488l0 transportFactory;
    private InterfaceC7653q transportGate;
    private InterfaceC7501m0 versionDetector;
    private final List<Object> viewHierarchyExporters;

    /* JADX INFO: renamed from: io.sentry.w3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        C7410e mo31537a(C7410e c7410e, C6950H c6950h);
    }

    /* JADX INFO: renamed from: io.sentry.w3$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo30676c(C7580q2 c7580q2, C6950H c6950h);
    }

    /* JADX INFO: renamed from: io.sentry.w3$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        C7023V2 mo33008a(C7023V2 c7023v2, C6950H c6950h);
    }

    /* JADX INFO: renamed from: io.sentry.w3$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
    }

    /* JADX INFO: renamed from: io.sentry.w3$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
    }

    /* JADX INFO: renamed from: io.sentry.w3$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        private Long f29960a;

        /* JADX INFO: renamed from: b */
        private Long f29961b;

        /* JADX INFO: renamed from: c */
        private String f29962c;

        /* JADX INFO: renamed from: d */
        private Long f29963d;

        /* JADX INFO: renamed from: e */
        private Long f29964e;

        /* JADX INFO: renamed from: a */
        public Long m33608a() {
            return this.f29960a;
        }

        /* JADX INFO: renamed from: b */
        public Long m33609b() {
            return this.f29963d;
        }

        /* JADX INFO: renamed from: c */
        public Long m33610c() {
            return this.f29961b;
        }

        /* JADX INFO: renamed from: d */
        public Long m33611d() {
            return this.f29964e;
        }

        /* JADX INFO: renamed from: e */
        public String m33612e() {
            return this.f29962c;
        }

        /* JADX INFO: renamed from: f */
        public void m33613f(Long l10) {
            this.f29960a = l10;
        }

        /* JADX INFO: renamed from: g */
        public void m33614g(Long l10) {
            this.f29963d = l10;
        }

        /* JADX INFO: renamed from: h */
        public void m33615h(Long l10) {
            this.f29961b = l10;
        }

        /* JADX INFO: renamed from: i */
        public void m33616i(Long l10) {
            this.f29964e = l10;
        }

        /* JADX INFO: renamed from: j */
        public void m33617j(String str) {
            this.f29962c = str;
        }
    }

    /* JADX INFO: renamed from: io.sentry.w3$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public String f29965a = "";

        /* JADX INFO: renamed from: b */
        public String f29966b = "";

        /* JADX INFO: renamed from: c */
        public String f29967c = "";

        /* JADX INFO: renamed from: d */
        public String f29968d = "https://sentry.io";

        /* JADX INFO: renamed from: e */
        public String f29969e = null;
    }

    /* JADX INFO: renamed from: io.sentry.w3$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h {

        /* JADX INFO: renamed from: a */
        private boolean f29970a = false;

        /* JADX INFO: renamed from: b */
        private InterfaceC7495d f29971b = new C7492a();

        /* JADX INFO: renamed from: a */
        public InterfaceC7495d m33618a() {
            return this.f29971b;
        }

        /* JADX INFO: renamed from: b */
        public boolean m33619b() {
            return this.f29970a;
        }

        /* JADX INFO: renamed from: c */
        public void m33620c(boolean z10) {
            this.f29970a = z10;
        }

        /* JADX INFO: renamed from: d */
        public void m33621d(InterfaceC7495d interfaceC7495d) {
            this.f29971b = interfaceC7495d;
        }
    }

    /* JADX INFO: renamed from: io.sentry.w3$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i {

        /* JADX INFO: renamed from: a */
        private boolean f29972a = true;

        /* JADX INFO: renamed from: b */
        private InterfaceC7508d f29973b = new C7505a();

        /* JADX INFO: renamed from: a */
        public InterfaceC7508d m33622a() {
            return this.f29973b;
        }

        /* JADX INFO: renamed from: b */
        public boolean m33623b() {
            return this.f29972a;
        }

        /* JADX INFO: renamed from: c */
        public void m33624c(boolean z10) {
            this.f29972a = z10;
        }

        /* JADX INFO: renamed from: d */
        public void m33625d(InterfaceC7508d interfaceC7508d) {
            this.f29973b = interfaceC7508d;
        }
    }

    /* JADX INFO: renamed from: io.sentry.w3$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface j {
    }

    /* JADX INFO: renamed from: io.sentry.w3$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface k {
    }

    /* JADX INFO: renamed from: io.sentry.w3$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface l {
    }

    /* JADX INFO: renamed from: io.sentry.w3$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m {

        /* JADX INFO: renamed from: a */
        private String f29974a;

        /* JADX INFO: renamed from: b */
        private String f29975b;

        /* JADX INFO: renamed from: c */
        private String f29976c;

        /* JADX INFO: renamed from: d */
        private String f29977d;

        /* JADX INFO: renamed from: e */
        private Proxy.Type f29978e;

        public m(String str, String str2, String str3, String str4) {
            this(str, str2, null, str3, str4);
        }

        /* JADX INFO: renamed from: a */
        public String m33626a() {
            return this.f29974a;
        }

        /* JADX INFO: renamed from: b */
        public String m33627b() {
            return this.f29977d;
        }

        /* JADX INFO: renamed from: c */
        public String m33628c() {
            return this.f29975b;
        }

        /* JADX INFO: renamed from: d */
        public Proxy.Type m33629d() {
            return this.f29978e;
        }

        /* JADX INFO: renamed from: e */
        public String m33630e() {
            return this.f29976c;
        }

        public m(String str, String str2, Proxy.Type type, String str3, String str4) {
            this.f29974a = str;
            this.f29975b = str2;
            this.f29978e = type;
            this.f29976c = str3;
            this.f29977d = str4;
        }
    }

    /* JADX INFO: renamed from: io.sentry.w3$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum n {
        NONE,
        SMALL,
        MEDIUM,
        ALWAYS
    }

    /* JADX INFO: renamed from: io.sentry.w3$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface o {
    }

    public C7725w3() {
        this(false);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC7529p2 m33603a() {
        return new C7461i2();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C7710v m33604b(C7725w3 c7725w3) {
        return new C7710v(c7725w3.dsn);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC6990P m33605c(C7725w3 c7725w3) {
        c7725w3.getClass();
        return new C7726x((InterfaceC7419f0) c7725w3.serializer.m33419a());
    }

    private C7568r createSdkVersion() {
        C7568r c7568r = new C7568r("sentry.java", "8.31.0");
        c7568r.m32927k("8.31.0");
        return c7568r;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC7419f0 m33606d(C7725w3 c7725w3) {
        c7725w3.getClass();
        return new C6926C0(c7725w3);
    }

    /* JADX INFO: renamed from: e */
    private void m33607e() {
        C7408d3.m32082d().m32084b("maven:io.sentry:sentry", "8.31.0");
    }

    public static C7725w3 empty() {
        return new C7725w3(true);
    }

    public void addBundleId(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            this.bundleIds.add(strTrim);
        }
    }

    public void addContextTag(String str) {
        this.contextTags.add(str);
    }

    public void addEventProcessor(InterfaceC6925C interfaceC6925C) {
        this.eventProcessors.add(interfaceC6925C);
    }

    public void addIgnoredCheckIn(String str) {
        if (this.ignoredCheckIns == null) {
            this.ignoredCheckIns = new ArrayList();
        }
        this.ignoredCheckIns.add(new C6940F(str));
    }

    public void addIgnoredError(String str) {
        if (this.ignoredErrors == null) {
            this.ignoredErrors = new ArrayList();
        }
        this.ignoredErrors.add(new C6940F(str));
    }

    public void addIgnoredExceptionForType(Class<? extends Throwable> cls) {
        this.ignoredExceptionsForType.add(cls);
    }

    public void addIgnoredSpanOrigin(String str) {
        if (this.ignoredSpanOrigins == null) {
            this.ignoredSpanOrigins = new ArrayList();
        }
        this.ignoredSpanOrigins.add(new C6940F(str));
    }

    public void addIgnoredTransaction(String str) {
        if (this.ignoredTransactions == null) {
            this.ignoredTransactions = new ArrayList();
        }
        this.ignoredTransactions.add(new C6940F(str));
    }

    public void addInAppExclude(String str) {
        this.inAppExcludes.add(str);
    }

    public void addInAppInclude(String str) {
        this.inAppIncludes.add(str);
    }

    public void addIntegration(InterfaceC7527p0 interfaceC7527p0) {
        this.integrations.add(interfaceC7527p0);
    }

    public void addOptionsObserver(InterfaceC7009T interfaceC7009T) {
        this.optionsObservers.add(interfaceC7009T);
    }

    public void addPerformanceCollector(InterfaceC7014U interfaceC7014U) {
        this.performanceCollectors.add(interfaceC7014U);
    }

    public void addScopeObserver(InterfaceC7040Z interfaceC7040Z) {
        this.observers.add(interfaceC7040Z);
    }

    boolean containsIgnoredExceptionForType(Throwable th) {
        return this.ignoredExceptionsForType.contains(th.getClass());
    }

    public C7380t findPersistingScopeObserver() {
        for (InterfaceC7040Z interfaceC7040Z : this.observers) {
            if (interfaceC7040Z instanceof C7380t) {
                return (C7380t) interfaceC7040Z;
            }
        }
        return null;
    }

    public InterfaceC7353b getBackpressureMonitor() {
        return this.backpressureMonitor;
    }

    public a getBeforeBreadcrumb() {
        return this.beforeBreadcrumb;
    }

    public b getBeforeEnvelopeCallback() {
        return this.beforeEnvelopeCallback;
    }

    public c getBeforeSend() {
        return this.beforeSend;
    }

    public c getBeforeSendFeedback() {
        return this.beforeSendFeedback;
    }

    public d getBeforeSendReplay() {
        return null;
    }

    public e getBeforeSendTransaction() {
        return null;
    }

    public Set<String> getBundleIds() {
        return this.bundleIds;
    }

    public String getCacheDirPath() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.dsnHash != null ? new File(this.cacheDirPath, this.dsnHash).getAbsolutePath() : this.cacheDirPath;
    }

    String getCacheDirPathWithoutDsn() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.cacheDirPath;
    }

    public InterfaceC7392h getClientReportRecorder() {
        return this.clientReportRecorder;
    }

    public InterfaceC7458i getCompositePerformanceCollector() {
        return this.compositePerformanceCollector;
    }

    public InterfaceC6975M getConnectionStatusProvider() {
        return this.connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public List<String> getContextTags() {
        return this.contextTags;
    }

    public InterfaceC6980N getContinuousProfiler() {
        return this.continuousProfiler;
    }

    public f getCron() {
        return this.cron;
    }

    public InterfaceC7529p2 getDateProvider() {
        return (InterfaceC7529p2) this.dateProvider.m33419a();
    }

    public long getDeadlineTimeout() {
        return this.deadlineTimeout;
    }

    public InterfaceC7465a getDebugMetaLoader() {
        return this.debugMetaLoader;
    }

    public EnumC6957I1 getDefaultScopeType() {
        return this.defaultScopeType;
    }

    public EnumC7422f3 getDiagnosticLevel() {
        return this.diagnosticLevel;
    }

    public String getDist() {
        return this.dist;
    }

    public String getDistinctId() {
        return this.distinctId;
    }

    public g getDistribution() {
        return this.distribution;
    }

    public InterfaceC6985O getDistributionController() {
        return this.distributionController;
    }

    public String getDsn() {
        return this.dsn;
    }

    public InterfaceC7367g getEnvelopeDiskCache() {
        return this.envelopeDiskCache;
    }

    public InterfaceC6990P getEnvelopeReader() {
        return (InterfaceC6990P) this.envelopeReader.m33419a();
    }

    public String getEnvironment() {
        String str = this.environment;
        return str != null ? str : DEFAULT_ENVIRONMENT;
    }

    public List<InterfaceC6925C> getEventProcessors() {
        return this.eventProcessors;
    }

    public InterfaceC7405d0 getExecutorService() {
        return this.executorService;
    }

    public C6930D getExperimental() {
        return this.experimental;
    }

    public ILogger getFatalLogger() {
        return this.fatalLogger;
    }

    public C7049a3 getFeedbackOptions() {
        return this.feedbackOptions;
    }

    public long getFlushTimeoutMillis() {
        return this.flushTimeoutMillis;
    }

    public C6945G getFullyDisplayedReporter() {
        return this.fullyDisplayedReporter;
    }

    public List<InterfaceC7468a> getGestureTargetLocators() {
        return this.gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    public List<C6940F> getIgnoredCheckIns() {
        return this.ignoredCheckIns;
    }

    public List<C6940F> getIgnoredErrors() {
        return this.ignoredErrors;
    }

    public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
        return this.ignoredExceptionsForType;
    }

    public List<C6940F> getIgnoredSpanOrigins() {
        return this.ignoredSpanOrigins;
    }

    public List<C6940F> getIgnoredTransactions() {
        return this.ignoredTransactions;
    }

    public List<String> getInAppExcludes() {
        return this.inAppExcludes;
    }

    public List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public EnumC7514n0 getInitPriority() {
        return this.initPriority;
    }

    public EnumC7521o0 getInstrumenter() {
        return this.instrumenter;
    }

    public List<InterfaceC7527p0> getIntegrations() {
        return this.integrations;
    }

    public C7409d4 getInternalTracesSampler() {
        if (this.internalTracesSampler == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.lock.m33360a();
            try {
                if (this.internalTracesSampler == null) {
                    this.internalTracesSampler = new C7409d4(this);
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return this.internalTracesSampler;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public h getLogs() {
        return this.logs;
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return this.maxCacheItems;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public int getMaxFeatureFlags() {
        return this.maxFeatureFlags;
    }

    public int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public n getMaxRequestBodySize() {
        return this.maxRequestBodySize;
    }

    public int getMaxSpans() {
        return this.maxSpans;
    }

    public long getMaxTraceFileSize() {
        return this.maxTraceFileSize;
    }

    public i getMetrics() {
        return this.metrics;
    }

    public InterfaceC7471b getModulesLoader() {
        return this.modulesLoader;
    }

    public j getOnDiscard() {
        return null;
    }

    public k getOnOversizedEvent() {
        return null;
    }

    public EnumC7581q3 getOpenTelemetryMode() {
        return this.openTelemetryMode;
    }

    public List<InterfaceC7009T> getOptionsObservers() {
        return this.optionsObservers;
    }

    public String getOutboxPath() {
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "outbox").getAbsolutePath();
    }

    public List<InterfaceC7014U> getPerformanceCollectors() {
        return this.performanceCollectors;
    }

    public EnumC7632t1 getProfileLifecycle() {
        return this.profileLifecycle;
    }

    public Double getProfileSessionSampleRate() {
        return this.profileSessionSampleRate;
    }

    public InterfaceC7030X getProfilerConverter() {
        return this.profilerConverter;
    }

    public Double getProfilesSampleRate() {
        return this.profilesSampleRate;
    }

    public l getProfilesSampler() {
        return null;
    }

    public String getProfilingTracesDirPath() {
        String str = this.profilingTracesDirPath;
        if (str != null && !str.isEmpty()) {
            return this.dsnHash != null ? new File(this.profilingTracesDirPath, this.dsnHash).getAbsolutePath() : this.profilingTracesDirPath;
        }
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "profiling_traces").getAbsolutePath();
    }

    public int getProfilingTracesHz() {
        return this.profilingTracesHz;
    }

    public String getProguardUuid() {
        return this.proguardUuid;
    }

    public m getProxy() {
        return this.proxy;
    }

    public int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public String getRelease() {
        return this.release;
    }

    public InterfaceC7738z1 getReplayController() {
        return this.replayController;
    }

    public InterfaceC7697a getRuntimeManager() {
        return this.runtimeManager;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public List<InterfaceC7040Z> getScopeObservers() {
        return this.observers;
    }

    public C7568r getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSentryClientName() {
        return this.sentryClientName;
    }

    public InterfaceC7419f0 getSerializer() {
        return (InterfaceC7419f0) this.serializer.m33419a();
    }

    public String getServerName() {
        return this.serverName;
    }

    public long getSessionFlushTimeoutMillis() {
        return this.sessionFlushTimeoutMillis;
    }

    public C7735y3 getSessionReplay() {
        return this.sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return this.sessionTrackingIntervalMillis;
    }

    public long getShutdownTimeoutMillis() {
        return this.shutdownTimeoutMillis;
    }

    public InterfaceC7429g0 getSocketTagger() {
        return this.socketTagger;
    }

    public InterfaceC7459i0 getSpanFactory() {
        return this.spanFactory;
    }

    public String getSpotlightConnectionUrl() {
        return this.spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public InterfaceC7701a getThreadChecker() {
        return this.threadChecker;
    }

    public List<String> getTracePropagationTargets() {
        List<String> list = this.tracePropagationTargets;
        return list == null ? this.defaultTracePropagationTargets : list;
    }

    public Double getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public o getTracesSampler() {
        return null;
    }

    public InterfaceC7483k0 getTransactionProfiler() {
        return this.transactionProfiler;
    }

    public InterfaceC7488l0 getTransportFactory() {
        return this.transportFactory;
    }

    public InterfaceC7653q getTransportGate() {
        return this.transportGate;
    }

    public InterfaceC7501m0 getVersionDetector() {
        return this.versionDetector;
    }

    public final List<Object> getViewHierarchyExporters() {
        return this.viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return this.attachServerName;
    }

    public boolean isAttachStacktrace() {
        return this.attachStacktrace;
    }

    public boolean isAttachThreads() {
        return this.attachThreads;
    }

    public boolean isCaptureOpenTelemetryEvents() {
        return this.captureOpenTelemetryEvents;
    }

    public boolean isContinuousProfilingEnabled() {
        Double d10;
        return this.profilesSampleRate == null && (d10 = this.profileSessionSampleRate) != null && d10.doubleValue() > 0.0d;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableAppStartProfiling() {
        return (isProfilingEnabled() || isContinuousProfilingEnabled()) && this.enableAppStartProfiling;
    }

    public boolean isEnableAutoSessionTracking() {
        return this.enableAutoSessionTracking;
    }

    public boolean isEnableBackpressureHandling() {
        return this.enableBackpressureHandling;
    }

    public boolean isEnableDeduplication() {
        return this.enableDeduplication;
    }

    public boolean isEnableEventSizeLimiting() {
        return this.enableEventSizeLimiting;
    }

    public boolean isEnableExternalConfiguration() {
        return this.enableExternalConfiguration;
    }

    public boolean isEnablePrettySerializationOutput() {
        return this.enablePrettySerializationOutput;
    }

    public boolean isEnableScopePersistence() {
        return this.enableScopePersistence;
    }

    public boolean isEnableScreenTracking() {
        return this.enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return this.enableShutdownHook;
    }

    public boolean isEnableSpotlight() {
        return this.enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return this.enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return this.enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return this.enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return this.enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isForceInit() {
        return this.forceInit;
    }

    public Boolean isGlobalHubMode() {
        return this.globalHubMode;
    }

    public boolean isPrintUncaughtStackTrace() {
        return this.printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        Double d10 = this.profilesSampleRate;
        return d10 != null && d10.doubleValue() > 0.0d;
    }

    public boolean isPropagateTraceparent() {
        return this.propagateTraceparent;
    }

    public boolean isSendClientReports() {
        return this.sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return this.sendDefaultPii;
    }

    public boolean isSendModules() {
        return this.sendModules;
    }

    public boolean isStartProfilerOnAppStart() {
        return this.startProfilerOnAppStart;
    }

    public boolean isTraceOptionsRequests() {
        return this.traceOptionsRequests;
    }

    public boolean isTraceSampling() {
        return this.traceSampling;
    }

    public boolean isTracingEnabled() {
        if (getTracesSampleRate() != null) {
            return true;
        }
        getTracesSampler();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void loadLazyFields() {
        getSerializer();
        retrieveParsedDsn();
        getEnvelopeReader();
        getDateProvider();
    }

    public void merge(C6935E c6935e) {
        if (c6935e.m30348m() != null) {
            setDsn(c6935e.m30348m());
        }
        if (c6935e.m30354p() != null) {
            setEnvironment(c6935e.m30354p());
        }
        if (c6935e.m30302F() != null) {
            setRelease(c6935e.m30302F());
        }
        if (c6935e.m30346l() != null) {
            setDist(c6935e.m30346l());
        }
        if (c6935e.m30306H() != null) {
            setServerName(c6935e.m30306H());
        }
        if (c6935e.m30300E() != null) {
            setProxy(c6935e.m30300E());
        }
        if (c6935e.m30352o() != null) {
            setEnableUncaughtExceptionHandler(c6935e.m30352o().booleanValue());
        }
        if (c6935e.m30372y() != null) {
            setPrintUncaughtStackTrace(c6935e.m30372y().booleanValue());
        }
        if (c6935e.m30310L() != null) {
            setTracesSampleRate(c6935e.m30310L());
        }
        if (c6935e.m30294B() != null) {
            setProfilesSampleRate(c6935e.m30294B());
        }
        if (c6935e.m30344k() != null) {
            setDebug(c6935e.m30344k().booleanValue());
        }
        if (c6935e.m30350n() != null) {
            setEnableDeduplication(c6935e.m30350n().booleanValue());
        }
        if (c6935e.m30304G() != null) {
            setSendClientReports(c6935e.m30304G().booleanValue());
        }
        if (c6935e.m30318T() != null) {
            setForceInit(c6935e.m30318T().booleanValue());
        }
        for (Map.Entry entry : new HashMap(c6935e.m30308J()).entrySet()) {
            this.tags.put((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = new ArrayList(c6935e.m30368w()).iterator();
        while (it.hasNext()) {
            addInAppInclude((String) it.next());
        }
        Iterator it2 = new ArrayList(c6935e.m30366v()).iterator();
        while (it2.hasNext()) {
            addInAppExclude((String) it2.next());
        }
        Iterator it3 = new HashSet(c6935e.m30362t()).iterator();
        while (it3.hasNext()) {
            addIgnoredExceptionForType((Class) it3.next());
        }
        if (c6935e.m30309K() != null) {
            setTracePropagationTargets(new ArrayList(c6935e.m30309K()));
        }
        Iterator it4 = new ArrayList(c6935e.m30340i()).iterator();
        while (it4.hasNext()) {
            addContextTag((String) it4.next());
        }
        if (c6935e.m30298D() != null) {
            setProguardUuid(c6935e.m30298D());
        }
        if (c6935e.m30356q() != null) {
            setIdleTimeout(c6935e.m30356q());
        }
        Iterator it5 = c6935e.m30338h().iterator();
        while (it5.hasNext()) {
            addBundleId((String) it5.next());
        }
        if (c6935e.m30317S() != null) {
            setEnabled(c6935e.m30317S().booleanValue());
        }
        if (c6935e.m30315Q() != null) {
            setEnablePrettySerializationOutput(c6935e.m30315Q().booleanValue());
        }
        if (c6935e.m30321W() != null) {
            setSendModules(c6935e.m30321W().booleanValue());
        }
        if (c6935e.m30358r() != null) {
            setIgnoredCheckIns(new ArrayList(c6935e.m30358r()));
        }
        if (c6935e.m30364u() != null) {
            setIgnoredTransactions(new ArrayList(c6935e.m30364u()));
        }
        if (c6935e.m30360s() != null) {
            setIgnoredErrors(new ArrayList(c6935e.m30360s()));
        }
        if (c6935e.m30312N() != null) {
            setEnableBackpressureHandling(c6935e.m30312N().booleanValue());
        }
        if (c6935e.m30370x() != null) {
            setMaxRequestBodySize(c6935e.m30370x());
        }
        if (c6935e.m30320V() != null) {
            setSendDefaultPii(c6935e.m30320V().booleanValue());
        }
        if (c6935e.m30311M() != null) {
            setCaptureOpenTelemetryEvents(c6935e.m30311M().booleanValue());
        }
        if (c6935e.m30316R() != null) {
            setEnableSpotlight(c6935e.m30316R().booleanValue());
        }
        if (c6935e.m30307I() != null) {
            setSpotlightConnectionUrl(c6935e.m30307I());
        }
        if (c6935e.m30319U() != null) {
            setGlobalHubMode(c6935e.m30319U());
        }
        if (c6935e.m30342j() != null) {
            if (getCron() == null) {
                setCron(c6935e.m30342j());
            } else {
                if (c6935e.m30342j().m33608a() != null) {
                    getCron().m33613f(c6935e.m30342j().m33608a());
                }
                if (c6935e.m30342j().m33610c() != null) {
                    getCron().m33615h(c6935e.m30342j().m33610c());
                }
                if (c6935e.m30342j().m33612e() != null) {
                    getCron().m33617j(c6935e.m30342j().m33612e());
                }
                if (c6935e.m30342j().m33609b() != null) {
                    getCron().m33614g(c6935e.m30342j().m33609b());
                }
                if (c6935e.m30342j().m33611d() != null) {
                    getCron().m33616i(c6935e.m30342j().m33611d());
                }
            }
        }
        if (c6935e.m30313O() != null) {
            getLogs().m33620c(c6935e.m30313O().booleanValue());
        }
        if (c6935e.m30314P() != null) {
            getMetrics().m33624c(c6935e.m30314P().booleanValue());
        }
        if (c6935e.m30292A() != null) {
            setProfileSessionSampleRate(c6935e.m30292A());
        }
        if (c6935e.m30296C() != null) {
            setProfilingTracesDirPath(c6935e.m30296C());
        }
        if (c6935e.m30374z() != null) {
            setProfileLifecycle(c6935e.m30374z());
        }
    }

    C7710v retrieveParsedDsn() {
        return (C7710v) this.parsedDsn.m33419a();
    }

    public void setAttachServerName(boolean z10) {
        this.attachServerName = z10;
    }

    public void setAttachStacktrace(boolean z10) {
        this.attachStacktrace = z10;
    }

    public void setAttachThreads(boolean z10) {
        this.attachThreads = z10;
    }

    public void setBackpressureMonitor(InterfaceC7353b interfaceC7353b) {
        this.backpressureMonitor = interfaceC7353b;
    }

    public void setBeforeBreadcrumb(a aVar) {
        this.beforeBreadcrumb = aVar;
    }

    public void setBeforeEnvelopeCallback(b bVar) {
        this.beforeEnvelopeCallback = bVar;
    }

    public void setBeforeSend(c cVar) {
        this.beforeSend = cVar;
    }

    public void setBeforeSendFeedback(c cVar) {
        this.beforeSendFeedback = cVar;
    }

    public void setCacheDirPath(String str) {
        this.cacheDirPath = str;
    }

    public void setCaptureOpenTelemetryEvents(boolean z10) {
        this.captureOpenTelemetryEvents = z10;
    }

    public void setCompositePerformanceCollector(InterfaceC7458i interfaceC7458i) {
        this.compositePerformanceCollector = interfaceC7458i;
    }

    public void setConnectionStatusProvider(InterfaceC6975M interfaceC6975M) {
        this.connectionStatusProvider = interfaceC6975M;
    }

    public void setConnectionTimeoutMillis(int i10) {
        this.connectionTimeoutMillis = i10;
    }

    public void setContinuousProfiler(InterfaceC6980N interfaceC6980N) {
        if (this.continuousProfiler != C6961J0.m30532g() || interfaceC6980N == null) {
            return;
        }
        this.continuousProfiler = interfaceC6980N;
    }

    public void setCron(f fVar) {
        this.cron = fVar;
    }

    public void setDateProvider(InterfaceC7529p2 interfaceC7529p2) {
        this.dateProvider.m33421c(interfaceC7529p2);
    }

    public void setDeadlineTimeout(long j10) {
        this.deadlineTimeout = j10;
    }

    public void setDebug(boolean z10) {
        this.debug = z10;
    }

    public void setDebugMetaLoader(InterfaceC7465a interfaceC7465a) {
        if (interfaceC7465a == null) {
            interfaceC7465a = C7466b.m32284b();
        }
        this.debugMetaLoader = interfaceC7465a;
    }

    public void setDefaultScopeType(EnumC6957I1 enumC6957I1) {
        this.defaultScopeType = enumC6957I1;
    }

    public void setDiagnosticLevel(EnumC7422f3 enumC7422f3) {
        if (enumC7422f3 == null) {
            enumC7422f3 = DEFAULT_DIAGNOSTIC_LEVEL;
        }
        this.diagnosticLevel = enumC7422f3;
    }

    public void setDist(String str) {
        this.dist = str;
    }

    public void setDistinctId(String str) {
        this.distinctId = str;
    }

    public void setDistribution(g gVar) {
        if (gVar == null) {
            gVar = new g();
        }
        this.distribution = gVar;
    }

    public void setDistributionController(InterfaceC6985O interfaceC6985O) {
        if (interfaceC6985O == null) {
            interfaceC6985O = C6966K0.m30548a();
        }
        this.distributionController = interfaceC6985O;
    }

    public void setDsn(String str) {
        this.dsn = str;
        this.parsedDsn.m33420b();
        this.dsnHash = AbstractC7671D.m33339a(this.dsn, this.logger);
    }

    public void setEnableAppStartProfiling(boolean z10) {
        this.enableAppStartProfiling = z10;
    }

    public void setEnableAutoSessionTracking(boolean z10) {
        this.enableAutoSessionTracking = z10;
    }

    public void setEnableBackpressureHandling(boolean z10) {
        this.enableBackpressureHandling = z10;
    }

    public void setEnableDeduplication(boolean z10) {
        this.enableDeduplication = z10;
    }

    public void setEnableEventSizeLimiting(boolean z10) {
        this.enableEventSizeLimiting = z10;
    }

    public void setEnableExternalConfiguration(boolean z10) {
        this.enableExternalConfiguration = z10;
    }

    public void setEnablePrettySerializationOutput(boolean z10) {
        this.enablePrettySerializationOutput = z10;
    }

    public void setEnableScopePersistence(boolean z10) {
        this.enableScopePersistence = z10;
    }

    public void setEnableScreenTracking(boolean z10) {
        this.enableScreenTracking = z10;
    }

    public void setEnableShutdownHook(boolean z10) {
        this.enableShutdownHook = z10;
    }

    public void setEnableSpotlight(boolean z10) {
        this.enableSpotlight = z10;
    }

    public void setEnableTimeToFullDisplayTracing(boolean z10) {
        this.enableTimeToFullDisplayTracing = z10;
    }

    public void setEnableUncaughtExceptionHandler(boolean z10) {
        this.enableUncaughtExceptionHandler = z10;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean z10) {
        this.enableUserInteractionBreadcrumbs = z10;
    }

    public void setEnableUserInteractionTracing(boolean z10) {
        this.enableUserInteractionTracing = z10;
    }

    public void setEnabled(boolean z10) {
        this.enabled = z10;
    }

    public void setEnvelopeDiskCache(InterfaceC7367g interfaceC7367g) {
        if (interfaceC7367g == null) {
            interfaceC7367g = C7654r.m33305a();
        }
        this.envelopeDiskCache = interfaceC7367g;
    }

    public void setEnvelopeReader(InterfaceC6990P interfaceC6990P) {
        C7694p c7694p = this.envelopeReader;
        if (interfaceC6990P == null) {
            interfaceC6990P = C6971L0.m30571b();
        }
        c7694p.m33421c(interfaceC6990P);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public void setExecutorService(InterfaceC7405d0 interfaceC7405d0) {
        if (interfaceC7405d0 != null) {
            this.executorService = interfaceC7405d0;
        }
    }

    public void setFatalLogger(ILogger iLogger) {
        if (iLogger == null) {
            iLogger = C6981N0.m30595e();
        }
        this.fatalLogger = iLogger;
    }

    public void setFeedbackOptions(C7049a3 c7049a3) {
        this.feedbackOptions = c7049a3;
    }

    public void setFlushTimeoutMillis(long j10) {
        this.flushTimeoutMillis = j10;
    }

    public void setForceInit(boolean z10) {
        this.forceInit = z10;
    }

    public void setFullyDisplayedReporter(C6945G c6945g) {
        this.fullyDisplayedReporter = c6945g;
    }

    public void setGestureTargetLocators(List<InterfaceC7468a> list) {
        this.gestureTargetLocators.clear();
        this.gestureTargetLocators.addAll(list);
    }

    public void setGlobalHubMode(Boolean bool) {
        this.globalHubMode = bool;
    }

    public void setIdleTimeout(Long l10) {
        this.idleTimeout = l10;
    }

    public void setIgnoredCheckIns(List<String> list) {
        if (list == null) {
            this.ignoredCheckIns = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(new C6940F(str));
            }
        }
        this.ignoredCheckIns = arrayList;
    }

    public void setIgnoredErrors(List<String> list) {
        if (list == null) {
            this.ignoredErrors = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6940F(str));
            }
        }
        this.ignoredErrors = arrayList;
    }

    public void setIgnoredSpanOrigins(List<String> list) {
        if (list == null) {
            this.ignoredSpanOrigins = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6940F(str));
            }
        }
        this.ignoredSpanOrigins = arrayList;
    }

    public void setIgnoredTransactions(List<String> list) {
        if (list == null) {
            this.ignoredTransactions = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6940F(str));
            }
        }
        this.ignoredTransactions = arrayList;
    }

    public void setInitPriority(EnumC7514n0 enumC7514n0) {
        this.initPriority = enumC7514n0;
    }

    @Deprecated
    public void setInstrumenter(EnumC7521o0 enumC7521o0) {
        this.instrumenter = enumC7521o0;
    }

    public void setLogger(ILogger iLogger) {
        this.logger = iLogger == null ? C6981N0.m30595e() : new C7582r(this, iLogger);
    }

    public void setLogs(h hVar) {
        this.logs = hVar;
    }

    public void setMaxAttachmentSize(long j10) {
        this.maxAttachmentSize = j10;
    }

    public void setMaxBreadcrumbs(int i10) {
        this.maxBreadcrumbs = i10;
    }

    public void setMaxCacheItems(int i10) {
        this.maxCacheItems = i10;
    }

    public void setMaxDepth(int i10) {
        this.maxDepth = i10;
    }

    public void setMaxFeatureFlags(int i10) {
        this.maxFeatureFlags = i10;
    }

    public void setMaxQueueSize(int i10) {
        if (i10 > 0) {
            this.maxQueueSize = i10;
        }
    }

    public void setMaxRequestBodySize(n nVar) {
        this.maxRequestBodySize = nVar;
    }

    public void setMaxSpans(int i10) {
        this.maxSpans = i10;
    }

    public void setMaxTraceFileSize(long j10) {
        this.maxTraceFileSize = j10;
    }

    public void setMetrics(i iVar) {
        this.metrics = iVar;
    }

    public void setModulesLoader(InterfaceC7471b interfaceC7471b) {
        if (interfaceC7471b == null) {
            interfaceC7471b = C7474e.m32298b();
        }
        this.modulesLoader = interfaceC7471b;
    }

    public void setOpenTelemetryMode(EnumC7581q3 enumC7581q3) {
        this.openTelemetryMode = enumC7581q3;
    }

    public void setPrintUncaughtStackTrace(boolean z10) {
        this.printUncaughtStackTrace = z10;
    }

    public void setProfileLifecycle(EnumC7632t1 enumC7632t1) {
        this.profileLifecycle = enumC7632t1;
        if (enumC7632t1 != EnumC7632t1.TRACE || isTracingEnabled()) {
            return;
        }
        this.logger.mo30530c(EnumC7422f3.WARNING, "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically.", new Object[0]);
    }

    public void setProfileSessionSampleRate(Double d10) {
        if (AbstractC7668A.m33329c(d10)) {
            this.profileSessionSampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use values between 0.0 and 1.0.");
    }

    public void setProfilerConverter(InterfaceC7030X interfaceC7030X) {
        this.profilerConverter = interfaceC7030X;
    }

    public void setProfilesSampleRate(Double d10) {
        if (AbstractC7668A.m33330d(d10)) {
            this.profilesSampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setProfilingTracesDirPath(String str) {
        this.profilingTracesDirPath = str;
    }

    public void setProfilingTracesHz(int i10) {
        this.profilingTracesHz = i10;
    }

    public void setProguardUuid(String str) {
        this.proguardUuid = str;
    }

    public void setPropagateTraceparent(boolean z10) {
        this.propagateTraceparent = z10;
    }

    public void setProxy(m mVar) {
        this.proxy = mVar;
    }

    public void setReadTimeoutMillis(int i10) {
        this.readTimeoutMillis = i10;
    }

    public void setRelease(String str) {
        this.release = str;
    }

    public void setReplayController(InterfaceC7738z1 interfaceC7738z1) {
        if (interfaceC7738z1 == null) {
            interfaceC7738z1 = C6996Q0.m30631a();
        }
        this.replayController = interfaceC7738z1;
    }

    public void setRuntimeManager(InterfaceC7697a interfaceC7697a) {
        this.runtimeManager = interfaceC7697a;
    }

    public void setSampleRate(Double d10) {
        if (AbstractC7668A.m33332f(d10)) {
            this.sampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setSdkVersion(C7568r c7568r) {
        C7568r c7568rM33693o = getSessionReplay().m33693o();
        C7568r c7568r2 = this.sdkVersion;
        if (c7568r2 != null && c7568rM33693o != null && c7568r2.equals(c7568rM33693o)) {
            getSessionReplay().m33677M(c7568r);
        }
        this.sdkVersion = c7568r;
    }

    public void setSendClientReports(boolean z10) {
        this.sendClientReports = z10;
        if (z10) {
            this.clientReportRecorder = new C7389e(this);
        } else {
            this.clientReportRecorder = new C7394j();
        }
    }

    public void setSendDefaultPii(boolean z10) {
        this.sendDefaultPii = z10;
    }

    public void setSendModules(boolean z10) {
        this.sendModules = z10;
    }

    public void setSentryClientName(String str) {
        this.sentryClientName = str;
    }

    public void setSerializer(InterfaceC7419f0 interfaceC7419f0) {
        C7694p c7694p = this.serializer;
        if (interfaceC7419f0 == null) {
            interfaceC7419f0 = C7348b1.m31897g();
        }
        c7694p.m33421c(interfaceC7419f0);
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setSessionFlushTimeoutMillis(long j10) {
        this.sessionFlushTimeoutMillis = j10;
    }

    public void setSessionReplay(C7735y3 c7735y3) {
        this.sessionReplay = c7735y3;
    }

    public void setSessionTrackingIntervalMillis(long j10) {
        this.sessionTrackingIntervalMillis = j10;
    }

    public void setShutdownTimeoutMillis(long j10) {
        this.shutdownTimeoutMillis = j10;
    }

    public void setSocketTagger(InterfaceC7429g0 interfaceC7429g0) {
        if (interfaceC7429g0 == null) {
            interfaceC7429g0 = C7357c1.m31906c();
        }
        this.socketTagger = interfaceC7429g0;
    }

    public void setSpanFactory(InterfaceC7459i0 interfaceC7459i0) {
        this.spanFactory = interfaceC7459i0;
    }

    public void setSpotlightConnectionUrl(String str) {
        this.spotlightConnectionUrl = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setStartProfilerOnAppStart(boolean z10) {
        this.startProfilerOnAppStart = z10;
    }

    public void setTag(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            this.tags.remove(str);
        } else {
            this.tags.put(str, str2);
        }
    }

    public void setThreadChecker(InterfaceC7701a interfaceC7701a) {
        this.threadChecker = interfaceC7701a;
    }

    public void setTraceOptionsRequests(boolean z10) {
        this.traceOptionsRequests = z10;
    }

    public void setTracePropagationTargets(List<String> list) {
        if (list == null) {
            this.tracePropagationTargets = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        this.tracePropagationTargets = arrayList;
    }

    @Deprecated
    public void setTraceSampling(boolean z10) {
        this.traceSampling = z10;
    }

    public void setTracesSampleRate(Double d10) {
        if (AbstractC7668A.m33333g(d10)) {
            this.tracesSampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setTransactionProfiler(InterfaceC7483k0 interfaceC7483k0) {
        if (this.transactionProfiler != C7430g1.m32182c() || interfaceC7483k0 == null) {
            return;
        }
        this.transactionProfiler = interfaceC7483k0;
    }

    public void setTransportFactory(InterfaceC7488l0 interfaceC7488l0) {
        if (interfaceC7488l0 == null) {
            interfaceC7488l0 = C7436h1.m32238b();
        }
        this.transportFactory = interfaceC7488l0;
    }

    public void setTransportGate(InterfaceC7653q interfaceC7653q) {
        if (interfaceC7653q == null) {
            interfaceC7653q = C7656t.m33307a();
        }
        this.transportGate = interfaceC7653q;
    }

    public void setVersionDetector(InterfaceC7501m0 interfaceC7501m0) {
        this.versionDetector = interfaceC7501m0;
    }

    public void setViewHierarchyExporters(List<Object> list) {
        this.viewHierarchyExporters.clear();
        this.viewHierarchyExporters.addAll(list);
    }

    private C7725w3(boolean z10) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.eventProcessors = copyOnWriteArrayList;
        this.ignoredExceptionsForType = new CopyOnWriteArraySet();
        this.ignoredErrors = null;
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.integrations = copyOnWriteArrayList2;
        this.bundleIds = new CopyOnWriteArraySet();
        this.parsedDsn = new C7694p(new C7694p.a() { // from class: io.sentry.r3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7725w3.m33604b(this.f29612a);
            }
        });
        this.shutdownTimeoutMillis = 2000L;
        this.flushTimeoutMillis = 15000L;
        this.sessionFlushTimeoutMillis = 15000L;
        this.logger = C6981N0.m30595e();
        this.fatalLogger = C6981N0.m30595e();
        this.diagnosticLevel = DEFAULT_DIAGNOSTIC_LEVEL;
        this.serializer = new C7694p(new C7694p.a() { // from class: io.sentry.s3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7725w3.m33606d(this.f29751a);
            }
        });
        this.envelopeReader = new C7694p(new C7694p.a() { // from class: io.sentry.t3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7725w3.m33605c(this.f29766a);
            }
        });
        this.maxDepth = 100;
        this.maxCacheItems = 30;
        this.maxQueueSize = 30;
        this.maxBreadcrumbs = 100;
        this.maxFeatureFlags = 100;
        this.inAppExcludes = new CopyOnWriteArrayList();
        this.inAppIncludes = new CopyOnWriteArrayList();
        this.transportFactory = C7436h1.m32238b();
        this.transportGate = C7656t.m33307a();
        this.attachStacktrace = true;
        this.enableAutoSessionTracking = true;
        this.sessionTrackingIntervalMillis = 30000L;
        this.attachServerName = true;
        this.enableUncaughtExceptionHandler = true;
        this.printUncaughtStackTrace = false;
        this.executorService = C7047a1.m30834f();
        this.connectionTimeoutMillis = 30000;
        this.readTimeoutMillis = 30000;
        this.envelopeDiskCache = C7654r.m33305a();
        this.sendDefaultPii = false;
        this.observers = new CopyOnWriteArrayList();
        this.optionsObservers = new CopyOnWriteArrayList();
        this.tags = new ConcurrentHashMap();
        this.maxAttachmentSize = 20971520L;
        this.enableDeduplication = true;
        this.enableEventSizeLimiting = false;
        this.maxSpans = 1000;
        this.enableShutdownHook = true;
        this.maxRequestBodySize = n.NONE;
        this.traceSampling = true;
        this.maxTraceFileSize = 5242880L;
        this.transactionProfiler = C7430g1.m32182c();
        this.continuousProfiler = C6961J0.m30532g();
        this.profilerConverter = C6986O0.m30596b();
        this.tracePropagationTargets = null;
        this.defaultTracePropagationTargets = Collections.singletonList(DEFAULT_PROPAGATION_TARGETS);
        this.propagateTraceparent = false;
        this.idleTimeout = 3000L;
        this.contextTags = new CopyOnWriteArrayList();
        this.sendClientReports = true;
        this.clientReportRecorder = new C7389e(this);
        this.modulesLoader = C7474e.m32298b();
        this.debugMetaLoader = C7466b.m32284b();
        this.enableUserInteractionTracing = false;
        this.enableUserInteractionBreadcrumbs = true;
        this.instrumenter = EnumC7521o0.SENTRY;
        this.gestureTargetLocators = new ArrayList();
        this.viewHierarchyExporters = new ArrayList();
        this.threadChecker = C7702b.m33430d();
        this.traceOptionsRequests = true;
        this.dateProvider = new C7694p(new C7694p.a() { // from class: io.sentry.u3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7725w3.m33603a();
            }
        });
        this.performanceCollectors = new ArrayList();
        this.compositePerformanceCollector = C6951H0.m30452g();
        this.enableTimeToFullDisplayTracing = false;
        this.fullyDisplayedReporter = C6945G.m30435a();
        this.connectionStatusProvider = new C6956I0();
        this.enabled = true;
        this.enablePrettySerializationOutput = true;
        this.sendModules = true;
        this.enableSpotlight = false;
        this.enableScopePersistence = true;
        this.ignoredCheckIns = null;
        this.ignoredSpanOrigins = null;
        this.ignoredTransactions = null;
        this.backpressureMonitor = C7354c.m31904b();
        this.enableBackpressureHandling = true;
        this.enableAppStartProfiling = false;
        this.spanFactory = C7412e1.m32120b();
        this.profilingTracesHz = 101;
        this.cron = null;
        this.replayController = C6996Q0.m30631a();
        this.distributionController = C6966K0.m30548a();
        this.enableScreenTracking = true;
        this.defaultScopeType = EnumC6957I1.ISOLATION;
        this.initPriority = EnumC7514n0.MEDIUM;
        this.forceInit = false;
        this.globalHubMode = null;
        this.lock = new C7678a();
        this.openTelemetryMode = EnumC7581q3.AUTO;
        this.captureOpenTelemetryEvents = false;
        this.versionDetector = C7460i1.m32273b();
        this.profileLifecycle = EnumC7632t1.MANUAL;
        this.startProfilerOnAppStart = false;
        this.deadlineTimeout = 30000L;
        this.logs = new h();
        this.metrics = new i();
        this.socketTagger = C7357c1.m31906c();
        this.runtimeManager = new C7698b();
        this.distribution = new g();
        C7568r c7568rCreateSdkVersion = createSdkVersion();
        this.experimental = new C6930D(z10, c7568rCreateSdkVersion);
        this.sessionReplay = new C7735y3(z10, c7568rCreateSdkVersion);
        this.feedbackOptions = new C7049a3(new C7049a3.a() { // from class: io.sentry.v3
        });
        if (z10) {
            return;
        }
        setSpanFactory(AbstractC7003R3.m30664a(new C7699s(), C6981N0.m30595e()));
        C7043Z2 c7043z2 = new C7043Z2(this);
        this.executorService = c7043z2;
        c7043z2.mo30825b();
        copyOnWriteArrayList2.add(new UncaughtExceptionHandlerIntegration());
        copyOnWriteArrayList2.add(new ShutdownHookIntegration());
        copyOnWriteArrayList2.add(new SpotlightIntegration());
        copyOnWriteArrayList.add(new C6931D0(this));
        copyOnWriteArrayList.add(new C7721w(this));
        if (AbstractC7708y.m33463c()) {
            copyOnWriteArrayList.add(new C7740z3());
        }
        setSentryClientName("sentry.java/8.31.0");
        setSdkVersion(c7568rCreateSdkVersion);
        m33607e();
    }

    public void setBeforeSendReplay(d dVar) {
    }

    public void setBeforeSendTransaction(e eVar) {
    }

    public void setOnDiscard(j jVar) {
    }

    public void setOnOversizedEvent(k kVar) {
    }

    public void setProfilesSampler(l lVar) {
    }

    public void setTracesSampler(o oVar) {
    }
}
