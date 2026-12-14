.class Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->makeNetworkRequest(Landroid/content/Context;Ljava/net/URL;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$httpClient:Lcom/optimove/android/optimobile/OptimobileHttpClient;

.field final synthetic val$url:Ljava/net/URL;

.field final synthetic val$wasDeferred:Z


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/net/URL;ZLcom/optimove/android/optimobile/OptimobileHttpClient;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$wasDeferred:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$httpClient:Lcom/optimove/android/optimobile/OptimobileHttpClient;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$context:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "/$|^/"

    .line 9
    .line 10
    const-string v3, ""

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v3, "?wasDeferred="

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-boolean v3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$wasDeferred:Z

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    new-instance v4, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, "&"

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v1

    .line 69
    goto :goto_4

    .line 70
    :cond_0
    :goto_0
    sget-object v3, Lcom/optimove/android/optimobile/UrlBuilder$Service;->DDL:Lcom/optimove/android/optimobile/UrlBuilder$Service;

    .line 71
    .line 72
    new-instance v4, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v5, "/v1/deeplinks/"

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v3, v1}, Lcom/optimove/android/optimobile/Optimobile;->urlForService(Lcom/optimove/android/optimobile/UrlBuilder$Service;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$httpClient:Lcom/optimove/android/optimobile/OptimobileHttpClient;

    .line 97
    .line 98
    invoke-virtual {v2, v1}, Lcom/optimove/android/optimobile/OptimobileHttpClient;->getSync(Ljava/lang/String;)Lokhttp3/Response;

    .line 99
    .line 100
    .line 101
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_0 .. :try_end_0} :catch_1

    .line 102
    :try_start_1
    iget-object v2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 103
    .line 104
    invoke-static {v2, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$302(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Lokhttp3/Response;->isSuccessful()Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    iget-object v2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 114
    .line 115
    iget-object v3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$context:Landroid/content/Context;

    .line 116
    .line 117
    iget-object v4, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 118
    .line 119
    iget-boolean v5, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$wasDeferred:Z

    .line 120
    .line 121
    invoke-static {v2, v3, v4, v5, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$400(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Ljava/net/URL;ZLokhttp3/Response;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception v2

    .line 126
    goto :goto_2

    .line 127
    :cond_1
    iget-object v2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 128
    .line 129
    iget-object v3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$context:Landroid/content/Context;

    .line 130
    .line 131
    iget-object v4, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 132
    .line 133
    invoke-static {v2, v3, v4, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$500(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Ljava/net/URL;Lokhttp3/Response;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    .line 135
    .line 136
    :goto_1
    :try_start_2
    invoke-virtual {v1}, Lokhttp3/Response;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_2 .. :try_end_2} :catch_1

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :goto_2
    if-eqz v1, :cond_2

    .line 141
    .line 142
    :try_start_3
    invoke-virtual {v1}, Lokhttp3/Response;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :catchall_1
    move-exception v1

    .line 147
    :try_start_4
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    :cond_2
    :goto_3
    throw v2
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_4 .. :try_end_4} :catch_1

    .line 151
    :catch_1
    iget-object v1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 152
    .line 153
    new-instance v2, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 154
    .line 155
    iget-object v3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 156
    .line 157
    iget-boolean p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$wasDeferred:Z

    .line 158
    .line 159
    invoke-direct {v2, v3, p0, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;-><init>(Ljava/net/URL;ZLcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v1, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$302(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 163
    .line 164
    .line 165
    goto :goto_5

    .line 166
    :goto_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 167
    .line 168
    .line 169
    iget-object v1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 170
    .line 171
    iget-object v2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$context:Landroid/content/Context;

    .line 172
    .line 173
    sget-object v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 174
    .line 175
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;->val$url:Ljava/net/URL;

    .line 176
    .line 177
    invoke-static {v1, v2, v3, p0, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$600(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 178
    .line 179
    .line 180
    :goto_5
    return-void
.end method
