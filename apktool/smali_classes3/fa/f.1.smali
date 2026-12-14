.class public Lfa/f;
.super Ljava/lang/Object;


# static fields
.field static final d:[Lfa/e;


# instance fields
.field private a:[Lfa/e;

.field private b:I

.field private c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lfa/e;

    .line 3
    .line 4
    sput-object v0, Lfa/f;->d:[Lfa/e;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/16 v0, 0xa

    .line 1
    invoke-direct {p0, v0}, Lfa/f;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-ltz p1, :cond_1

    if-nez p1, :cond_0

    sget-object p1, Lfa/f;->d:[Lfa/e;

    goto :goto_0

    :cond_0
    new-array p1, p1, [Lfa/e;

    :goto_0
    iput-object p1, p0, Lfa/f;->a:[Lfa/e;

    const/4 p1, 0x0

    iput p1, p0, Lfa/f;->b:I

    iput-boolean p1, p0, Lfa/f;->c:Z

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "\'initialCapacity\' must not be negative"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static b([Lfa/e;)[Lfa/e;
    .locals 2

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ge v0, v1, :cond_0

    .line 4
    .line 5
    sget-object p0, Lfa/f;->d:[Lfa/e;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, [Lfa/e;->clone()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, [Lfa/e;

    .line 13
    .line 14
    check-cast p0, [Lfa/e;

    .line 15
    .line 16
    return-object p0
.end method

.method private e(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lfa/f;->a:[Lfa/e;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    shr-int/lit8 v1, p1, 0x1

    .line 5
    .line 6
    add-int/2addr p1, v1

    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    new-array p1, p1, [Lfa/e;

    .line 12
    .line 13
    iget-object v0, p0, Lfa/f;->a:[Lfa/e;

    .line 14
    .line 15
    iget v1, p0, Lfa/f;->b:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v0, v2, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lfa/f;->a:[Lfa/e;

    .line 22
    .line 23
    iput-boolean v2, p0, Lfa/f;->c:Z

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a(Lfa/e;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lfa/f;->a:[Lfa/e;

    .line 4
    .line 5
    array-length v0, v0

    .line 6
    iget v1, p0, Lfa/f;->b:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    add-int/2addr v1, v2

    .line 10
    if-le v1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    iget-boolean v0, p0, Lfa/f;->c:Z

    .line 15
    .line 16
    or-int/2addr v0, v2

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-direct {p0, v1}, Lfa/f;->e(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lfa/f;->a:[Lfa/e;

    .line 23
    .line 24
    iget v2, p0, Lfa/f;->b:I

    .line 25
    .line 26
    aput-object p1, v0, v2

    .line 27
    .line 28
    iput v1, p0, Lfa/f;->b:I

    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 32
    .line 33
    const-string p1, "\'element\' cannot be null"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method c()[Lfa/e;
    .locals 3

    .line 1
    iget v0, p0, Lfa/f;->b:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lfa/f;->d:[Lfa/e;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-array v1, v0, [Lfa/e;

    .line 9
    .line 10
    iget-object p0, p0, Lfa/f;->a:[Lfa/e;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p0, v2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method

.method public d(I)Lfa/e;
    .locals 2

    .line 1
    iget v0, p0, Lfa/f;->b:I

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lfa/f;->a:[Lfa/e;

    .line 6
    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, " >= "

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget p0, p0, Lfa/f;->b:I

    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v0, p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public f()I
    .locals 0

    .line 1
    iget p0, p0, Lfa/f;->b:I

    .line 2
    .line 3
    return p0
.end method

.method g()[Lfa/e;
    .locals 3

    .line 1
    iget v0, p0, Lfa/f;->b:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lfa/f;->d:[Lfa/e;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v1, p0, Lfa/f;->a:[Lfa/e;

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ne v2, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lfa/f;->c:Z

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_1
    new-array p0, v0, [Lfa/e;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v1, v2, p0, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method
