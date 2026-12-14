.class public final Lt9/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LX8/j;

.field private final b:LV8/j;


# direct methods
.method public constructor <init>(LX8/j;LV8/j;)V
    .locals 1

    .line 1
    const-string v0, "packageFragmentProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "javaResolverCache"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lt9/c;->a:LX8/j;

    .line 15
    .line 16
    iput-object p2, p0, Lt9/c;->b:LV8/j;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()LX8/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lt9/c;->a:LX8/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Lb9/g;)LL8/e;
    .locals 3

    .line 1
    const-string v0, "javaClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lb9/g;->d()Lk9/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p1}, Lb9/g;->I()Lb9/D;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lb9/D;->a:Lb9/D;

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lt9/c;->b:LV8/j;

    .line 21
    .line 22
    invoke-interface {p0, v0}, LV8/j;->d(Lk9/c;)LL8/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-interface {p1}, Lb9/g;->l()Lb9/g;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v1, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lt9/c;->b(Lb9/g;)LL8/e;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-interface {p0}, LL8/e;->w0()Lv9/k;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object p0, v2

    .line 46
    :goto_0
    if-eqz p0, :cond_2

    .line 47
    .line 48
    invoke-interface {p1}, Lb9/t;->getName()Lk9/f;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget-object v0, LT8/d;->y:LT8/d;

    .line 53
    .line 54
    invoke-interface {p0, p1, v0}, Lv9/n;->e(Lk9/f;LT8/b;)LL8/h;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-object p0, v2

    .line 60
    :goto_1
    instance-of p1, p0, LL8/e;

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    check-cast p0, LL8/e;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_3
    return-object v2

    .line 68
    :cond_4
    if-nez v0, :cond_5

    .line 69
    .line 70
    return-object v2

    .line 71
    :cond_5
    iget-object p0, p0, Lt9/c;->a:LX8/j;

    .line 72
    .line 73
    invoke-virtual {v0}, Lk9/c;->d()Lk9/c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0, v0}, LX8/j;->b(Lk9/c;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, LY8/D;

    .line 86
    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    invoke-virtual {p0, p1}, LY8/D;->L0(Lb9/g;)LL8/e;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_6
    return-object v2
.end method
