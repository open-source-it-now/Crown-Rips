.class final LV7/p$i$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/p$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:LV7/p;


# direct methods
.method constructor <init>(LV7/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/p$i$a;->a:LV7/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LV7/j$a;Lo8/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LV7/p$i$a;->a:LV7/p;

    .line 2
    .line 3
    invoke-static {p0}, LV7/p;->e(LV7/p;)LV7/p$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1}, LV7/j$a;->a()LQ7/a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, LV7/j$a;->c()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, LV7/j$a;->b()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p1}, LV7/j$a;->d()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-interface {p0, p2, v0, v1, p1}, LV7/p$b;->a(LQ7/a;III)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method public bridge synthetic b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LV7/j$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LV7/p$i$a;->a(LV7/j$a;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
