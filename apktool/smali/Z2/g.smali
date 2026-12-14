.class public final LZ2/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LZ2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ2/g$a;
    }
.end annotation


# static fields
.field public static final d:LZ2/g$a;


# instance fields
.field private final a:Z

.field private final b:I

.field private final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LZ2/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LZ2/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LZ2/g;->d:LZ2/g$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LZ2/g;->a:Z

    .line 5
    .line 6
    iput p2, p0, LZ2/g;->b:I

    .line 7
    .line 8
    const-string p1, "SimpleImageTranscoder"

    .line 9
    .line 10
    iput-object p1, p0, LZ2/g;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method private final e(LR2/k;LL2/g;LL2/f;)I
    .locals 1

    .line 1
    iget-boolean v0, p0, LZ2/g;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    iget p0, p0, LZ2/g;->b:I

    .line 8
    .line 9
    invoke-static {p2, p3, p1, p0}, LZ2/a;->b(LL2/g;LL2/f;LR2/k;I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZ2/g;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LD2/c;)Z
    .locals 0

    .line 1
    const-string p0, "imageFormat"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LD2/b;->l:LD2/c;

    .line 7
    .line 8
    if-eq p1, p0, :cond_1

    .line 9
    .line 10
    sget-object p0, LD2/b;->b:LD2/c;

    .line 11
    .line 12
    if-ne p1, p0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public c(LR2/k;LL2/g;LL2/f;)Z
    .locals 1

    .line 1
    const-string v0, "encodedImage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    sget-object p2, LL2/g;->c:LL2/g$a;

    .line 9
    .line 10
    invoke-virtual {p2}, LL2/g$a;->a()LL2/g;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    :cond_0
    iget-boolean v0, p0, LZ2/g;->a:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget p0, p0, LZ2/g;->b:I

    .line 19
    .line 20
    invoke-static {p2, p3, p1, p0}, LZ2/a;->b(LL2/g;LL2/f;LR2/k;I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 p1, 0x1

    .line 25
    if-le p0, p1, :cond_1

    .line 26
    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public d(LR2/k;Ljava/io/OutputStream;LL2/g;LL2/f;LD2/c;Ljava/lang/Integer;Landroid/graphics/ColorSpace;)LZ2/b;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    const-string v3, "Out-Of-Memory during transcode"

    .line 8
    .line 9
    const-string v4, "SimpleImageTranscoder"

    .line 10
    .line 11
    const-string v5, "encodedImage"

    .line 12
    .line 13
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v5, "outputStream"

    .line 17
    .line 18
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-nez p6, :cond_0

    .line 22
    .line 23
    const/16 v5, 0x55

    .line 24
    .line 25
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object/from16 v5, p6

    .line 31
    .line 32
    :goto_0
    if-nez p3, :cond_1

    .line 33
    .line 34
    sget-object v6, LL2/g;->c:LL2/g$a;

    .line 35
    .line 36
    invoke-virtual {v6}, LL2/g$a;->a()LL2/g;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    :goto_1
    move-object/from16 v7, p0

    .line 41
    .line 42
    move-object/from16 v8, p4

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    move-object/from16 v6, p3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-direct {v7, v0, v6, v8}, LZ2/g;->e(LR2/k;LL2/g;LL2/f;)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    new-instance v8, Landroid/graphics/BitmapFactory$Options;

    .line 53
    .line 54
    invoke-direct {v8}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 55
    .line 56
    .line 57
    iput v7, v8, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iput-object v2, v8, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 62
    .line 63
    :cond_2
    const/4 v2, 0x2

    .line 64
    :try_start_0
    invoke-virtual {v0}, LR2/k;->B()Ljava/io/InputStream;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    const/4 v10, 0x0

    .line 69
    invoke-static {v9, v10, v8}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 70
    .line 71
    .line 72
    move-result-object v11
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_2

    .line 73
    if-nez v11, :cond_3

    .line 74
    .line 75
    const-string v0, "Couldn\'t decode the EncodedImage InputStream ! "

    .line 76
    .line 77
    invoke-static {v4, v0}, LJ1/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, LZ2/b;

    .line 81
    .line 82
    invoke-direct {v0, v2}, LZ2/b;-><init>(I)V

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_3
    invoke-static {v0, v6}, LZ2/e;->g(LR2/k;LL2/g;)Landroid/graphics/Matrix;

    .line 87
    .line 88
    .line 89
    move-result-object v16

    .line 90
    if-eqz v16, :cond_4

    .line 91
    .line 92
    :try_start_1
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v14

    .line 96
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    const/16 v17, 0x0

    .line 101
    .line 102
    const/4 v12, 0x0

    .line 103
    const/4 v13, 0x0

    .line 104
    invoke-static/range {v11 .. v17}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 105
    .line 106
    .line 107
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    move-object v6, v0

    .line 109
    goto :goto_3

    .line 110
    :catchall_0
    move-exception v0

    .line 111
    move-object v6, v11

    .line 112
    goto :goto_5

    .line 113
    :catch_0
    move-exception v0

    .line 114
    move-object v6, v11

    .line 115
    goto :goto_4

    .line 116
    :cond_4
    move-object v6, v11

    .line 117
    :goto_3
    :try_start_2
    sget-object v0, LZ2/g;->d:LZ2/g$a;

    .line 118
    .line 119
    move-object/from16 v8, p5

    .line 120
    .line 121
    invoke-static {v0, v8}, LZ2/g$a;->a(LZ2/g$a;LD2/c;)Landroid/graphics/Bitmap$CompressFormat;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-virtual {v6, v0, v5, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 130
    .line 131
    .line 132
    new-instance v0, LZ2/b;

    .line 133
    .line 134
    const/4 v1, 0x1

    .line 135
    if-le v7, v1, :cond_5

    .line 136
    .line 137
    const/4 v1, 0x0

    .line 138
    :cond_5
    invoke-direct {v0, v1}, LZ2/b;-><init>(I)V
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->recycle()V

    .line 145
    .line 146
    .line 147
    return-object v0

    .line 148
    :catchall_1
    move-exception v0

    .line 149
    goto :goto_5

    .line 150
    :catch_1
    move-exception v0

    .line 151
    :goto_4
    :try_start_3
    invoke-static {v4, v3, v0}, LJ1/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, LZ2/b;

    .line 155
    .line 156
    invoke-direct {v0, v2}, LZ2/b;-><init>(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 157
    .line 158
    .line 159
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->recycle()V

    .line 163
    .line 164
    .line 165
    return-object v0

    .line 166
    :goto_5
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->recycle()V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :catch_2
    move-exception v0

    .line 174
    invoke-static {v4, v3, v0}, LJ1/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    new-instance v0, LZ2/b;

    .line 178
    .line 179
    invoke-direct {v0, v2}, LZ2/b;-><init>(I)V

    .line 180
    .line 181
    .line 182
    return-object v0
.end method
