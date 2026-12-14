.class final Lexpo/modules/fetch/NativeResponse$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/fetch/NativeResponse;->onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lokhttp3/Response;

.field final synthetic d:Lexpo/modules/fetch/NativeResponse;


# direct methods
.method constructor <init>(Lokhttp3/Response;Lexpo/modules/fetch/NativeResponse;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->c:Lokhttp3/Response;

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 1

    .line 1
    new-instance p1, Lexpo/modules/fetch/NativeResponse$b;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/fetch/NativeResponse$b;->c:Lokhttp3/Response;

    .line 4
    .line 5
    iget-object p0, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lexpo/modules/fetch/NativeResponse$b;-><init>(Lokhttp3/Response;Lexpo/modules/fetch/NativeResponse;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/fetch/NativeResponse$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lexpo/modules/fetch/NativeResponse$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/fetch/NativeResponse$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/fetch/NativeResponse$b;->b:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-eq v1, v3, :cond_0

    .line 18
    .line 19
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_0
    iget-object p0, p0, Lexpo/modules/fetch/NativeResponse$b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Ljava/lang/Throwable;

    .line 30
    .line 31
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->c:Lokhttp3/Response;

    .line 50
    .line 51
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_9

    .line 56
    .line 57
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->source()Lokio/j;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_4
    :try_start_1
    iget-object v1, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 65
    .line 66
    iput v5, p0, Lexpo/modules/fetch/NativeResponse$b;->b:I

    .line 67
    .line 68
    invoke-static {v1, p1, p0}, Lexpo/modules/fetch/NativeResponse;->q1(Lexpo/modules/fetch/NativeResponse;Lokio/j;Lo8/c;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    if-ne p1, v0, :cond_5

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    :goto_0
    sget-object p1, LP9/N0;->b:LP9/N0;

    .line 76
    .line 77
    invoke-static {}, LP9/f0;->b()LP9/K;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1, v1}, Lkotlin/coroutines/a;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v1, Lexpo/modules/fetch/NativeResponse$b$a;

    .line 86
    .line 87
    iget-object v3, p0, Lexpo/modules/fetch/NativeResponse$b;->c:Lokhttp3/Response;

    .line 88
    .line 89
    invoke-direct {v1, v3, v2}, Lexpo/modules/fetch/NativeResponse$b$a;-><init>(Lokhttp3/Response;Lo8/c;)V

    .line 90
    .line 91
    .line 92
    iput v4, p0, Lexpo/modules/fetch/NativeResponse$b;->b:I

    .line 93
    .line 94
    invoke-static {p1, v1, p0}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_6

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_6
    :goto_1
    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 102
    .line 103
    invoke-static {p1}, Lexpo/modules/fetch/NativeResponse;->k1(Lexpo/modules/fetch/NativeResponse;)LK6/q;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    sget-object v0, LK6/q;->f:LK6/q;

    .line 108
    .line 109
    if-ne p1, v0, :cond_7

    .line 110
    .line 111
    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 112
    .line 113
    const-string v0, "didComplete"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->g(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_7
    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 119
    .line 120
    sget-object v0, LK6/q;->e:LK6/q;

    .line 121
    .line 122
    invoke-static {p1, v0}, Lexpo/modules/fetch/NativeResponse;->v1(Lexpo/modules/fetch/NativeResponse;LK6/q;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, Lexpo/modules/fetch/NativeResponse$b;->d:Lexpo/modules/fetch/NativeResponse;

    .line 126
    .line 127
    const-string p1, "readyForJSFinalization"

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->g(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :goto_2
    sget-object v1, LP9/N0;->b:LP9/N0;

    .line 136
    .line 137
    invoke-static {}, LP9/f0;->b()LP9/K;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v1, v4}, Lkotlin/coroutines/a;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    new-instance v4, Lexpo/modules/fetch/NativeResponse$b$a;

    .line 146
    .line 147
    iget-object v5, p0, Lexpo/modules/fetch/NativeResponse$b;->c:Lokhttp3/Response;

    .line 148
    .line 149
    invoke-direct {v4, v5, v2}, Lexpo/modules/fetch/NativeResponse$b$a;-><init>(Lokhttp3/Response;Lo8/c;)V

    .line 150
    .line 151
    .line 152
    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse$b;->a:Ljava/lang/Object;

    .line 153
    .line 154
    iput v3, p0, Lexpo/modules/fetch/NativeResponse$b;->b:I

    .line 155
    .line 156
    invoke-static {v1, v4, p0}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    if-ne p0, v0, :cond_8

    .line 161
    .line 162
    :goto_3
    return-object v0

    .line 163
    :cond_8
    move-object p0, p1

    .line 164
    :goto_4
    throw p0

    .line 165
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0
.end method
