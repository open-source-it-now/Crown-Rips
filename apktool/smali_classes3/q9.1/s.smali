.class public final Lq9/s;
.super Lq9/g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq9/s$a;,
        Lq9/s$b;
    }
.end annotation


# static fields
.field public static final b:Lq9/s$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq9/s$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq9/s$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq9/s;->b:Lq9/s$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lk9/b;I)V
    .locals 1

    const-string v0, "classId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lq9/f;

    invoke-direct {v0, p1, p2}, Lq9/f;-><init>(Lk9/b;I)V

    invoke-direct {p0, v0}, Lq9/s;-><init>(Lq9/f;)V

    return-void
.end method

.method public constructor <init>(Lq9/f;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lq9/s$b$b;

    invoke-direct {v0, p1}, Lq9/s$b$b;-><init>(Lq9/f;)V

    invoke-direct {p0, v0}, Lq9/s;-><init>(Lq9/s$b;)V

    return-void
.end method

.method public constructor <init>(Lq9/s$b;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lq9/g;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public a(LL8/H;)LC9/S;
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC9/r0;->b:LC9/r0$a;

    .line 7
    .line 8
    invoke-virtual {v0}, LC9/r0$a;->k()LC9/r0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1}, LL8/H;->o()LI8/i;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, LI8/i;->F()LL8/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "getKClass(...)"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, LC9/D0;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lq9/s;->c(LL8/H;)LC9/S;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {v2, p0}, LC9/D0;-><init>(LC9/S;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {v0, v1, p0}, LC9/V;->h(LC9/r0;LL8/e;Ljava/util/List;)LC9/d0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final c(LL8/H;)LC9/S;
    .locals 4

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lq9/g;->b()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lq9/s$b;

    .line 11
    .line 12
    instance-of v1, v0, Lq9/s$b$a;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lq9/g;->b()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lq9/s$b$a;

    .line 21
    .line 22
    invoke-virtual {p0}, Lq9/s$b$a;->a()LC9/S;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    instance-of v0, v0, Lq9/s$b$b;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Lq9/g;->b()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Lq9/s$b$b;

    .line 36
    .line 37
    invoke-virtual {p0}, Lq9/s$b$b;->c()Lq9/f;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lq9/f;->a()Lk9/b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0}, Lq9/f;->b()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-static {p1, v0}, LL8/y;->b(LL8/H;Lk9/b;)LL8/e;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    sget-object p1, LE9/k;->n:LE9/k;

    .line 56
    .line 57
    invoke-virtual {v0}, Lk9/b;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    filled-new-array {v0, p0}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p1, p0}, LE9/l;->d(LE9/k;[Ljava/lang/String;)LE9/i;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_1
    invoke-interface {v1}, LL8/e;->s()LC9/d0;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const-string v1, "getDefaultType(...)"

    .line 79
    .line 80
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v0}, LH9/d;->D(LC9/S;)LC9/S;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/4 v1, 0x0

    .line 88
    :goto_0
    if-ge v1, p0, :cond_2

    .line 89
    .line 90
    invoke-interface {p1}, LL8/H;->o()LI8/i;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    sget-object v3, LC9/N0;->e:LC9/N0;

    .line 95
    .line 96
    invoke-virtual {v2, v3, v0}, LI8/i;->m(LC9/N0;LC9/S;)LC9/d0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v2, "getArrayType(...)"

    .line 101
    .line 102
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    return-object v0

    .line 109
    :cond_3
    new-instance p0, Ll8/k;

    .line 110
    .line 111
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 112
    .line 113
    .line 114
    throw p0
.end method
