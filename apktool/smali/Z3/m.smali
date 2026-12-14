.class public final synthetic LZ3/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LZ3/a;

.field public final synthetic b:LZ3/n;

.field public final synthetic c:LZ3/o;


# direct methods
.method public synthetic constructor <init>(LZ3/a;LZ3/n;LZ3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ3/m;->a:LZ3/a;

    .line 5
    .line 6
    iput-object p2, p0, LZ3/m;->b:LZ3/n;

    .line 7
    .line 8
    iput-object p3, p0, LZ3/m;->c:LZ3/o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/m;->a:LZ3/a;

    .line 2
    .line 3
    iget-object v1, p0, LZ3/m;->b:LZ3/n;

    .line 4
    .line 5
    iget-object p0, p0, LZ3/m;->c:LZ3/o;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LZ3/n$a;->e(LZ3/a;LZ3/n;LZ3/o;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
