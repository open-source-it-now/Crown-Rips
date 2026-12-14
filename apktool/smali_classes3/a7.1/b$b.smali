.class public final La7/b$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La7/b;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:La7/b;


# direct methods
.method public constructor <init>(La7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, La7/b$b;->a:La7/b;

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
    .locals 2

    .line 1
    new-instance v0, La7/b$a;

    .line 2
    .line 3
    iget-object v1, p0, La7/b$b;->a:La7/b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La7/b$a;-><init>(La7/b;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, La7/b$b;->a:La7/b;

    .line 9
    .line 10
    new-instance v1, LF6/d;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, LF6/d;-><init>(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, v1}, La7/b;->n(La7/b;LF6/d;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, La7/b$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method
