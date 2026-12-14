.class public final LX6/a$a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX6/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LW6/a;

.field final synthetic b:LX6/a$a$a;


# direct methods
.method public constructor <init>(LW6/a;LX6/a$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$a$b;->a:LW6/a;

    .line 2
    .line 3
    iput-object p2, p0, LX6/a$a$b;->b:LX6/a$a$a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, LX6/a$a$b;->a:LW6/a;

    .line 2
    .line 3
    iget-object p0, p0, LX6/a$a$b;->b:LX6/a$a$a;

    .line 4
    .line 5
    invoke-interface {p1, p0}, LW6/a;->b(LW6/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX6/a$a$b;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
