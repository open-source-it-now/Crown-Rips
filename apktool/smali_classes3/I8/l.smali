.class public final enum LI8/l;
.super Ljava/lang/Enum;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI8/l$a;
    }
.end annotation


# static fields
.field public static final e:LI8/l$a;

.field public static final f:Ljava/util/Set;

.field public static final enum i:LI8/l;

.field public static final enum n:LI8/l;

.field public static final enum o:LI8/l;

.field public static final enum p:LI8/l;

.field public static final enum q:LI8/l;

.field public static final enum r:LI8/l;

.field public static final enum s:LI8/l;

.field public static final enum t:LI8/l;

.field private static final synthetic u:[LI8/l;

.field private static final synthetic v:Lkotlin/enums/EnumEntries;


# instance fields
.field private final a:Lk9/f;

.field private final b:Lk9/f;

.field private final c:Lkotlin/Lazy;

.field private final d:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, LI8/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Boolean"

    .line 5
    .line 6
    const-string v3, "BOOLEAN"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LI8/l;->i:LI8/l;

    .line 12
    .line 13
    new-instance v4, LI8/l;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    const-string v1, "Char"

    .line 17
    .line 18
    const-string v2, "CHAR"

    .line 19
    .line 20
    invoke-direct {v4, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v4, LI8/l;->n:LI8/l;

    .line 24
    .line 25
    new-instance v5, LI8/l;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    const-string v1, "Byte"

    .line 29
    .line 30
    const-string v2, "BYTE"

    .line 31
    .line 32
    invoke-direct {v5, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v5, LI8/l;->o:LI8/l;

    .line 36
    .line 37
    new-instance v6, LI8/l;

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    const-string v1, "Short"

    .line 41
    .line 42
    const-string v2, "SHORT"

    .line 43
    .line 44
    invoke-direct {v6, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v6, LI8/l;->p:LI8/l;

    .line 48
    .line 49
    new-instance v7, LI8/l;

    .line 50
    .line 51
    const/4 v0, 0x4

    .line 52
    const-string v1, "Int"

    .line 53
    .line 54
    const-string v2, "INT"

    .line 55
    .line 56
    invoke-direct {v7, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v7, LI8/l;->q:LI8/l;

    .line 60
    .line 61
    new-instance v8, LI8/l;

    .line 62
    .line 63
    const/4 v0, 0x5

    .line 64
    const-string v1, "Float"

    .line 65
    .line 66
    const-string v2, "FLOAT"

    .line 67
    .line 68
    invoke-direct {v8, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v8, LI8/l;->r:LI8/l;

    .line 72
    .line 73
    new-instance v9, LI8/l;

    .line 74
    .line 75
    const/4 v0, 0x6

    .line 76
    const-string v1, "Long"

    .line 77
    .line 78
    const-string v2, "LONG"

    .line 79
    .line 80
    invoke-direct {v9, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v9, LI8/l;->s:LI8/l;

    .line 84
    .line 85
    new-instance v10, LI8/l;

    .line 86
    .line 87
    const/4 v0, 0x7

    .line 88
    const-string v1, "Double"

    .line 89
    .line 90
    const-string v2, "DOUBLE"

    .line 91
    .line 92
    invoke-direct {v10, v2, v0, v1}, LI8/l;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v10, LI8/l;->t:LI8/l;

    .line 96
    .line 97
    invoke-static {}, LI8/l;->a()[LI8/l;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sput-object v0, LI8/l;->u:[LI8/l;

    .line 102
    .line 103
    invoke-static {v0}, Lq8/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, LI8/l;->v:Lkotlin/enums/EnumEntries;

    .line 108
    .line 109
    new-instance v0, LI8/l$a;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-direct {v0, v1}, LI8/l$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 113
    .line 114
    .line 115
    sput-object v0, LI8/l;->e:LI8/l$a;

    .line 116
    .line 117
    filled-new-array/range {v4 .. v10}, [LI8/l;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {v0}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    sput-object v0, LI8/l;->f:Ljava/util/Set;

    .line 126
    .line 127
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string p2, "identifier(...)"

    .line 9
    .line 10
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LI8/l;->a:Lk9/f;

    .line 14
    .line 15
    new-instance p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p3, "Array"

    .line 24
    .line 25
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LI8/l;->b:Lk9/f;

    .line 40
    .line 41
    sget-object p1, Ll8/j;->b:Ll8/j;

    .line 42
    .line 43
    new-instance p2, LI8/j;

    .line 44
    .line 45
    invoke-direct {p2, p0}, LI8/j;-><init>(LI8/l;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iput-object p2, p0, LI8/l;->c:Lkotlin/Lazy;

    .line 53
    .line 54
    new-instance p2, LI8/k;

    .line 55
    .line 56
    invoke-direct {p2, p0}, LI8/k;-><init>(LI8/l;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LI8/l;->d:Lkotlin/Lazy;

    .line 64
    .line 65
    return-void
.end method

.method private static final synthetic a()[LI8/l;
    .locals 8

    .line 1
    sget-object v0, LI8/l;->i:LI8/l;

    .line 2
    .line 3
    sget-object v1, LI8/l;->n:LI8/l;

    .line 4
    .line 5
    sget-object v2, LI8/l;->o:LI8/l;

    .line 6
    .line 7
    sget-object v3, LI8/l;->p:LI8/l;

    .line 8
    .line 9
    sget-object v4, LI8/l;->q:LI8/l;

    .line 10
    .line 11
    sget-object v5, LI8/l;->r:LI8/l;

    .line 12
    .line 13
    sget-object v6, LI8/l;->s:LI8/l;

    .line 14
    .line 15
    sget-object v7, LI8/l;->t:LI8/l;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [LI8/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static synthetic b(LI8/l;)Lk9/c;
    .locals 0

    .line 1
    invoke-static {p0}, LI8/l;->k(LI8/l;)Lk9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(LI8/l;)Lk9/c;
    .locals 0

    .line 1
    invoke-static {p0}, LI8/l;->d(LI8/l;)Lk9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(LI8/l;)Lk9/c;
    .locals 1

    .line 1
    sget-object v0, LI8/o;->A:Lk9/c;

    .line 2
    .line 3
    iget-object p0, p0, LI8/l;->b:Lk9/f;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lk9/c;->b(Lk9/f;)Lk9/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final k(LI8/l;)Lk9/c;
    .locals 1

    .line 1
    sget-object v0, LI8/o;->A:Lk9/c;

    .line 2
    .line 3
    iget-object p0, p0, LI8/l;->a:Lk9/f;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lk9/c;->b(Lk9/f;)Lk9/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LI8/l;
    .locals 1

    .line 1
    const-class v0, LI8/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI8/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LI8/l;
    .locals 1

    .line 1
    sget-object v0, LI8/l;->u:[LI8/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LI8/l;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()Lk9/c;
    .locals 0

    .line 1
    iget-object p0, p0, LI8/l;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk9/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final f()Lk9/f;
    .locals 0

    .line 1
    iget-object p0, p0, LI8/l;->b:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Lk9/c;
    .locals 0

    .line 1
    iget-object p0, p0, LI8/l;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk9/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j()Lk9/f;
    .locals 0

    .line 1
    iget-object p0, p0, LI8/l;->a:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method
