.class public final Lcom/facebook/react/devsupport/b$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lokhttp3/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/devsupport/b;->e(LB3/c;Ljava/io/File;Ljava/lang/String;Lcom/facebook/react/devsupport/b$a;Lokhttp3/Request$Builder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/devsupport/b;

.field final synthetic b:LB3/c;

.field final synthetic c:Ljava/io/File;

.field final synthetic d:Lcom/facebook/react/devsupport/b$a;


# direct methods
.method constructor <init>(Lcom/facebook/react/devsupport/b;LB3/c;Ljava/io/File;Lcom/facebook/react/devsupport/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/react/devsupport/b$c;->b:LB3/c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/react/devsupport/b$c;->c:Ljava/io/File;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/facebook/react/devsupport/b$c;->d:Lcom/facebook/react/devsupport/b$a;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 3

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "e"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/facebook/react/devsupport/b;->a(Lcom/facebook/react/devsupport/b;)Lokhttp3/Call;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/facebook/react/devsupport/b;->a(Lcom/facebook/react/devsupport/b;)Lokhttp3/Call;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Lokhttp3/Call;->isCanceled()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v2, 0x1

    .line 33
    if-ne v0, v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/facebook/react/devsupport/b;->d(Lcom/facebook/react/devsupport/b;Lokhttp3/Call;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1}, Lokhttp3/Call;->request()Lokhttp3/Request;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lokhttp3/Request;->-deprecated_url()Lokhttp3/HttpUrl;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lokhttp3/HttpUrl;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object p0, p0, Lcom/facebook/react/devsupport/b$c;->b:LB3/c;

    .line 54
    .line 55
    sget-object v0, Lt3/b;->b:Lt3/b$a;

    .line 56
    .line 57
    new-instance v1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v2, "URL: "

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "Could not connect to development server."

    .line 75
    .line 76
    invoke-virtual {v0, p1, v2, v1, p2}, Lt3/b$a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Lt3/b;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p0, p1}, LB3/c;->onFailure(Ljava/lang/Exception;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 85
    .line 86
    invoke-static {p0, v1}, Lcom/facebook/react/devsupport/b;->d(Lcom/facebook/react/devsupport/b;Lokhttp3/Call;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 8

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "response"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/devsupport/b$c;->a:Lcom/facebook/react/devsupport/b;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/facebook/react/devsupport/b$c;->c:Ljava/io/File;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/facebook/react/devsupport/b$c;->d:Lcom/facebook/react/devsupport/b$a;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/facebook/react/devsupport/b$c;->b:LB3/c;

    .line 18
    .line 19
    :try_start_0
    invoke-static {v0}, Lcom/facebook/react/devsupport/b;->a(Lcom/facebook/react/devsupport/b;)Lokhttp3/Call;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-static {v0}, Lcom/facebook/react/devsupport/b;->a(Lcom/facebook/react/devsupport/b;)Lokhttp3/Call;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 30
    const/4 v1, 0x1

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    :try_start_1
    invoke-interface {p0}, Lokhttp3/Call;->isCanceled()Z

    .line 34
    .line 35
    .line 36
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    if-ne p0, v1, :cond_1

    .line 38
    .line 39
    :cond_0
    move-object p0, p2

    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :catchall_0
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    move-object p1, p0

    .line 45
    move-object p0, p2

    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    :try_start_2
    invoke-static {v0, p1}, Lcom/facebook/react/devsupport/b;->d(Lcom/facebook/react/devsupport/b;Lokhttp3/Call;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Lokhttp3/Response;->-deprecated_request()Lokhttp3/Request;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lokhttp3/Request;->-deprecated_url()Lokhttp3/HttpUrl;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Lokhttp3/HttpUrl;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string v2, "content-type"

    .line 64
    .line 65
    const/4 v3, 0x2

    .line 66
    invoke-static {p2, v2, p1, v3, p1}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    :try_start_3
    const-string v2, ""
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 73
    .line 74
    :cond_2
    :try_start_4
    const-string v3, "multipart/mixed;.*boundary=\"([^\"]+)\""

    .line 75
    .line 76
    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-lez v2, :cond_3

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_3

    .line 95
    .line 96
    invoke-virtual {v3, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v1}, Ld3/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    move-object v3, v1

    .line 105
    check-cast v3, Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 108
    .line 109
    .line 110
    move-object v1, p0

    .line 111
    move-object v2, p2

    .line 112
    :try_start_5
    invoke-static/range {v0 .. v6}, Lcom/facebook/react/devsupport/b;->c(Lcom/facebook/react/devsupport/b;Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;Lcom/facebook/react/devsupport/b$a;LB3/c;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 113
    .line 114
    .line 115
    move-object p0, v2

    .line 116
    goto :goto_2

    .line 117
    :catchall_1
    move-exception v0

    .line 118
    move-object p0, v2

    .line 119
    :goto_0
    move-object p1, v0

    .line 120
    goto :goto_5

    .line 121
    :catchall_2
    move-exception v0

    .line 122
    move-object p0, p2

    .line 123
    goto :goto_0

    .line 124
    :cond_3
    move-object v1, p0

    .line 125
    move-object p0, p2

    .line 126
    :try_start_6
    invoke-virtual {p0}, Lokhttp3/Response;->-deprecated_body()Lokhttp3/ResponseBody;

    .line 127
    .line 128
    .line 129
    move-result-object p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 130
    if-eqz p2, :cond_4

    .line 131
    .line 132
    :try_start_7
    invoke-virtual {p0}, Lokhttp3/Response;->-deprecated_code()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    invoke-virtual {p0}, Lokhttp3/Response;->-deprecated_headers()Lokhttp3/Headers;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    move-object v7, v6

    .line 141
    move-object v6, v5

    .line 142
    move-object v5, v4

    .line 143
    invoke-virtual {p2}, Lokhttp3/ResponseBody;->source()Lokio/j;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-static/range {v0 .. v7}, Lcom/facebook/react/devsupport/b;->b(Lcom/facebook/react/devsupport/b;Ljava/lang/String;ILokhttp3/Headers;Lokio/j;Ljava/io/File;Lcom/facebook/react/devsupport/b$a;LB3/c;)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :catchall_3
    move-exception v0

    .line 152
    move-object p1, v0

    .line 153
    goto :goto_3

    .line 154
    :cond_4
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 155
    .line 156
    :try_start_8
    invoke-static {p2, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 157
    .line 158
    .line 159
    :goto_2
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 160
    .line 161
    invoke-static {p0, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catchall_4
    move-exception v0

    .line 166
    goto :goto_0

    .line 167
    :goto_3
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 168
    :catchall_5
    move-exception v0

    .line 169
    :try_start_a
    invoke-static {p2, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :goto_4
    invoke-static {v0, p1}, Lcom/facebook/react/devsupport/b;->d(Lcom/facebook/react/devsupport/b;Lokhttp3/Call;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 174
    .line 175
    .line 176
    invoke-static {p0, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :goto_5
    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 181
    :catchall_6
    move-exception v0

    .line 182
    move-object p2, v0

    .line 183
    invoke-static {p0, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    throw p2
.end method
