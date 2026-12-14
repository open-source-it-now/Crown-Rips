.class public final Lcom/facebook/soloader/m$a;
.super Lcom/facebook/soloader/G$c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/soloader/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1c
    name = "a"
.end annotation


# instance fields
.field final c:Ljava/util/zip/ZipEntry;

.field final d:I


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/util/zip/ZipEntry;I)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/facebook/soloader/G$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/facebook/soloader/m$a;->c:Ljava/util/zip/ZipEntry;

    .line 13
    .line 14
    iput p3, p0, Lcom/facebook/soloader/m$a;->d:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/soloader/m$a;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/soloader/G$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/facebook/soloader/G$c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/soloader/m$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/soloader/m$a;->a(Lcom/facebook/soloader/m$a;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-class v2, Lcom/facebook/soloader/m$a;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-eq v2, v3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Lcom/facebook/soloader/m$a;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/facebook/soloader/m$a;->c:Ljava/util/zip/ZipEntry;

    .line 20
    .line 21
    iget-object v3, p1, Lcom/facebook/soloader/m$a;->c:Ljava/util/zip/ZipEntry;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget p0, p0, Lcom/facebook/soloader/m$a;->d:I

    .line 30
    .line 31
    iget p1, p1, Lcom/facebook/soloader/m$a;->d:I

    .line 32
    .line 33
    if-ne p0, p1, :cond_2

    .line 34
    .line 35
    return v0

    .line 36
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/soloader/m$a;->d:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 4
    .line 5
    iget-object p0, p0, Lcom/facebook/soloader/m$a;->c:Ljava/util/zip/ZipEntry;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/zip/ZipEntry;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    add-int/2addr v0, p0

    .line 12
    return v0
.end method
