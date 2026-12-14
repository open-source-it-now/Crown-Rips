.class public final LS9/j$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/j;->b(LS9/b;Lkotlin/jvm/functions/Function2;)LS9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;

.field final synthetic b:LS9/c;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LS9/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/j$d;->a:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LS9/j$d;->b:LS9/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LS9/j$d$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LS9/j$d$a;

    .line 7
    .line 8
    iget v1, v0, LS9/j$d$a;->c:I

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
    iput v1, v0, LS9/j$d$a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS9/j$d$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LS9/j$d$a;-><init>(LS9/j$d;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LS9/j$d$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS9/j$d$a;->c:I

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
    iget-object p0, v0, LS9/j$d$a;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LS9/j$d;

    .line 44
    .line 45
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, LS9/j$d$a;->e:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object p0, v0, LS9/j$d$a;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, LS9/j$d;

    .line 62
    .line 63
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p2, p0, LS9/j$d;->a:Lkotlin/jvm/functions/Function2;

    .line 71
    .line 72
    iput-object p0, v0, LS9/j$d$a;->a:Ljava/lang/Object;

    .line 73
    .line 74
    iput-object p1, v0, LS9/j$d$a;->e:Ljava/lang/Object;

    .line 75
    .line 76
    iput v4, v0, LS9/j$d$a;->c:I

    .line 77
    .line 78
    const/4 v2, 0x6

    .line 79
    invoke-static {v2}, Lkotlin/jvm/internal/l;->c(I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    const/4 v2, 0x7

    .line 87
    invoke-static {v2}, Lkotlin/jvm/internal/l;->c(I)V

    .line 88
    .line 89
    .line 90
    if-ne p2, v1, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_5

    .line 100
    .line 101
    iget-object p2, p0, LS9/j$d;->b:LS9/c;

    .line 102
    .line 103
    iput-object p0, v0, LS9/j$d$a;->a:Ljava/lang/Object;

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    iput-object v2, v0, LS9/j$d$a;->e:Ljava/lang/Object;

    .line 107
    .line 108
    iput v3, v0, LS9/j$d$a;->c:I

    .line 109
    .line 110
    invoke-interface {p2, p1, v0}, LS9/c;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v1, :cond_6

    .line 115
    .line 116
    :goto_2
    return-object v1

    .line 117
    :cond_5
    const/4 v4, 0x0

    .line 118
    :cond_6
    :goto_3
    if-eqz v4, :cond_7

    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_7
    new-instance p1, LT9/a;

    .line 124
    .line 125
    invoke-direct {p1, p0}, LT9/a;-><init>(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    throw p1
.end method
