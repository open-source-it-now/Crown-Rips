.class public final synthetic Lu1/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lu1/c;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lu1/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lu1/c;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-wide v0, p0, Lu1/c;->a:J

    .line 2
    .line 3
    iget-object v2, p0, Lu1/c;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lu1/c;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p0}, Lu1/g;->b(JLjava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
