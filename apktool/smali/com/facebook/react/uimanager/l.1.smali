.class public final Lcom/facebook/react/uimanager/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Lcom/facebook/react/uimanager/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/uimanager/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 7
    .line 8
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

.method private final b(F)Landroid/graphics/ColorMatrix;
    .locals 1

    .line 1
    new-instance p0, Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-virtual {p0, p1, p1, p1, v0}, Landroid/graphics/ColorMatrix;->setScale(FFFF)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method private final d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lf1/k;->a(Landroid/graphics/ColorFilter;)Landroid/graphics/RenderEffect;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 17
    .line 18
    invoke-direct {p0, p1}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p2}, Lcom/facebook/react/uimanager/f;->a(Landroid/graphics/ColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method private final e(F)Landroid/graphics/ColorMatrix;
    .locals 4

    .line 1
    const/16 p0, 0xff

    .line 2
    .line 3
    int-to-float p0, p0

    .line 4
    const/high16 v0, 0x40000000    # 2.0f

    .line 5
    .line 6
    div-float v0, p1, v0

    .line 7
    .line 8
    neg-float v0, v0

    .line 9
    const/high16 v1, 0x3f000000    # 0.5f

    .line 10
    .line 11
    add-float/2addr v0, v1

    .line 12
    mul-float/2addr p0, v0

    .line 13
    new-instance v0, Landroid/graphics/ColorMatrix;

    .line 14
    .line 15
    const/16 v1, 0x14

    .line 16
    .line 17
    new-array v1, v1, [F

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aput p1, v1, v2

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    aput v3, v1, v2

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    aput v3, v1, v2

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    aput v3, v1, v2

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    aput p0, v1, v2

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    aput v3, v1, v2

    .line 37
    .line 38
    const/4 v2, 0x6

    .line 39
    aput p1, v1, v2

    .line 40
    .line 41
    const/4 v2, 0x7

    .line 42
    aput v3, v1, v2

    .line 43
    .line 44
    const/16 v2, 0x8

    .line 45
    .line 46
    aput v3, v1, v2

    .line 47
    .line 48
    const/16 v2, 0x9

    .line 49
    .line 50
    aput p0, v1, v2

    .line 51
    .line 52
    const/16 v2, 0xa

    .line 53
    .line 54
    aput v3, v1, v2

    .line 55
    .line 56
    const/16 v2, 0xb

    .line 57
    .line 58
    aput v3, v1, v2

    .line 59
    .line 60
    const/16 v2, 0xc

    .line 61
    .line 62
    aput p1, v1, v2

    .line 63
    .line 64
    const/16 p1, 0xd

    .line 65
    .line 66
    aput v3, v1, p1

    .line 67
    .line 68
    const/16 p1, 0xe

    .line 69
    .line 70
    aput p0, v1, p1

    .line 71
    .line 72
    const/16 p0, 0xf

    .line 73
    .line 74
    aput v3, v1, p0

    .line 75
    .line 76
    const/16 p0, 0x10

    .line 77
    .line 78
    aput v3, v1, p0

    .line 79
    .line 80
    const/16 p0, 0x11

    .line 81
    .line 82
    aput v3, v1, p0

    .line 83
    .line 84
    const/high16 p0, 0x3f800000    # 1.0f

    .line 85
    .line 86
    const/16 p1, 0x12

    .line 87
    .line 88
    aput p0, v1, p1

    .line 89
    .line 90
    const/16 p0, 0x13

    .line 91
    .line 92
    aput v3, v1, p0

    .line 93
    .line 94
    invoke-direct {v0, v1}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 95
    .line 96
    .line 97
    return-object v0
.end method

.method private final h(F)Landroid/graphics/ColorMatrix;
    .locals 8

    .line 1
    const/4 p0, 0x1

    .line 2
    int-to-float v0, p0

    .line 3
    sub-float/2addr v0, p1

    .line 4
    new-instance p1, Landroid/graphics/ColorMatrix;

    .line 5
    .line 6
    const v1, 0x3f49930c    # 0.7874f

    .line 7
    .line 8
    .line 9
    mul-float/2addr v1, v0

    .line 10
    const v2, 0x3e59b3d0    # 0.2126f

    .line 11
    .line 12
    .line 13
    add-float/2addr v1, v2

    .line 14
    const v3, 0x3f371759    # 0.7152f

    .line 15
    .line 16
    .line 17
    mul-float v4, v0, v3

    .line 18
    .line 19
    sub-float v4, v3, v4

    .line 20
    .line 21
    const v5, 0x3d93dd98    # 0.0722f

    .line 22
    .line 23
    .line 24
    mul-float v6, v0, v5

    .line 25
    .line 26
    sub-float v6, v5, v6

    .line 27
    .line 28
    mul-float v7, v0, v2

    .line 29
    .line 30
    sub-float/2addr v2, v7

    .line 31
    const v7, 0x3e91d14e    # 0.2848f

    .line 32
    .line 33
    .line 34
    mul-float/2addr v7, v0

    .line 35
    add-float/2addr v7, v3

    .line 36
    const v3, 0x3f6d844d    # 0.9278f

    .line 37
    .line 38
    .line 39
    mul-float/2addr v0, v3

    .line 40
    add-float/2addr v0, v5

    .line 41
    const/16 v3, 0x14

    .line 42
    .line 43
    new-array v3, v3, [F

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    aput v1, v3, v5

    .line 47
    .line 48
    aput v4, v3, p0

    .line 49
    .line 50
    const/4 p0, 0x2

    .line 51
    aput v6, v3, p0

    .line 52
    .line 53
    const/4 p0, 0x3

    .line 54
    const/4 v1, 0x0

    .line 55
    aput v1, v3, p0

    .line 56
    .line 57
    const/4 p0, 0x4

    .line 58
    aput v1, v3, p0

    .line 59
    .line 60
    const/4 p0, 0x5

    .line 61
    aput v2, v3, p0

    .line 62
    .line 63
    const/4 p0, 0x6

    .line 64
    aput v7, v3, p0

    .line 65
    .line 66
    const/4 p0, 0x7

    .line 67
    aput v6, v3, p0

    .line 68
    .line 69
    const/16 p0, 0x8

    .line 70
    .line 71
    aput v1, v3, p0

    .line 72
    .line 73
    const/16 p0, 0x9

    .line 74
    .line 75
    aput v1, v3, p0

    .line 76
    .line 77
    const/16 p0, 0xa

    .line 78
    .line 79
    aput v2, v3, p0

    .line 80
    .line 81
    const/16 p0, 0xb

    .line 82
    .line 83
    aput v4, v3, p0

    .line 84
    .line 85
    const/16 p0, 0xc

    .line 86
    .line 87
    aput v0, v3, p0

    .line 88
    .line 89
    const/16 p0, 0xd

    .line 90
    .line 91
    aput v1, v3, p0

    .line 92
    .line 93
    const/16 p0, 0xe

    .line 94
    .line 95
    aput v1, v3, p0

    .line 96
    .line 97
    const/16 p0, 0xf

    .line 98
    .line 99
    aput v1, v3, p0

    .line 100
    .line 101
    const/16 p0, 0x10

    .line 102
    .line 103
    aput v1, v3, p0

    .line 104
    .line 105
    const/16 p0, 0x11

    .line 106
    .line 107
    aput v1, v3, p0

    .line 108
    .line 109
    const/high16 p0, 0x3f800000    # 1.0f

    .line 110
    .line 111
    const/16 v0, 0x12

    .line 112
    .line 113
    aput p0, v3, v0

    .line 114
    .line 115
    const/16 p0, 0x13

    .line 116
    .line 117
    aput v1, v3, p0

    .line 118
    .line 119
    invoke-direct {p1, v3}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 120
    .line 121
    .line 122
    return-object p1
.end method

.method private final j(F)Landroid/graphics/ColorMatrix;
    .locals 14

    .line 1
    float-to-double p0, p1

    .line 2
    invoke-static {p0, p1}, Ljava/lang/Math;->toRadians(D)D

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    invoke-static {p0, p1}, Ljava/lang/Math;->cos(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    double-to-float v0, v0

    .line 11
    invoke-static {p0, p1}, Ljava/lang/Math;->sin(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    double-to-float p0, p0

    .line 16
    new-instance p1, Landroid/graphics/ColorMatrix;

    .line 17
    .line 18
    const v1, 0x3f4978d5    # 0.787f

    .line 19
    .line 20
    .line 21
    mul-float v2, v0, v1

    .line 22
    .line 23
    const v3, 0x3e5a1cac    # 0.213f

    .line 24
    .line 25
    .line 26
    add-float/2addr v2, v3

    .line 27
    mul-float v4, p0, v3

    .line 28
    .line 29
    sub-float/2addr v2, v4

    .line 30
    const v4, 0x3f370a3d    # 0.715f

    .line 31
    .line 32
    .line 33
    mul-float v5, v0, v4

    .line 34
    .line 35
    sub-float v5, v4, v5

    .line 36
    .line 37
    mul-float v6, p0, v4

    .line 38
    .line 39
    sub-float v7, v5, v6

    .line 40
    .line 41
    const v8, 0x3d9374bc    # 0.072f

    .line 42
    .line 43
    .line 44
    mul-float v9, v0, v8

    .line 45
    .line 46
    sub-float v9, v8, v9

    .line 47
    .line 48
    const v10, 0x3f6d9168    # 0.928f

    .line 49
    .line 50
    .line 51
    mul-float v11, p0, v10

    .line 52
    .line 53
    add-float/2addr v11, v9

    .line 54
    mul-float v12, v0, v3

    .line 55
    .line 56
    sub-float/2addr v3, v12

    .line 57
    const v12, 0x3e126e98    # 0.143f

    .line 58
    .line 59
    .line 60
    mul-float/2addr v12, p0

    .line 61
    add-float/2addr v12, v3

    .line 62
    const v13, 0x3e91eb85    # 0.285f

    .line 63
    .line 64
    .line 65
    mul-float/2addr v13, v0

    .line 66
    add-float/2addr v13, v4

    .line 67
    const v4, 0x3e0f5c29    # 0.14f

    .line 68
    .line 69
    .line 70
    mul-float/2addr v4, p0

    .line 71
    add-float/2addr v13, v4

    .line 72
    const v4, 0x3e90e560    # 0.283f

    .line 73
    .line 74
    .line 75
    mul-float/2addr v4, p0

    .line 76
    sub-float/2addr v9, v4

    .line 77
    mul-float/2addr v1, p0

    .line 78
    sub-float/2addr v3, v1

    .line 79
    add-float/2addr v5, v6

    .line 80
    mul-float/2addr v0, v10

    .line 81
    add-float/2addr v0, v8

    .line 82
    mul-float/2addr p0, v8

    .line 83
    add-float/2addr v0, p0

    .line 84
    const/16 p0, 0x14

    .line 85
    .line 86
    new-array p0, p0, [F

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    aput v2, p0, v1

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    aput v7, p0, v1

    .line 93
    .line 94
    const/4 v1, 0x2

    .line 95
    aput v11, p0, v1

    .line 96
    .line 97
    const/4 v1, 0x3

    .line 98
    const/4 v2, 0x0

    .line 99
    aput v2, p0, v1

    .line 100
    .line 101
    const/4 v1, 0x4

    .line 102
    aput v2, p0, v1

    .line 103
    .line 104
    const/4 v1, 0x5

    .line 105
    aput v12, p0, v1

    .line 106
    .line 107
    const/4 v1, 0x6

    .line 108
    aput v13, p0, v1

    .line 109
    .line 110
    const/4 v1, 0x7

    .line 111
    aput v9, p0, v1

    .line 112
    .line 113
    const/16 v1, 0x8

    .line 114
    .line 115
    aput v2, p0, v1

    .line 116
    .line 117
    const/16 v1, 0x9

    .line 118
    .line 119
    aput v2, p0, v1

    .line 120
    .line 121
    const/16 v1, 0xa

    .line 122
    .line 123
    aput v3, p0, v1

    .line 124
    .line 125
    const/16 v1, 0xb

    .line 126
    .line 127
    aput v5, p0, v1

    .line 128
    .line 129
    const/16 v1, 0xc

    .line 130
    .line 131
    aput v0, p0, v1

    .line 132
    .line 133
    const/16 v0, 0xd

    .line 134
    .line 135
    aput v2, p0, v0

    .line 136
    .line 137
    const/16 v0, 0xe

    .line 138
    .line 139
    aput v2, p0, v0

    .line 140
    .line 141
    const/16 v0, 0xf

    .line 142
    .line 143
    aput v2, p0, v0

    .line 144
    .line 145
    const/16 v0, 0x10

    .line 146
    .line 147
    aput v2, p0, v0

    .line 148
    .line 149
    const/16 v0, 0x11

    .line 150
    .line 151
    aput v2, p0, v0

    .line 152
    .line 153
    const/high16 v0, 0x3f800000    # 1.0f

    .line 154
    .line 155
    const/16 v1, 0x12

    .line 156
    .line 157
    aput v0, p0, v1

    .line 158
    .line 159
    const/16 v0, 0x13

    .line 160
    .line 161
    aput v2, p0, v0

    .line 162
    .line 163
    invoke-direct {p1, p0}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 164
    .line 165
    .line 166
    return-object p1
.end method

.method private final l(F)Landroid/graphics/ColorMatrix;
    .locals 5

    .line 1
    const/4 p0, 0x1

    .line 2
    int-to-float v0, p0

    .line 3
    const/4 v1, 0x2

    .line 4
    int-to-float v2, v1

    .line 5
    mul-float/2addr v2, p1

    .line 6
    sub-float/2addr v0, v2

    .line 7
    const/16 v2, 0xff

    .line 8
    .line 9
    int-to-float v2, v2

    .line 10
    mul-float/2addr p1, v2

    .line 11
    new-instance v2, Landroid/graphics/ColorMatrix;

    .line 12
    .line 13
    const/16 v3, 0x14

    .line 14
    .line 15
    new-array v3, v3, [F

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput v0, v3, v4

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    aput v4, v3, p0

    .line 22
    .line 23
    aput v4, v3, v1

    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    aput v4, v3, p0

    .line 27
    .line 28
    const/4 p0, 0x4

    .line 29
    aput p1, v3, p0

    .line 30
    .line 31
    const/4 p0, 0x5

    .line 32
    aput v4, v3, p0

    .line 33
    .line 34
    const/4 p0, 0x6

    .line 35
    aput v0, v3, p0

    .line 36
    .line 37
    const/4 p0, 0x7

    .line 38
    aput v4, v3, p0

    .line 39
    .line 40
    const/16 p0, 0x8

    .line 41
    .line 42
    aput v4, v3, p0

    .line 43
    .line 44
    const/16 p0, 0x9

    .line 45
    .line 46
    aput p1, v3, p0

    .line 47
    .line 48
    const/16 p0, 0xa

    .line 49
    .line 50
    aput v4, v3, p0

    .line 51
    .line 52
    const/16 p0, 0xb

    .line 53
    .line 54
    aput v4, v3, p0

    .line 55
    .line 56
    const/16 p0, 0xc

    .line 57
    .line 58
    aput v0, v3, p0

    .line 59
    .line 60
    const/16 p0, 0xd

    .line 61
    .line 62
    aput v4, v3, p0

    .line 63
    .line 64
    const/16 p0, 0xe

    .line 65
    .line 66
    aput p1, v3, p0

    .line 67
    .line 68
    const/16 p0, 0xf

    .line 69
    .line 70
    aput v4, v3, p0

    .line 71
    .line 72
    const/16 p0, 0x10

    .line 73
    .line 74
    aput v4, v3, p0

    .line 75
    .line 76
    const/16 p0, 0x11

    .line 77
    .line 78
    aput v4, v3, p0

    .line 79
    .line 80
    const/high16 p0, 0x3f800000    # 1.0f

    .line 81
    .line 82
    const/16 p1, 0x12

    .line 83
    .line 84
    aput p0, v3, p1

    .line 85
    .line 86
    const/16 p0, 0x13

    .line 87
    .line 88
    aput v4, v3, p0

    .line 89
    .line 90
    invoke-direct {v2, v3}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 91
    .line 92
    .line 93
    return-object v2
.end method

.method private final p(F)Landroid/graphics/ColorMatrix;
    .locals 0

    .line 1
    new-instance p0, Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method private final r(F)Landroid/graphics/ColorMatrix;
    .locals 11

    .line 1
    const/4 p0, 0x1

    .line 2
    int-to-float v0, p0

    .line 3
    sub-float/2addr v0, p1

    .line 4
    new-instance p1, Landroid/graphics/ColorMatrix;

    .line 5
    .line 6
    const v1, 0x3f1b645a    # 0.607f

    .line 7
    .line 8
    .line 9
    mul-float/2addr v1, v0

    .line 10
    const v2, 0x3ec9374c    # 0.393f

    .line 11
    .line 12
    .line 13
    add-float/2addr v1, v2

    .line 14
    const v2, 0x3f44dd2f    # 0.769f

    .line 15
    .line 16
    .line 17
    mul-float v3, v0, v2

    .line 18
    .line 19
    sub-float/2addr v2, v3

    .line 20
    const v3, 0x3e418937    # 0.189f

    .line 21
    .line 22
    .line 23
    mul-float v4, v0, v3

    .line 24
    .line 25
    sub-float/2addr v3, v4

    .line 26
    const v4, 0x3eb2b021    # 0.349f

    .line 27
    .line 28
    .line 29
    mul-float v5, v0, v4

    .line 30
    .line 31
    sub-float/2addr v4, v5

    .line 32
    const v5, 0x3ea0c49c    # 0.314f

    .line 33
    .line 34
    .line 35
    mul-float/2addr v5, v0

    .line 36
    const v6, 0x3f2f9db2    # 0.686f

    .line 37
    .line 38
    .line 39
    add-float/2addr v5, v6

    .line 40
    const v6, 0x3e2c0831    # 0.168f

    .line 41
    .line 42
    .line 43
    mul-float v7, v0, v6

    .line 44
    .line 45
    sub-float/2addr v6, v7

    .line 46
    const v7, 0x3e8b4396    # 0.272f

    .line 47
    .line 48
    .line 49
    mul-float v8, v0, v7

    .line 50
    .line 51
    sub-float/2addr v7, v8

    .line 52
    const v8, 0x3f08b439    # 0.534f

    .line 53
    .line 54
    .line 55
    mul-float v9, v0, v8

    .line 56
    .line 57
    sub-float/2addr v8, v9

    .line 58
    const v9, 0x3f5e76c9    # 0.869f

    .line 59
    .line 60
    .line 61
    mul-float/2addr v0, v9

    .line 62
    const v9, 0x3e0624dd    # 0.131f

    .line 63
    .line 64
    .line 65
    add-float/2addr v0, v9

    .line 66
    const/16 v9, 0x14

    .line 67
    .line 68
    new-array v9, v9, [F

    .line 69
    .line 70
    const/4 v10, 0x0

    .line 71
    aput v1, v9, v10

    .line 72
    .line 73
    aput v2, v9, p0

    .line 74
    .line 75
    const/4 p0, 0x2

    .line 76
    aput v3, v9, p0

    .line 77
    .line 78
    const/4 p0, 0x3

    .line 79
    const/4 v1, 0x0

    .line 80
    aput v1, v9, p0

    .line 81
    .line 82
    const/4 p0, 0x4

    .line 83
    aput v1, v9, p0

    .line 84
    .line 85
    const/4 p0, 0x5

    .line 86
    aput v4, v9, p0

    .line 87
    .line 88
    const/4 p0, 0x6

    .line 89
    aput v5, v9, p0

    .line 90
    .line 91
    const/4 p0, 0x7

    .line 92
    aput v6, v9, p0

    .line 93
    .line 94
    const/16 p0, 0x8

    .line 95
    .line 96
    aput v1, v9, p0

    .line 97
    .line 98
    const/16 p0, 0x9

    .line 99
    .line 100
    aput v1, v9, p0

    .line 101
    .line 102
    const/16 p0, 0xa

    .line 103
    .line 104
    aput v7, v9, p0

    .line 105
    .line 106
    const/16 p0, 0xb

    .line 107
    .line 108
    aput v8, v9, p0

    .line 109
    .line 110
    const/16 p0, 0xc

    .line 111
    .line 112
    aput v0, v9, p0

    .line 113
    .line 114
    const/16 p0, 0xd

    .line 115
    .line 116
    aput v1, v9, p0

    .line 117
    .line 118
    const/16 p0, 0xe

    .line 119
    .line 120
    aput v1, v9, p0

    .line 121
    .line 122
    const/16 p0, 0xf

    .line 123
    .line 124
    aput v1, v9, p0

    .line 125
    .line 126
    const/16 p0, 0x10

    .line 127
    .line 128
    aput v1, v9, p0

    .line 129
    .line 130
    const/16 p0, 0x11

    .line 131
    .line 132
    aput v1, v9, p0

    .line 133
    .line 134
    const/high16 p0, 0x3f800000    # 1.0f

    .line 135
    .line 136
    const/16 v0, 0x12

    .line 137
    .line 138
    aput p0, v9, v0

    .line 139
    .line 140
    const/16 p0, 0x13

    .line 141
    .line 142
    aput v1, v9, p0

    .line 143
    .line 144
    invoke-direct {p1, v9}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 145
    .line 146
    .line 147
    return-object p1
.end method

.method public static final t(Lcom/facebook/react/bridge/ReadableArray;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_5

    .line 3
    .line 4
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    move v2, v0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_4

    .line 17
    .line 18
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Ljava/lang/String;

    .line 39
    .line 40
    const-string v4, "blur"

    .line 41
    .line 42
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_2

    .line 47
    .line 48
    const-string v4, "dropShadow"

    .line 49
    .line 50
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_1
    return v0

    .line 61
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v0, "Required value was null."

    .line 64
    .line 65
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_4
    const/4 p0, 0x1

    .line 70
    return p0

    .line 71
    :cond_5
    :goto_2
    return v0
.end method

.method public static final v(Lcom/facebook/react/bridge/ReadableArray;)Landroid/graphics/ColorMatrixColorFilter;
    .locals 7

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Landroid/graphics/ColorMatrix;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_3

    .line 16
    .line 17
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v5, "null cannot be cast to non-null type kotlin.Double"

    .line 44
    .line 45
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v3, Ljava/lang/Double;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 51
    .line 52
    .line 53
    move-result-wide v5

    .line 54
    double-to-float v3, v5

    .line 55
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    sparse-switch v5, :sswitch_data_0

    .line 60
    .line 61
    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :sswitch_0
    const-string v5, "hueRotate"

    .line 65
    .line 66
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_1

    .line 71
    .line 72
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 73
    .line 74
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->j(F)Landroid/graphics/ColorMatrix;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    goto :goto_1

    .line 79
    :sswitch_1
    const-string v5, "brightness"

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_1

    .line 86
    .line 87
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 88
    .line 89
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->b(F)Landroid/graphics/ColorMatrix;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    goto :goto_1

    .line 94
    :sswitch_2
    const-string v5, "sepia"

    .line 95
    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_1

    .line 101
    .line 102
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 103
    .line 104
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->r(F)Landroid/graphics/ColorMatrix;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    goto :goto_1

    .line 109
    :sswitch_3
    const-string v5, "contrast"

    .line 110
    .line 111
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_1

    .line 116
    .line 117
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 118
    .line 119
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->e(F)Landroid/graphics/ColorMatrix;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    goto :goto_1

    .line 124
    :sswitch_4
    const-string v5, "grayscale"

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_1

    .line 131
    .line 132
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 133
    .line 134
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->h(F)Landroid/graphics/ColorMatrix;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    goto :goto_1

    .line 139
    :sswitch_5
    const-string v5, "invert"

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_1

    .line 146
    .line 147
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 148
    .line 149
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->l(F)Landroid/graphics/ColorMatrix;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    goto :goto_1

    .line 154
    :sswitch_6
    const-string v5, "opacity"

    .line 155
    .line 156
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_1

    .line 161
    .line 162
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 163
    .line 164
    invoke-virtual {v4, v3}, Lcom/facebook/react/uimanager/l;->n(F)Landroid/graphics/ColorMatrix;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    goto :goto_1

    .line 169
    :sswitch_7
    const-string v5, "saturate"

    .line 170
    .line 171
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_1

    .line 176
    .line 177
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 178
    .line 179
    invoke-direct {v4, v3}, Lcom/facebook/react/uimanager/l;->p(F)Landroid/graphics/ColorMatrix;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    :goto_1
    invoke-virtual {v0, v3}, Landroid/graphics/ColorMatrix;->preConcat(Landroid/graphics/ColorMatrix;)V

    .line 184
    .line 185
    .line 186
    add-int/lit8 v2, v2, 0x1

    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_1
    :goto_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 191
    .line 192
    new-instance v0, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v1, "Invalid color matrix filter: "

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p0

    .line 213
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 214
    .line 215
    const-string v0, "Required value was null."

    .line 216
    .line 217
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p0

    .line 221
    :cond_3
    new-instance p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 222
    .line 223
    invoke-direct {p0, v0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 224
    .line 225
    .line 226
    return-object p0

    .line 227
    :sswitch_data_0
    .sparse-switch
        -0x7e043151 -> :sswitch_7
        -0x4b8807f5 -> :sswitch_6
        -0x468de02a -> :sswitch_5
        -0x35f77b39 -> :sswitch_4
        -0x21caecfe -> :sswitch_3
        0x68429f6 -> :sswitch_2
        0x26a22c51 -> :sswitch_1
        0x26cbc473 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final w(Lcom/facebook/react/bridge/ReadableArray;)Landroid/graphics/RenderEffect;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_3

    .line 11
    .line 12
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableMap;->getEntryIterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const-string v6, "null cannot be cast to non-null type kotlin.Double"

    .line 39
    .line 40
    sparse-switch v5, :sswitch_data_0

    .line 41
    .line 42
    .line 43
    goto/16 :goto_2

    .line 44
    .line 45
    :sswitch_0
    const-string v5, "dropShadow"

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_1

    .line 52
    .line 53
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 54
    .line 55
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const-string v5, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap"

    .line 60
    .line 61
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v3, Lcom/facebook/react/bridge/ReadableMap;

    .line 65
    .line 66
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->u(Lcom/facebook/react/bridge/ReadableMap;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_1
    const-string v5, "hueRotate"

    .line 73
    .line 74
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_1

    .line 79
    .line 80
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast v3, Ljava/lang/Double;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    double-to-float v3, v5

    .line 96
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->k(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :sswitch_2
    const-string v5, "brightness"

    .line 103
    .line 104
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_1

    .line 109
    .line 110
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 111
    .line 112
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    check-cast v3, Ljava/lang/Double;

    .line 120
    .line 121
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 122
    .line 123
    .line 124
    move-result-wide v5

    .line 125
    double-to-float v3, v5

    .line 126
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->c(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    goto/16 :goto_1

    .line 131
    .line 132
    :sswitch_3
    const-string v5, "sepia"

    .line 133
    .line 134
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_1

    .line 139
    .line 140
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 141
    .line 142
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    check-cast v3, Ljava/lang/Double;

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 152
    .line 153
    .line 154
    move-result-wide v5

    .line 155
    double-to-float v3, v5

    .line 156
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->s(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :sswitch_4
    const-string v5, "blur"

    .line 163
    .line 164
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-eqz v5, :cond_1

    .line 169
    .line 170
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 171
    .line 172
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    check-cast v3, Ljava/lang/Double;

    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 182
    .line 183
    .line 184
    move-result-wide v5

    .line 185
    double-to-float v3, v5

    .line 186
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->a(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    goto/16 :goto_1

    .line 191
    .line 192
    :sswitch_5
    const-string v5, "contrast"

    .line 193
    .line 194
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_1

    .line 199
    .line 200
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 201
    .line 202
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    check-cast v3, Ljava/lang/Double;

    .line 210
    .line 211
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 212
    .line 213
    .line 214
    move-result-wide v5

    .line 215
    double-to-float v3, v5

    .line 216
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->f(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :sswitch_6
    const-string v5, "grayscale"

    .line 223
    .line 224
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_1

    .line 229
    .line 230
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 231
    .line 232
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    check-cast v3, Ljava/lang/Double;

    .line 240
    .line 241
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 242
    .line 243
    .line 244
    move-result-wide v5

    .line 245
    double-to-float v3, v5

    .line 246
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->i(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    goto :goto_1

    .line 251
    :sswitch_7
    const-string v5, "invert"

    .line 252
    .line 253
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    if-eqz v5, :cond_1

    .line 258
    .line 259
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 260
    .line 261
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    check-cast v3, Ljava/lang/Double;

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 271
    .line 272
    .line 273
    move-result-wide v5

    .line 274
    double-to-float v3, v5

    .line 275
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->m(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    goto :goto_1

    .line 280
    :sswitch_8
    const-string v5, "opacity"

    .line 281
    .line 282
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    if-eqz v5, :cond_1

    .line 287
    .line 288
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 289
    .line 290
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    check-cast v3, Ljava/lang/Double;

    .line 298
    .line 299
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 300
    .line 301
    .line 302
    move-result-wide v5

    .line 303
    double-to-float v3, v5

    .line 304
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->o(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    goto :goto_1

    .line 309
    :sswitch_9
    const-string v5, "saturate"

    .line 310
    .line 311
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    if-eqz v5, :cond_1

    .line 316
    .line 317
    sget-object v4, Lcom/facebook/react/uimanager/l;->a:Lcom/facebook/react/uimanager/l;

    .line 318
    .line 319
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    check-cast v3, Ljava/lang/Double;

    .line 327
    .line 328
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 329
    .line 330
    .line 331
    move-result-wide v5

    .line 332
    double-to-float v3, v5

    .line 333
    invoke-virtual {v4, v3, v0}, Lcom/facebook/react/uimanager/l;->q(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 338
    .line 339
    goto/16 :goto_0

    .line 340
    .line 341
    :cond_1
    :goto_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 342
    .line 343
    new-instance v0, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 346
    .line 347
    .line 348
    const-string v1, "Invalid filter name: "

    .line 349
    .line 350
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw p0

    .line 364
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 365
    .line 366
    const-string v0, "Required value was null."

    .line 367
    .line 368
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0

    .line 372
    :cond_3
    return-object v0

    .line 373
    :sswitch_data_0
    .sparse-switch
        -0x7e043151 -> :sswitch_9
        -0x4b8807f5 -> :sswitch_8
        -0x468de02a -> :sswitch_7
        -0x35f77b39 -> :sswitch_6
        -0x21caecfe -> :sswitch_5
        0x2e3067 -> :sswitch_4
        0x68429f6 -> :sswitch_3
        0x26a22c51 -> :sswitch_2
        0x26cbc473 -> :sswitch_1
        0x360f64ef -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final a(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 4

    .line 1
    float-to-double v0, p1

    .line 2
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 3
    .line 4
    cmpg-double v0, v0, v2

    .line 5
    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/l;->x(F)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p2, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/facebook/react/uimanager/g;->a()Landroid/graphics/Shader$TileMode;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p0, p0, p1}, Lcom/facebook/react/uimanager/h;->a(FFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    invoke-static {}, Lcom/facebook/react/uimanager/g;->a()Landroid/graphics/Shader$TileMode;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p0, p0, p2, p1}, Lf1/l;->a(FFLandroid/graphics/RenderEffect;Landroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final c(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->b(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final f(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->e(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final g(FFFILandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 1

    .line 1
    const-string p0, "createOffsetEffect(...)"

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p5, :cond_0

    .line 5
    .line 6
    invoke-static {v0, v0}, Lcom/facebook/react/uimanager/i;->a(FF)Landroid/graphics/RenderEffect;

    .line 7
    .line 8
    .line 9
    move-result-object p5

    .line 10
    invoke-static {p5, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/facebook/react/uimanager/i;->a(FF)Landroid/graphics/RenderEffect;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {v0, v0, p5}, Lcom/facebook/react/uimanager/j;->a(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2, p5}, Lcom/facebook/react/uimanager/j;->a(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object p5, v0

    .line 36
    :goto_0
    new-instance p0, Landroid/graphics/BlendModeColorFilter;

    .line 37
    .line 38
    sget-object p2, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 39
    .line 40
    invoke-direct {p0, p4, p2}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, p1}, Lcom/facebook/react/uimanager/f;->a(Landroid/graphics/ColorFilter;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string p1, "createColorFilterEffect(...)"

    .line 48
    .line 49
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/facebook/react/uimanager/g;->a()Landroid/graphics/Shader$TileMode;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {p3, p3, p0, p1}, Lf1/l;->a(FFLandroid/graphics/RenderEffect;Landroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p1, "createBlurEffect(...)"

    .line 61
    .line 62
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget-object p1, Landroid/graphics/BlendMode;->SRC_OVER:Landroid/graphics/BlendMode;

    .line 66
    .line 67
    invoke-static {p0, p5, p1}, Lcom/facebook/react/uimanager/k;->a(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;Landroid/graphics/BlendMode;)Landroid/graphics/RenderEffect;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string p1, "createBlendModeEffect(...)"

    .line 72
    .line 73
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object p0
.end method

.method public final i(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->h(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final k(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->j(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final m(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->l(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final n(F)Landroid/graphics/ColorMatrix;
    .locals 1

    .line 1
    new-instance p0, Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-virtual {p0, v0, v0, v0, p1}, Landroid/graphics/ColorMatrix;->setScale(FFFF)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final o(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/l;->n(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final q(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->p(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final s(FLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/l;->r(F)Landroid/graphics/ColorMatrix;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/uimanager/l;->d(Landroid/graphics/ColorMatrix;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final u(Lcom/facebook/react/bridge/ReadableMap;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;
    .locals 9

    .line 1
    const-string v0, "filterValues"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 7
    .line 8
    const-string v1, "offsetX"

    .line 9
    .line 10
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/z;->a(D)F

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    const-string v1, "offsetY"

    .line 19
    .line 20
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/uimanager/z;->a(D)F

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    const-string v0, "color"

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    :goto_0
    move v7, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/high16 v0, -0x1000000

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :goto_1
    const-string v0, "standardDeviation"

    .line 46
    .line 47
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    double-to-float p1, v0

    .line 58
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/l;->x(F)F

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    :goto_2
    move-object v3, p0

    .line 63
    move v6, p1

    .line 64
    move-object v8, p2

    .line 65
    goto :goto_3

    .line 66
    :cond_1
    const/4 p1, 0x0

    .line 67
    goto :goto_2

    .line 68
    :goto_3
    invoke-virtual/range {v3 .. v8}, Lcom/facebook/react/uimanager/l;->g(FFFILandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public final x(F)F
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/facebook/react/uimanager/z;->i(F)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/high16 p1, 0x3f000000    # 0.5f

    .line 6
    .line 7
    cmpl-float v0, p0, p1

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    sub-float/2addr p0, p1

    .line 12
    const p1, 0x3f13cd36

    .line 13
    .line 14
    .line 15
    div-float/2addr p0, p1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method
