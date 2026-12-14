.class public final Lexpo/modules/font/RenderToImageOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/font/RenderToImageOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/font/RenderToImageOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v6, Lexpo/modules/font/RenderToImageOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/font/RenderToImageOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/font/RenderToImageOptions$a;->a:Lexpo/modules/font/RenderToImageOptions$a;

    .line 7
    .line 8
    new-instance v10, Lh8/k;

    .line 9
    .line 10
    new-instance v0, Lh8/h;

    .line 11
    .line 12
    const-class v1, Lq7/O;

    .line 13
    .line 14
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v0, v1, v2}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    filled-new-array {v0}, [Lh8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    new-instance v0, Lh8/m;

    .line 26
    .line 27
    sget-object v2, Lh8/v;->a:Lh8/v;

    .line 28
    .line 29
    new-instance v1, Lh8/h;

    .line 30
    .line 31
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-class v12, Lk7/a;

    .line 36
    .line 37
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Lh8/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lh8/u;->l:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "fontFamily"

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 53
    .line 54
    .line 55
    move-object v13, v0

    .line 56
    new-instance v0, Lh8/m;

    .line 57
    .line 58
    new-instance v1, Lh8/h;

    .line 59
    .line 60
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v1}, [Lh8/h;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget-object v4, Lh8/u;->f:Lh8/p$a;

    .line 72
    .line 73
    const-string v1, "size"

    .line 74
    .line 75
    const/4 v5, 0x1

    .line 76
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 77
    .line 78
    .line 79
    move-object v14, v0

    .line 80
    new-instance v0, Lh8/m;

    .line 81
    .line 82
    new-instance v1, Lh8/h;

    .line 83
    .line 84
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    filled-new-array {v1}, [Lh8/h;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    sget-object v4, Lh8/u;->g:Lh8/p$a;

    .line 96
    .line 97
    const-string v1, "lineHeight"

    .line 98
    .line 99
    const/4 v5, 0x2

    .line 100
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 101
    .line 102
    .line 103
    move-object v15, v0

    .line 104
    new-instance v0, Lh8/m;

    .line 105
    .line 106
    new-instance v1, Lh8/h;

    .line 107
    .line 108
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 113
    .line 114
    .line 115
    filled-new-array {v1}, [Lh8/h;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    sget-object v4, Lh8/u;->b:Lh8/p$a;

    .line 120
    .line 121
    const-string v1, "color"

    .line 122
    .line 123
    const/4 v5, 0x3

    .line 124
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 125
    .line 126
    .line 127
    filled-new-array {v13, v14, v15, v0}, [Lh8/m;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v12, Lh8/j;

    .line 132
    .line 133
    const-string v0, "component1"

    .line 134
    .line 135
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 136
    .line 137
    .line 138
    new-instance v13, Lh8/j;

    .line 139
    .line 140
    const-string v0, "component2"

    .line 141
    .line 142
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 143
    .line 144
    .line 145
    new-instance v14, Lh8/j;

    .line 146
    .line 147
    const-string v0, "component3"

    .line 148
    .line 149
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 150
    .line 151
    .line 152
    new-instance v15, Lh8/j;

    .line 153
    .line 154
    const-string v0, "component4"

    .line 155
    .line 156
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 157
    .line 158
    .line 159
    new-instance v0, Lh8/j;

    .line 160
    .line 161
    const-string v1, "copy"

    .line 162
    .line 163
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 164
    .line 165
    .line 166
    new-instance v1, Lh8/j;

    .line 167
    .line 168
    const-string v4, "toString"

    .line 169
    .line 170
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 171
    .line 172
    .line 173
    new-instance v4, Lh8/j;

    .line 174
    .line 175
    const-string v5, "hashCode"

    .line 176
    .line 177
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 178
    .line 179
    .line 180
    new-instance v5, Lh8/j;

    .line 181
    .line 182
    const-string v6, "equals"

    .line 183
    .line 184
    invoke-direct {v5, v6, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 185
    .line 186
    .line 187
    move-object/from16 v16, v0

    .line 188
    .line 189
    move-object/from16 v17, v1

    .line 190
    .line 191
    move-object/from16 v18, v4

    .line 192
    .line 193
    move-object/from16 v19, v5

    .line 194
    .line 195
    filled-new-array/range {v12 .. v19}, [Lh8/j;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    const/4 v5, 0x0

    .line 200
    const-class v1, Lexpo/modules/font/RenderToImageOptions;

    .line 201
    .line 202
    move-object v0, v10

    .line 203
    move-object v2, v11

    .line 204
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 205
    .line 206
    .line 207
    sput-object v0, Lexpo/modules/font/RenderToImageOptions$a;->b:Lh8/k;

    .line 208
    .line 209
    return-void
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
.method public a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.font.RenderToImageOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 18
    .line 19
    invoke-virtual {p1}, Lexpo/modules/font/RenderToImageOptions;->getColor()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 42
    .line 43
    invoke-virtual {p1}, Lexpo/modules/font/RenderToImageOptions;->getLineHeight()Ljava/lang/Float;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 52
    .line 53
    invoke-virtual {p1}, Lexpo/modules/font/RenderToImageOptions;->getSize()F

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 66
    .line 67
    invoke-virtual {p1}, Lexpo/modules/font/RenderToImageOptions;->getFontFamily()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.font.RenderToImageOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 18
    .line 19
    const-string p0, "null cannot be cast to non-null type kotlin.Int"

    .line 20
    .line 21
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p3, Ljava/lang/Integer;

    .line 25
    .line 26
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    iput p0, p1, Lexpo/modules/font/RenderToImageOptions;->color:I

    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 47
    .line 48
    check-cast p3, Ljava/lang/Float;

    .line 49
    .line 50
    iput-object p3, p1, Lexpo/modules/font/RenderToImageOptions;->lineHeight:Ljava/lang/Float;

    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 57
    .line 58
    const-string p0, "null cannot be cast to non-null type kotlin.Float"

    .line 59
    .line 60
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p3, Ljava/lang/Float;

    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    iput p0, p1, Lexpo/modules/font/RenderToImageOptions;->size:F

    .line 70
    .line 71
    return-void

    .line 72
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lexpo/modules/font/RenderToImageOptions;

    .line 76
    .line 77
    const-string p0, "null cannot be cast to non-null type kotlin.String"

    .line 78
    .line 79
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    check-cast p3, Ljava/lang/String;

    .line 83
    .line 84
    iput-object p3, p1, Lexpo/modules/font/RenderToImageOptions;->fontFamily:Ljava/lang/String;

    .line 85
    .line 86
    return-void
.end method
