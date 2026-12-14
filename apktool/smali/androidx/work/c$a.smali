.class public final Landroidx/work/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field a:Z

.field b:Z

.field c:Landroidx/work/n;

.field d:Z

.field e:Z

.field f:J

.field g:J

.field h:Landroidx/work/d;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/work/c$a;->a:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Landroidx/work/c$a;->b:Z

    .line 8
    .line 9
    sget-object v1, Landroidx/work/n;->a:Landroidx/work/n;

    .line 10
    .line 11
    iput-object v1, p0, Landroidx/work/c$a;->c:Landroidx/work/n;

    .line 12
    .line 13
    iput-boolean v0, p0, Landroidx/work/c$a;->d:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Landroidx/work/c$a;->e:Z

    .line 16
    .line 17
    const-wide/16 v0, -0x1

    .line 18
    .line 19
    iput-wide v0, p0, Landroidx/work/c$a;->f:J

    .line 20
    .line 21
    iput-wide v0, p0, Landroidx/work/c$a;->g:J

    .line 22
    .line 23
    new-instance v0, Landroidx/work/d;

    .line 24
    .line 25
    invoke-direct {v0}, Landroidx/work/d;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Landroidx/work/c$a;->h:Landroidx/work/d;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public a()Landroidx/work/c;
    .locals 1

    .line 1
    new-instance v0, Landroidx/work/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/work/c;-><init>(Landroidx/work/c$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b(Landroidx/work/n;)Landroidx/work/c$a;
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/work/c$a;->c:Landroidx/work/n;

    .line 2
    .line 3
    return-object p0
.end method
