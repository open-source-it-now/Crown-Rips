.class abstract Lfa/C0;
.super Ljava/lang/Object;


# static fields
.field static final a:Lfa/E0;

.field static final b:Lfa/G0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfa/E0;

    .line 2
    .line 3
    invoke-direct {v0}, Lfa/E0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfa/C0;->a:Lfa/E0;

    .line 7
    .line 8
    new-instance v0, Lfa/G0;

    .line 9
    .line 10
    invoke-direct {v0}, Lfa/G0;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lfa/C0;->b:Lfa/G0;

    .line 14
    .line 15
    return-void
.end method

.method static a(Lfa/f;)Lfa/E0;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lfa/f;->f()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    sget-object p0, Lfa/C0;->a:Lfa/E0;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lfa/E0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lfa/E0;-><init>(Lfa/f;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method static b(Lfa/f;)Lfa/G0;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lfa/f;->f()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    sget-object p0, Lfa/C0;->b:Lfa/G0;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lfa/G0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lfa/G0;-><init>(Lfa/f;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
