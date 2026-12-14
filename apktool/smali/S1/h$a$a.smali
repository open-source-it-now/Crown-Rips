.class LS1/h$a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS1/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS1/h$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "a"
.end annotation


# instance fields
.field private a:I

.field final synthetic b:LS1/h$a;


# direct methods
.method public constructor <init>(LS1/h$a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/h$a$a;->b:LS1/h$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, LS1/h$a$a;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LS1/c;)V
    .locals 1

    .line 1
    invoke-interface {p1}, LS1/c;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LS1/h$a$a;->b:LS1/h$a;

    .line 8
    .line 9
    iget p0, p0, LS1/h$a$a;->a:I

    .line 10
    .line 11
    invoke-static {v0, p0, p1}, LS1/h$a;->x(LS1/h$a;ILS1/c;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p1}, LS1/c;->a()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, LS1/h$a$a;->b:LS1/h$a;

    .line 22
    .line 23
    iget p0, p0, LS1/h$a$a;->a:I

    .line 24
    .line 25
    invoke-static {v0, p0, p1}, LS1/h$a;->w(LS1/h$a;ILS1/c;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public b(LS1/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(LS1/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LS1/h$a$a;->b:LS1/h$a;

    .line 2
    .line 3
    iget p0, p0, LS1/h$a$a;->a:I

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, LS1/h$a;->w(LS1/h$a;ILS1/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(LS1/c;)V
    .locals 1

    .line 1
    iget v0, p0, LS1/h$a$a;->a:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LS1/h$a$a;->b:LS1/h$a;

    .line 6
    .line 7
    invoke-interface {p1}, LS1/c;->d()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, LS1/a;->r(F)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
