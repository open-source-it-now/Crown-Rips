.class final LV0/a$f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LV0/a$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "f"
.end annotation


# instance fields
.field private final a:Lg1/a;

.field private b:F


# direct methods
.method constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, LV0/a$f;->b:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lg1/a;

    .line 14
    .line 15
    iput-object p1, p0, LV0/a$f;->a:Lg1/a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a(F)Z
    .locals 1

    .line 1
    iget v0, p0, LV0/a$f;->b:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    iput p1, p0, LV0/a$f;->b:F

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public b()Lg1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LV0/a$f;->a:Lg1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(F)Z
    .locals 0

    .line 1
    iget-object p0, p0, LV0/a$f;->a:Lg1/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lg1/a;->i()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    xor-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    return p0
.end method

.method public d()F
    .locals 0

    .line 1
    iget-object p0, p0, LV0/a$f;->a:Lg1/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lg1/a;->c()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public e()F
    .locals 0

    .line 1
    iget-object p0, p0, LV0/a$f;->a:Lg1/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lg1/a;->f()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isEmpty()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
