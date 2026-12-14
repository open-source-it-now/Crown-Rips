.class public final Lcom/facebook/react/uimanager/v;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/uimanager/v$a;
    }
.end annotation


# static fields
.field public static final c:Lcom/facebook/react/uimanager/v$a;


# instance fields
.field private final a:F

.field private final b:Lcom/facebook/react/uimanager/w;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/v$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/v$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(FLcom/facebook/react/uimanager/w;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 10
    .line 11
    iput-object p2, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/uimanager/w;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(F)F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/react/uimanager/w;->b:Lcom/facebook/react/uimanager/w;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget p0, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 8
    .line 9
    const/16 v0, 0x64

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    div-float/2addr p0, v0

    .line 13
    mul-float/2addr p0, p1

    .line 14
    return p0

    .line 15
    :cond_0
    iget p0, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 16
    .line 17
    return p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/facebook/react/uimanager/v;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/facebook/react/uimanager/v;

    .line 12
    .line 13
    iget v1, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 14
    .line 15
    iget v3, p1, Lcom/facebook/react/uimanager/v;->a:F

    .line 16
    .line 17
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object p0, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 27
    .line 28
    if-eq p0, p1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr v0, p0

    .line 16
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, Lcom/facebook/react/uimanager/v;->a:F

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/react/uimanager/v;->b:Lcom/facebook/react/uimanager/w;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "LengthPercentage(value="

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ", type="

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p0, ")"

    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
