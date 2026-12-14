.class public Lya/c;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/security/spec/KeySpec;


# instance fields
.field private final a:Lya/a;

.field private final b:[B


# direct methods
.method public constructor <init>(Lya/a;[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/c;->a:Lya/a;

    .line 5
    .line 6
    invoke-static {p2}, Lub/a;->f([B)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lya/c;->b:[B

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()Lya/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lya/c;->a:Lya/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lya/c;->b:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/a;->f([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
