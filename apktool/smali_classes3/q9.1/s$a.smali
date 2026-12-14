.class public final Lq9/s$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq9/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq9/s$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LC9/S;)Lq9/g;
    .locals 4

    .line 1
    const-string p0, "argumentType"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LC9/W;->a(LC9/S;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    move v2, p0

    .line 16
    move-object v1, p1

    .line 17
    :goto_0
    invoke-static {v1}, LI8/i;->d0(LC9/S;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, LC9/S;->J0()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->F0(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, LC9/B0;

    .line 32
    .line 33
    invoke-interface {v1}, LC9/B0;->getType()LC9/S;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v3, "getType(...)"

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {v1}, LC9/S;->L0()LC9/v0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, LC9/v0;->q()LL8/h;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    instance-of v3, v1, LL8/e;

    .line 54
    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    invoke-static {v1}, Ls9/e;->n(LL8/h;)Lk9/b;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-nez p0, :cond_2

    .line 62
    .line 63
    new-instance p0, Lq9/s;

    .line 64
    .line 65
    new-instance v0, Lq9/s$b$a;

    .line 66
    .line 67
    invoke-direct {v0, p1}, Lq9/s$b$a;-><init>(LC9/S;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {p0, v0}, Lq9/s;-><init>(Lq9/s$b;)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_2
    new-instance p1, Lq9/s;

    .line 75
    .line 76
    invoke-direct {p1, p0, v2}, Lq9/s;-><init>(Lk9/b;I)V

    .line 77
    .line 78
    .line 79
    return-object p1

    .line 80
    :cond_3
    instance-of p1, v1, LL8/m0;

    .line 81
    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    new-instance p1, Lq9/s;

    .line 85
    .line 86
    sget-object v0, Lk9/b;->d:Lk9/b$a;

    .line 87
    .line 88
    sget-object v1, LI8/o$a;->b:Lk9/d;

    .line 89
    .line 90
    invoke-virtual {v1}, Lk9/d;->m()Lk9/c;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p1, v0, p0}, Lq9/s;-><init>(Lk9/b;I)V

    .line 99
    .line 100
    .line 101
    return-object p1

    .line 102
    :cond_4
    return-object v0
.end method
