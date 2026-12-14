.class final LS9/j$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/j;->a(LS9/b;Lkotlin/jvm/functions/Function2;)LS9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/internal/B;

.field final synthetic b:LS9/c;

.field final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/B;LS9/c;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/j$b;->a:Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    iput-object p2, p0, LS9/j$b;->b:LS9/c;

    .line 4
    .line 5
    iput-object p3, p0, LS9/j$b;->c:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LS9/j$b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LS9/j$b$a;

    .line 7
    .line 8
    iget v1, v0, LS9/j$b$a;->e:I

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
    iput v1, v0, LS9/j$b$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS9/j$b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LS9/j$b$a;-><init>(LS9/j$b;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LS9/j$b$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS9/j$b$a;->e:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v5, :cond_3

    .line 39
    .line 40
    if-eq v2, v4, :cond_2

    .line 41
    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LS9/j$b$a;->b:Ljava/lang/Object;

    .line 57
    .line 58
    iget-object p0, v0, LS9/j$b$a;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LS9/j$b;

    .line 61
    .line 62
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, LS9/j$b;->a:Lkotlin/jvm/internal/B;

    .line 74
    .line 75
    iget-boolean p2, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 76
    .line 77
    if-eqz p2, :cond_6

    .line 78
    .line 79
    iget-object p0, p0, LS9/j$b;->b:LS9/c;

    .line 80
    .line 81
    iput v5, v0, LS9/j$b$a;->e:I

    .line 82
    .line 83
    invoke-interface {p0, p1, v0}, LS9/c;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-ne p0, v1, :cond_5

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_6
    iget-object p2, p0, LS9/j$b;->c:Lkotlin/jvm/functions/Function2;

    .line 94
    .line 95
    iput-object p0, v0, LS9/j$b$a;->a:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object p1, v0, LS9/j$b$a;->b:Ljava/lang/Object;

    .line 98
    .line 99
    iput v4, v0, LS9/j$b$a;->e:I

    .line 100
    .line 101
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-ne p2, v1, :cond_7

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_7
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-nez p2, :cond_9

    .line 115
    .line 116
    iget-object p2, p0, LS9/j$b;->a:Lkotlin/jvm/internal/B;

    .line 117
    .line 118
    iput-boolean v5, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 119
    .line 120
    iget-object p0, p0, LS9/j$b;->b:LS9/c;

    .line 121
    .line 122
    const/4 p2, 0x0

    .line 123
    iput-object p2, v0, LS9/j$b$a;->a:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object p2, v0, LS9/j$b$a;->b:Ljava/lang/Object;

    .line 126
    .line 127
    iput v3, v0, LS9/j$b$a;->e:I

    .line 128
    .line 129
    invoke-interface {p0, p1, v0}, LS9/c;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-ne p0, v1, :cond_8

    .line 134
    .line 135
    :goto_3
    return-object v1

    .line 136
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0

    .line 139
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method
