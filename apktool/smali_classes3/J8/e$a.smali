.class public final LJ8/e$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ8/e;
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
    invoke-direct {p0}, LJ8/e$a;-><init>()V

    return-void
.end method

.method private final b(LJ8/e;ILL8/m0;)LL8/t0;
    .locals 12

    .line 1
    invoke-interface {p3}, LL8/J;->getName()Lk9/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lk9/f;->b()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "asString(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "T"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const-string p0, "instance"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v0, "E"

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-string p0, "receiver"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string v0, "toLowerCase(...)"

    .line 43
    .line 44
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    new-instance v0, LO8/V;

    .line 48
    .line 49
    sget-object v1, LM8/h;->g:LM8/h$a;

    .line 50
    .line 51
    invoke-virtual {v1}, LM8/h$a;->b()LM8/h;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {p0}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const-string p0, "identifier(...)"

    .line 60
    .line 61
    invoke-static {v5, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p3}, LL8/h;->s()LC9/d0;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string p0, "getDefaultType(...)"

    .line 69
    .line 70
    invoke-static {v6, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object v11, LL8/h0;->a:LL8/h0;

    .line 74
    .line 75
    const-string p0, "NO_SOURCE"

    .line 76
    .line 77
    invoke-static {v11, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v8, 0x0

    .line 83
    const/4 v9, 0x0

    .line 84
    const/4 v10, 0x0

    .line 85
    move-object v1, p1

    .line 86
    move v3, p2

    .line 87
    invoke-direct/range {v0 .. v11}, LO8/V;-><init>(LL8/a;LL8/t0;ILM8/h;Lk9/f;LC9/S;ZZZLC9/S;LL8/h0;)V

    .line 88
    .line 89
    .line 90
    return-object v0
.end method


# virtual methods
.method public final a(LJ8/b;Z)LJ8/e;
    .locals 9

    .line 1
    const-string p0, "functionClass"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LJ8/b;->u()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, LJ8/e;

    .line 11
    .line 12
    sget-object v3, LL8/b$a;->a:LL8/b$a;

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v1, p1

    .line 17
    move v4, p2

    .line 18
    invoke-direct/range {v0 .. v5}, LJ8/e;-><init>(LL8/m;LJ8/e;LL8/b$a;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, LO8/a;->H0()LL8/c0;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    new-instance p1, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v5, v1

    .line 53
    check-cast v5, LL8/m0;

    .line 54
    .line 55
    invoke-interface {v5}, LL8/m0;->n()LC9/N0;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    sget-object v6, LC9/N0;->f:LC9/N0;

    .line 60
    .line 61
    if-ne v5, v6, :cond_0

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->b1(Ljava/lang/Iterable;)Ljava/lang/Iterable;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance v5, Ljava/util/ArrayList;

    .line 72
    .line 73
    const/16 p2, 0xa

    .line 74
    .line 75
    invoke-static {p1, p2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-direct {v5, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_1

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Lkotlin/collections/IndexedValue;

    .line 97
    .line 98
    sget-object v1, LJ8/e;->K:LJ8/e$a;

    .line 99
    .line 100
    invoke-virtual {p2}, Lkotlin/collections/IndexedValue;->c()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {p2}, Lkotlin/collections/IndexedValue;->d()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, LL8/m0;

    .line 109
    .line 110
    invoke-direct {v1, v0, v6, p2}, LJ8/e$a;->b(LJ8/e;ILL8/m0;)LL8/t0;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-interface {v5, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u0(Ljava/util/List;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    check-cast p0, LL8/m0;

    .line 123
    .line 124
    invoke-interface {p0}, LL8/h;->s()LC9/d0;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    sget-object v7, LL8/E;->e:LL8/E;

    .line 129
    .line 130
    sget-object v8, LL8/t;->e:LL8/u;

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    invoke-virtual/range {v0 .. v8}, LO8/O;->l1(LL8/c0;LL8/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LC9/S;LL8/E;LL8/u;)LO8/O;

    .line 134
    .line 135
    .line 136
    const/4 p0, 0x1

    .line 137
    invoke-virtual {v0, p0}, LO8/s;->X0(Z)V

    .line 138
    .line 139
    .line 140
    return-object v0
.end method
