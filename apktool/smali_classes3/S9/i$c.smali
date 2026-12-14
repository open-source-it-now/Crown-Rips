.class public final LS9/i$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/i;->e(LS9/b;Lkotlin/jvm/functions/Function2;)LS9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;

.field final synthetic b:LS9/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LS9/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/i$c;->a:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LS9/i$c;->b:LS9/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LS9/i$c$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LS9/i$c$a;

    .line 7
    .line 8
    iget v1, v0, LS9/i$c$a;->b:I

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
    iput v1, v0, LS9/i$c$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS9/i$c$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LS9/i$c$a;-><init>(LS9/i$c;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LS9/i$c$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS9/i$c$a;->b:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, LS9/i$c$a;->f:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, LT9/o;

    .line 56
    .line 57
    iget-object p1, v0, LS9/i$c$a;->e:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, LS9/c;

    .line 60
    .line 61
    iget-object v2, v0, LS9/i$c$a;->d:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, LS9/i$c;

    .line 64
    .line 65
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto :goto_4

    .line 71
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    new-instance p2, LT9/o;

    .line 75
    .line 76
    invoke-interface {v0}, Lo8/c;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-direct {p2, p1, v2}, LT9/o;-><init>(LS9/c;Lkotlin/coroutines/CoroutineContext;)V

    .line 81
    .line 82
    .line 83
    :try_start_1
    iget-object v2, p0, LS9/i$c;->a:Lkotlin/jvm/functions/Function2;

    .line 84
    .line 85
    iput-object p0, v0, LS9/i$c$a;->d:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object p1, v0, LS9/i$c$a;->e:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object p2, v0, LS9/i$c$a;->f:Ljava/lang/Object;

    .line 90
    .line 91
    iput v4, v0, LS9/i$c$a;->b:I

    .line 92
    .line 93
    const/4 v4, 0x6

    .line 94
    invoke-static {v4}, Lkotlin/jvm/internal/l;->c(I)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const/4 v4, 0x7

    .line 102
    invoke-static {v4}, Lkotlin/jvm/internal/l;->c(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    .line 104
    .line 105
    if-ne v2, v1, :cond_4

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    move-object v2, p0

    .line 109
    move-object p0, p2

    .line 110
    :goto_1
    invoke-virtual {p0}, LT9/o;->releaseIntercepted()V

    .line 111
    .line 112
    .line 113
    iget-object p0, v2, LS9/i$c;->b:LS9/b;

    .line 114
    .line 115
    const/4 p2, 0x0

    .line 116
    iput-object p2, v0, LS9/i$c$a;->d:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object p2, v0, LS9/i$c$a;->e:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object p2, v0, LS9/i$c$a;->f:Ljava/lang/Object;

    .line 121
    .line 122
    iput v3, v0, LS9/i$c$a;->b:I

    .line 123
    .line 124
    invoke-interface {p0, p1, v0}, LS9/b;->a(LS9/c;Lo8/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v1, :cond_5

    .line 129
    .line 130
    :goto_2
    return-object v1

    .line 131
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    :catchall_1
    move-exception p1

    .line 135
    move-object p0, p2

    .line 136
    :goto_4
    invoke-virtual {p0}, LT9/o;->releaseIntercepted()V

    .line 137
    .line 138
    .line 139
    throw p1
.end method
