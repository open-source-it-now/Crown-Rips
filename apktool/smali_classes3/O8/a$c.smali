.class LO8/a$c;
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
    iput-object p1, p0, LO8/a$c;->a:LO8/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LL8/c0;
    .locals 1

    .line 1
    new-instance v0, LO8/t;

    .line 2
    .line 3
    iget-object p0, p0, LO8/a$c;->a:LO8/a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LO8/t;-><init>(LL8/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/a$c;->a()LL8/c0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
