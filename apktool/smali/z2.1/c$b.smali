.class Lz2/c$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/function/Supplier;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz2/c;->f()Ljava/util/concurrent/CompletableFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lz2/c;


# direct methods
.method constructor <init>(Lz2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/c$b;->a:Lz2/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/W;
    .locals 8

    .line 1
    const-string v0, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED"

    .line 2
    .line 3
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, -0x1

    .line 12
    :try_start_0
    iget-object v3, p0, Lz2/c$b;->a:Lz2/c;

    .line 13
    .line 14
    invoke-static {v3}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const-string v4, "requestID"

    .line 19
    .line 20
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    new-instance v3, Landroid/content/Intent;

    .line 24
    .line 25
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v4, p0, Lz2/c$b;->a:Lz2/c;

    .line 29
    .line 30
    invoke-static {v4}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v5, "type"

    .line 35
    .line 36
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    iget-object v5, p0, Lz2/c$b;->a:Lz2/c;

    .line 41
    .line 42
    invoke-static {v5}, Lz2/c;->c(Lz2/c;)LA2/a;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    iget-object v6, p0, Lz2/c$b;->a:Lz2/c;

    .line 47
    .line 48
    invoke-static {v6}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v5, v4, v1, v6}, LA2/a;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 53
    .line 54
    .line 55
    sget-object v5, LA2/b;->z:LA2/b;

    .line 56
    .line 57
    invoke-virtual {v5}, LA2/b;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_1

    .line 66
    .line 67
    sget-object v5, LA2/b;->C:LA2/b;

    .line 68
    .line 69
    invoke-virtual {v5}, LA2/b;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_1

    .line 78
    .line 79
    iget-object v5, p0, Lz2/c$b;->a:Lz2/c;

    .line 80
    .line 81
    invoke-static {v5}, Lz2/c;->d(Lz2/c;)Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    const-string v6, "com.facebook.gamingservices.cloudgaming:preferences"

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    invoke-virtual {v5, v6, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    const-string v6, "daemonPackageName"

    .line 93
    .line 94
    const/4 v7, 0x0

    .line 95
    invoke-interface {v5, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    if-nez v5, :cond_0

    .line 100
    .line 101
    new-instance p0, Lcom/facebook/C;

    .line 102
    .line 103
    const-string v3, "Unable to correctly create the request with a secure connection"

    .line 104
    .line 105
    invoke-direct {p0, v2, v0, v3}, Lcom/facebook/C;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p0, v1}, Lz2/b;->d(Lcom/facebook/C;Ljava/lang/String;)Lcom/facebook/W;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :cond_0
    invoke-virtual {v3, v5}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    :cond_1
    const-string v5, "com.facebook.gamingservices.DAEMON_REQUEST"

    .line 117
    .line 118
    invoke-virtual {v3, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 119
    .line 120
    .line 121
    iget-object v5, p0, Lz2/c$b;->a:Lz2/c;

    .line 122
    .line 123
    invoke-static {v5}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v5}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-eqz v6, :cond_2

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    check-cast v6, Ljava/lang/String;

    .line 142
    .line 143
    iget-object v7, p0, Lz2/c$b;->a:Lz2/c;

    .line 144
    .line 145
    invoke-static {v7}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    invoke-virtual {v3, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    new-instance v5, Ljava/util/concurrent/CompletableFuture;

    .line 158
    .line 159
    invoke-direct {v5}, Ljava/util/concurrent/CompletableFuture;-><init>()V

    .line 160
    .line 161
    .line 162
    iget-object v6, p0, Lz2/c$b;->a:Lz2/c;

    .line 163
    .line 164
    invoke-static {v6}, Lz2/c;->e(Lz2/c;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    invoke-virtual {v6, v1, v5}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    iget-object v6, p0, Lz2/c$b;->a:Lz2/c;

    .line 172
    .line 173
    invoke-static {v6}, Lz2/c;->d(Lz2/c;)Landroid/content/Context;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    invoke-virtual {v6, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 178
    .line 179
    .line 180
    iget-object v3, p0, Lz2/c$b;->a:Lz2/c;

    .line 181
    .line 182
    invoke-static {v3}, Lz2/c;->c(Lz2/c;)LA2/a;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    iget-object p0, p0, Lz2/c$b;->a:Lz2/c;

    .line 187
    .line 188
    invoke-static {p0}, Lz2/c;->b(Lz2/c;)Lorg/json/JSONObject;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {v3, v4, v1, p0}, LA2/a;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5}, Ljava/util/concurrent/CompletableFuture;->get()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    check-cast p0, Lcom/facebook/W;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 200
    .line 201
    return-object p0

    .line 202
    :catch_0
    new-instance p0, Lcom/facebook/C;

    .line 203
    .line 204
    const-string v3, "Unable to correctly create the request or obtain response"

    .line 205
    .line 206
    invoke-direct {p0, v2, v0, v3}, Lcom/facebook/C;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-static {p0, v1}, Lz2/b;->d(Lcom/facebook/C;Ljava/lang/String;)Lcom/facebook/W;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz2/c$b;->a()Lcom/facebook/W;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
