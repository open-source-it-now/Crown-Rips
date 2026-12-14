.class public final Lo3/V$e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/Z$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo3/V;->o(Lo3/v$e;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lo3/V;

.field final synthetic b:Lo3/v$e;


# direct methods
.method constructor <init>(Lo3/V;Lo3/v$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo3/V$e;->a:Lo3/V;

    .line 2
    .line 3
    iput-object p2, p0, Lo3/V$e;->b:Lo3/v$e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;Lcom/facebook/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo3/V$e;->a:Lo3/V;

    .line 2
    .line 3
    iget-object p0, p0, Lo3/V$e;->b:Lo3/v$e;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1, p2}, Lo3/V;->w(Lo3/v$e;Landroid/os/Bundle;Lcom/facebook/z;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
