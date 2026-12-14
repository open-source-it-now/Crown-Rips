.class public final synthetic Lu1/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lu1/f;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lu1/f;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-wide v0, p0, Lu1/f;->a:J

    .line 2
    .line 3
    iget-object p0, p0, Lu1/f;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1, p0}, Lu1/g;->d(JLjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
