.class public final Ld9/e$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld9/e$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ly9/N;ZZLjava/lang/Boolean;ZLd9/v;Lh9/c;)Ld9/x;
    .locals 6

    .line 1
    const-string p0, "container"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "kotlinClassFinder"

    .line 7
    .line 8
    invoke-static {p6, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "metadataVersion"

    .line 12
    .line 13
    invoke-static {p7, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    if-eqz p2, :cond_4

    .line 18
    .line 19
    if-eqz p4, :cond_3

    .line 20
    .line 21
    instance-of p2, p1, Ly9/N$a;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    move-object p2, p1

    .line 26
    check-cast p2, Ly9/N$a;

    .line 27
    .line 28
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lf9/c$c;->c:Lf9/c$c;

    .line 33
    .line 34
    if-ne v0, v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p2}, Ly9/N$a;->e()Lk9/b;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "DefaultImpls"

    .line 41
    .line 42
    invoke-static {p1}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string p2, "identifier(...)"

    .line 47
    .line 48
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lk9/b;->d(Lk9/f;)Lk9/b;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p6, p0, p7}, Ld9/w;->b(Ld9/v;Lk9/b;Lh9/c;)Ld9/x;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_0
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    instance-of p2, p1, Ly9/N$b;

    .line 67
    .line 68
    if-eqz p2, :cond_4

    .line 69
    .line 70
    invoke-virtual {p1}, Ly9/N;->c()LL8/h0;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    instance-of p4, p2, Ld9/r;

    .line 75
    .line 76
    if-eqz p4, :cond_1

    .line 77
    .line 78
    check-cast p2, Ld9/r;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    move-object p2, p0

    .line 82
    :goto_0
    if-eqz p2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p2}, Ld9/r;->f()Lt9/d;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move-object p2, p0

    .line 90
    :goto_1
    if-eqz p2, :cond_4

    .line 91
    .line 92
    sget-object p0, Lk9/b;->d:Lk9/b$a;

    .line 93
    .line 94
    new-instance p1, Lk9/c;

    .line 95
    .line 96
    invoke-virtual {p2}, Lt9/d;->f()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string p2, "getInternalName(...)"

    .line 101
    .line 102
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const/4 v4, 0x4

    .line 106
    const/4 v5, 0x0

    .line 107
    const/16 v1, 0x2f

    .line 108
    .line 109
    const/16 v2, 0x2e

    .line 110
    .line 111
    const/4 v3, 0x0

    .line 112
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->D(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-direct {p1, p2}, Lk9/c;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-static {p6, p0, p7}, Ld9/w;->b(Ld9/v;Lk9/b;Lh9/c;)Ld9/x;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string p2, "isConst should not be null for property (container="

    .line 134
    .line 135
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const/16 p1, 0x29

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p1

    .line 160
    :cond_4
    if-eqz p3, :cond_8

    .line 161
    .line 162
    instance-of p2, p1, Ly9/N$a;

    .line 163
    .line 164
    if-eqz p2, :cond_8

    .line 165
    .line 166
    move-object p2, p1

    .line 167
    check-cast p2, Ly9/N$a;

    .line 168
    .line 169
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 170
    .line 171
    .line 172
    move-result-object p3

    .line 173
    sget-object p4, Lf9/c$c;->n:Lf9/c$c;

    .line 174
    .line 175
    if-ne p3, p4, :cond_8

    .line 176
    .line 177
    invoke-virtual {p2}, Ly9/N$a;->h()Ly9/N$a;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    if-eqz p2, :cond_8

    .line 182
    .line 183
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    sget-object p4, Lf9/c$c;->b:Lf9/c$c;

    .line 188
    .line 189
    if-eq p3, p4, :cond_5

    .line 190
    .line 191
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    sget-object p4, Lf9/c$c;->d:Lf9/c$c;

    .line 196
    .line 197
    if-eq p3, p4, :cond_5

    .line 198
    .line 199
    if-eqz p5, :cond_8

    .line 200
    .line 201
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 202
    .line 203
    .line 204
    move-result-object p3

    .line 205
    sget-object p4, Lf9/c$c;->c:Lf9/c$c;

    .line 206
    .line 207
    if-eq p3, p4, :cond_5

    .line 208
    .line 209
    invoke-virtual {p2}, Ly9/N$a;->g()Lf9/c$c;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    sget-object p4, Lf9/c$c;->f:Lf9/c$c;

    .line 214
    .line 215
    if-ne p3, p4, :cond_8

    .line 216
    .line 217
    :cond_5
    invoke-virtual {p2}, Ly9/N;->c()LL8/h0;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    instance-of p2, p1, Ld9/z;

    .line 222
    .line 223
    if-eqz p2, :cond_6

    .line 224
    .line 225
    check-cast p1, Ld9/z;

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_6
    move-object p1, p0

    .line 229
    :goto_2
    if-eqz p1, :cond_7

    .line 230
    .line 231
    invoke-virtual {p1}, Ld9/z;->d()Ld9/x;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    :cond_7
    return-object p0

    .line 236
    :cond_8
    instance-of p2, p1, Ly9/N$b;

    .line 237
    .line 238
    if-eqz p2, :cond_a

    .line 239
    .line 240
    invoke-virtual {p1}, Ly9/N;->c()LL8/h0;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    instance-of p2, p2, Ld9/r;

    .line 245
    .line 246
    if-eqz p2, :cond_a

    .line 247
    .line 248
    invoke-virtual {p1}, Ly9/N;->c()LL8/h0;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource"

    .line 253
    .line 254
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    check-cast p0, Ld9/r;

    .line 258
    .line 259
    invoke-virtual {p0}, Ld9/r;->g()Ld9/x;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    if-nez p1, :cond_9

    .line 264
    .line 265
    invoke-virtual {p0}, Ld9/r;->d()Lk9/b;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    invoke-static {p6, p0, p7}, Ld9/w;->b(Ld9/v;Lk9/b;Lh9/c;)Ld9/x;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    return-object p0

    .line 274
    :cond_9
    return-object p1

    .line 275
    :cond_a
    return-object p0
.end method
