.class public final LR6/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LR6/b;

.field private static final b:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LR6/b;

    .line 2
    .line 3
    invoke-direct {v0}, LR6/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR6/b;->a:LR6/b;

    .line 7
    .line 8
    new-instance v0, LR6/g;

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    new-array v2, v1, [J

    .line 12
    .line 13
    fill-array-data v2, :array_0

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/16 v4, 0x1e

    .line 18
    .line 19
    filled-new-array {v3, v4}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    new-array v6, v1, [J

    .line 24
    .line 25
    fill-array-data v6, :array_1

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, v2, v5, v6}, LR6/g;-><init>([J[I[J)V

    .line 29
    .line 30
    .line 31
    const-string v2, "light"

    .line 32
    .line 33
    invoke-static {v2, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v2, LR6/g;

    .line 38
    .line 39
    new-array v5, v1, [J

    .line 40
    .line 41
    fill-array-data v5, :array_2

    .line 42
    .line 43
    .line 44
    filled-new-array {v3, v4}, [I

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-array v6, v1, [J

    .line 49
    .line 50
    fill-array-data v6, :array_3

    .line 51
    .line 52
    .line 53
    invoke-direct {v2, v5, v4, v6}, LR6/g;-><init>([J[I[J)V

    .line 54
    .line 55
    .line 56
    const-string v4, "soft"

    .line 57
    .line 58
    invoke-static {v4, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    new-instance v4, LR6/g;

    .line 63
    .line 64
    new-array v5, v1, [J

    .line 65
    .line 66
    fill-array-data v5, :array_4

    .line 67
    .line 68
    .line 69
    const/16 v6, 0x32

    .line 70
    .line 71
    filled-new-array {v3, v6}, [I

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    new-array v8, v1, [J

    .line 76
    .line 77
    fill-array-data v8, :array_5

    .line 78
    .line 79
    .line 80
    invoke-direct {v4, v5, v7, v8}, LR6/g;-><init>([J[I[J)V

    .line 81
    .line 82
    .line 83
    const-string v5, "medium"

    .line 84
    .line 85
    invoke-static {v5, v4}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    new-instance v5, LR6/g;

    .line 90
    .line 91
    new-array v7, v1, [J

    .line 92
    .line 93
    fill-array-data v7, :array_6

    .line 94
    .line 95
    .line 96
    filled-new-array {v3, v6}, [I

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    new-array v8, v1, [J

    .line 101
    .line 102
    fill-array-data v8, :array_7

    .line 103
    .line 104
    .line 105
    invoke-direct {v5, v7, v6, v8}, LR6/g;-><init>([J[I[J)V

    .line 106
    .line 107
    .line 108
    const-string v6, "rigid"

    .line 109
    .line 110
    invoke-static {v6, v5}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    new-instance v6, LR6/g;

    .line 115
    .line 116
    new-array v7, v1, [J

    .line 117
    .line 118
    fill-array-data v7, :array_8

    .line 119
    .line 120
    .line 121
    const/16 v8, 0x46

    .line 122
    .line 123
    filled-new-array {v3, v8}, [I

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    new-array v1, v1, [J

    .line 128
    .line 129
    fill-array-data v1, :array_9

    .line 130
    .line 131
    .line 132
    invoke-direct {v6, v7, v3, v1}, LR6/g;-><init>([J[I[J)V

    .line 133
    .line 134
    .line 135
    const-string v1, "heavy"

    .line 136
    .line 137
    invoke-static {v1, v6}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    filled-new-array {v0, v2, v4, v5, v1}, [Lkotlin/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    sput-object v0, LR6/b;->b:Ljava/util/Map;

    .line 150
    .line 151
    return-void

    .line 152
    nop

    .line 153
    :array_0
    .array-data 8
        0x0
        0x32
    .end array-data

    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    :array_1
    .array-data 8
        0x0
        0x14
    .end array-data

    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    :array_2
    .array-data 8
        0x0
        0x32
    .end array-data

    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    :array_3
    .array-data 8
        0x0
        0x14
    .end array-data

    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    :array_4
    .array-data 8
        0x0
        0x2b
    .end array-data

    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    :array_5
    .array-data 8
        0x0
        0x2b
    .end array-data

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :array_6
    .array-data 8
        0x0
        0x2b
    .end array-data

    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    :array_7
    .array-data 8
        0x0
        0x2b
    .end array-data

    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    :array_8
    .array-data 8
        0x0
        0x3c
    .end array-data

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    :array_9
    .array-data 8
        0x0
        0x3d
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LR6/g;
    .locals 2

    .line 1
    const-string p0, "style"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LR6/b;->b:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    check-cast p0, LR6/g;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, LR6/c;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "\'style\' must be one of [\'light\', \'medium\', \'heavy\', \'rigid\', \'soft\']. Obtained "

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, "\'."

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p0, p1}, LR6/c;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method
