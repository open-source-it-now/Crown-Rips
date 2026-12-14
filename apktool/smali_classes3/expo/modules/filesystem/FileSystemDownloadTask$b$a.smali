.class public final Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lokhttp3/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/filesystem/FileSystemDownloadTask$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lexpo/modules/filesystem/FileSystemDownloadTask;

.field final synthetic b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic c:LP9/n;

.field final synthetic d:LO6/g;

.field final synthetic e:Z

.field final synthetic f:J


# direct methods
.method constructor <init>(Lexpo/modules/filesystem/FileSystemDownloadTask;Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;LO6/g;ZJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->a:Lexpo/modules/filesystem/FileSystemDownloadTask;

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    iput-object p3, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->c:LP9/n;

    .line 6
    .line 7
    iput-object p4, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->d:LO6/g;

    .line 8
    .line 9
    iput-boolean p5, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->e:Z

    .line 10
    .line 11
    iput-wide p6, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->f:J

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->a:Lexpo/modules/filesystem/FileSystemDownloadTask;

    .line 12
    .line 13
    invoke-static {p1}, Lexpo/modules/filesystem/FileSystemDownloadTask;->v1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->c:LP9/n;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-static {p1, p0, p2}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->a(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->a:Lexpo/modules/filesystem/FileSystemDownloadTask;

    .line 29
    .line 30
    invoke-static {p1}, Lexpo/modules/filesystem/FileSystemDownloadTask;->q1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 37
    .line 38
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->c:LP9/n;

    .line 39
    .line 40
    new-instance p2, LL6/d;

    .line 41
    .line 42
    invoke-direct {p2}, LL6/d;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, p0, p2}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->j(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/Exception;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 50
    .line 51
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->c:LP9/n;

    .line 52
    .line 53
    new-instance v0, LL6/E;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-nez p2, :cond_2

    .line 60
    .line 61
    const-string p2, "Download failed"

    .line 62
    .line 63
    :cond_2
    invoke-direct {v0, p2}, LL6/E;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p0, v0}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->j(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/Exception;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "Download failed"

    .line 6
    .line 7
    const-string v3, "call"

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "response"

    .line 15
    .line 16
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v3, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->a:Lexpo/modules/filesystem/FileSystemDownloadTask;

    .line 20
    .line 21
    iget-object v4, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->d:LO6/g;

    .line 22
    .line 23
    iget-boolean v5, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->e:Z

    .line 24
    .line 25
    iget-wide v6, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->f:J

    .line 26
    .line 27
    iget-object v8, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 28
    .line 29
    iget-object v9, v0, Lexpo/modules/filesystem/FileSystemDownloadTask$b$a;->c:LP9/n;

    .line 30
    .line 31
    :try_start_0
    invoke-virtual {v1}, Lokhttp3/Response;->isSuccessful()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_8

    .line 36
    .line 37
    invoke-virtual {v1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_7

    .line 42
    .line 43
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    const/16 v12, 0xce

    .line 48
    .line 49
    if-ne v11, v12, :cond_0

    .line 50
    .line 51
    const/4 v11, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v11, 0x0

    .line 54
    :goto_0
    if-eqz v5, :cond_1

    .line 55
    .line 56
    if-eqz v11, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const-wide/16 v6, 0x0

    .line 60
    .line 61
    :goto_1
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 62
    .line 63
    .line 64
    move-result-wide v13

    .line 65
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    invoke-static {v12, v13, v14, v6, v7}, LL6/l;->a(IJJ)J

    .line 70
    .line 71
    .line 72
    move-result-wide v12

    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    if-eqz v11, :cond_2

    .line 76
    .line 77
    const/4 v14, 0x1

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    const/4 v14, 0x0

    .line 80
    :goto_2
    invoke-static {v3, v4, v14, v6, v7}, Lexpo/modules/filesystem/FileSystemDownloadTask;->H1(Lexpo/modules/filesystem/FileSystemDownloadTask;LO6/g;ZJ)V

    .line 81
    .line 82
    .line 83
    new-instance v14, Ljava/io/BufferedInputStream;

    .line 84
    .line 85
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v14, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    if-eqz v5, :cond_3

    .line 93
    .line 94
    if-eqz v11, :cond_3

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    goto :goto_3

    .line 98
    :cond_3
    const/4 v0, 0x0

    .line 99
    :goto_3
    :try_start_1
    invoke-interface {v4, v0}, LO6/g;->I(Z)Ljava/io/OutputStream;

    .line 100
    .line 101
    .line 102
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    const/16 v0, 0x2000

    .line 104
    .line 105
    :try_start_2
    new-array v0, v0, [B

    .line 106
    .line 107
    new-instance v11, Lkotlin/jvm/internal/C;

    .line 108
    .line 109
    invoke-direct {v11}, Lkotlin/jvm/internal/C;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-static {v3, v6, v7}, Lexpo/modules/filesystem/FileSystemDownloadTask;->I1(Lexpo/modules/filesystem/FileSystemDownloadTask;J)V

    .line 113
    .line 114
    .line 115
    :goto_4
    invoke-virtual {v14, v0}, Ljava/io/InputStream;->read([B)I

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    iput v15, v11, Lkotlin/jvm/internal/C;->a:I

    .line 120
    .line 121
    const/4 v10, -0x1

    .line 122
    if-eq v15, v10, :cond_6

    .line 123
    .line 124
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->q1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 125
    .line 126
    .line 127
    move-result v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 128
    if-eqz v10, :cond_4

    .line 129
    .line 130
    const/4 v10, 0x0

    .line 131
    :try_start_3
    invoke-static {v5, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 132
    .line 133
    .line 134
    :try_start_4
    invoke-static {v14, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 135
    .line 136
    .line 137
    goto/16 :goto_b

    .line 138
    .line 139
    :catchall_0
    move-exception v0

    .line 140
    move-object v2, v0

    .line 141
    goto/16 :goto_c

    .line 142
    .line 143
    :catch_0
    move-exception v0

    .line 144
    goto/16 :goto_7

    .line 145
    .line 146
    :catch_1
    move-exception v0

    .line 147
    goto/16 :goto_9

    .line 148
    .line 149
    :catchall_1
    move-exception v0

    .line 150
    move-object v4, v0

    .line 151
    goto :goto_6

    .line 152
    :cond_4
    :try_start_5
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->v1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-eqz v10, :cond_5

    .line 157
    .line 158
    const/4 v10, 0x0

    .line 159
    invoke-static {v8, v9, v10}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->a(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 160
    .line 161
    .line 162
    :try_start_6
    invoke-static {v5, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 163
    .line 164
    .line 165
    :try_start_7
    invoke-static {v14, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 166
    .line 167
    .line 168
    goto/16 :goto_b

    .line 169
    .line 170
    :catchall_2
    move-exception v0

    .line 171
    move-object v4, v0

    .line 172
    goto :goto_5

    .line 173
    :cond_5
    :try_start_8
    iget v10, v11, Lkotlin/jvm/internal/C;->a:I

    .line 174
    .line 175
    const/4 v15, 0x0

    .line 176
    invoke-virtual {v5, v0, v15, v10}, Ljava/io/OutputStream;->write([BII)V

    .line 177
    .line 178
    .line 179
    iget v10, v11, Lkotlin/jvm/internal/C;->a:I

    .line 180
    .line 181
    move-wide/from16 v16, v6

    .line 182
    .line 183
    int-to-long v6, v10

    .line 184
    add-long v6, v16, v6

    .line 185
    .line 186
    invoke-static {v3, v6, v7}, Lexpo/modules/filesystem/FileSystemDownloadTask;->I1(Lexpo/modules/filesystem/FileSystemDownloadTask;J)V

    .line 187
    .line 188
    .line 189
    invoke-static {v3, v6, v7, v12, v13}, Lexpo/modules/filesystem/FileSystemDownloadTask;->f1(Lexpo/modules/filesystem/FileSystemDownloadTask;JJ)V

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 194
    .line 195
    const/4 v10, 0x0

    .line 196
    :try_start_9
    invoke-static {v5, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 197
    .line 198
    .line 199
    :try_start_a
    invoke-static {v14, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 200
    .line 201
    .line 202
    const-wide/16 v5, 0x0

    .line 203
    .line 204
    invoke-static {v3, v5, v6}, Lexpo/modules/filesystem/FileSystemDownloadTask;->K1(Lexpo/modules/filesystem/FileSystemDownloadTask;J)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v4}, LO6/g;->length()J

    .line 208
    .line 209
    .line 210
    move-result-wide v5

    .line 211
    invoke-static {v3, v5, v6}, Lexpo/modules/filesystem/FileSystemDownloadTask;->I1(Lexpo/modules/filesystem/FileSystemDownloadTask;J)V

    .line 212
    .line 213
    .line 214
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->g1(Lexpo/modules/filesystem/FileSystemDownloadTask;)J

    .line 215
    .line 216
    .line 217
    move-result-wide v5

    .line 218
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->g1(Lexpo/modules/filesystem/FileSystemDownloadTask;)J

    .line 219
    .line 220
    .line 221
    move-result-wide v10

    .line 222
    invoke-static {v3, v5, v6, v10, v11}, Lexpo/modules/filesystem/FileSystemDownloadTask;->f1(Lexpo/modules/filesystem/FileSystemDownloadTask;JJ)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v4}, LO6/g;->P()Landroid/net/Uri;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v8, v9, v0}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->a(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 234
    .line 235
    .line 236
    goto :goto_b

    .line 237
    :goto_5
    :try_start_b
    throw v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 238
    :catchall_3
    move-exception v0

    .line 239
    :try_start_c
    invoke-static {v5, v4}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 240
    .line 241
    .line 242
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 243
    :goto_6
    :try_start_d
    throw v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 244
    :catchall_4
    move-exception v0

    .line 245
    :try_start_e
    invoke-static {v14, v4}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    throw v0

    .line 249
    :cond_7
    new-instance v0, LL6/E;

    .line 250
    .line 251
    const-string v4, "Empty response body"

    .line 252
    .line 253
    invoke-direct {v0, v4}, LL6/E;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw v0

    .line 257
    :cond_8
    new-instance v0, LL6/E;

    .line 258
    .line 259
    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    new-instance v5, Ljava/lang/StringBuilder;

    .line 264
    .line 265
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 266
    .line 267
    .line 268
    const-string v6, "HTTP "

    .line 269
    .line 270
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    invoke-direct {v0, v4}, LL6/E;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v0
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_1
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 284
    :goto_7
    :try_start_f
    new-instance v3, LL6/E;

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    if-nez v0, :cond_9

    .line 291
    .line 292
    goto :goto_8

    .line 293
    :cond_9
    move-object v2, v0

    .line 294
    :goto_8
    invoke-direct {v3, v2}, LL6/E;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v8, v9, v3}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->j(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/Exception;)V

    .line 298
    .line 299
    .line 300
    goto :goto_b

    .line 301
    :goto_9
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->v1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_a

    .line 306
    .line 307
    const/4 v10, 0x0

    .line 308
    invoke-static {v8, v9, v10}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->a(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    goto :goto_b

    .line 312
    :cond_a
    invoke-static {v3}, Lexpo/modules/filesystem/FileSystemDownloadTask;->q1(Lexpo/modules/filesystem/FileSystemDownloadTask;)Z

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    if-eqz v3, :cond_b

    .line 317
    .line 318
    new-instance v0, LL6/d;

    .line 319
    .line 320
    invoke-direct {v0}, LL6/d;-><init>()V

    .line 321
    .line 322
    .line 323
    invoke-static {v8, v9, v0}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->j(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/Exception;)V

    .line 324
    .line 325
    .line 326
    goto :goto_b

    .line 327
    :cond_b
    new-instance v3, LL6/E;

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-nez v0, :cond_c

    .line 334
    .line 335
    goto :goto_a

    .line 336
    :cond_c
    move-object v2, v0

    .line 337
    :goto_a
    invoke-direct {v3, v2}, LL6/E;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v8, v9, v3}, Lexpo/modules/filesystem/FileSystemDownloadTask$b;->j(Ljava/util/concurrent/atomic/AtomicBoolean;LP9/n;Ljava/lang/Exception;)V

    .line 341
    .line 342
    .line 343
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 344
    .line 345
    const/4 v10, 0x0

    .line 346
    invoke-static {v1, v10}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 347
    .line 348
    .line 349
    return-void

    .line 350
    :goto_c
    :try_start_10
    throw v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 351
    :catchall_5
    move-exception v0

    .line 352
    invoke-static {v1, v2}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 353
    .line 354
    .line 355
    throw v0
.end method
