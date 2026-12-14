.class Lfa/J0;
.super Lfa/a0;


# instance fields
.field private final d:Z


# direct methods
.method constructor <init>(IIZLfa/D;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p4}, Lfa/a0;-><init>(IILfa/D;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lfa/J0;->d:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f()Lfa/y;
    .locals 3

    .line 1
    iget-object v0, p0, Lfa/a0;->c:Lfa/D;

    .line 2
    .line 3
    iget v1, p0, Lfa/a0;->a:I

    .line 4
    .line 5
    iget v2, p0, Lfa/a0;->b:I

    .line 6
    .line 7
    iget-boolean p0, p0, Lfa/J0;->d:Z

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, p0}, Lfa/D;->b(IIZ)Lfa/y;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
