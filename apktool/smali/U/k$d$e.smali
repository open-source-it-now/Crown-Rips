.class public final LU/k$d$e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU/k$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LS9/b;


# direct methods
.method public constructor <init>(LS9/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU/k$d$e;->a:LS9/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LU/k$d$e;->a:LS9/b;

    .line 2
    .line 3
    new-instance v0, LU/k$d$e$a;

    .line 4
    .line 5
    invoke-direct {v0, p1}, LU/k$d$e$a;-><init>(LS9/c;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0, p2}, LS9/b;->a(LS9/c;Lo8/c;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
