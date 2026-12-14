.class LO8/q$a$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/q$a;-><init>(LO8/q;LB9/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LO8/q;

.field final synthetic b:LO8/q$a;


# direct methods
.method constructor <init>(LO8/q$a;LO8/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/q$a$c;->b:LO8/q$a;

    .line 2
    .line 3
    iput-object p2, p0, LO8/q$a$c;->a:LO8/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/q$a$c;->b:LO8/q$a;

    .line 2
    .line 3
    invoke-static {p0}, LO8/q$a;->k(LO8/q$a;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/q$a$c;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
