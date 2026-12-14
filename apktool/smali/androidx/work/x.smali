.class public abstract Landroidx/work/x;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method protected constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static g(Landroid/content/Context;)Landroidx/work/x;
    .locals 0

    .line 1
    invoke-static {p0}, LG0/i;->o(Landroid/content/Context;)LG0/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(Landroid/content/Context;Landroidx/work/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG0/i;->h(Landroid/content/Context;Landroidx/work/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)Landroidx/work/p;
.end method

.method public final b(Landroidx/work/y;)Landroidx/work/p;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/work/x;->c(Ljava/util/List;)Landroidx/work/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract c(Ljava/util/List;)Landroidx/work/p;
.end method

.method public abstract d(Ljava/lang/String;Landroidx/work/f;Landroidx/work/r;)Landroidx/work/p;
.end method

.method public e(Ljava/lang/String;Landroidx/work/g;Landroidx/work/o;)Landroidx/work/p;
    .locals 0

    .line 1
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/work/x;->f(Ljava/lang/String;Landroidx/work/g;Ljava/util/List;)Landroidx/work/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract f(Ljava/lang/String;Landroidx/work/g;Ljava/util/List;)Landroidx/work/p;
.end method
