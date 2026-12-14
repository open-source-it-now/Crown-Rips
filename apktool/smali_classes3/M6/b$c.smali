.class public final LM6/b$c;
.super LM6/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final b:LO6/d;


# direct methods
.method public constructor <init>(LM6/d;LO6/d;)V
    .locals 1

    .line 1
    const-string v0, "spec"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "target"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, p1, v0}, LM6/b;-><init>(LM6/d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, LM6/b$c;->b:LO6/d;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic b(LO6/g;LO6/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM6/b$c;->d(LO6/g;LO6/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(LO6/g;LO6/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dst"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p0, LO6/d;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "toPath(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, LO6/d;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, LM6/e;->a(Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method


# virtual methods
.method public a(LO6/g;Lo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LM6/b$c$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LM6/b$c$a;

    .line 7
    .line 8
    iget v1, v0, LM6/b$c$a;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LM6/b$c$a;->c:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LM6/b$c$a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, LM6/b$c$a;-><init>(LM6/b$c;Lo8/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v5, LM6/b$c$a;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v5, LM6/b$c$a;->c:I

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eq v1, v2, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x2

    .line 41
    if-ne v1, p1, :cond_2

    .line 42
    .line 43
    :cond_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    instance-of p2, p1, LO6/d;

    .line 59
    .line 60
    if-eqz p2, :cond_5

    .line 61
    .line 62
    move-object p2, p1

    .line 63
    check-cast p2, LO6/d;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/io/File;->isDirectory()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    iget-object p2, p0, LM6/b$c;->b:LO6/d;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/io/File;->mkdir()Z

    .line 74
    .line 75
    .line 76
    move p2, v2

    .line 77
    iget-object v2, p0, LM6/b$c;->b:LO6/d;

    .line 78
    .line 79
    new-instance v3, LM6/c;

    .line 80
    .line 81
    invoke-direct {v3}, LM6/c;-><init>()V

    .line 82
    .line 83
    .line 84
    iput p2, v5, LM6/b$c$a;->c:I

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    const/16 v6, 0x8

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    move-object v1, p1

    .line 91
    invoke-static/range {v1 .. v7}, LM6/f;->b(LO6/g;LO6/g;Lkotlin/jvm/functions/Function2;ILo8/c;ILjava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-ne p1, v0, :cond_7

    .line 96
    .line 97
    return-object v0

    .line 98
    :cond_4
    invoke-virtual {p2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string p2, "toPath(...)"

    .line 103
    .line 104
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, LM6/b$c;->b:LO6/d;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1, v0}, LM6/e;->a(Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    move-object v1, p1

    .line 121
    invoke-interface {v1}, LO6/g;->isDirectory()Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-eqz p1, :cond_6

    .line 126
    .line 127
    iget-object p1, p0, LM6/b$c;->b:LO6/d;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/io/File;->mkdir()Z

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, LM6/b$c;->b:LO6/d;

    .line 133
    .line 134
    invoke-static {v1, p1}, LM6/f;->c(LO6/g;LO6/g;)V

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_6
    iget-object p1, p0, LM6/b$c;->b:LO6/d;

    .line 139
    .line 140
    invoke-static {v1, p1}, LM6/f;->f(LO6/g;LO6/g;)V

    .line 141
    .line 142
    .line 143
    :cond_7
    :goto_2
    iget-object p0, p0, LM6/b$c;->b:LO6/d;

    .line 144
    .line 145
    invoke-virtual {p0}, LO6/d;->P()Landroid/net/Uri;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0
.end method

.method public final c()LO6/d;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/b$c;->b:LO6/d;

    .line 2
    .line 3
    return-object p0
.end method
