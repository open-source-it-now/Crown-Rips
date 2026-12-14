.class public final Ln2/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lp2/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln2/f;-><init>(Ljava/lang/String;Lk2/d;Ll2/c;Lp2/k;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final a:I

.field final synthetic b:Ln2/f;


# direct methods
.method constructor <init>(Ln2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln2/f$a;->b:Ln2/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ln2/f;->h(Ln2/f;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Ln2/f$a;->a:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, Ln2/f$a;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public b()I
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/f$a;->b:Ln2/f;

    .line 2
    .line 3
    invoke-static {p0}, Ln2/f;->f(Ln2/f;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Ln2/f$a;->b:Ln2/f;

    .line 2
    .line 3
    invoke-static {v0}, Ln2/f;->f(Ln2/f;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ln2/f$a;->b:Ln2/f;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {v0}, Ln2/f;->h(Ln2/f;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {p1, v1, v2}, Lkotlin/ranges/f;->k(III)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {v0, p1}, Ln2/f;->i(Ln2/f;I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Ln2/f$a;->b:Ln2/f;

    .line 24
    .line 25
    invoke-static {p1}, Ln2/f;->g(Ln2/f;)Lp2/j;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Ln2/f$a;->b:Ln2/f;

    .line 32
    .line 33
    invoke-static {p0}, Ln2/f;->f(Ln2/f;)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-interface {p1, p0}, Lp2/j;->c(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
