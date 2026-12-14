.class public final Lv0/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/d$a;,
        Lv0/d$b;,
        Lv0/d$c;
    }
.end annotation


# static fields
.field public static final n:Lv0/d$a;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/String;

.field private final c:Lu0/h$a;

.field private final d:Z

.field private final e:Z

.field private final f:Lkotlin/Lazy;

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lv0/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lv0/d$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lv0/d;->n:Lv0/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lu0/h$a;ZZ)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lv0/d;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lv0/d;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, Lv0/d;->c:Lu0/h$a;

    .line 19
    .line 20
    iput-boolean p4, p0, Lv0/d;->d:Z

    .line 21
    .line 22
    iput-boolean p5, p0, Lv0/d;->e:Z

    .line 23
    .line 24
    new-instance p1, Lv0/d$d;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lv0/d$d;-><init>(Lv0/d;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lv0/d;->f:Lkotlin/Lazy;

    .line 34
    .line 35
    return-void
.end method

.method public static final synthetic c(Lv0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lv0/d;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic g(Lv0/d;)Lu0/h$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d;->c:Lu0/h$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lv0/d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(Lv0/d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lv0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lv0/d;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic o(Lv0/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lv0/d;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method private final p()Lv0/d$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d;->f:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv0/d$c;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public D0()Lu0/g;
    .locals 1

    .line 1
    invoke-direct {p0}, Lv0/d;->p()Lv0/d$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lv0/d$c;->h(Z)Lu0/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/d;->f:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lv0/d;->p()Lv0/d$c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lv0/d$c;->close()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/d;->f:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lv0/d;->p()Lv0/d$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Lu0/b;->d(Landroid/database/sqlite/SQLiteOpenHelper;Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-boolean p1, p0, Lv0/d;->i:Z

    .line 17
    .line 18
    return-void
.end method
