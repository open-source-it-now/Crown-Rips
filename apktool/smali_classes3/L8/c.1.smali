.class final LL8/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LL8/m0;


# instance fields
.field private final a:LL8/m0;

.field private final b:LL8/m;

.field private final c:I


# direct methods
.method public constructor <init>(LL8/m0;LL8/m;I)V
    .locals 1

    .line 1
    const-string v0, "originalDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "declarationDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LL8/c;->a:LL8/m0;

    .line 15
    .line 16
    iput-object p2, p0, LL8/c;->b:LL8/m;

    .line 17
    .line 18
    iput p3, p0, LL8/c;->c:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public E()Z
    .locals 0

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/m0;->E()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public bridge synthetic a()LL8/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, LL8/c;->a()LL8/m0;

    move-result-object p0

    return-object p0
.end method

.method public a()LL8/m0;
    .locals 1

    .line 3
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    invoke-interface {p0}, LL8/m0;->a()LL8/m0;

    move-result-object p0

    const-string v0, "getOriginal(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public bridge synthetic a()LL8/m;
    .locals 0

    .line 2
    invoke-virtual {p0}, LL8/c;->a()LL8/m0;

    move-result-object p0

    return-object p0
.end method

.method public b()LL8/m;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/c;->b:LL8/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public e0()LB9/n;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/m0;->e0()LB9/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getStorageManager(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public getAnnotations()LM8/h;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LM8/a;->getAnnotations()LM8/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, LL8/c;->c:I

    .line 2
    .line 3
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 4
    .line 5
    invoke-interface {p0}, LL8/m0;->getIndex()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    add-int/2addr v0, p0

    .line 10
    return v0
.end method

.method public getName()Lk9/f;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/J;->getName()Lk9/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public getUpperBounds()Ljava/util/List;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/m0;->getUpperBounds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getUpperBounds(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public j()LL8/h0;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/p;->j()LL8/h0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSource(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public k()LC9/v0;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/m0;->k()LC9/v0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTypeConstructor(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public k0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public n()LC9/N0;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/m0;->n()LC9/N0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getVariance(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public r0(LL8/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LL8/m;->r0(LL8/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public s()LC9/d0;
    .locals 1

    .line 1
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 2
    .line 3
    invoke-interface {p0}, LL8/h;->s()LC9/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDefaultType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LL8/c;->a:LL8/m0;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, "[inner-copy]"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
