.class final Lexpo/modules/filesystem/FileSystemWatcher$g;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/filesystem/FileSystemWatcher;->L1(Lexpo/modules/filesystem/FileSystemWatcher$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lexpo/modules/filesystem/FileSystemWatcher;


# direct methods
.method constructor <init>(Lexpo/modules/filesystem/FileSystemWatcher;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->b:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 0

    .line 1
    new-instance p1, Lexpo/modules/filesystem/FileSystemWatcher$g;

    .line 2
    .line 3
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->b:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lexpo/modules/filesystem/FileSystemWatcher$g;-><init>(Lexpo/modules/filesystem/FileSystemWatcher;Lo8/c;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/filesystem/FileSystemWatcher$g;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lexpo/modules/filesystem/FileSystemWatcher$g;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lexpo/modules/filesystem/FileSystemWatcher$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/filesystem/FileSystemWatcher$g;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->a:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->b:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 28
    .line 29
    invoke-static {p1}, Lexpo/modules/filesystem/FileSystemWatcher;->g1(Lexpo/modules/filesystem/FileSystemWatcher;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v3

    .line 33
    invoke-static {v3, v4}, Lkotlin/time/a;->m(J)J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    iput v2, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->a:I

    .line 38
    .line 39
    invoke-static {v3, v4, p0}, LP9/Z;->a(JLo8/c;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    iget-object p0, p0, Lexpo/modules/filesystem/FileSystemWatcher$g;->b:Lexpo/modules/filesystem/FileSystemWatcher;

    .line 47
    .line 48
    invoke-static {p0}, Lexpo/modules/filesystem/FileSystemWatcher;->f1(Lexpo/modules/filesystem/FileSystemWatcher;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
