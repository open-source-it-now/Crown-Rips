.class LO8/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/a;-><init>(LB9/n;Lk9/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LO8/a;


# direct methods
.method constructor <init>(LO8/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/a$a;->a:LO8/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LC9/d0;
    .locals 3

    .line 1
    iget-object v0, p0, LO8/a$a;->a:LO8/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LO8/a;->B0()Lv9/k;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, LO8/a$a$a;

    .line 8
    .line 9
    invoke-direct {v2, p0}, LO8/a$a$a;-><init>(LO8/a$a;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LC9/J0;->v(LL8/h;Lv9/k;Lkotlin/jvm/functions/Function1;)LC9/d0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/a$a;->a()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
