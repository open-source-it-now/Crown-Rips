.class public abstract Lf6/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final a:Ljava/lang/String;

.field private static b:Ljava/util/List;

.field private static c:Lf6/a;

.field private static d:Lf6/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lf6/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "%s.java"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lf6/d;->a:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lf6/d;->b:Ljava/util/List;

    .line 25
    .line 26
    sget-object v0, Lf6/a;->d:Lf6/a;

    .line 27
    .line 28
    sput-object v0, Lf6/d;->c:Lf6/a;

    .line 29
    .line 30
    sget-object v0, Lf6/a;->f:Lf6/a;

    .line 31
    .line 32
    sput-object v0, Lf6/d;->d:Lf6/a;

    .line 33
    .line 34
    return-void
.end method

.method public static a(Lf6/c;)V
    .locals 1

    .line 1
    sget-object v0, Lf6/d;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static varargs b(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {}, Lf6/d;->e()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lf6/a;->b:Lf6/a;

    .line 6
    .line 7
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v4, p0

    .line 18
    move-object v6, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lf6/d;->i(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static varargs c(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {}, Lf6/d;->e()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lf6/a;->e:Lf6/a;

    .line 6
    .line 7
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v4, p0

    .line 18
    move-object v6, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lf6/d;->i(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static varargs d(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {}, Lf6/d;->e()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lf6/a;->f:Lf6/a;

    .line 6
    .line 7
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v4, p0

    .line 18
    move-object v6, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lf6/d;->i(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static e()Landroid/util/Pair;
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x2

    .line 10
    :goto_0
    array-length v2, v0

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    aget-object v2, v0, v1

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    sget-object v4, Lf6/d;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    new-instance v0, Landroid/util/Pair;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "Get a stack trace that never leaves the OptiLoggerStreamsContainer class!"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public static f()Ljava/util/List;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    sget-object v1, Lf6/d;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static g()Lf6/a;
    .locals 1

    .line 1
    sget-object v0, Lf6/d;->d:Lf6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static h(Landroid/content/Context;)V
    .locals 4

    .line 1
    const-string v0, "com.optimove.sdk.core"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lf6/e;

    .line 9
    .line 10
    const-string v2, "tenantId"

    .line 11
    .line 12
    const/4 v3, -0x1

    .line 13
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-direct {v1, p0, v0}, Lf6/e;-><init>(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, Lf6/d;->a(Lf6/c;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lf6/b;

    .line 24
    .line 25
    invoke-direct {p0}, Lf6/b;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lf6/d;->a(Lf6/c;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static varargs i(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/Object;)V
    .locals 3

    .line 1
    array-length v0, p5

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p3, p5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    :goto_0
    new-instance p5, Ljava/util/ArrayList;

    .line 10
    .line 11
    sget-object v0, Lf6/d;->b:Ljava/util/List;

    .line 12
    .line 13
    invoke-direct {p5, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p5

    .line 20
    :cond_1
    :goto_1
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lf6/c;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-interface {v0}, Lf6/c;->a()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, Lf6/a;->b()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    sget-object v2, Lf6/d;->c:Lf6/a;

    .line 46
    .line 47
    invoke-virtual {v2}, Lf6/a;->b()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-ge v1, v2, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-interface {v0}, Lf6/c;->a()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0}, Lf6/a;->b()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    sget-object v2, Lf6/d;->d:Lf6/a;

    .line 65
    .line 66
    invoke-virtual {v2}, Lf6/a;->b()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-lt v1, v2, :cond_1

    .line 71
    .line 72
    if-nez p4, :cond_4

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    invoke-interface {v0, p0, p1, p2, p3}, Lf6/c;->b(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_5
    return-void
.end method

.method public static j(Lf6/a;)V
    .locals 0

    .line 1
    sput-object p0, Lf6/d;->d:Lf6/a;

    .line 2
    .line 3
    return-void
.end method

.method public static k(Lf6/a;)V
    .locals 0

    .line 1
    sput-object p0, Lf6/d;->c:Lf6/a;

    .line 2
    .line 3
    return-void
.end method

.method public static varargs l(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {}, Lf6/d;->e()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lf6/a;->d:Lf6/a;

    .line 6
    .line 7
    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v4, p0

    .line 18
    move-object v6, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lf6/d;->i(Lf6/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
