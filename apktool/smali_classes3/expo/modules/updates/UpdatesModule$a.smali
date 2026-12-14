.class public final Lexpo/modules/updates/UpdatesModule$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/updates/UpdatesModule;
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
    invoke-direct {p0}, Lexpo/modules/updates/UpdatesModule$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, LW7/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LW7/e;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/Date;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, LW7/e;->e(Ljava/util/Date;Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public final b(Ljava/io/File;JLo8/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, LP9/f0;->b()LP9/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lexpo/modules/updates/UpdatesModule$a$a;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p1, p2, p3, v1}, Lexpo/modules/updates/UpdatesModule$a$a;-><init>(Ljava/io/File;JLo8/c;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0, p4}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
