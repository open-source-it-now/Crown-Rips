.class abstract Lfa/P0;
.super Ljava/io/InputStream;


# instance fields
.field protected final a:Ljava/io/InputStream;

.field private b:I


# direct methods
.method constructor <init>(Ljava/io/InputStream;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfa/P0;->a:Ljava/io/InputStream;

    .line 5
    .line 6
    iput p2, p0, Lfa/P0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method c()I
    .locals 0

    .line 1
    iget p0, p0, Lfa/P0;->b:I

    .line 2
    .line 3
    return p0
.end method

.method protected g(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lfa/P0;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    instance-of v0, p0, Lfa/M0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lfa/M0;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lfa/M0;->i(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
