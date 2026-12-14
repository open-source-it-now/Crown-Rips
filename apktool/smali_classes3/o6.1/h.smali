.class public final Lo6/h;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lo6/h;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "key-attestation_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 7

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".ModuleDefinition"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "["

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "ExpoModulesCore"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "] "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lz0/a;->b(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    new-instance v1, Lh7/d;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 57
    .line 58
    .line 59
    const-string p0, "KeyAttestation"

    .line 60
    .line 61
    invoke-virtual {v1, p0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Lh7/a;->v()Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    sget-object v2, Lc7/e;->a:Lc7/e;

    .line 69
    .line 70
    new-instance v3, Lc7/a;

    .line 71
    .line 72
    new-instance v4, Lo6/h$d;

    .line 73
    .line 74
    invoke-direct {v4}, Lo6/h$d;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-direct {v3, v2, v4}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    const-string p0, "attestWithChallenge"

    .line 84
    .line 85
    const-class v2, LV6/s;

    .line 86
    .line 87
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    new-instance v0, Le7/f;

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    new-array v2, v2, [Lq7/b;

    .line 97
    .line 98
    new-instance v3, Lo6/h$a;

    .line 99
    .line 100
    invoke-direct {v3}, Lo6/h$a;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-direct {v0, p0, v2, v3}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :cond_0
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    sget-object v3, Lq7/c;->a:Lq7/c;

    .line 113
    .line 114
    new-instance v4, Lkotlin/Pair;

    .line 115
    .line 116
    invoke-static {v0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Lq7/c;->a()Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 134
    .line 135
    if-eqz v3, :cond_1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_1
    :try_start_1
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    .line 139
    .line 140
    const-string v3, "P0"

    .line 141
    .line 142
    const/4 v4, 0x6

    .line 143
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    const-string v4, "io.github.lukmccall.pika.typeDescriptorOf"

    .line 151
    .line 152
    invoke-static {v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v3}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    sget-object v4, Lo6/h$b;->a:Lo6/h$b;

    .line 160
    .line 161
    new-instance v5, Lr7/d;

    .line 162
    .line 163
    invoke-direct {v5, v3, v4}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v5}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 170
    goto :goto_0

    .line 171
    :catchall_0
    move-exception v3

    .line 172
    :try_start_2
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    .line 173
    .line 174
    invoke-static {v3}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-static {v3}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    :goto_0
    invoke-static {v3}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_2

    .line 187
    .line 188
    const/4 v3, 0x0

    .line 189
    :cond_2
    check-cast v3, Lr7/d;

    .line 190
    .line 191
    if-eqz v3, :cond_3

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_3
    invoke-static {v0}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {v3}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    :goto_1
    new-instance v4, Lq7/b;

    .line 203
    .line 204
    invoke-direct {v4, v3, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 205
    .line 206
    .line 207
    move-object v3, v4

    .line 208
    :goto_2
    filled-new-array {v3}, [Lq7/b;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    new-instance v3, Lo6/h$c;

    .line 213
    .line 214
    invoke-direct {v3}, Lo6/h$c;-><init>()V

    .line 215
    .line 216
    .line 217
    const-class v4, Ljava/util/Map;

    .line 218
    .line 219
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 220
    .line 221
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-eqz v5, :cond_4

    .line 226
    .line 227
    new-instance v0, Le7/l;

    .line 228
    .line 229
    invoke-direct {v0, p0, v2, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 230
    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_4
    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 234
    .line 235
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    if-eqz v5, :cond_5

    .line 240
    .line 241
    new-instance v0, Le7/h;

    .line 242
    .line 243
    invoke-direct {v0, p0, v2, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_5
    sget-object v5, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 248
    .line 249
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v5

    .line 253
    if-eqz v5, :cond_6

    .line 254
    .line 255
    new-instance v0, Le7/i;

    .line 256
    .line 257
    invoke-direct {v0, p0, v2, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 258
    .line 259
    .line 260
    goto :goto_3

    .line 261
    :cond_6
    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 262
    .line 263
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    if-eqz v5, :cond_7

    .line 268
    .line 269
    new-instance v0, Le7/j;

    .line 270
    .line 271
    invoke-direct {v0, p0, v2, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 272
    .line 273
    .line 274
    goto :goto_3

    .line 275
    :cond_7
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_8

    .line 280
    .line 281
    new-instance v0, Le7/n;

    .line 282
    .line 283
    invoke-direct {v0, p0, v2, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 284
    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_8
    new-instance v0, Le7/s;

    .line 288
    .line 289
    invoke-direct {v0, p0, v2, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 290
    .line 291
    .line 292
    :goto_3
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-interface {v2, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1}, Lh7/a;->t()Lh7/e;

    .line 300
    .line 301
    .line 302
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 303
    invoke-static {}, Lz0/a;->d()V

    .line 304
    .line 305
    .line 306
    return-object p0

    .line 307
    :catchall_1
    move-exception p0

    .line 308
    invoke-static {}, Lz0/a;->d()V

    .line 309
    .line 310
    .line 311
    throw p0
.end method
