.class public final LE4/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:J

.field private b:LE4/c$b;


# direct methods
.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, LE4/c$a;->a:J

    .line 7
    .line 8
    sget-object v0, LE4/c$b;->b:LE4/c$b;

    .line 9
    .line 10
    iput-object v0, p0, LE4/c$a;->b:LE4/c$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()LE4/c;
    .locals 3

    .line 1
    new-instance v0, LE4/c;

    .line 2
    .line 3
    iget-wide v1, p0, LE4/c$a;->a:J

    .line 4
    .line 5
    iget-object p0, p0, LE4/c$a;->b:LE4/c$b;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p0}, LE4/c;-><init>(JLE4/c$b;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public b(J)LE4/c$a;
    .locals 0

    .line 1
    iput-wide p1, p0, LE4/c$a;->a:J

    .line 2
    .line 3
    return-object p0
.end method

.method public c(LE4/c$b;)LE4/c$a;
    .locals 0

    .line 1
    iput-object p1, p0, LE4/c$a;->b:LE4/c$b;

    .line 2
    .line 3
    return-object p0
.end method
