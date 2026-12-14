.class final LA4/e$b;
.super LA4/k$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation


# instance fields
.field private a:LA4/k$b;

.field private b:LA4/a;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LA4/k$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()LA4/k;
    .locals 3

    .line 1
    new-instance v0, LA4/e;

    .line 2
    .line 3
    iget-object v1, p0, LA4/e$b;->a:LA4/k$b;

    .line 4
    .line 5
    iget-object p0, p0, LA4/e$b;->b:LA4/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p0, v2}, LA4/e;-><init>(LA4/k$b;LA4/a;LA4/e$a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public b(LA4/a;)LA4/k$a;
    .locals 0

    .line 1
    iput-object p1, p0, LA4/e$b;->b:LA4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(LA4/k$b;)LA4/k$a;
    .locals 0

    .line 1
    iput-object p1, p0, LA4/e$b;->a:LA4/k$b;

    .line 2
    .line 3
    return-object p0
.end method
