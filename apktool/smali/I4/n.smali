.class public final synthetic LI4/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LK4/b$a;


# instance fields
.field public final synthetic a:LI4/r;

.field public final synthetic b:Ljava/lang/Iterable;


# direct methods
.method public synthetic constructor <init>(LI4/r;Ljava/lang/Iterable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI4/n;->a:LI4/r;

    .line 5
    .line 6
    iput-object p2, p0, LI4/n;->b:Ljava/lang/Iterable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final execute()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LI4/n;->a:LI4/r;

    .line 2
    .line 3
    iget-object p0, p0, LI4/n;->b:Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-static {v0, p0}, LI4/r;->e(LI4/r;Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
