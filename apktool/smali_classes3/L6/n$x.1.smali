.class public final LL6/n$x;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lx8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/n;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(Lo8/c;Lkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    iput-object p2, p0, LL6/n$x;->c:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LP9/O;[Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, LL6/n$x;

    .line 2
    .line 3
    iget-object p0, p0, LL6/n$x;->c:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    invoke-direct {p1, p3, p0}, LL6/n$x;-><init>(Lo8/c;Lkotlin/jvm/internal/E;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, LL6/n$x;->b:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LL6/n$x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LL6/n$x;->a:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LL6/n$x;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lexpo/modules/filesystem/PickFileOptions;

    .line 16
    .line 17
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LL6/n$x;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, [Ljava/lang/Object;

    .line 35
    .line 36
    aget-object p1, p1, v2

    .line 37
    .line 38
    check-cast p1, Lexpo/modules/filesystem/PickFileOptions;

    .line 39
    .line 40
    iget-object v1, p0, LL6/n$x;->c:Lkotlin/jvm/internal/E;

    .line 41
    .line 42
    iget-object v1, v1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    const-string v1, "filePickerLauncher"

    .line 48
    .line 49
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    move-object v1, v4

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    check-cast v1, LX6/f;

    .line 55
    .line 56
    :goto_0
    new-instance v5, LL6/g;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lexpo/modules/filesystem/PickFileOptions;->getInitialUri()Landroid/net/Uri;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    :cond_3
    if-eqz p1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1}, Lexpo/modules/filesystem/PickFileOptions;->getMimeTypes()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-nez v6, :cond_5

    .line 71
    .line 72
    :cond_4
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    :cond_5
    if-eqz p1, :cond_6

    .line 77
    .line 78
    invoke-virtual {p1}, Lexpo/modules/filesystem/PickFileOptions;->getMultipleFiles()Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    if-eqz v7, :cond_6

    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    goto :goto_1

    .line 89
    :cond_6
    move v7, v2

    .line 90
    :goto_1
    sget-object v8, LL6/A;->a:LL6/A;

    .line 91
    .line 92
    invoke-direct {v5, v4, v6, v7, v8}, LL6/g;-><init>(Landroid/net/Uri;Ljava/util/List;ZLL6/A;)V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, LL6/n$x;->b:Ljava/lang/Object;

    .line 96
    .line 97
    iput v3, p0, LL6/n$x;->a:I

    .line 98
    .line 99
    invoke-virtual {v1, v5, p0}, LX6/f;->a(Ljava/io/Serializable;Lo8/c;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-ne p0, v0, :cond_7

    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_7
    move-object v9, p1

    .line 107
    move-object p1, p0

    .line 108
    move-object p0, v9

    .line 109
    :goto_2
    check-cast p1, LL6/h;

    .line 110
    .line 111
    instance-of v0, p1, LL6/h$b;

    .line 112
    .line 113
    if-eqz v0, :cond_a

    .line 114
    .line 115
    if-eqz p0, :cond_8

    .line 116
    .line 117
    invoke-virtual {p0}, Lexpo/modules/filesystem/PickFileOptions;->getMultipleFiles()Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    :cond_8
    if-eqz v2, :cond_9

    .line 130
    .line 131
    check-cast p1, LL6/h$b;

    .line 132
    .line 133
    invoke-virtual {p1}, LL6/h$b;->a()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :cond_9
    check-cast p1, LL6/h$b;

    .line 139
    .line 140
    invoke-virtual {p1}, LL6/h$b;->a()Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :cond_a
    instance-of p0, p1, LL6/h$a;

    .line 150
    .line 151
    if-eqz p0, :cond_b

    .line 152
    .line 153
    new-instance p0, LL6/z;

    .line 154
    .line 155
    invoke-direct {p0}, LL6/z;-><init>()V

    .line 156
    .line 157
    .line 158
    throw p0

    .line 159
    :cond_b
    new-instance p0, Ll8/k;

    .line 160
    .line 161
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 162
    .line 163
    .line 164
    throw p0
.end method

.method public bridge synthetic k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/O;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Lo8/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LL6/n$x;->a(LP9/O;[Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
