.class public final Le8/l$o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le8/l;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Le8/l;


# direct methods
.method public constructor <init>(Le8/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le8/l$o;->a:Le8/l;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Le8/l$o;->a:Le8/l;

    .line 2
    .line 3
    new-instance v1, Le8/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Lh7/c;->a()LV6/d;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v1, v2}, Le8/a;-><init>(LV6/d;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Le8/l;->v(Le8/a;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Le8/l$o;->a:Le8/l;

    .line 16
    .line 17
    new-instance v0, Le8/f;

    .line 18
    .line 19
    invoke-static {p0}, Le8/l;->n(Le8/l;)Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, Le8/f;-><init>(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Le8/l;->u(Le8/f;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Le8/l$o;->a()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method
