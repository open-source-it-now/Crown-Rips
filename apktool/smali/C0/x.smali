.class public final synthetic LC0/x;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LB0/l;

.field public final synthetic b:LB0/o;


# direct methods
.method public synthetic constructor <init>(LB0/l;LB0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC0/x;->a:LB0/l;

    .line 5
    .line 6
    iput-object p2, p0, LC0/x;->b:LB0/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LC0/x;->a:LB0/l;

    .line 2
    .line 3
    iget-object p0, p0, LC0/x;->b:LB0/o;

    .line 4
    .line 5
    invoke-static {v0, p0}, LC0/A;->d(LB0/l;LB0/o;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
