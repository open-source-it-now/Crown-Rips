.class public abstract Lm9/i$b;
.super Lm9/a$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation


# instance fields
.field private a:Lm9/d;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lm9/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lm9/d;->a:Lm9/d;

    .line 5
    .line 6
    iput-object v0, p0, Lm9/i$b;->a:Lm9/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final j()Lm9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lm9/i$b;->a:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract k(Lm9/i;)Lm9/i$b;
.end method

.method public final l(Lm9/d;)Lm9/i$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lm9/i$b;->a:Lm9/d;

    .line 2
    .line 3
    return-object p0
.end method
