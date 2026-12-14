.class public final synthetic LY7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LY7/d;

.field public final synthetic b:LQ7/d;


# direct methods
.method public synthetic constructor <init>(LY7/d;LQ7/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY7/c;->a:LY7/d;

    .line 5
    .line 6
    iput-object p2, p0, LY7/c;->b:LQ7/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LY7/c;->a:LY7/d;

    .line 2
    .line 3
    iget-object p0, p0, LY7/c;->b:LQ7/d;

    .line 4
    .line 5
    check-cast p1, LV7/x;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, LY7/d;->c(LY7/d;LQ7/d;LV7/x;)LV7/j$e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
