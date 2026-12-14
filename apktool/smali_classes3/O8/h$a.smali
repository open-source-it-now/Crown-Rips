.class LO8/h$a;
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
.field final synthetic a:LB9/n;

.field final synthetic b:LL8/k0;

.field final synthetic c:LO8/h;


# direct methods
.method constructor <init>(LO8/h;LB9/n;LL8/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/h$a;->c:LO8/h;

    .line 2
    .line 3
    iput-object p2, p0, LO8/h$a;->a:LB9/n;

    .line 4
    .line 5
    iput-object p3, p0, LO8/h$a;->b:LL8/k0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()LC9/v0;
    .locals 3

    .line 1
    new-instance v0, LO8/h$c;

    .line 2
    .line 3
    iget-object v1, p0, LO8/h$a;->c:LO8/h;

    .line 4
    .line 5
    iget-object v2, p0, LO8/h$a;->a:LB9/n;

    .line 6
    .line 7
    iget-object p0, p0, LO8/h$a;->b:LL8/k0;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0}, LO8/h$c;-><init>(LO8/h;LB9/n;LL8/k0;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/h$a;->a()LC9/v0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
