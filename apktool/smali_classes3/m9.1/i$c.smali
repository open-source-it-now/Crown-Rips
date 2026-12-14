.class public abstract Lm9/i$c;
.super Lm9/i$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# instance fields
.field private b:Lm9/h;

.field private c:Z


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lm9/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lm9/h;->g()Lm9/h;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lm9/i$c;->b:Lm9/h;

    .line 9
    .line 10
    return-void
.end method

.method static synthetic m(Lm9/i$c;)Lm9/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lm9/i$c;->n()Lm9/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private n()Lm9/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lm9/i$c;->b:Lm9/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm9/h;->q()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lm9/i$c;->c:Z

    .line 8
    .line 9
    iget-object p0, p0, Lm9/i$c;->b:Lm9/h;

    .line 10
    .line 11
    return-object p0
.end method

.method private o()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm9/i$c;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lm9/i$c;->b:Lm9/h;

    .line 6
    .line 7
    invoke-virtual {v0}, Lm9/h;->b()Lm9/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lm9/i$c;->b:Lm9/h;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lm9/i$c;->c:Z

    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method protected final p(Lm9/i$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm9/i$c;->o()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lm9/i$c;->b:Lm9/h;

    .line 5
    .line 6
    invoke-static {p1}, Lm9/i$d;->s(Lm9/i$d;)Lm9/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lm9/h;->r(Lm9/h;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
