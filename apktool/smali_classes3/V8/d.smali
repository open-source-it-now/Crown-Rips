.class public final LV8/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LV8/d;

.field private static final b:Lk9/f;

.field private static final c:Lk9/f;

.field private static final d:Lk9/f;

.field private static final e:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LV8/d;

    .line 2
    .line 3
    invoke-direct {v0}, LV8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV8/d;->a:LV8/d;

    .line 7
    .line 8
    const-string v0, "message"

    .line 9
    .line 10
    invoke-static {v0}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "identifier(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LV8/d;->b:Lk9/f;

    .line 20
    .line 21
    const-string v0, "allowedTargets"

    .line 22
    .line 23
    invoke-static {v0}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LV8/d;->c:Lk9/f;

    .line 31
    .line 32
    const-string v0, "value"

    .line 33
    .line 34
    invoke-static {v0}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, LV8/d;->d:Lk9/f;

    .line 42
    .line 43
    sget-object v0, LI8/o$a;->H:Lk9/c;

    .line 44
    .line 45
    sget-object v1, LU8/I;->d:Lk9/c;

    .line 46
    .line 47
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, LI8/o$a;->L:Lk9/c;

    .line 52
    .line 53
    sget-object v2, LU8/I;->f:Lk9/c;

    .line 54
    .line 55
    invoke-static {v1, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sget-object v2, LI8/o$a;->P:Lk9/c;

    .line 60
    .line 61
    sget-object v3, LU8/I;->i:Lk9/c;

    .line 62
    .line 63
    invoke-static {v2, v3}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LV8/d;->e:Ljava/util/Map;

    .line 76
    .line 77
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

.method public static synthetic f(LV8/d;Lb9/a;LX8/k;ZILjava/lang/Object;)LM8/c;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LV8/d;->e(Lb9/a;LX8/k;Z)LM8/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final a(Lk9/c;Lb9/d;LX8/k;)LM8/c;
    .locals 6

    .line 1
    const-string p0, "kotlinName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "annotationOwner"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "c"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, LI8/o$a;->y:Lk9/c;

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    sget-object p0, LU8/I;->h:Lk9/c;

    .line 25
    .line 26
    const-string v0, "DEPRECATED_ANNOTATION"

    .line 27
    .line 28
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p2, p0}, Lb9/d;->c(Lk9/c;)Lb9/a;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    invoke-interface {p2}, Lb9/d;->n()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    :cond_0
    new-instance p1, LV8/h;

    .line 44
    .line 45
    invoke-direct {p1, p0, p3}, LV8/h;-><init>(Lb9/a;LX8/k;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    sget-object p0, LV8/d;->e:Ljava/util/Map;

    .line 50
    .line 51
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lk9/c;

    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    invoke-interface {p2, p0}, Lb9/d;->c(Lk9/c;)Lb9/a;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    sget-object v0, LV8/d;->a:LV8/d;

    .line 67
    .line 68
    const/4 v4, 0x4

    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    move-object v2, p3

    .line 72
    invoke-static/range {v0 .. v5}, LV8/d;->f(LV8/d;Lb9/a;LX8/k;ZILjava/lang/Object;)LM8/c;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_2
    return-object p1
.end method

.method public final b()Lk9/f;
    .locals 0

    .line 1
    sget-object p0, LV8/d;->b:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lk9/f;
    .locals 0

    .line 1
    sget-object p0, LV8/d;->d:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lk9/f;
    .locals 0

    .line 1
    sget-object p0, LV8/d;->c:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(Lb9/a;LX8/k;Z)LM8/c;
    .locals 3

    .line 1
    const-string p0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "c"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Lb9/a;->g()Lk9/b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lk9/b;->d:Lk9/b$a;

    .line 16
    .line 17
    sget-object v1, LU8/I;->d:Lk9/c;

    .line 18
    .line 19
    const-string v2, "TARGET_ANNOTATION"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    new-instance p0, LV8/n;

    .line 35
    .line 36
    invoke-direct {p0, p1, p2}, LV8/n;-><init>(Lb9/a;LX8/k;)V

    .line 37
    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    sget-object v1, LU8/I;->f:Lk9/c;

    .line 41
    .line 42
    const-string v2, "RETENTION_ANNOTATION"

    .line 43
    .line 44
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    new-instance p0, LV8/l;

    .line 58
    .line 59
    invoke-direct {p0, p1, p2}, LV8/l;-><init>(Lb9/a;LX8/k;)V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_1
    sget-object v1, LU8/I;->i:Lk9/c;

    .line 64
    .line 65
    const-string v2, "DOCUMENTED_ANNOTATION"

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    new-instance p0, LV8/c;

    .line 81
    .line 82
    sget-object p3, LI8/o$a;->P:Lk9/c;

    .line 83
    .line 84
    invoke-direct {p0, p2, p1, p3}, LV8/c;-><init>(LX8/k;Lb9/a;Lk9/c;)V

    .line 85
    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_2
    sget-object v1, LU8/I;->h:Lk9/c;

    .line 89
    .line 90
    const-string v2, "DEPRECATED_ANNOTATION"

    .line 91
    .line 92
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_3

    .line 104
    .line 105
    const/4 p0, 0x0

    .line 106
    return-object p0

    .line 107
    :cond_3
    new-instance p0, LY8/j;

    .line 108
    .line 109
    invoke-direct {p0, p2, p1, p3}, LY8/j;-><init>(LX8/k;Lb9/a;Z)V

    .line 110
    .line 111
    .line 112
    return-object p0
.end method
