.class public final LF8/v0;
.super LF8/d0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF8/v0$a;
    }
.end annotation


# instance fields
.field private final d:Ljava/lang/Class;

.field private final e:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LF8/d0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF8/v0;->d:Ljava/lang/Class;

    .line 10
    .line 11
    sget-object p1, Ll8/j;->b:Ll8/j;

    .line 12
    .line 13
    new-instance v0, LF8/p0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LF8/p0;-><init>(LF8/v0;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LF8/v0;->e:Lkotlin/Lazy;

    .line 23
    .line 24
    return-void
.end method

.method static synthetic S(LF8/v0;)LF8/v0$a;
    .locals 0

    .line 1
    invoke-static {p0}, LF8/v0;->T(LF8/v0;)LF8/v0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final T(LF8/v0;)LF8/v0$a;
    .locals 1

    .line 1
    new-instance v0, LF8/v0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LF8/v0$a;-><init>(LF8/v0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final U()Lv9/k;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/v0;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF8/v0$a;

    .line 8
    .line 9
    invoke-virtual {p0}, LF8/v0$a;->l()Lv9/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public H()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public I(Lk9/f;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LF8/v0;->U()Lv9/k;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, LT8/d;->n:LT8/d;

    .line 11
    .line 12
    invoke-interface {p0, p1, v0}, Lv9/k;->c(Lk9/f;LT8/b;)Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public J(I)LL8/Z;
    .locals 9

    .line 1
    iget-object v0, p0, LF8/v0;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF8/v0$a;

    .line 8
    .line 9
    invoke-virtual {v0}, LF8/v0$a;->j()Ll8/q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ll8/q;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    move-object v5, v2

    .line 21
    check-cast v5, Lj9/e;

    .line 22
    .line 23
    invoke-virtual {v0}, Ll8/q;->b()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lf9/m;

    .line 28
    .line 29
    invoke-virtual {v0}, Ll8/q;->c()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v7, v0

    .line 34
    check-cast v7, Lh9/c;

    .line 35
    .line 36
    sget-object v0, Li9/a;->n:Lm9/i$f;

    .line 37
    .line 38
    const-string v3, "packageLocalVariable"

    .line 39
    .line 40
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v0, p1}, Lh9/f;->b(Lm9/i$d;Lm9/i$f;I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    move-object v4, p1

    .line 48
    check-cast v4, Lf9/o;

    .line 49
    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, LF8/v0;->b()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    new-instance v6, Lh9/h;

    .line 57
    .line 58
    invoke-virtual {v2}, Lf9/m;->W()Lf9/u;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string p1, "getTypeTable(...)"

    .line 63
    .line 64
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v6, p0}, Lh9/h;-><init>(Lf9/u;)V

    .line 68
    .line 69
    .line 70
    sget-object v8, LF8/v0$b;->a:LF8/v0$b;

    .line 71
    .line 72
    invoke-static/range {v3 .. v8}, LF8/j1;->h(Ljava/lang/Class;Lm9/p;Lh9/d;Lh9/h;Lh9/a;Lkotlin/jvm/functions/Function2;)LL8/a;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, LL8/Z;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_0
    return-object v1
.end method

.method protected L()Ljava/lang/Class;
    .locals 1

    .line 1
    iget-object v0, p0, LF8/v0;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF8/v0$a;

    .line 8
    .line 9
    invoke-virtual {v0}, LF8/v0$a;->k()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LF8/v0;->b()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    return-object v0
.end method

.method public M(Lk9/f;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LF8/v0;->U()Lv9/k;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, LT8/d;->n:LT8/d;

    .line 11
    .line 12
    invoke-interface {p0, p1, v0}, Lv9/k;->a(Lk9/f;LT8/b;)Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public b()Ljava/lang/Class;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/v0;->d:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LF8/v0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LF8/v0;->b()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p1, LF8/v0;

    .line 10
    .line 11
    invoke-virtual {p1}, LF8/v0;->b()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/v0;->b()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "file class "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LF8/v0;->b()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, LR8/f;->e(Ljava/lang/Class;)Lk9/b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lk9/b;->a()Lk9/c;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
