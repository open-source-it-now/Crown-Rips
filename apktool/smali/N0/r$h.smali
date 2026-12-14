.class LN0/r$h;
.super Lq0/x;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/r;-><init>(Lq0/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:LN0/r;


# direct methods
.method constructor <init>(LN0/r;Lq0/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/r$h;->d:LN0/r;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lq0/x;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)"

    .line 2
    .line 3
    return-object p0
.end method
