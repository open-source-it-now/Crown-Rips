.class public final Ly9/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ly9/n;

.field private final b:Lh9/d;

.field private final c:LL8/m;

.field private final d:Lh9/h;

.field private final e:Lh9/i;

.field private final f:Lh9/a;

.field private final g:LA9/s;

.field private final h:Ly9/X;

.field private final i:Ly9/K;


# direct methods
.method public constructor <init>(Ly9/n;Lh9/d;LL8/m;Lh9/h;Lh9/i;Lh9/a;LA9/s;Ly9/X;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "containingDeclaration"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "typeTable"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "versionRequirementTable"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "metadataVersion"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "typeParameters"

    .line 32
    .line 33
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Ly9/p;->a:Ly9/n;

    .line 40
    .line 41
    iput-object p2, p0, Ly9/p;->b:Lh9/d;

    .line 42
    .line 43
    iput-object p3, p0, Ly9/p;->c:LL8/m;

    .line 44
    .line 45
    iput-object p4, p0, Ly9/p;->d:Lh9/h;

    .line 46
    .line 47
    iput-object p5, p0, Ly9/p;->e:Lh9/i;

    .line 48
    .line 49
    iput-object p6, p0, Ly9/p;->f:Lh9/a;

    .line 50
    .line 51
    iput-object p7, p0, Ly9/p;->g:LA9/s;

    .line 52
    .line 53
    move-object p1, p0

    .line 54
    new-instance p0, Ly9/X;

    .line 55
    .line 56
    new-instance p2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string p4, "Deserializer for \""

    .line 62
    .line 63
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-interface {p3}, LL8/J;->getName()Lk9/f;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/16 p3, 0x22

    .line 74
    .line 75
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    if-eqz p7, :cond_1

    .line 83
    .line 84
    invoke-interface {p7}, LA9/s;->c()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    if-nez p2, :cond_0

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_0
    :goto_0
    move-object p5, p2

    .line 92
    move-object p2, p8

    .line 93
    move-object p3, p9

    .line 94
    goto :goto_2

    .line 95
    :cond_1
    :goto_1
    const-string p2, "[container not found]"

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :goto_2
    invoke-direct/range {p0 .. p5}, Ly9/X;-><init>(Ly9/p;Ly9/X;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iput-object p0, p1, Ly9/p;->h:Ly9/X;

    .line 102
    .line 103
    new-instance p0, Ly9/K;

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ly9/K;-><init>(Ly9/p;)V

    .line 106
    .line 107
    .line 108
    iput-object p0, p1, Ly9/p;->i:Ly9/K;

    .line 109
    .line 110
    return-void
.end method

.method public static synthetic b(Ly9/p;LL8/m;Ljava/util/List;Lh9/d;Lh9/h;Lh9/i;Lh9/a;ILjava/lang/Object;)Ly9/p;
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x4

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, Ly9/p;->b:Lh9/d;

    .line 6
    .line 7
    :cond_0
    move-object v3, p3

    .line 8
    and-int/lit8 p3, p7, 0x8

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    iget-object p4, p0, Ly9/p;->d:Lh9/h;

    .line 13
    .line 14
    :cond_1
    move-object v4, p4

    .line 15
    and-int/lit8 p3, p7, 0x10

    .line 16
    .line 17
    if-eqz p3, :cond_2

    .line 18
    .line 19
    iget-object p5, p0, Ly9/p;->e:Lh9/i;

    .line 20
    .line 21
    :cond_2
    move-object v5, p5

    .line 22
    and-int/lit8 p3, p7, 0x20

    .line 23
    .line 24
    if-eqz p3, :cond_3

    .line 25
    .line 26
    iget-object p6, p0, Ly9/p;->f:Lh9/a;

    .line 27
    .line 28
    :cond_3
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move-object v2, p2

    .line 31
    move-object v6, p6

    .line 32
    invoke-virtual/range {v0 .. v6}, Ly9/p;->a(LL8/m;Ljava/util/List;Lh9/d;Lh9/h;Lh9/i;Lh9/a;)Ly9/p;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method


# virtual methods
.method public final a(LL8/m;Ljava/util/List;Lh9/d;Lh9/h;Lh9/i;Lh9/a;)Ly9/p;
    .locals 11

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterProtos"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "nameResolver"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "typeTable"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "versionRequirementTable"

    .line 22
    .line 23
    move-object/from16 v1, p5

    .line 24
    .line 25
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "metadataVersion"

    .line 29
    .line 30
    move-object/from16 v7, p6

    .line 31
    .line 32
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Ly9/p;

    .line 36
    .line 37
    iget-object v2, p0, Ly9/p;->a:Ly9/n;

    .line 38
    .line 39
    invoke-static {v7}, Lh9/j;->b(Lh9/a;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    move-object/from16 v6, p5

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object v0, p0, Ly9/p;->e:Lh9/i;

    .line 49
    .line 50
    move-object v6, v0

    .line 51
    :goto_0
    iget-object v8, p0, Ly9/p;->g:LA9/s;

    .line 52
    .line 53
    iget-object v9, p0, Ly9/p;->h:Ly9/X;

    .line 54
    .line 55
    move-object v4, p1

    .line 56
    move-object v10, p2

    .line 57
    move-object v3, p3

    .line 58
    move-object v5, p4

    .line 59
    invoke-direct/range {v1 .. v10}, Ly9/p;-><init>(Ly9/n;Lh9/d;LL8/m;Lh9/h;Lh9/i;Lh9/a;LA9/s;Ly9/X;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    return-object v1
.end method

.method public final c()Ly9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->a:Ly9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LA9/s;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->g:LA9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LL8/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->c:LL8/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ly9/K;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->i:Ly9/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Lh9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->b:Lh9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()LB9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->a:Ly9/n;

    .line 2
    .line 3
    invoke-virtual {p0}, Ly9/n;->u()LB9/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final i()Ly9/X;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->h:Ly9/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Lh9/h;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->d:Lh9/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()Lh9/i;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/p;->e:Lh9/i;

    .line 2
    .line 3
    return-object p0
.end method
