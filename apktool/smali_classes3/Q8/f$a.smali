.class public final LQ8/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ8/f;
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
    invoke-direct {p0}, LQ8/f$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)LQ8/f;
    .locals 2

    .line 1
    const-string p0, "klass"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Le9/b;

    .line 7
    .line 8
    invoke-direct {p0}, Le9/b;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v0, LQ8/c;->a:LQ8/c;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p0}, LQ8/c;->b(Ljava/lang/Class;Ld9/x$c;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LQ8/f;

    .line 17
    .line 18
    invoke-virtual {p0}, Le9/b;->n()Le9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_0
    invoke-direct {v0, p1, p0, v1}, LQ8/f;-><init>(Ljava/lang/Class;Le9/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
