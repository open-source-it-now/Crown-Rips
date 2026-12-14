.class LO8/h$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/h;-><init>(LB9/n;LL8/m;LM8/h;Lk9/f;LC9/N0;ZILL8/h0;LL8/k0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lk9/f;

.field final synthetic b:LO8/h;


# direct methods
.method constructor <init>(LO8/h;Lk9/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/h$b;->b:LO8/h;

    .line 2
    .line 3
    iput-object p2, p0, LO8/h$b;->a:Lk9/f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()LC9/d0;
    .locals 5

    .line 1
    sget-object v0, LC9/r0;->b:LC9/r0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LC9/r0$a;->k()LC9/r0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO8/h$b;->b:LO8/h;

    .line 8
    .line 9
    invoke-virtual {v1}, LO8/h;->k()LC9/v0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 14
    .line 15
    new-instance v3, Lv9/i;

    .line 16
    .line 17
    new-instance v4, LO8/h$b$a;

    .line 18
    .line 19
    invoke-direct {v4, p0}, LO8/h$b$a;-><init>(LO8/h$b;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v3, v4}, Lv9/i;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    invoke-static {v0, v1, v2, p0, v3}, LC9/V;->m(LC9/r0;LC9/v0;Ljava/util/List;ZLv9/k;)LC9/d0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/h$b;->a()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
