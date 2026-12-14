.class public abstract Lcom/google/protobuf/p$a;
.super Lcom/google/protobuf/a$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field private final a:Lcom/google/protobuf/p;

.field protected b:Lcom/google/protobuf/p;


# direct methods
.method protected constructor <init>(Lcom/google/protobuf/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/p$a;->a:Lcom/google/protobuf/p;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/p;->u()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/google/protobuf/p$a;->f()Lcom/google/protobuf/p;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string p1, "Default instance must be immutable."

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method private f()Lcom/google/protobuf/p;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/p$a;->a:Lcom/google/protobuf/p;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p;->z()Lcom/google/protobuf/p;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public bridge synthetic a()Lcom/google/protobuf/D;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->e()Lcom/google/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c()Lcom/google/protobuf/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p;->u()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/google/protobuf/p;->v()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 18
    .line 19
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->d()Lcom/google/protobuf/p$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d()Lcom/google/protobuf/p$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->e()Lcom/google/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/p;->x()Lcom/google/protobuf/p$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->c()Lcom/google/protobuf/p;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, v0, Lcom/google/protobuf/p$a;->b:Lcom/google/protobuf/p;

    .line 14
    .line 15
    return-object v0
.end method

.method public e()Lcom/google/protobuf/p;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/p$a;->a:Lcom/google/protobuf/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic g()Lcom/google/protobuf/D;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->c()Lcom/google/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
