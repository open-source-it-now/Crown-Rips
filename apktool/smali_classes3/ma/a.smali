.class public Lma/a;
.super Ljava/lang/Object;

# interfaces
.implements Lla/c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:I

.field private final c:Ljava/lang/Object;

.field private final d:Lla/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2

    const/4 v0, 0x0

    .line 1
    sget-object v1, Lla/d;->p:Lla/d;

    invoke-direct {p0, p1, p2, v0, v1}, Lma/a;-><init>(Ljava/lang/String;ILjava/lang/Object;Lla/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/Object;Lla/d;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lma/a;->a:Ljava/lang/String;

    iput p2, p0, Lma/a;->b:I

    iput-object p3, p0, Lma/a;->c:Ljava/lang/Object;

    instance-of p1, p3, Lla/d;

    if-nez p1, :cond_0

    iput-object p4, p0, Lma/a;->d:Lla/d;

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "params should not be CryptoServicePurpose"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lma/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
