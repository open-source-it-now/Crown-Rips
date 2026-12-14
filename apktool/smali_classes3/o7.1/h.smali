.class public final Lo7/h;
.super Lexpo/modules/kotlin/types/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lr7/d;

.field private final b:Lo7/f;


# direct methods
.method public constructor <init>(Lr7/d;)V
    .locals 1

    .line 1
    const-string v0, "typeDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lexpo/modules/kotlin/types/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lo7/h;->a:Lr7/d;

    .line 10
    .line 11
    new-instance v0, Lo7/f;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lo7/f;-><init>(Lr7/d;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lo7/h;->b:Lo7/f;

    .line 17
    .line 18
    return-void
.end method

.method private final e(Lexpo/modules/kotlin/sharedobjects/SharedRef;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lo7/h;->a:Lr7/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/d;->c()Lr7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lr7/a;->b()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    iget-object p0, p0, Lo7/h;->a:Lr7/d;

    .line 20
    .line 21
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    instance-of v1, v0, Lr7/a$b;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    instance-of v1, v0, Lr7/a$a;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lr7/a$a;

    .line 43
    .line 44
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    const/16 v2, 0xa

    .line 51
    .line 52
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/4 v2, 0x0

    .line 64
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_2

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    add-int/lit8 v4, v2, 0x1

    .line 75
    .line 76
    if-gez v2, :cond_1

    .line 77
    .line 78
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 79
    .line 80
    .line 81
    :cond_1
    check-cast v3, Lr7/a;

    .line 82
    .line 83
    new-instance v5, Lr7/d;

    .line 84
    .line 85
    new-instance v6, Lr7/c;

    .line 86
    .line 87
    invoke-direct {v6, p0, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 88
    .line 89
    .line 90
    invoke-direct {v5, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move v2, v4

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    move-object p0, v1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    sget-object p0, Lr7/a$c;->a:Lr7/a$c;

    .line 101
    .line 102
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :goto_1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Lr7/d;

    .line 117
    .line 118
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    sget-object v1, Lr7/a$c;->a:Lr7/a$c;

    .line 123
    .line 124
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    const/4 p0, 0x1

    .line 131
    return p0

    .line 132
    :cond_4
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-interface {p0}, Lr7/a;->b()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p1}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->g1()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    return p0

    .line 153
    :cond_5
    new-instance p0, Ll8/k;

    .line 154
    .line 155
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 156
    .line 157
    .line 158
    throw p0

    .line 159
    :cond_6
    iget-object p0, p0, Lo7/h;->a:Lr7/d;

    .line 160
    .line 161
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-interface {p0}, Lr7/a;->b()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    return p0
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/h;->b:Lo7/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo7/f;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 0

    .line 1
    iget-object p0, p0, Lo7/h;->b:Lo7/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo7/f;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic d(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lo7/h;->f(Ljava/lang/Object;LV6/d;Z)Lexpo/modules/kotlin/sharedobjects/SharedRef;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f(Ljava/lang/Object;LV6/d;Z)Lexpo/modules/kotlin/sharedobjects/SharedRef;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo7/h;->b:Lo7/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lexpo/modules/kotlin/types/a;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lo7/h;->e(Lexpo/modules/kotlin/sharedobjects/SharedRef;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p2, Ld7/p;

    .line 22
    .line 23
    iget-object p0, p0, Lo7/h;->a:Lr7/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p2, p0, p1}, Ld7/p;-><init>(Lr7/d;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    throw p2
.end method
