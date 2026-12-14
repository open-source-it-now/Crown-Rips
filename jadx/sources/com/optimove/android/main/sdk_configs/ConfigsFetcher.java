package com.optimove.android.main.sdk_configs;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.C5671d;
import com.google.gson.C5737n;
import com.optimove.android.main.sdk_configs.configs.Configs;
import com.optimove.android.main.sdk_configs.fetched_configs.FetchedGlobalConfig;
import com.optimove.android.main.sdk_configs.fetched_configs.FetchedTenantConfigs;
import java.util.Set;
import java.util.concurrent.Executors;
import p356d6.AbstractC6019c;
import p356d6.C6018b;
import p369e6.C6168a;
import p383f6.AbstractC6483d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ConfigsFetcher {
    public static final String GLOBAL_CONFIG_FILE_BASE_URL = "https://sdk-cdn.optimove.net/configs/mobile/global/";
    private static final String GLOBAL_CONFIG_VERSION = "v4";
    public static final String TENANT_CONFIG_FILE_BASE_URL = "https://sdk-cdn.optimove.net/mobilesdkconfig/";
    private final String configName;
    private final Context context;
    private FetchedGlobalConfig fetchedGlobalConfig;
    private FetchedTenantConfigs fetchedTenantConfigs;
    private final C6018b fileUtils;
    private final C6168a httpClient;
    private final SharedPreferences localConfigKeysPreferences;
    private final String tenantToken;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface Build {
        ConfigsFetcher build();
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class Builder implements ContextStep, SharedPrefsStep, ConfigNameStep, TenantTokenStep, HttpClientStep, FileProviderStep, Build {
        private String configName;
        private Context context;
        private C6018b fileUtils;
        private C6168a httpClient;
        private SharedPreferences localConfigKeysPreferences;
        private String tenantToken;

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.HttpClientStep
        /* JADX INFO: renamed from: a */
        public TenantTokenStep mo25055a(C6168a c6168a) {
            this.httpClient = c6168a;
            return this;
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.ContextStep
        /* JADX INFO: renamed from: b */
        public Build mo25056b(Context context) {
            this.context = context;
            return this;
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.Build
        public ConfigsFetcher build() {
            return new ConfigsFetcher(this.tenantToken, this.configName, this.localConfigKeysPreferences, this.httpClient, this.fileUtils, this.context);
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.SharedPrefsStep
        /* JADX INFO: renamed from: c */
        public FileProviderStep mo25057c(SharedPreferences sharedPreferences) {
            this.localConfigKeysPreferences = sharedPreferences;
            return this;
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.TenantTokenStep
        /* JADX INFO: renamed from: d */
        public ConfigNameStep mo25058d(String str) {
            this.tenantToken = str;
            return this;
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.ConfigNameStep
        /* JADX INFO: renamed from: e */
        public SharedPrefsStep mo25059e(String str) {
            this.configName = str;
            return this;
        }

        @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.FileProviderStep
        /* JADX INFO: renamed from: f */
        public ContextStep mo25060f(C6018b c6018b) {
            this.fileUtils = c6018b;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface ConfigNameStep {
        /* JADX INFO: renamed from: e */
        SharedPrefsStep mo25059e(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface ConfigsErrorListener {
        /* JADX INFO: renamed from: a */
        void mo9645a(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface ConfigsListener {
        /* JADX INFO: renamed from: a */
        void mo9644a(Configs configs);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface ContextStep {
        /* JADX INFO: renamed from: b */
        Build mo25056b(Context context);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface FileProviderStep {
        /* JADX INFO: renamed from: f */
        ContextStep mo25060f(C6018b c6018b);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface HttpClientStep {
        /* JADX INFO: renamed from: a */
        TenantTokenStep mo25055a(C6168a c6168a);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface SharedPrefsStep {
        /* JADX INFO: renamed from: c */
        FileProviderStep mo25057c(SharedPreferences sharedPreferences);
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface TenantTokenStep {
        /* JADX INFO: renamed from: d */
        ConfigNameStep mo25058d(String str);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25039e(ConfigsFetcher configsFetcher, Configs configs) {
        configsFetcher.getClass();
        AbstractC6483d.m27583b("Saving fetched configurations file", new Object[0]);
        C5671d c5671d = new C5671d();
        configsFetcher.localConfigKeysPreferences.edit().putBoolean(configsFetcher.configName, true).apply();
        configsFetcher.fileUtils.m25592g(configsFetcher.context, c5671d.m24335r(configs)).m25602c(configsFetcher.configName).m25600a(C6018b.d.INTERNAL).m25601b();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m25040f(ConfigsFetcher configsFetcher) {
        Set<String> setKeySet = configsFetcher.localConfigKeysPreferences.getAll().keySet();
        if (setKeySet.size() <= 1) {
            return;
        }
        SharedPreferences.Editor editorEdit = configsFetcher.localConfigKeysPreferences.edit();
        for (String str : setKeySet) {
            if (!str.equals(configsFetcher.configName)) {
                editorEdit.remove(str);
                configsFetcher.fileUtils.m25590d(configsFetcher.context).m25594b(str).m25593a(C6018b.d.INTERNAL).m25595c();
                AbstractC6483d.m27583b("Deleted local configurations named %s", str);
            }
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: h */
    private void m25042h(final Configs configs) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.optimove.android.main.sdk_configs.e
            @Override // java.lang.Runnable
            public final void run() {
                ConfigsFetcher.m25039e(this.f22449a, configs);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static HttpClientStep m25043i() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m25044j(Throwable th, ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        AbstractC6483d.m27584c("Failed to get remote configuration file due to - %s", th.getMessage());
        m25048o(configsListener, configsErrorListener);
    }

    /* JADX INFO: renamed from: k */
    private void m25045k() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.optimove.android.main.sdk_configs.g
            @Override // java.lang.Runnable
            public final void run() {
                ConfigsFetcher.m25040f(this.f22454a);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    private void m25046m(final ConfigsListener configsListener, final ConfigsErrorListener configsErrorListener) {
        this.httpClient.m26455e(GLOBAL_CONFIG_FILE_BASE_URL, FetchedGlobalConfig.class).m26459a("%s/%s/%s.json", GLOBAL_CONFIG_VERSION, AbstractC6019c.m25608e(this.context.getPackageName()), "configs").m26461d(new C6168a.e() { // from class: com.optimove.android.main.sdk_configs.a
            @Override // p369e6.C6168a.e
            /* JADX INFO: renamed from: a */
            public final void mo25065a(Object obj) {
                this.f22437a.m25051r((FetchedGlobalConfig) obj, configsListener, configsErrorListener);
            }
        }).m26460b(new C6168a.b() { // from class: com.optimove.android.main.sdk_configs.b
            @Override // p369e6.C6168a.b
            /* JADX INFO: renamed from: a */
            public final void mo25066a(Exception exc) {
                this.f22440a.m25044j(exc, configsListener, configsErrorListener);
            }
        }).mo26458c();
    }

    /* JADX INFO: renamed from: n */
    private void m25047n(final ConfigsListener configsListener, final ConfigsErrorListener configsErrorListener) {
        this.httpClient.m26455e(TENANT_CONFIG_FILE_BASE_URL, FetchedTenantConfigs.class).m26459a("%s/%s.json", this.tenantToken, this.configName).m26461d(new C6168a.e() { // from class: com.optimove.android.main.sdk_configs.c
            @Override // p369e6.C6168a.e
            /* JADX INFO: renamed from: a */
            public final void mo25065a(Object obj) {
                this.f22443a.m25052s((FetchedTenantConfigs) obj, configsListener, configsErrorListener);
            }
        }).m26460b(new C6168a.b() { // from class: com.optimove.android.main.sdk_configs.d
            @Override // p369e6.C6168a.b
            /* JADX INFO: renamed from: a */
            public final void mo25066a(Exception exc) {
                this.f22446a.m25044j(exc, configsListener, configsErrorListener);
            }
        }).mo26458c();
    }

    /* JADX INFO: renamed from: o */
    private void m25048o(final ConfigsListener configsListener, final ConfigsErrorListener configsErrorListener) {
        if (this.localConfigKeysPreferences.getBoolean(this.configName, false)) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.optimove.android.main.sdk_configs.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22451a.m25049p(configsListener, configsErrorListener);
                }
            });
        } else {
            m25045k();
            configsErrorListener.mo9645a("Requested configs name not found locally");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m25049p(ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        String strM25596a = this.fileUtils.m25591f(this.context).m25598c(this.configName).m25597b(C6018b.d.INTERNAL).m25596a();
        if (strM25596a == null) {
            configsErrorListener.mo9645a("Local configs reading error");
            return;
        }
        try {
            Configs configs = (Configs) new C5671d().m24327i(strM25596a, Configs.class);
            if (configs == null || !m25053t(configs)) {
                configsErrorListener.mo9645a("Local configs corrupted");
            } else {
                configsListener.mo9644a(configs);
            }
        } catch (Throwable unused) {
            configsErrorListener.mo9645a("Local configs corrupted");
        }
    }

    /* JADX INFO: renamed from: q */
    private void m25050q(ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        FetchedTenantConfigs fetchedTenantConfigs;
        FetchedGlobalConfig fetchedGlobalConfig = this.fetchedGlobalConfig;
        if (fetchedGlobalConfig == null || (fetchedTenantConfigs = this.fetchedTenantConfigs) == null) {
            return;
        }
        try {
            Configs configsM25064d = FetchedLocalConfigsMapper.m25064d(fetchedGlobalConfig, fetchedTenantConfigs);
            if (!m25053t(configsM25064d)) {
                configsErrorListener.mo9645a("Config file is corrupted");
            } else {
                m25042h(configsM25064d);
                configsListener.mo9644a(configsM25064d);
            }
        } catch (Throwable unused) {
            configsErrorListener.mo9645a("Failed to build a config from global and tenant configs");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m25051r(FetchedGlobalConfig fetchedGlobalConfig, ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        try {
            this.fetchedGlobalConfig = fetchedGlobalConfig;
            m25050q(configsListener, configsErrorListener);
        } catch (C5737n e10) {
            AbstractC6483d.m27584c("Failed to get remote configuration file due to - %s", e10.getMessage());
            m25048o(configsListener, configsErrorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m25052s(FetchedTenantConfigs fetchedTenantConfigs, ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        try {
            this.fetchedTenantConfigs = fetchedTenantConfigs;
            m25050q(configsListener, configsErrorListener);
        } catch (C5737n e10) {
            AbstractC6483d.m27584c("Failed to get remote configuration file due to - %s", e10.getMessage());
            m25048o(configsListener, configsErrorListener);
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m25053t(Configs configs) {
        return (configs.m25071e() == 0 || configs.m25068b() == null || configs.m25067a() == null || configs.m25069c() == null || configs.m25070d() == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public void m25054l(ConfigsListener configsListener, ConfigsErrorListener configsErrorListener) {
        m25046m(configsListener, configsErrorListener);
        m25047n(configsListener, configsErrorListener);
    }

    private ConfigsFetcher(String str, String str2, SharedPreferences sharedPreferences, C6168a c6168a, C6018b c6018b, Context context) {
        this.configName = str2;
        this.localConfigKeysPreferences = sharedPreferences;
        this.tenantToken = str;
        this.httpClient = c6168a;
        this.fileUtils = c6018b;
        this.context = context;
    }
}
