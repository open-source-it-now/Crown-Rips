.class public final LS9/j$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/j;->a(LS9/b;Lkotlin/jvm/functions/Function2;)LS9/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LS9/b;

.field final synthetic b:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LS9/b;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/j$a;->a:LS9/b;

    .line 2
    .line 3
    iput-object p2, p0, LS9/j$a;->b:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LS9/j$a;->a:LS9/b;

    .line 7
    .line 8
    new-instance v2, LS9/j$b;

    .line 9
    .line 10
    iget-object p0, p0, LS9/j$a;->b:Lkotlin/jvm/functions/Function2;

    .line 11
    .line 12
    invoke-direct {v2, v0, p1, p0}, LS9/j$b;-><init>(Lkotlin/jvm/internal/B;LS9/c;Lkotlin/jvm/functions/Function2;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1, v2, p2}, LS9/b;->a(LS9/c;Lo8/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-ne p0, p1, :cond_0

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
