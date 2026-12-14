.class LS/a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/collection/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LS/a$b;->c(Landroidx/collection/r;I)LO/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Landroidx/collection/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS/a$b;->d(Landroidx/collection/r;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c(Landroidx/collection/r;I)LO/i;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroidx/collection/r;->n(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LO/i;

    .line 6
    .line 7
    return-object p0
.end method

.method public d(Landroidx/collection/r;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/collection/r;->m()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
