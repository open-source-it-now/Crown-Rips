.class public final LU/k$b$b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU/k$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LY9/a;

.field final synthetic b:Lkotlin/jvm/internal/B;

.field final synthetic c:Lkotlin/jvm/internal/E;

.field final synthetic d:LU/k;


# direct methods
.method constructor <init>(LY9/a;Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/E;LU/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU/k$b$b$a;->a:LY9/a;

    .line 2
    .line 3
    iput-object p2, p0, LU/k$b$b$a;->b:Lkotlin/jvm/internal/B;

    .line 4
    .line 5
    iput-object p3, p0, LU/k$b$b$a;->c:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iput-object p4, p0, LU/k$b$b$a;->d:LU/k;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LU/k$b$b$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/k$b$b$a$a;

    .line 7
    .line 8
    iget v1, v0, LU/k$b$b$a$a;->n:I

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
    iput v1, v0, LU/k$b$b$a$a;->n:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$b$b$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/k$b$b$a$a;-><init>(LU/k$b$b$a;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/k$b$b$a$a;->f:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$b$b$a$a;->n:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 46
    .line 47
    iget-object p1, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lkotlin/jvm/internal/E;

    .line 50
    .line 51
    iget-object v0, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, LY9/a;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p0, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, LU/k;

    .line 74
    .line 75
    iget-object p1, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lkotlin/jvm/internal/E;

    .line 78
    .line 79
    iget-object v2, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, LY9/a;

    .line 82
    .line 83
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :catchall_1
    move-exception p0

    .line 88
    move-object v0, v2

    .line 89
    goto/16 :goto_6

    .line 90
    .line 91
    :cond_3
    iget-object p0, v0, LU/k$b$b$a$a;->e:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, LU/k;

    .line 94
    .line 95
    iget-object p1, v0, LU/k$b$b$a$a;->d:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p1, Lkotlin/jvm/internal/E;

    .line 98
    .line 99
    iget-object v2, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Lkotlin/jvm/internal/B;

    .line 102
    .line 103
    iget-object v5, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v5, LY9/a;

    .line 106
    .line 107
    iget-object v7, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 110
    .line 111
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object p2, v7

    .line 115
    move-object v7, p1

    .line 116
    move-object p1, p2

    .line 117
    move-object p2, v5

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object p2, p0, LU/k$b$b$a;->a:LY9/a;

    .line 123
    .line 124
    iget-object v2, p0, LU/k$b$b$a;->b:Lkotlin/jvm/internal/B;

    .line 125
    .line 126
    iget-object v7, p0, LU/k$b$b$a;->c:Lkotlin/jvm/internal/E;

    .line 127
    .line 128
    iget-object p0, p0, LU/k$b$b$a;->d:LU/k;

    .line 129
    .line 130
    iput-object p1, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object p2, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 133
    .line 134
    iput-object v2, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 135
    .line 136
    iput-object v7, v0, LU/k$b$b$a$a;->d:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object p0, v0, LU/k$b$b$a$a;->e:Ljava/lang/Object;

    .line 139
    .line 140
    iput v5, v0, LU/k$b$b$a$a;->n:I

    .line 141
    .line 142
    invoke-interface {p2, v6, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    if-ne v5, v1, :cond_5

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    :goto_1
    :try_start_2
    iget-boolean v2, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 150
    .line 151
    if-nez v2, :cond_9

    .line 152
    .line 153
    iget-object v2, v7, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 154
    .line 155
    iput-object p2, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v7, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object p0, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v6, v0, LU/k$b$b$a$a;->d:Ljava/lang/Object;

    .line 162
    .line 163
    iput-object v6, v0, LU/k$b$b$a$a;->e:Ljava/lang/Object;

    .line 164
    .line 165
    iput v4, v0, LU/k$b$b$a$a;->n:I

    .line 166
    .line 167
    invoke-interface {p1, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 171
    if-ne p1, v1, :cond_6

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_6
    move-object v2, p2

    .line 175
    move-object p2, p1

    .line 176
    move-object p1, v7

    .line 177
    :goto_2
    :try_start_3
    iget-object v4, p1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 178
    .line 179
    invoke-static {p2, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    if-nez v4, :cond_8

    .line 184
    .line 185
    iput-object v2, v0, LU/k$b$b$a$a;->a:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object p1, v0, LU/k$b$b$a$a;->b:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object p2, v0, LU/k$b$b$a$a;->c:Ljava/lang/Object;

    .line 190
    .line 191
    iput v3, v0, LU/k$b$b$a$a;->n:I

    .line 192
    .line 193
    const/4 v3, 0x0

    .line 194
    invoke-virtual {p0, p2, v3, v0}, LU/k;->B(Ljava/lang/Object;ZLo8/c;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 198
    if-ne p0, v1, :cond_7

    .line 199
    .line 200
    :goto_3
    return-object v1

    .line 201
    :cond_7
    move-object p0, p2

    .line 202
    move-object v0, v2

    .line 203
    :goto_4
    :try_start_4
    iput-object p0, p1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_8
    move-object v0, v2

    .line 207
    :goto_5
    iget-object p0, p1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 208
    .line 209
    invoke-interface {v0, v6}, LY9/a;->c(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    return-object p0

    .line 213
    :catchall_2
    move-exception p0

    .line 214
    move-object v0, p2

    .line 215
    goto :goto_6

    .line 216
    :cond_9
    :try_start_5
    const-string p0, "InitializerApi.updateData should not be called after initialization is complete."

    .line 217
    .line 218
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 224
    :goto_6
    invoke-interface {v0, v6}, LY9/a;->c(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    throw p0
.end method
