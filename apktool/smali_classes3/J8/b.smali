.class public final LJ8/b;
.super LO8/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ8/b$a;,
        LJ8/b$b;
    }
.end annotation


# static fields
.field public static final t:LJ8/b$a;

.field private static final u:Lk9/b;

.field private static final v:Lk9/b;


# instance fields
.field private final f:LB9/n;

.field private final i:LL8/N;

.field private final n:LJ8/f;

.field private final o:I

.field private final p:LJ8/b$b;

.field private final q:LJ8/d;

.field private final r:Ljava/util/List;

.field private final s:LJ8/c;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LJ8/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ8/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ8/b;->t:LJ8/b$a;

    .line 8
    .line 9
    new-instance v0, Lk9/b;

    .line 10
    .line 11
    sget-object v1, LI8/o;->A:Lk9/c;

    .line 12
    .line 13
    const-string v2, "Function"

    .line 14
    .line 15
    invoke-static {v2}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "identifier(...)"

    .line 20
    .line 21
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Lk9/b;-><init>(Lk9/c;Lk9/f;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, LJ8/b;->u:Lk9/b;

    .line 28
    .line 29
    new-instance v0, Lk9/b;

    .line 30
    .line 31
    sget-object v1, LI8/o;->x:Lk9/c;

    .line 32
    .line 33
    const-string v2, "KFunction"

    .line 34
    .line 35
    invoke-static {v2}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, v1, v2}, Lk9/b;-><init>(Lk9/c;Lk9/f;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, LJ8/b;->v:Lk9/b;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>(LB9/n;LL8/N;LJ8/f;I)V
    .locals 3

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "functionTypeKind"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p4}, LJ8/f;->c(I)Lk9/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, p1, v0}, LO8/a;-><init>(LB9/n;Lk9/f;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LJ8/b;->f:LB9/n;

    .line 24
    .line 25
    iput-object p2, p0, LJ8/b;->i:LL8/N;

    .line 26
    .line 27
    iput-object p3, p0, LJ8/b;->n:LJ8/f;

    .line 28
    .line 29
    iput p4, p0, LJ8/b;->o:I

    .line 30
    .line 31
    new-instance p2, LJ8/b$b;

    .line 32
    .line 33
    invoke-direct {p2, p0}, LJ8/b$b;-><init>(LJ8/b;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, LJ8/b;->p:LJ8/b$b;

    .line 37
    .line 38
    new-instance p2, LJ8/d;

    .line 39
    .line 40
    invoke-direct {p2, p1, p0}, LJ8/d;-><init>(LB9/n;LJ8/b;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LJ8/b;->q:LJ8/d;

    .line 44
    .line 45
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance p2, Lkotlin/ranges/IntRange;

    .line 51
    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {p2, p3, p4}, Lkotlin/ranges/IntRange;-><init>(II)V

    .line 54
    .line 55
    .line 56
    new-instance p3, Ljava/util/ArrayList;

    .line 57
    .line 58
    const/16 p4, 0xa

    .line 59
    .line 60
    invoke-static {p2, p4}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result p4

    .line 75
    if-eqz p4, :cond_0

    .line 76
    .line 77
    move-object p4, p2

    .line 78
    check-cast p4, Lkotlin/collections/I;

    .line 79
    .line 80
    invoke-virtual {p4}, Lkotlin/collections/I;->nextInt()I

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    sget-object v0, LC9/N0;->f:LC9/N0;

    .line 85
    .line 86
    new-instance v1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x50

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    invoke-static {p1, p0, v0, p4}, LJ8/b;->I0(Ljava/util/ArrayList;LJ8/b;LC9/N0;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object p4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    invoke-interface {p3, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    sget-object p2, LC9/N0;->i:LC9/N0;

    .line 113
    .line 114
    const-string p3, "R"

    .line 115
    .line 116
    invoke-static {p1, p0, p2, p3}, LJ8/b;->I0(Ljava/util/ArrayList;LJ8/b;LC9/N0;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->T0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, LJ8/b;->r:Ljava/util/List;

    .line 124
    .line 125
    sget-object p1, LJ8/c;->a:LJ8/c$a;

    .line 126
    .line 127
    iget-object p2, p0, LJ8/b;->n:LJ8/f;

    .line 128
    .line 129
    invoke-virtual {p1, p2}, LJ8/c$a;->a(LJ8/f;)LJ8/c;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, LJ8/b;->s:LJ8/c;

    .line 134
    .line 135
    return-void
.end method

.method private static final I0(Ljava/util/ArrayList;LJ8/b;LC9/N0;Ljava/lang/String;)V
    .locals 8

    .line 1
    sget-object v0, LM8/h;->g:LM8/h$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LM8/h$a;->b()LM8/h;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {p3}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object v7, p1, LJ8/b;->f:LB9/n;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, p1

    .line 19
    move-object v4, p2

    .line 20
    invoke-static/range {v1 .. v7}, LO8/U;->P0(LL8/m;LM8/h;ZLC9/N0;Lk9/f;ILB9/n;)LL8/m0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic J0(LJ8/b;)LL8/N;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->i:LL8/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K0()Lk9/b;
    .locals 1

    .line 1
    sget-object v0, LJ8/b;->u:Lk9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic L0()Lk9/b;
    .locals 1

    .line 1
    sget-object v0, LJ8/b;->v:Lk9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic M0(LJ8/b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->r:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N0(LJ8/b;)LB9/n;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->f:LB9/n;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public C()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public D0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public G0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public bridge synthetic H(LD9/g;)Lv9/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ8/b;->V0(LD9/g;)LJ8/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic J()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->T0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public K()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public L()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public bridge synthetic O()LL8/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->W0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LL8/d;

    .line 6
    .line 7
    return-object p0
.end method

.method public final O0()I
    .locals 0

    .line 1
    iget p0, p0, LJ8/b;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public bridge synthetic P()Lv9/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->U0()Lv9/k$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public P0()Ljava/lang/Void;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public Q0()Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic R()LL8/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->P0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LL8/e;

    .line 6
    .line 7
    return-object p0
.end method

.method public R0()LL8/N;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->i:LL8/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public final S0()LJ8/f;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->n:LJ8/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public T0()Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public U0()Lv9/k$b;
    .locals 0

    .line 1
    sget-object p0, Lv9/k$b;->b:Lv9/k$b;

    .line 2
    .line 3
    return-object p0
.end method

.method protected V0(LD9/g;)LJ8/d;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ8/b;->q:LJ8/d;

    .line 7
    .line 8
    return-object p0
.end method

.method public W0()Ljava/lang/Void;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public bridge synthetic b()LL8/m;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->R0()LL8/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic f()Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ8/b;->Q0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getAnnotations()LM8/h;
    .locals 0

    .line 1
    sget-object p0, LM8/h;->g:LM8/h$a;

    .line 2
    .line 3
    invoke-virtual {p0}, LM8/h$a;->b()LM8/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getVisibility()LL8/u;
    .locals 1

    .line 1
    sget-object p0, LL8/t;->e:LL8/u;

    .line 2
    .line 3
    const-string v0, "PUBLIC"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public i()LL8/f;
    .locals 0

    .line 1
    sget-object p0, LL8/f;->c:LL8/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public isExternal()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isInline()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public j()LL8/h0;
    .locals 1

    .line 1
    sget-object p0, LL8/h0;->a:LL8/h0;

    .line 2
    .line 3
    const-string v0, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public k()LC9/v0;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->p:LJ8/b$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()LL8/E;
    .locals 0

    .line 1
    sget-object p0, LL8/E;->e:LL8/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO8/a;->getName()Lk9/f;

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
    return-object p0
.end method

.method public u()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LJ8/b;->r:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public x0()LL8/r0;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public z()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
