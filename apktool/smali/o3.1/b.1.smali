.class public final synthetic Lo3/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lo3/c;

.field public final synthetic b:Lo3/v$e;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lo3/c;Lo3/v$e;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo3/b;->a:Lo3/c;

    .line 5
    .line 6
    iput-object p2, p0, Lo3/b;->b:Lo3/v$e;

    .line 7
    .line 8
    iput-object p3, p0, Lo3/b;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/b;->a:Lo3/c;

    .line 2
    .line 3
    iget-object v1, p0, Lo3/b;->b:Lo3/v$e;

    .line 4
    .line 5
    iget-object p0, p0, Lo3/b;->c:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lo3/c;->w(Lo3/c;Lo3/v$e;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
