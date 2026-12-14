.class public final Lb8/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb8/g$a;
    }
.end annotation


# static fields
.field public static final g:Lb8/g$a;

.field private static final h:Ljava/util/Map;

.field private static final i:Ljava/util/Map;


# instance fields
.field private final a:LW7/g;

.field private final b:LT7/a;

.field private final c:Ljava/util/Set;

.field private final d:LY7/k;

.field private e:Lb8/h;

.field private f:Lb8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 30

    .line 1
    new-instance v0, Lb8/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb8/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb8/g;->g:Lb8/g$a;

    .line 8
    .line 9
    sget-object v0, Lb8/h;->b:Lb8/h;

    .line 10
    .line 11
    sget-object v1, Lb8/f;->b:Lb8/f;

    .line 12
    .line 13
    sget-object v2, Lb8/f;->c:Lb8/f;

    .line 14
    .line 15
    sget-object v3, Lb8/f;->d:Lb8/f;

    .line 16
    .line 17
    sget-object v4, Lb8/f;->n:Lb8/f;

    .line 18
    .line 19
    sget-object v5, Lb8/f;->r:Lb8/f;

    .line 20
    .line 21
    filled-new-array {v1, v2, v3, v4, v5}, [Lb8/f;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-static {v6}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-static {v0, v6}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    sget-object v7, Lb8/h;->c:Lb8/h;

    .line 34
    .line 35
    sget-object v8, Lb8/f;->f:Lb8/f;

    .line 36
    .line 37
    sget-object v9, Lb8/f;->e:Lb8/f;

    .line 38
    .line 39
    sget-object v10, Lb8/f;->i:Lb8/f;

    .line 40
    .line 41
    filled-new-array {v8, v9, v10}, [Lb8/f;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    invoke-static {v11}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    invoke-static {v7, v11}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    sget-object v12, Lb8/h;->d:Lb8/h;

    .line 54
    .line 55
    sget-object v13, Lb8/f;->p:Lb8/f;

    .line 56
    .line 57
    sget-object v14, Lb8/f;->q:Lb8/f;

    .line 58
    .line 59
    sget-object v15, Lb8/f;->o:Lb8/f;

    .line 60
    .line 61
    filled-new-array {v13, v14, v15}, [Lb8/f;

    .line 62
    .line 63
    .line 64
    move-result-object v16

    .line 65
    move-object/from16 v17, v5

    .line 66
    .line 67
    invoke-static/range {v16 .. v16}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v12, v5}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    move-object/from16 v16, v14

    .line 76
    .line 77
    sget-object v14, Lb8/h;->e:Lb8/h;

    .line 78
    .line 79
    move-object/from16 v18, v13

    .line 80
    .line 81
    invoke-static {}, Lkotlin/collections/V;->e()Ljava/util/Set;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    invoke-static {v14, v13}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object v13

    .line 89
    filled-new-array {v6, v11, v5, v13}, [Lkotlin/Pair;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-static {v5}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    sput-object v5, Lb8/g;->h:Ljava/util/Map;

    .line 98
    .line 99
    invoke-static {v1, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 100
    .line 101
    .line 102
    move-result-object v19

    .line 103
    invoke-static {v2, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 104
    .line 105
    .line 106
    move-result-object v20

    .line 107
    invoke-static {v3, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 108
    .line 109
    .line 110
    move-result-object v21

    .line 111
    invoke-static {v8, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 112
    .line 113
    .line 114
    move-result-object v22

    .line 115
    invoke-static {v9, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 116
    .line 117
    .line 118
    move-result-object v23

    .line 119
    invoke-static {v10, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 120
    .line 121
    .line 122
    move-result-object v24

    .line 123
    invoke-static {v4, v12}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 124
    .line 125
    .line 126
    move-result-object v25

    .line 127
    invoke-static {v15, v12}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 128
    .line 129
    .line 130
    move-result-object v26

    .line 131
    move-object/from16 v1, v18

    .line 132
    .line 133
    invoke-static {v1, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 134
    .line 135
    .line 136
    move-result-object v27

    .line 137
    move-object/from16 v1, v16

    .line 138
    .line 139
    invoke-static {v1, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 140
    .line 141
    .line 142
    move-result-object v28

    .line 143
    move-object/from16 v0, v17

    .line 144
    .line 145
    invoke-static {v0, v14}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 146
    .line 147
    .line 148
    move-result-object v29

    .line 149
    filled-new-array/range {v19 .. v29}, [Lkotlin/Pair;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    sput-object v0, Lb8/g;->i:Ljava/util/Map;

    .line 158
    .line 159
    return-void
.end method

.method public constructor <init>(LW7/g;LT7/a;Ljava/util/Set;LP9/O;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    const-string v5, "logger"

    .line 12
    .line 13
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v5, "eventManager"

    .line 17
    .line 18
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v5, "validUpdatesStateValues"

    .line 22
    .line 23
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v5, "scope"

    .line 27
    .line 28
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, Lb8/g;->a:LW7/g;

    .line 35
    .line 36
    iput-object v2, v0, Lb8/g;->b:LT7/a;

    .line 37
    .line 38
    iput-object v3, v0, Lb8/g;->c:Ljava/util/Set;

    .line 39
    .line 40
    new-instance v2, LY7/k;

    .line 41
    .line 42
    new-instance v3, Lb8/g$b;

    .line 43
    .line 44
    invoke-direct {v3, v0}, Lb8/g$b;-><init>(Lb8/g;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v2, v1, v3, v4}, LY7/k;-><init>(LW7/a;LY7/j$b;LP9/O;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, v0, Lb8/g;->d:LY7/k;

    .line 51
    .line 52
    sget-object v1, Lb8/h;->b:Lb8/h;

    .line 53
    .line 54
    iput-object v1, v0, Lb8/g;->e:Lb8/h;

    .line 55
    .line 56
    new-instance v2, Lb8/b;

    .line 57
    .line 58
    const v20, 0xffff

    .line 59
    .line 60
    .line 61
    const/16 v21, 0x0

    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v11, 0x0

    .line 72
    const/4 v12, 0x0

    .line 73
    const/4 v13, 0x0

    .line 74
    const/4 v14, 0x0

    .line 75
    const-wide/16 v15, 0x0

    .line 76
    .line 77
    const/16 v17, 0x0

    .line 78
    .line 79
    const/16 v18, 0x0

    .line 80
    .line 81
    const/16 v19, 0x0

    .line 82
    .line 83
    invoke-direct/range {v2 .. v21}, Lb8/b;-><init>(ZZZZZZILorg/json/JSONObject;Lorg/json/JSONObject;Lb8/c;Lb8/d;Lb8/d;DLjava/util/Date;Ljava/util/Date;Ljava/util/Date;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 84
    .line 85
    .line 86
    iput-object v2, v0, Lb8/g;->f:Lb8/b;

    .line 87
    .line 88
    return-void
.end method

.method public static final synthetic a(Lb8/g;)Lb8/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lb8/g;->e:Lb8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lb8/g;Lb8/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lb8/g;->e(Lb8/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Lb8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/g;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final e(Lb8/e;)V
    .locals 7

    .line 1
    invoke-direct {p0, p1}, Lb8/g;->i(Lb8/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lb8/g;->f:Lb8/b;

    .line 8
    .line 9
    invoke-virtual {v0}, Lb8/b;->g()D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    sget-object v2, Lb8/g;->g:Lb8/g$a;

    .line 14
    .line 15
    iget-object v3, p0, Lb8/g;->f:Lb8/b;

    .line 16
    .line 17
    invoke-static {v2, v3, p1}, Lb8/g$a;->a(Lb8/g$a;Lb8/b;Lb8/e;)Lb8/b;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lb8/g;->f:Lb8/b;

    .line 22
    .line 23
    instance-of v2, p1, Lb8/e$k;

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    iget-object v3, p0, Lb8/g;->a:LW7/g;

    .line 28
    .line 29
    invoke-virtual {p1}, Lb8/e;->a()Lb8/f;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v4, p0, Lb8/g;->f:Lb8/b;

    .line 34
    .line 35
    invoke-virtual {v4}, Lb8/b;->h()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    new-instance v5, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v6, "Updates state change: "

    .line 45
    .line 46
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p1, ", context = "

    .line 53
    .line 54
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/4 v4, 0x2

    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-static {v3, p1, v5, v4, v5}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    sget-object p1, Ld8/a;->a:Ld8/a;

    .line 70
    .line 71
    invoke-virtual {p1}, Ld8/a;->a()Ljava/lang/ref/WeakReference;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ld8/b;

    .line 82
    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    instance-of v3, p1, Lexpo/modules/updates/b;

    .line 86
    .line 87
    if-eqz v3, :cond_1

    .line 88
    .line 89
    check-cast p1, Lexpo/modules/updates/b;

    .line 90
    .line 91
    invoke-virtual {p1}, Lexpo/modules/updates/b;->P()Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_1

    .line 108
    .line 109
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    check-cast v4, Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {p1}, Lexpo/modules/updates/b;->P()Ljava/util/Map;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-static {v4}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    if-eqz v2, :cond_2

    .line 128
    .line 129
    iget-object p1, p0, Lb8/g;->f:Lb8/b;

    .line 130
    .line 131
    invoke-virtual {p1}, Lb8/b;->g()D

    .line 132
    .line 133
    .line 134
    move-result-wide v2

    .line 135
    const/16 p1, 0x64

    .line 136
    .line 137
    int-to-double v4, p1

    .line 138
    mul-double/2addr v2, v4

    .line 139
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    mul-double/2addr v0, v4

    .line 144
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 145
    .line 146
    .line 147
    move-result-wide v0

    .line 148
    cmpg-double p1, v2, v0

    .line 149
    .line 150
    if-nez p1, :cond_2

    .line 151
    .line 152
    return-void

    .line 153
    :cond_2
    invoke-virtual {p0}, Lb8/g;->h()V

    .line 154
    .line 155
    .line 156
    :cond_3
    return-void
.end method

.method private final g()V
    .locals 4

    .line 1
    sget-object v0, Lb8/h;->b:Lb8/h;

    .line 2
    .line 3
    iput-object v0, p0, Lb8/g;->e:Lb8/h;

    .line 4
    .line 5
    iget-object v0, p0, Lb8/g;->f:Lb8/b;

    .line 6
    .line 7
    invoke-virtual {v0}, Lb8/b;->i()Lb8/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lb8/g;->f:Lb8/b;

    .line 12
    .line 13
    iget-object v1, p0, Lb8/g;->a:LW7/g;

    .line 14
    .line 15
    invoke-virtual {v0}, Lb8/b;->h()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "Updates state change: reset, context = "

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x2

    .line 38
    invoke-static {v1, v0, v2, v3, v2}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lb8/g;->h()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private final i(Lb8/e;)Z
    .locals 2

    .line 1
    sget-object v0, Lb8/g;->h:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/g;->e:Lb8/h;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Set;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lkotlin/collections/V;->e()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lb8/e;->a()Lb8/f;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    sget-object v0, Lb8/g;->i:Ljava/util/Map;

    .line 30
    .line 31
    invoke-virtual {p1}, Lb8/e;->a()Lb8/f;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lb8/h;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    sget-object p1, Lb8/h;->b:Lb8/h;

    .line 44
    .line 45
    :cond_2
    iget-object v0, p0, Lb8/g;->c:Ljava/util/Set;

    .line 46
    .line 47
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    iput-object p1, p0, Lb8/g;->e:Lb8/h;

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    return p0
.end method


# virtual methods
.method public final d()Lb8/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lb8/g;->f:Lb8/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(LY7/j;)V
    .locals 1

    .line 1
    const-string v0, "stateMachineProcedure"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lb8/g;->d:LY7/k;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LY7/k;->f(LY7/j;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/g;->b:LT7/a;

    .line 2
    .line 3
    iget-object p0, p0, Lb8/g;->f:Lb8/b;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LT7/a;->b(Lb8/b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
