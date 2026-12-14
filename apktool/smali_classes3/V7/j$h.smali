.class final LV7/j$h;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/j;->j(LX7/q;ZLo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Z

.field final synthetic c:LV7/j;


# direct methods
.method constructor <init>(ZLV7/j;Lo8/c;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LV7/j$h;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, LV7/j$h;->c:LV7/j;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV7/j$h;->create(Lo8/c;)Lo8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV7/j$h;

    .line 6
    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LV7/j$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final create(Lo8/c;)Lo8/c;
    .locals 2

    .line 1
    new-instance v0, LV7/j$h;

    .line 2
    .line 3
    iget-boolean v1, p0, LV7/j$h;->b:Z

    .line 4
    .line 5
    iget-object p0, p0, LV7/j$h;->c:LV7/j;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, LV7/j$h;-><init>(ZLV7/j;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV7/j$h;->a(Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LV7/j$h;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-boolean p1, p0, LV7/j$h;->b:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LV7/j$h;->c:LV7/j;

    .line 16
    .line 17
    invoke-static {p1}, LV7/j;->c(LV7/j;)Lexpo/modules/updates/db/UpdatesDatabase;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, LV7/j$h;->c:LV7/j;

    .line 26
    .line 27
    invoke-static {v0}, LV7/j;->f(LV7/j;)LQ7/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, LP7/e;->g(LQ7/d;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, LV7/j$h;->c:LV7/j;

    .line 38
    .line 39
    invoke-static {p1}, LV7/j;->d(LV7/j;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, LQ7/a;

    .line 58
    .line 59
    iget-object v1, p0, LV7/j$h;->c:LV7/j;

    .line 60
    .line 61
    invoke-static {v1}, LV7/j;->c(LV7/j;)Lexpo/modules/updates/db/UpdatesDatabase;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v2, p0, LV7/j$h;->c:LV7/j;

    .line 70
    .line 71
    invoke-static {v2}, LV7/j;->f(LV7/j;)LQ7/d;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, LQ7/a;->t()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    invoke-virtual {v1, v2, v0, v3}, LP7/a;->a(LQ7/d;LQ7/a;Z)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_1

    .line 87
    .line 88
    :try_start_0
    sget-object v1, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 89
    .line 90
    new-instance v2, Ljava/io/File;

    .line 91
    .line 92
    iget-object v3, p0, LV7/j$h;->c:LV7/j;

    .line 93
    .line 94
    invoke-static {v3}, LV7/j;->g(LV7/j;)Ljava/io/File;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v0}, LQ7/a;->m()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Lexpo/modules/updates/g;->k(Ljava/io/File;)[B

    .line 106
    .line 107
    .line 108
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    goto :goto_1

    .line 110
    :catch_0
    const/4 v1, 0x0

    .line 111
    :goto_1
    new-instance v2, Ljava/util/Date;

    .line 112
    .line 113
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v2}, LQ7/a;->u(Ljava/util/Date;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, LQ7/a;->y([B)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, LV7/j$h;->c:LV7/j;

    .line 123
    .line 124
    invoke-static {v1}, LV7/j;->e(LV7/j;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_2
    iget-object p1, p0, LV7/j$h;->c:LV7/j;

    .line 133
    .line 134
    invoke-static {p1}, LV7/j;->c(LV7/j;)Lexpo/modules/updates/db/UpdatesDatabase;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    iget-object v0, p0, LV7/j$h;->c:LV7/j;

    .line 143
    .line 144
    invoke-static {v0}, LV7/j;->e(LV7/j;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iget-object v1, p0, LV7/j$h;->c:LV7/j;

    .line 149
    .line 150
    invoke-static {v1}, LV7/j;->f(LV7/j;)LQ7/d;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v0, v1}, LP7/a;->e(Ljava/util/List;LQ7/d;)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, LV7/j$h;->c:LV7/j;

    .line 161
    .line 162
    invoke-static {p1}, LV7/j;->c(LV7/j;)Lexpo/modules/updates/db/UpdatesDatabase;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    iget-object p0, p0, LV7/j$h;->c:LV7/j;

    .line 171
    .line 172
    invoke-static {p0}, LV7/j;->f(LV7/j;)LQ7/d;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, p0}, LP7/e;->s(LQ7/d;)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 186
    .line 187
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 188
    .line 189
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0
.end method
