.class public final LQ8/k$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ8/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQ8/k$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/ClassLoader;)LQ8/k;
    .locals 7

    .line 1
    const-string p0, "classLoader"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LQ8/g;

    .line 7
    .line 8
    invoke-direct {v1, p1}, LQ8/g;-><init>(Ljava/lang/ClassLoader;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Ld9/k;->b:Ld9/k$a;

    .line 12
    .line 13
    new-instance v2, LQ8/g;

    .line 14
    .line 15
    const-class p0, Lkotlin/Unit;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v3, "getClassLoader(...)"

    .line 22
    .line 23
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v2, p0}, LQ8/g;-><init>(Ljava/lang/ClassLoader;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, LQ8/d;

    .line 30
    .line 31
    invoke-direct {v3, p1}, LQ8/d;-><init>(Ljava/lang/ClassLoader;)V

    .line 32
    .line 33
    .line 34
    new-instance p0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v4, "runtime module for "

    .line 40
    .line 41
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v5, LQ8/j;->b:LQ8/j;

    .line 52
    .line 53
    sget-object v6, LQ8/l;->a:LQ8/l;

    .line 54
    .line 55
    invoke-virtual/range {v0 .. v6}, Ld9/k$a;->a(Ld9/v;Ld9/v;LU8/u;Ljava/lang/String;Ly9/w;La9/b;)Ld9/k$a$a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    new-instance p1, LQ8/k;

    .line 60
    .line 61
    invoke-virtual {p0}, Ld9/k$a$a;->a()Ld9/k;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Ld9/k;->a()Ly9/n;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v2, LQ8/a;

    .line 70
    .line 71
    invoke-virtual {p0}, Ld9/k$a$a;->b()Ld9/n;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-direct {v2, p0, v1}, LQ8/a;-><init>(Ld9/n;LQ8/g;)V

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    invoke-direct {p1, v0, v2, p0}, LQ8/k;-><init>(Ly9/n;LQ8/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 80
    .line 81
    .line 82
    return-object p1
.end method
